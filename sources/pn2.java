// default package

import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class pn2 extends pnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pn2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // pnc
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

    @Override // pnc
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
                q88 q88Var = (q88) obj;
                if (i == 1) {
                    return q88Var.h;
                }
                if (i == 0) {
                    return q88Var.n;
                }
                return null;
        }
    }

    @Override // pnc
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

    @Override // pnc
    public final CharSequence g(int i) {
        switch (this.a) {
            case 0:
                return i != 1 ? i != 2 ? ve6.M0(2131747388, null).toUpperCase() : ve6.M0(2131747387, null).toUpperCase() : ve6.M0(2131747382, null).toUpperCase();
            case 1:
            default:
                return super.g(i);
            case 2:
                return i != 0 ? i != 1 ? i != 2 ? i != 3 ? "" : ve6.M0(2131748041, null) : ve6.M0(2131748039, null) : ve6.M0(2131748042, null) : ve6.M0(2131748043, null);
        }
    }

    @Override // pnc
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
