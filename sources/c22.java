// default package

import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class c22 implements wn0 {
    public final wn0 a;
    public final boolean b;

    public c22(wn0 wn0Var, boolean z) {
        this.a = wn0Var;
        this.b = z;
    }

    @Override // wn0
    public final int D1() {
        return this.a.D1();
    }

    @Override // wn0
    public final int F0() {
        return this.a.F0();
    }

    @Override // wn0
    public final float I0() {
        return -1.0f;
    }

    @Override // wn0
    public final float J0() {
        return -1.0f;
    }

    @Override // wn0
    public final int l() {
        int l = this.a.l();
        float f = ChatActivityEnterView.s9;
        if (f <= 0.0f) {
            return l;
        }
        return fr2.f(Math.min(1.0f, f), l, this.b ? -394624370 : -253104912);
    }

    @Override // wn0
    public final int l0() {
        return this.a.l0();
    }

    @Override // wn0
    public final float n1() {
        return this.a.n1();
    }

    @Override // wn0
    public final int o1() {
        return this.a.o1();
    }

    @Override // wn0
    public final int y0() {
        return this.a.y0();
    }
}
