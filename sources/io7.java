// default package

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class io7 extends na9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ no7 b;
    public final /* synthetic */ oo7 c;
    public final /* synthetic */ qo7 d;

    public io7(qo7 qo7Var, int i, no7 no7Var, oo7 oo7Var) {
        this.d = qo7Var;
        this.a = i;
        this.b = no7Var;
        this.c = oo7Var;
    }

    @Override // na9
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 1) {
            qo7 qo7Var = this.d;
            ko7[] ko7VarArr = qo7Var.X;
            int i2 = this.a;
            ko7VarArr[i2] = null;
            if (i2 == 2) {
                if (qo7Var.getParentActivity() != null) {
                    hm.t1(qo7Var.getParentActivity().getCurrentFocus());
                }
            } else if (qo7Var.M && TextUtils.isEmpty(qo7Var.Q)) {
                qo7Var.j0();
            }
        }
    }

    @Override // na9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        qo7 qo7Var = this.d;
        int i3 = this.a;
        if (i3 != 2) {
            qo7Var.N0();
        }
        oo7 oo7Var = this.c;
        if (i2 >= 0) {
            if (this.b.f3.M0() >= r1.g3.E.size() - 5 && !oo7Var.n) {
                qo7Var.w0(i3, false);
            }
        }
        if (i3 == 1) {
            qo7Var.x0(oo7Var);
        }
        qo7Var.M0(i3);
    }
}
