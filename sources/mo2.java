// default package

import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class mo2 extends uqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mo2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // uqc
    public final void b(View view, int i, int i2) {
        switch (this.a) {
            case 1:
                ((uq2) view).getClass();
                break;
            case 2:
                eb3 eb3Var = (eb3) view;
                eb3Var.h3 = i;
                eb3Var.o3.clear();
                eb3Var.v3 = eb3Var.G1(6) + eb3Var.I1(6) <= 0;
                eb3Var.J1();
                eb3Var.K1(false);
                eb3Var.z0(0);
                break;
        }
    }

    @Override // uqc
    public final View d(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                qi2 qi2Var = (qi2) obj;
                return i != 1 ? i != 2 ? (po2) qi2Var.b : (so2) qi2Var.d : (oo2) qi2Var.c;
            case 1:
                wq2 wq2Var = (wq2) obj;
                return i == 2 ? wq2Var.s1 : i == 0 ? wq2Var.q1 : wq2Var.r1;
            case 2:
                hb3 hb3Var = (hb3) obj;
                eb3 eb3Var = new eb3(hb3Var, hb3Var.getParentActivity());
                hb3Var.e.add(eb3Var);
                return eb3Var;
            case 3:
                return (View) ((hq7) obj).i1.get(i);
            default:
                sb8 sb8Var = (sb8) obj;
                if (i == 1) {
                    return sb8Var.h;
                }
                if (i == 0) {
                    return sb8Var.n;
                }
                return null;
        }
    }

    @Override // uqc
    public final int e() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return 3;
            case 1:
                return ((wq2) obj).D1 ? 1 : 3;
            case 2:
                return 4;
            case 3:
                return ((hq7) obj).i1.size();
            default:
                return 2;
        }
    }

    @Override // uqc
    public final CharSequence g(int i) {
        switch (this.a) {
            case 0:
                return i != 1 ? i != 2 ? jh6.M0(2131747327, null).toUpperCase() : jh6.M0(2131747326, null).toUpperCase() : jh6.M0(2131747321, null).toUpperCase();
            case 1:
            default:
                return super.g(i);
            case 2:
                return i != 0 ? i != 1 ? i != 2 ? i != 3 ? "" : jh6.M0(2131748022, null) : jh6.M0(2131748020, null) : jh6.M0(2131748023, null) : jh6.M0(2131748024, null);
        }
    }

    @Override // uqc
    public final int h(int i) {
        switch (this.a) {
            case 0:
                return i;
            case 1:
                if (((wq2) this.b).D1 || i == 2) {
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
