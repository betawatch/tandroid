// default package

import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class jo2 extends ijf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jo2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ijf
    public final void b(View view, int i, int i2) {
        switch (this.a) {
            case 1:
                ((sq2) view).getClass();
                break;
            case 2:
                ya3 ya3Var = (ya3) view;
                ya3Var.j3 = i;
                ya3Var.q3.clear();
                ya3Var.x3 = ya3Var.I1(6) + ya3Var.K1(6) <= 0;
                ya3Var.L1();
                ya3Var.M1(false);
                ya3Var.B0(0);
                break;
        }
    }

    @Override // ijf
    public final View d(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ni2 ni2Var = (ni2) obj;
                return i != 1 ? i != 2 ? (mo2) ni2Var.b : (po2) ni2Var.d : (lo2) ni2Var.c;
            case 1:
                uq2 uq2Var = (uq2) obj;
                return i == 2 ? uq2Var.v1 : i == 0 ? uq2Var.t1 : uq2Var.u1;
            case 2:
                bb3 bb3Var = (bb3) obj;
                ya3 ya3Var = new ya3(bb3Var, bb3Var.getParentActivity());
                bb3Var.e.add(ya3Var);
                return ya3Var;
            case 3:
                return (View) ((ts7) obj).l1.get(i);
            default:
                ne8 ne8Var = (ne8) obj;
                if (i == 1) {
                    return ne8Var.h;
                }
                if (i == 0) {
                    return ne8Var.n;
                }
                return null;
        }
    }

    @Override // ijf
    public final int e() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return 3;
            case 1:
                return ((uq2) obj).G1 ? 1 : 3;
            case 2:
                return 4;
            case 3:
                return ((ts7) obj).l1.size();
            default:
                return 2;
        }
    }

    @Override // ijf
    public final CharSequence g(int i) {
        switch (this.a) {
            case 0:
                return i != 1 ? i != 2 ? fj6.M0(2131747201, null).toUpperCase() : fj6.M0(2131747200, null).toUpperCase() : fj6.M0(2131747195, null).toUpperCase();
            case 1:
            default:
                return super.g(i);
            case 2:
                return i != 0 ? i != 1 ? i != 2 ? i != 3 ? "" : fj6.M0(2131747896, null) : fj6.M0(2131747894, null) : fj6.M0(2131747897, null) : fj6.M0(2131747898, null);
        }
    }

    @Override // ijf
    public final int h(int i) {
        switch (this.a) {
            case 0:
                return i;
            case 1:
                if (((uq2) this.b).G1 || i == 2) {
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
