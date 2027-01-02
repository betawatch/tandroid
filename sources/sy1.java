// default package

import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class sy1 implements rm0 {
    public final rm0 a;
    public final boolean b;

    public sy1(rm0 rm0Var, boolean z) {
        this.a = rm0Var;
        this.b = z;
    }

    @Override // rm0
    public final float M0() {
        return -1.0f;
    }

    @Override // rm0
    public final float N0() {
        return -1.0f;
    }

    @Override // rm0
    public final float R0() {
        return this.a.R0();
    }

    @Override // rm0
    public final int T() {
        return this.a.T();
    }

    @Override // rm0
    public final int a1() {
        return this.a.a1();
    }

    @Override // rm0
    public final int l0() {
        return this.a.l0();
    }

    @Override // rm0
    public final int m() {
        int m = this.a.m();
        float f = ChatActivityEnterView.s9;
        if (f <= 0.0f) {
            return m;
        }
        return im2.f(Math.min(1.0f, f), m, this.b ? -394624370 : -253104912);
    }

    @Override // rm0
    public final int r0() {
        return this.a.r0();
    }

    @Override // rm0
    public final int w1() {
        return this.a.w1();
    }
}
