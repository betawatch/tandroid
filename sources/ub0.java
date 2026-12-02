// default package

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class ub0 extends ub9 {
    public final ArrayList f3;
    public final int g3;
    public int h3;
    public final ir i3;
    public tb0 j3;
    public final /* synthetic */ yb0 k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ub0(yb0 yb0Var, Activity activity) {
        super(activity, null);
        byte b;
        this.k3 = yb0Var;
        this.f3 = new ArrayList();
        this.g3 = or7.d3;
        this.h3 = -1;
        a86 a86Var = new a86();
        a86Var.i1(0);
        setLayoutManager(a86Var);
        int i = 0;
        while (true) {
            b = 1;
            if (i >= 7) {
                break;
            }
            tb0 tb0Var = new tb0();
            int i2 = this.g3;
            this.g3 = i2 + 1;
            tb0Var.a = i2;
            int[] iArr = yb0.d0[i];
            tb0Var.c = iArr[0];
            tb0Var.d = iArr[1];
            tb0Var.e = iArr[2];
            tb0Var.f = iArr[3];
            this.f3.add(tb0Var);
            i++;
        }
        for (int i3 = 0; i3 < 30; i3++) {
            tb0 tb0Var2 = new tb0();
            int i4 = this.g3;
            this.g3 = i4 + 1;
            tb0Var2.a = i4;
            int[] iArr2 = yb0.e0[i3];
            tb0Var2.c = iArr2[0];
            tb0Var2.d = iArr2[1];
            tb0Var2.e = 0;
            tb0Var2.f = 0;
            tb0Var2.b = true;
            this.f3.add(tb0Var2);
        }
        setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
        setClipToPadding(false);
        this.g1 = true;
        setOnItemClickListener(new u(this, (byte) 6));
        ir irVar = new ir(this, b);
        this.i3 = irVar;
        setAdapter(irVar);
        setOverScrollMode(1);
    }

    public final void F1(tb0 tb0Var) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f3;
            if (i >= arrayList.size()) {
                this.j3 = tb0Var;
                this.h3 = 1;
                break;
            } else {
                if (((tb0) arrayList.get(i)).equals(tb0Var)) {
                    this.h3 = ((tb0) arrayList.get(i)).a;
                    break;
                }
                i++;
            }
        }
        this.i3.f();
    }

    @Override // ub9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i) / this.i3.b();
        yb0 yb0Var = this.k3;
        yb0Var.Q = size;
        if (size < gl.M(39.0f)) {
            yb0Var.Q = gl.M(39.0f);
        } else if (yb0Var.Q > gl.M(150.0f)) {
            yb0Var.Q = gl.M(48.0f);
        }
        super.onMeasure(i, i2);
    }
}
