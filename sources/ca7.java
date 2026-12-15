// default package

import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ca7 extends View {
    public final ArrayList a;
    public final int b;
    public final ViewGroup c;
    public final g86 d;

    public ca7(ViewGroup viewGroup, int i) {
        super(viewGroup.getContext());
        this.a = new ArrayList();
        this.d = new g86(this, (byte) 29);
        this.c = viewGroup;
        this.b = i;
    }

    public final void a() {
        ArrayList arrayList = this.a;
        boolean isEmpty = arrayList.isEmpty();
        g86 g86Var = this.d;
        int i = this.b;
        if (isEmpty && getVisibility() != 8) {
            sv7.f(i).e.remove(g86Var);
            sv7.f(i).d(g86Var);
        } else {
            if (arrayList.isEmpty() || getVisibility() == 0) {
                return;
            }
            sv7.f(i).e.remove(g86Var);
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
            ((ba7) arrayList.get(i)).a(canvas);
        }
    }
}
