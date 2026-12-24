// default package

import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class k22 implements ao0 {
    public final ao0 a;
    public final boolean b;

    public k22(ao0 ao0Var, boolean z) {
        this.a = ao0Var;
        this.b = z;
    }

    @Override // ao0
    public final int B1() {
        return this.a.B1();
    }

    @Override // ao0
    public final int F0() {
        return this.a.F0();
    }

    @Override // ao0
    public final float J0() {
        return -1.0f;
    }

    @Override // ao0
    public final float K0() {
        return -1.0f;
    }

    @Override // ao0
    public final int i() {
        int i = this.a.i();
        float f = ChatActivityEnterView.s9;
        if (f <= 0.0f) {
            return i;
        }
        return or2.f(Math.min(1.0f, f), i, this.b ? -394624370 : -253104912);
    }

    @Override // ao0
    public final int k0() {
        return this.a.k0();
    }

    @Override // ao0
    public final float l1() {
        return this.a.l1();
    }

    @Override // ao0
    public final int m1() {
        return this.a.m1();
    }

    @Override // ao0
    public final int y0() {
        return this.a.y0();
    }
}
