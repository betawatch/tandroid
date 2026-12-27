// default package

import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class d22 implements wn0 {
    public final wn0 a;
    public final boolean b;

    public d22(wn0 wn0Var, boolean z) {
        this.a = wn0Var;
        this.b = z;
    }

    @Override // wn0
    public final int E1() {
        return this.a.E1();
    }

    @Override // wn0
    public final int G0() {
        return this.a.G0();
    }

    @Override // wn0
    public final float J0() {
        return -1.0f;
    }

    @Override // wn0
    public final float K0() {
        return -1.0f;
    }

    @Override // wn0
    public final int l() {
        int l = this.a.l();
        float f = ChatActivityEnterView.s9;
        if (f <= 0.0f) {
            return l;
        }
        return gr2.f(Math.min(1.0f, f), l, this.b ? -394624370 : -253104912);
    }

    @Override // wn0
    public final int m0() {
        return this.a.m0();
    }

    @Override // wn0
    public final float o1() {
        return this.a.o1();
    }

    @Override // wn0
    public final int p1() {
        return this.a.p1();
    }

    @Override // wn0
    public final int z0() {
        return this.a.z0();
    }
}
