// default package

import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class a77 extends View {
    public final ArrayList a;
    public final int b;
    public final ViewGroup c;
    public final f96 d;

    public a77(ViewGroup viewGroup, int i) {
        super(viewGroup.getContext());
        this.a = new ArrayList();
        this.d = new f96(this, (byte) 26);
        this.c = viewGroup;
        this.b = i;
    }

    public final void a() {
        ArrayList arrayList = this.a;
        boolean isEmpty = arrayList.isEmpty();
        f96 f96Var = this.d;
        int i = this.b;
        if (isEmpty && getVisibility() != 8) {
            or7.f(i).e.remove(f96Var);
            or7.f(i).d(f96Var);
        } else {
            if (arrayList.isEmpty() || getVisibility() == 0) {
                return;
            }
            or7.f(i).e.remove(f96Var);
            setVisibility(0);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            ((z67) arrayList.get(i)).a(canvas);
        }
    }
}
