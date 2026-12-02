// default package

import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class do2 extends ooc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ do2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ooc
    public final void b(View view, int i, int i2) {
        switch (this.a) {
            case 1:
                ((lq2) view).getClass();
                break;
            case 2:
                wa3 wa3Var = (wa3) view;
                wa3Var.g3 = i;
                wa3Var.n3.clear();
                wa3Var.u3 = wa3Var.G1(6) + wa3Var.I1(6) <= 0;
                wa3Var.J1();
                wa3Var.K1(false);
                wa3Var.z0(0);
                break;
        }
    }

    @Override // ooc
    public final View d(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                hi2 hi2Var = (hi2) obj;
                return i != 1 ? i != 2 ? (go2) hi2Var.b : (io2) hi2Var.d : (fo2) hi2Var.c;
            case 1:
                nq2 nq2Var = (nq2) obj;
                return i == 2 ? nq2Var.s1 : i == 0 ? nq2Var.q1 : nq2Var.r1;
            case 2:
                za3 za3Var = (za3) obj;
                wa3 wa3Var = new wa3(za3Var, za3Var.getParentActivity());
                za3Var.e.add(wa3Var);
                return wa3Var;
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
                return ((nq2) obj).D1 ? 1 : 3;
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
                return i != 1 ? i != 2 ? pf6.M0(2131747383, null).toUpperCase() : pf6.M0(2131747382, null).toUpperCase() : pf6.M0(2131747377, null).toUpperCase();
            case 1:
            default:
                return super.g(i);
            case 2:
                return i != 0 ? i != 1 ? i != 2 ? i != 3 ? "" : pf6.M0(2131748038, null) : pf6.M0(2131748036, null) : pf6.M0(2131748039, null) : pf6.M0(2131748040, null);
        }
    }

    @Override // ooc
    public final int h(int i) {
        switch (this.a) {
            case 0:
                return i;
            case 1:
                if (((nq2) this.b).D1 || i == 2) {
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
