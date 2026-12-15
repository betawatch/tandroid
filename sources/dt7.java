// default package

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class dt7 extends ug9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ht7 b;
    public final /* synthetic */ it7 c;
    public final /* synthetic */ mt7 d;

    public dt7(mt7 mt7Var, int i, ht7 ht7Var, it7 it7Var) {
        this.d = mt7Var;
        this.a = i;
        this.b = ht7Var;
        this.c = it7Var;
    }

    @Override // ug9
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 1) {
            mt7 mt7Var = this.d;
            et7[] et7VarArr = mt7Var.Y;
            int i2 = this.a;
            et7VarArr[i2] = null;
            if (i2 == 2) {
                if (mt7Var.getParentActivity() != null) {
                    bm.w1(mt7Var.getParentActivity().getCurrentFocus());
                }
            } else if (mt7Var.N && TextUtils.isEmpty(mt7Var.R)) {
                mt7Var.y0();
            }
        }
    }

    @Override // ug9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        mt7 mt7Var = this.d;
        um5 um5Var = mt7Var.z0;
        if (um5Var != null) {
            um5Var.invalidate();
        }
        int i3 = this.a;
        if (i3 != 2) {
            mt7Var.f2();
            mt7Var.W1(i3);
            mt7Var.c2(i3, true);
        }
        it7 it7Var = this.c;
        if (i2 >= 0) {
            if (this.b.g3.M0() >= r2.h3.E.size() - 5 && !it7Var.v) {
                mt7Var.t1(i3, false);
            }
        }
        if (i3 == 1) {
            mt7Var.v1(it7Var);
        }
        if (mt7Var.Y0()) {
            return;
        }
        mt7Var.X1(i3);
        mt7Var.e2(i3);
        mt7Var.E1(i3);
        mt7Var.C1(i3);
    }
}
