// default package

import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class tn2 extends plc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tn2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // plc
    public final void b(View view, int i, int i2) {
        switch (this.a) {
            case 1:
                ((bq2) view).getClass();
                break;
            case 2:
                fa3 fa3Var = (fa3) view;
                fa3Var.g3 = i;
                fa3Var.n3.clear();
                fa3Var.u3 = fa3Var.B1(6) + fa3Var.D1(6) <= 0;
                fa3Var.E1();
                fa3Var.F1(false);
                fa3Var.x0(0);
                break;
        }
    }

    @Override // plc
    public final View d(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                zh2 zh2Var = (zh2) obj;
                return i != 1 ? i != 2 ? (wn2) zh2Var.b : (yn2) zh2Var.d : (vn2) zh2Var.c;
            case 1:
                dq2 dq2Var = (dq2) obj;
                return i == 2 ? dq2Var.w1 : i == 0 ? dq2Var.u1 : dq2Var.v1;
            case 2:
                ia3 ia3Var = (ia3) obj;
                fa3 fa3Var = new fa3(ia3Var, ia3Var.getParentActivity());
                ia3Var.e.add(fa3Var);
                return fa3Var;
            case 3:
                return (View) ((ym7) obj).m1.get(i);
            default:
                p68 p68Var = (p68) obj;
                if (i == 1) {
                    return p68Var.h;
                }
                if (i == 0) {
                    return p68Var.n;
                }
                return null;
        }
    }

    @Override // plc
    public final int e() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return 3;
            case 1:
                return ((dq2) obj).H1 ? 1 : 3;
            case 2:
                return 4;
            case 3:
                return ((ym7) obj).m1.size();
            default:
                return 2;
        }
    }

    @Override // plc
    public final CharSequence g(int i) {
        switch (this.a) {
            case 0:
                return i != 1 ? i != 2 ? nd6.M0(2131747364, null).toUpperCase() : nd6.M0(2131747363, null).toUpperCase() : nd6.M0(2131747358, null).toUpperCase();
            case 1:
            default:
                return super.g(i);
            case 2:
                return i != 0 ? i != 1 ? i != 2 ? i != 3 ? "" : nd6.M0(2131748017, null) : nd6.M0(2131748015, null) : nd6.M0(2131748018, null) : nd6.M0(2131748019, null);
        }
    }

    @Override // plc
    public final int h(int i) {
        switch (this.a) {
            case 0:
                return i;
            case 1:
                if (((dq2) this.b).H1 || i == 2) {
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
