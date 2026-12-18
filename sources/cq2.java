// default package

import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class cq2 extends h3d {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cq2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // h3d
    public final void b(View view, int i, int i2) {
        switch (this.a) {
            case 1:
                ((ls2) view).getClass();
                break;
            case 2:
                yc3 yc3Var = (yc3) view;
                yc3Var.k3 = i;
                yc3Var.r3.clear();
                yc3Var.y3 = yc3Var.G1(6) + yc3Var.I1(6) <= 0;
                yc3Var.J1();
                yc3Var.K1(false);
                yc3Var.B0(0);
                break;
        }
    }

    @Override // h3d
    public final View d(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                fk2 fk2Var = (fk2) obj;
                return i != 1 ? i != 2 ? (fq2) fk2Var.b : (iq2) fk2Var.d : (eq2) fk2Var.c;
            case 1:
                ns2 ns2Var = (ns2) obj;
                return i == 2 ? ns2Var.v1 : i == 0 ? ns2Var.t1 : ns2Var.u1;
            case 2:
                bd3 bd3Var = (bd3) obj;
                yc3 yc3Var = new yc3(bd3Var, bd3Var.getParentActivity());
                bd3Var.e.add(yc3Var);
                return yc3Var;
            case 3:
                return (View) ((mx7) obj).l1.get(i);
            default:
                qj8 qj8Var = (qj8) obj;
                if (i == 1) {
                    return qj8Var.h;
                }
                if (i == 0) {
                    return qj8Var.n;
                }
                return null;
        }
    }

    @Override // h3d
    public final int e() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return 3;
            case 1:
                return ((ns2) obj).G1 ? 1 : 3;
            case 2:
                return 4;
            case 3:
                return ((mx7) obj).l1.size();
            default:
                return 2;
        }
    }

    @Override // h3d
    public final CharSequence g(int i) {
        switch (this.a) {
            case 0:
                return i != 1 ? i != 2 ? on6.M0(2131747275, null).toUpperCase() : on6.M0(2131747274, null).toUpperCase() : on6.M0(2131747269, null).toUpperCase();
            case 1:
            default:
                return super.g(i);
            case 2:
                return i != 0 ? i != 1 ? i != 2 ? i != 3 ? "" : on6.M0(2131747970, null) : on6.M0(2131747968, null) : on6.M0(2131747971, null) : on6.M0(2131747972, null);
        }
    }

    @Override // h3d
    public final int h(int i) {
        switch (this.a) {
            case 0:
                return i;
            case 1:
                if (((ns2) this.b).G1 || i == 2) {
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
