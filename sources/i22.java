// default package

import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class i22 implements zn0 {
    public final zn0 a;
    public final boolean b;

    public i22(zn0 zn0Var, boolean z) {
        this.a = zn0Var;
        this.b = z;
    }

    @Override // zn0
    public final int A1() {
        return this.a.A1();
    }

    @Override // zn0
    public final int E0() {
        return this.a.E0();
    }

    @Override // zn0
    public final float I0() {
        return -1.0f;
    }

    @Override // zn0
    public final float J0() {
        return -1.0f;
    }

    @Override // zn0
    public final int i() {
        int i = this.a.i();
        float f = ChatActivityEnterView.s9;
        if (f <= 0.0f) {
            return i;
        }
        return mr2.f(Math.min(1.0f, f), i, this.b ? -394624370 : -253104912);
    }

    @Override // zn0
    public final int j0() {
        return this.a.j0();
    }

    @Override // zn0
    public final float k1() {
        return this.a.k1();
    }

    @Override // zn0
    public final int l1() {
        return this.a.l1();
    }

    @Override // zn0
    public final int x0() {
        return this.a.x0();
    }
}
