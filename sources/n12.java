// default package

import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class n12 implements zm0 {
    public final zm0 a;
    public final boolean b;

    public n12(zm0 zm0Var, boolean z) {
        this.a = zm0Var;
        this.b = z;
    }

    @Override // zm0
    public final int C1() {
        return this.a.C1();
    }

    @Override // zm0
    public final int G0() {
        return this.a.G0();
    }

    @Override // zm0
    public final float J0() {
        return -1.0f;
    }

    @Override // zm0
    public final float K0() {
        return -1.0f;
    }

    @Override // zm0
    public final int O() {
        return this.a.O();
    }

    @Override // zm0
    public final int j() {
        int j = this.a.j();
        float f = ChatActivityEnterView.j9;
        if (f <= 0.0f) {
            return j;
        }
        return lq2.f(Math.min(1.0f, f), j, this.b ? -394624370 : -253104912);
    }

    @Override // zm0
    public final float n1() {
        return this.a.n1();
    }

    @Override // zm0
    public final int o1() {
        return this.a.o1();
    }

    @Override // zm0
    public final int z0() {
        return this.a.z0();
    }
}
