// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class aq9 extends che {
    public final /* synthetic */ kq9 F0;
    public final /* synthetic */ mq9 G0;

    public aq9(mq9 mq9Var, kq9 kq9Var) {
        this.G0 = mq9Var;
        this.F0 = kq9Var;
    }

    @Override // ohe
    public final boolean B() {
        mq9 mq9Var = this.G0;
        CharSequence q = mq9Var.y3.q();
        if (q == null || q.length() == 0) {
            return true;
        }
        mq9Var.o5(q);
        return true;
    }

    @Override // ohe
    public final void C() {
        mq9 mq9Var = this.G0;
        CharSequence q = mq9Var.y3.q();
        if (q != null && q.length() > 0) {
            mq9Var.o5(q);
        }
        mq9Var.J2();
    }

    @Override // che, ohe
    public final void E() {
        super.E();
        this.F0.w();
    }

    @Override // ohe
    public final void G() {
        this.G0.l4();
    }

    @Override // ohe
    public final boolean I() {
        if (Z()) {
            return true;
        }
        return this.G0.e5();
    }

    @Override // ohe
    public final void J(float f, float f2) {
        mq9 mq9Var = this.G0;
        mq9Var.D3 = true;
        mq9Var.E3 = f;
        mq9Var.F3 = f2;
    }

    @Override // ohe
    public final boolean i() {
        int size;
        mq9 mq9Var = this.G0;
        aq9 aq9Var = mq9Var.y3;
        ArrayList arrayList = mq9Var.w3;
        boolean z = false;
        if (!arrayList.isEmpty() && aq9Var.w() && aq9Var.p0 == 0 && aq9Var.q0 == 0 && aq9Var.r0 <= 0 && aq9Var.s0 == (size = arrayList.size() - 1)) {
            nm0 nm0Var = (nm0) arrayList.get(size);
            String l = hu9.n(nm0Var.b) ? ju9.l(hu9.i(nm0Var.b)) : "";
            boolean z2 = !l.isEmpty();
            if (aq9Var.t0 == z2) {
                if (aq9Var.u0 >= (z2 ? l.length() : hu9.y(nm0Var.b).length())) {
                    z = true;
                }
            }
        }
        return !z;
    }

    @Override // ohe
    public final int n() {
        return this.G0.getPaddingBottom();
    }

    @Override // ohe
    public final int o() {
        return this.G0.getPaddingTop();
    }
}
