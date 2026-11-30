// default package

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class rn7 extends da9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ vn7 b;
    public final /* synthetic */ wn7 c;
    public final /* synthetic */ zn7 d;

    public rn7(zn7 zn7Var, int i, vn7 vn7Var, wn7 wn7Var) {
        this.d = zn7Var;
        this.a = i;
        this.b = vn7Var;
        this.c = wn7Var;
    }

    @Override // da9
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 1) {
            zn7 zn7Var = this.d;
            tn7[] tn7VarArr = zn7Var.X;
            int i2 = this.a;
            tn7VarArr[i2] = null;
            if (i2 == 2) {
                if (zn7Var.getParentActivity() != null) {
                    gl.u1(zn7Var.getParentActivity().getCurrentFocus());
                }
            } else if (zn7Var.M && TextUtils.isEmpty(zn7Var.Q)) {
                zn7Var.i0();
            }
        }
    }

    @Override // da9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        zn7 zn7Var = this.d;
        int i3 = this.a;
        if (i3 != 2) {
            zn7Var.T0();
        }
        wn7 wn7Var = this.c;
        if (i2 >= 0) {
            if (this.b.f3.M0() >= r1.g3.E.size() - 5 && !wn7Var.n) {
                zn7Var.B0(i3, false);
            }
        }
        if (i3 == 1) {
            zn7Var.C0(wn7Var);
        }
        zn7Var.S0(i3);
        zn7Var.F0(i3);
    }
}
