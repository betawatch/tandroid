// default package

import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class dr2 extends g4d {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dr2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // g4d
    public final void b(View view, int i, int i2) {
        switch (this.a) {
            case 1:
                ((mt2) view).getClass();
                break;
            case 2:
                ae3 ae3Var = (ae3) view;
                ae3Var.j3 = i;
                ae3Var.q3.clear();
                ae3Var.x3 = ae3Var.I1(6) + ae3Var.K1(6) <= 0;
                ae3Var.L1();
                ae3Var.M1(false);
                ae3Var.B0(0);
                break;
        }
    }

    @Override // g4d
    public final View d(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                gl2 gl2Var = (gl2) obj;
                return i != 1 ? i != 2 ? (gr2) gl2Var.b : (jr2) gl2Var.d : (fr2) gl2Var.c;
            case 1:
                ot2 ot2Var = (ot2) obj;
                return i == 2 ? ot2Var.v1 : i == 0 ? ot2Var.t1 : ot2Var.u1;
            case 2:
                de3 de3Var = (de3) obj;
                ae3 ae3Var = new ae3(de3Var, de3Var.getParentActivity());
                de3Var.e.add(ae3Var);
                return ae3Var;
            case 3:
                return (View) ((jy7) obj).l1.get(i);
            default:
                ck8 ck8Var = (ck8) obj;
                if (i == 1) {
                    return ck8Var.h;
                }
                if (i == 0) {
                    return ck8Var.n;
                }
                return null;
        }
    }

    @Override // g4d
    public final int e() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return 3;
            case 1:
                return ((ot2) obj).G1 ? 1 : 3;
            case 2:
                return 4;
            case 3:
                return ((jy7) obj).l1.size();
            default:
                return 2;
        }
    }

    @Override // g4d
    public final CharSequence g(int i) {
        switch (this.a) {
            case 0:
                return i != 1 ? i != 2 ? uo6.M0(2131747234, null).toUpperCase() : uo6.M0(2131747233, null).toUpperCase() : uo6.M0(2131747228, null).toUpperCase();
            case 1:
            default:
                return super.g(i);
            case 2:
                return i != 0 ? i != 1 ? i != 2 ? i != 3 ? "" : uo6.M0(2131747929, null) : uo6.M0(2131747927, null) : uo6.M0(2131747930, null) : uo6.M0(2131747931, null);
        }
    }

    @Override // g4d
    public final int h(int i) {
        switch (this.a) {
            case 0:
                return i;
            case 1:
                if (((ot2) this.b).G1 || i == 2) {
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
