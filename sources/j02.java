// default package

import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class j02 implements an0 {
    public final an0 a;
    public final boolean b;

    public j02(an0 an0Var, boolean z) {
        this.a = an0Var;
        this.b = z;
    }

    @Override // an0
    public final int D0() {
        return this.a.D0();
    }

    @Override // an0
    public final int N1() {
        return this.a.N1();
    }

    @Override // an0
    public final int O0() {
        return this.a.O0();
    }

    @Override // an0
    public final float Q0() {
        return -1.0f;
    }

    @Override // an0
    public final float R0() {
        return -1.0f;
    }

    @Override // an0
    public final int k0() {
        return this.a.k0();
    }

    @Override // an0
    public final int l() {
        int l = this.a.l();
        float f = ChatActivityEnterView.s9;
        if (f <= 0.0f) {
            return l;
        }
        return so2.f(Math.min(1.0f, f), l, this.b ? -394624370 : -253104912);
    }

    @Override // an0
    public final float u1() {
        return this.a.u1();
    }

    @Override // an0
    public final int v1() {
        return this.a.v1();
    }
}
