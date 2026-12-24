// default package

import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class fr2 extends r5d {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fr2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // r5d
    public final void b(View view, int i, int i2) {
        switch (this.a) {
            case 1:
                ((ot2) view).getClass();
                break;
            case 2:
                ce3 ce3Var = (ce3) view;
                ce3Var.j3 = i;
                ce3Var.q3.clear();
                ce3Var.x3 = ce3Var.H1(6) + ce3Var.J1(6) <= 0;
                ce3Var.K1();
                ce3Var.L1(false);
                ce3Var.B0(0);
                break;
        }
    }

    @Override // r5d
    public final View d(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                il2 il2Var = (il2) obj;
                return i != 1 ? i != 2 ? (ir2) il2Var.b : (lr2) il2Var.d : (hr2) il2Var.c;
            case 1:
                qt2 qt2Var = (qt2) obj;
                return i == 2 ? qt2Var.v1 : i == 0 ? qt2Var.t1 : qt2Var.u1;
            case 2:
                fe3 fe3Var = (fe3) obj;
                ce3 ce3Var = new ce3(fe3Var, fe3Var.getParentActivity());
                fe3Var.e.add(ce3Var);
                return ce3Var;
            case 3:
                return (View) ((xy7) obj).l1.get(i);
            default:
                dl8 dl8Var = (dl8) obj;
                if (i == 1) {
                    return dl8Var.h;
                }
                if (i == 0) {
                    return dl8Var.n;
                }
                return null;
        }
    }

    @Override // r5d
    public final int e() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return 3;
            case 1:
                return ((qt2) obj).G1 ? 1 : 3;
            case 2:
                return 4;
            case 3:
                return ((xy7) obj).l1.size();
            default:
                return 2;
        }
    }

    @Override // r5d
    public final CharSequence g(int i) {
        switch (this.a) {
            case 0:
                return i != 1 ? i != 2 ? xo6.M0(2131747231, null).toUpperCase() : xo6.M0(2131747230, null).toUpperCase() : xo6.M0(2131747225, null).toUpperCase();
            case 1:
            default:
                return super.g(i);
            case 2:
                return i != 0 ? i != 1 ? i != 2 ? i != 3 ? "" : xo6.M0(2131747926, null) : xo6.M0(2131747924, null) : xo6.M0(2131747927, null) : xo6.M0(2131747928, null);
        }
    }

    @Override // r5d
    public final int h(int i) {
        switch (this.a) {
            case 0:
                return i;
            case 1:
                if (((qt2) this.b).G1 || i == 2) {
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
