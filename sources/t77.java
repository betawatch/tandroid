// default package

import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class t77 extends View {
    public final ArrayList a;
    public final int b;
    public final ViewGroup c;
    public final pc6 d;

    public t77(ViewGroup viewGroup, int i) {
        super(viewGroup.getContext());
        this.a = new ArrayList();
        this.d = new pc6(this, (byte) 25);
        this.c = viewGroup;
        this.b = i;
    }

    public final void a() {
        ArrayList arrayList = this.a;
        boolean isEmpty = arrayList.isEmpty();
        pc6 pc6Var = this.d;
        int i = this.b;
        if (isEmpty && getVisibility() != 8) {
            ds7.f(i).e.remove(pc6Var);
            ds7.f(i).d(pc6Var);
        } else {
            if (arrayList.isEmpty() || getVisibility() == 0) {
                return;
            }
            ds7.f(i).e.remove(pc6Var);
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
            ((s77) arrayList.get(i)).a(canvas);
        }
    }
}
