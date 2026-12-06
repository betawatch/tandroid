// default package

import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ho2 extends kqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ho2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // kqc
    public final void b(View view, int i, int i2) {
        switch (this.a) {
            case 1:
                ((qq2) view).getClass();
                break;
            case 2:
                bb3 bb3Var = (bb3) view;
                bb3Var.h3 = i;
                bb3Var.o3.clear();
                bb3Var.v3 = bb3Var.G1(6) + bb3Var.I1(6) <= 0;
                bb3Var.J1();
                bb3Var.K1(false);
                bb3Var.z0(0);
                break;
        }
    }

    @Override // kqc
    public final View d(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                mi2 mi2Var = (mi2) obj;
                return i != 1 ? i != 2 ? (ko2) mi2Var.b : (no2) mi2Var.d : (jo2) mi2Var.c;
            case 1:
                sq2 sq2Var = (sq2) obj;
                return i == 2 ? sq2Var.s1 : i == 0 ? sq2Var.q1 : sq2Var.r1;
            case 2:
                eb3 eb3Var = (eb3) obj;
                bb3 bb3Var = new bb3(eb3Var, eb3Var.getParentActivity());
                eb3Var.e.add(bb3Var);
                return bb3Var;
            case 3:
                return (View) ((mp7) obj).i1.get(i);
            default:
                wa8 wa8Var = (wa8) obj;
                if (i == 1) {
                    return wa8Var.h;
                }
                if (i == 0) {
                    return wa8Var.n;
                }
                return null;
        }
    }

    @Override // kqc
    public final int e() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return 3;
            case 1:
                return ((sq2) obj).D1 ? 1 : 3;
            case 2:
                return 4;
            case 3:
                return ((mp7) obj).i1.size();
            default:
                return 2;
        }
    }

    @Override // kqc
    public final CharSequence g(int i) {
        switch (this.a) {
            case 0:
                return i != 1 ? i != 2 ? fg6.M0(2131747344, null).toUpperCase() : fg6.M0(2131747343, null).toUpperCase() : fg6.M0(2131747338, null).toUpperCase();
            case 1:
            default:
                return super.g(i);
            case 2:
                return i != 0 ? i != 1 ? i != 2 ? i != 3 ? "" : fg6.M0(2131748039, null) : fg6.M0(2131748037, null) : fg6.M0(2131748040, null) : fg6.M0(2131748041, null);
        }
    }

    @Override // kqc
    public final int h(int i) {
        switch (this.a) {
            case 0:
                return i;
            case 1:
                if (((sq2) this.b).D1 || i == 2) {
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
