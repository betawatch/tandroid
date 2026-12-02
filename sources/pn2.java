// default package

import android.view.View;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class pn2 extends tnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pn2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // tnc
    public final void b(View view, int i, int i2) {
        switch (this.a) {
            case 1:
                ((yp2) view).getClass();
                break;
            case 2:
                da3 da3Var = (da3) view;
                da3Var.g3 = i;
                da3Var.n3.clear();
                da3Var.u3 = da3Var.F1(6) + da3Var.H1(6) <= 0;
                da3Var.I1();
                da3Var.J1(false);
                da3Var.z0(0);
                break;
        }
    }

    @Override // tnc
    public final View d(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                uh2 uh2Var = (uh2) obj;
                return i != 1 ? i != 2 ? (sn2) uh2Var.b : (un2) uh2Var.d : (rn2) uh2Var.c;
            case 1:
                aq2 aq2Var = (aq2) obj;
                return i == 2 ? aq2Var.s1 : i == 0 ? aq2Var.q1 : aq2Var.r1;
            case 2:
                ga3 ga3Var = (ga3) obj;
                da3 da3Var = new da3(ga3Var, ga3Var.getParentActivity());
                ga3Var.e.add(da3Var);
                return da3Var;
            case 3:
                return (View) ((fo7) obj).i1.get(i);
            default:
                r88 r88Var = (r88) obj;
                if (i == 1) {
                    return r88Var.h;
                }
                if (i == 0) {
                    return r88Var.n;
                }
                return null;
        }
    }

    @Override // tnc
    public final int e() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return 3;
            case 1:
                return ((aq2) obj).D1 ? 1 : 3;
            case 2:
                return 4;
            case 3:
                return ((fo7) obj).i1.size();
            default:
                return 2;
        }
    }

    @Override // tnc
    public final CharSequence g(int i) {
        switch (this.a) {
            case 0:
                return i != 1 ? i != 2 ? ue6.M0(2131747383, null).toUpperCase() : ue6.M0(2131747382, null).toUpperCase() : ue6.M0(2131747377, null).toUpperCase();
            case 1:
            default:
                return super.g(i);
            case 2:
                return i != 0 ? i != 1 ? i != 2 ? i != 3 ? "" : ue6.M0(2131748038, null) : ue6.M0(2131748036, null) : ue6.M0(2131748039, null) : ue6.M0(2131748040, null);
        }
    }

    @Override // tnc
    public final int h(int i) {
        switch (this.a) {
            case 0:
                return i;
            case 1:
                if (((aq2) this.b).D1 || i == 2) {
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
