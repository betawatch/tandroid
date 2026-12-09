// default package

import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class mo2 extends erc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mo2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // erc
    public final void b(View view, int i, int i2) {
        switch (this.a) {
            case 1:
                ((vq2) view).getClass();
                break;
            case 2:
                gb3 gb3Var = (gb3) view;
                gb3Var.h3 = i;
                gb3Var.o3.clear();
                gb3Var.v3 = gb3Var.G1(6) + gb3Var.I1(6) <= 0;
                gb3Var.J1();
                gb3Var.K1(false);
                gb3Var.z0(0);
                break;
        }
    }

    @Override // erc
    public final View d(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                qi2 qi2Var = (qi2) obj;
                return i != 1 ? i != 2 ? (po2) qi2Var.b : (so2) qi2Var.d : (oo2) qi2Var.c;
            case 1:
                xq2 xq2Var = (xq2) obj;
                return i == 2 ? xq2Var.s1 : i == 0 ? xq2Var.q1 : xq2Var.r1;
            case 2:
                jb3 jb3Var = (jb3) obj;
                gb3 gb3Var = new gb3(jb3Var, jb3Var.getParentActivity());
                jb3Var.e.add(gb3Var);
                return gb3Var;
            case 3:
                return (View) ((uq7) obj).i1.get(i);
            default:
                bc8 bc8Var = (bc8) obj;
                if (i == 1) {
                    return bc8Var.h;
                }
                if (i == 0) {
                    return bc8Var.n;
                }
                return null;
        }
    }

    @Override // erc
    public final int e() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return 3;
            case 1:
                return ((xq2) obj).D1 ? 1 : 3;
            case 2:
                return 4;
            case 3:
                return ((uq7) obj).i1.size();
            default:
                return 2;
        }
    }

    @Override // erc
    public final CharSequence g(int i) {
        switch (this.a) {
            case 0:
                return i != 1 ? i != 2 ? kh6.M0(2131747335, null).toUpperCase() : kh6.M0(2131747334, null).toUpperCase() : kh6.M0(2131747329, null).toUpperCase();
            case 1:
            default:
                return super.g(i);
            case 2:
                return i != 0 ? i != 1 ? i != 2 ? i != 3 ? "" : kh6.M0(2131748030, null) : kh6.M0(2131748028, null) : kh6.M0(2131748031, null) : kh6.M0(2131748032, null);
        }
    }

    @Override // erc
    public final int h(int i) {
        switch (this.a) {
            case 0:
                return i;
            case 1:
                if (((xq2) this.b).D1 || i == 2) {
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
