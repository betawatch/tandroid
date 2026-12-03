// default package

import android.view.View;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class eo2 extends ooc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ eo2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ooc
    public final void b(View view, int i, int i2) {
        switch (this.a) {
            case 1:
                ((mq2) view).getClass();
                break;
            case 2:
                xa3 xa3Var = (xa3) view;
                xa3Var.g3 = i;
                xa3Var.n3.clear();
                xa3Var.u3 = xa3Var.G1(6) + xa3Var.I1(6) <= 0;
                xa3Var.J1();
                xa3Var.K1(false);
                xa3Var.z0(0);
                break;
        }
    }

    @Override // ooc
    public final View d(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ii2 ii2Var = (ii2) obj;
                return i != 1 ? i != 2 ? (ho2) ii2Var.b : (jo2) ii2Var.d : (go2) ii2Var.c;
            case 1:
                oq2 oq2Var = (oq2) obj;
                return i == 2 ? oq2Var.s1 : i == 0 ? oq2Var.q1 : oq2Var.r1;
            case 2:
                ab3 ab3Var = (ab3) obj;
                xa3 xa3Var = new xa3(ab3Var, ab3Var.getParentActivity());
                ab3Var.e.add(xa3Var);
                return xa3Var;
            case 3:
                return (View) ((vo7) obj).i1.get(i);
            default:
                h98 h98Var = (h98) obj;
                if (i == 1) {
                    return h98Var.h;
                }
                if (i == 0) {
                    return h98Var.n;
                }
                return null;
        }
    }

    @Override // ooc
    public final int e() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return 3;
            case 1:
                return ((oq2) obj).D1 ? 1 : 3;
            case 2:
                return 4;
            case 3:
                return ((vo7) obj).i1.size();
            default:
                return 2;
        }
    }

    @Override // ooc
    public final CharSequence g(int i) {
        switch (this.a) {
            case 0:
                return i != 1 ? i != 2 ? qf6.M0(2131747383, null).toUpperCase() : qf6.M0(2131747382, null).toUpperCase() : qf6.M0(2131747377, null).toUpperCase();
            case 1:
            default:
                return super.g(i);
            case 2:
                return i != 0 ? i != 1 ? i != 2 ? i != 3 ? "" : qf6.M0(2131748038, null) : qf6.M0(2131748036, null) : qf6.M0(2131748039, null) : qf6.M0(2131748040, null);
        }
    }

    @Override // ooc
    public final int h(int i) {
        switch (this.a) {
            case 0:
                return i;
            case 1:
                if (((oq2) this.b).D1 || i == 2) {
                    return 2;
                }
                return i == 0 ? 0 : 1;
            case 2:
            default:
                return super.h(i);
            case 3:
            case 4:
                return i;
        }
    }

    private final void i(View view, int i, int i2) {
    }

    private final void j(View view, int i, int i2) {
    }

    private final void k(View view, int i, int i2) {
    }
}
