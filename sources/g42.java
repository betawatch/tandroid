// default package

import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class g42 extends tp {
    public final /* synthetic */ byte b;
    public final /* synthetic */ a52 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g42(a52 a52Var, byte b) {
        super("translation", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = a52Var;
                super("openProgress", (byte) 0);
                break;
            default:
                this.c = a52Var;
                break;
        }
    }

    @Override // tp
    public final void c(Object obj, float f) {
        float f2;
        byte b = this.b;
        a52 a52Var = this.c;
        switch (b) {
            case 0:
                a52Var.l1 = f;
                o42 o42Var = a52Var.L1;
                if (o42Var != null) {
                    if ((o42Var instanceof v92) || (a52Var.K1 instanceof v92)) {
                        int max = Math.max(o42Var.getWidth(), a52Var.K1.getWidth());
                        boolean z = a52Var.L1 instanceof v92;
                        o42 o42Var2 = a52Var.K1;
                        if (z) {
                            o42Var2.setTranslationX((-max) * f);
                            a52Var.L1.setTranslationX((1.0f - f) * max);
                        } else {
                            o42Var2.setTranslationX(max * f);
                            a52Var.L1.setTranslationX((1.0f - f) * (-max));
                        }
                    } else {
                        o42Var.setAlpha(f);
                        a52Var.K1.setAlpha(1.0f - f);
                        a52Var.L1.E(f);
                        a52Var.K1.E(1.0f - Math.min(1.0f, f / 0.7f));
                        p00 p00Var = a52Var.i3;
                        if (p00Var.m) {
                            p00Var.n = f;
                            p00Var.o = f;
                        }
                    }
                    a52Var.d.invalidate();
                    break;
                }
                break;
            default:
                v32 v32Var = a52Var.F2;
                int childCount = v32Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    float f3 = (3 - i) * 32.0f;
                    View childAt = v32Var.getChildAt(i);
                    if (f > f3) {
                        float f4 = f - f3;
                        if (f4 <= 200.0f) {
                            float f5 = f4 / 200.0f;
                            f2 = m93.g.getInterpolation(f5) * 1.1f;
                            childAt.setAlpha(m93.j.getInterpolation(f5));
                        } else {
                            childAt.setAlpha(1.0f);
                            float f6 = f4 - 200.0f;
                            f2 = f6 <= 100.0f ? 1.1f - (m93.i.getInterpolation(f6 / 100.0f) * 0.1f) : 1.0f;
                        }
                    } else {
                        f2 = 0.0f;
                    }
                    if (childAt instanceof r42) {
                        ((r42) childAt).a.setAttachScale(f2);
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
