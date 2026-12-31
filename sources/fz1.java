// default package

import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class fz1 implements um0 {
    public final um0 a;
    public final boolean b;

    public fz1(um0 um0Var, boolean z) {
        this.a = um0Var;
        this.b = z;
    }

    @Override // um0
    public final int C0() {
        return this.a.C0();
    }

    @Override // um0
    public final float D0() {
        return -1.0f;
    }

    @Override // um0
    public final float H0() {
        return -1.0f;
    }

    @Override // um0
    public final int a0() {
        return this.a.a0();
    }

    @Override // um0
    public final float c1() {
        return this.a.c1();
    }

    @Override // um0
    public final int f1() {
        return this.a.f1();
    }

    @Override // um0
    public final int j() {
        int j = this.a.j();
        float f = ChatActivityEnterView.s9;
        if (f <= 0.0f) {
            return j;
        }
        return en2.f(Math.min(1.0f, f), j, this.b ? -394624370 : -253104912);
    }

    @Override // um0
    public final int o1() {
        return this.a.o1();
    }

    @Override // um0
    public final int y0() {
        return this.a.y0();
    }
}
