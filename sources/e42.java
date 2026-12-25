// default package

import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class e42 extends tp {
    public final /* synthetic */ byte b;
    public final /* synthetic */ y42 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e42(y42 y42Var, byte b) {
        super("translation", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = y42Var;
                super("openProgress", (byte) 0);
                break;
            default:
                this.c = y42Var;
                break;
        }
    }

    @Override // tp
    public final void c(Object obj, float f) {
        float f2;
        byte b = this.b;
        y42 y42Var = this.c;
        switch (b) {
            case 0:
                y42Var.l1 = f;
                m42 m42Var = y42Var.L1;
                if (m42Var != null) {
                    if ((m42Var instanceof t92) || (y42Var.K1 instanceof t92)) {
                        int max = Math.max(m42Var.getWidth(), y42Var.K1.getWidth());
                        boolean z = y42Var.L1 instanceof t92;
                        m42 m42Var2 = y42Var.K1;
                        if (z) {
                            m42Var2.setTranslationX((-max) * f);
                            y42Var.L1.setTranslationX((1.0f - f) * max);
                        } else {
                            m42Var2.setTranslationX(max * f);
                            y42Var.L1.setTranslationX((1.0f - f) * (-max));
                        }
                    } else {
                        m42Var.setAlpha(f);
                        y42Var.K1.setAlpha(1.0f - f);
                        y42Var.L1.E(f);
                        y42Var.K1.E(1.0f - Math.min(1.0f, f / 0.7f));
                        p00 p00Var = y42Var.i3;
                        if (p00Var.m) {
                            p00Var.n = f;
                            p00Var.o = f;
                        }
                    }
                    y42Var.d.invalidate();
                    break;
                }
                break;
            default:
                t32 t32Var = y42Var.F2;
                int childCount = t32Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    float f3 = (3 - i) * 32.0f;
                    View childAt = t32Var.getChildAt(i);
                    if (f > f3) {
                        float f4 = f - f3;
                        if (f4 <= 200.0f) {
                            float f5 = f4 / 200.0f;
                            f2 = k93.g.getInterpolation(f5) * 1.1f;
                            childAt.setAlpha(k93.j.getInterpolation(f5));
                        } else {
                            childAt.setAlpha(1.0f);
                            float f6 = f4 - 200.0f;
                            f2 = f6 <= 100.0f ? 1.1f - (k93.i.getInterpolation(f6 / 100.0f) * 0.1f) : 1.0f;
                        }
                    } else {
                        f2 = 0.0f;
                    }
                    if (childAt instanceof p42) {
                        ((p42) childAt).a.setAttachScale(f2);
                    }
                }
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.b) {
            case 0:
                return Float.valueOf(this.c.l1);
            default:
                return Float.valueOf(0.0f);
        }
    }
}
