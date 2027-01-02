// default package

import android.graphics.Color;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class by4 implements rm0 {
    public float a = 1.0f;
    public Object b;

    public by4(en0 en0Var) {
        this.b = en0Var;
    }

    @Override // rm0
    public final float M0() {
        return ((en0) this.b).r;
    }

    @Override // rm0
    public final float N0() {
        return ((en0) this.b).n;
    }

    @Override // rm0
    public final float R0() {
        return 0.0f;
    }

    @Override // rm0
    public final int T() {
        en0 en0Var = (en0) this.b;
        return en0Var.a(en0Var.c);
    }

    @Override // rm0
    public final int a1() {
        return 0;
    }

    @Override // rm0
    public final int l0() {
        return 0;
    }

    @Override // rm0
    public final int m() {
        en0 en0Var = (en0) this.b;
        return en0Var.a(en0Var.e);
    }

    @Override // rm0
    public final int r0() {
        en0 en0Var = (en0) this.b;
        return en0Var.a(en0Var.d);
    }

    @Override // rm0
    public final int w1() {
        en0 en0Var = (en0) this.b;
        int a = en0Var.a(en0Var.b);
        if (this.a >= 1.0f) {
            return a;
        }
        return im2.p(a, Math.round(Math.max(0.0f, this.a) * Color.alpha(a)));
    }
}
