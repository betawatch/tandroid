// default package

import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class a12 extends gp {
    public final /* synthetic */ byte b;
    public final /* synthetic */ s12 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a12(s12 s12Var, byte b) {
        super("translation", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = s12Var;
                super("openProgress", (byte) 0);
                break;
            default:
                this.c = s12Var;
                break;
        }
    }

    @Override // gp
    public final void c(Object obj, float f) {
        float f2;
        byte b = this.b;
        s12 s12Var = this.c;
        switch (b) {
            case 0:
                s12Var.l1 = f;
                g12 g12Var = s12Var.L1;
                if (g12Var != null) {
                    if ((g12Var instanceof k62) || (s12Var.K1 instanceof k62)) {
                        int max = Math.max(g12Var.getWidth(), s12Var.K1.getWidth());
                        boolean z = s12Var.L1 instanceof k62;
                        g12 g12Var2 = s12Var.K1;
                        if (z) {
                            g12Var2.setTranslationX((-max) * f);
                            s12Var.L1.setTranslationX((1.0f - f) * max);
                        } else {
                            g12Var2.setTranslationX(max * f);
                            s12Var.L1.setTranslationX((1.0f - f) * (-max));
                        }
                    } else {
                        g12Var.setAlpha(f);
                        s12Var.K1.setAlpha(1.0f - f);
                        s12Var.L1.D(f);
                        s12Var.K1.D(1.0f - Math.min(1.0f, f / 0.7f));
                        uz uzVar = s12Var.i3;
                        if (uzVar.m) {
                            uzVar.n = f;
                            uzVar.o = f;
                        }
                    }
                    s12Var.d.invalidate();
                    break;
                }
                break;
            default:
                q02 q02Var = s12Var.F2;
                int childCount = q02Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    float f3 = (3 - i) * 32.0f;
                    View childAt = q02Var.getChildAt(i);
                    if (f > f3) {
                        float f4 = f - f3;
                        if (f4 <= 200.0f) {
                            float f5 = f4 / 200.0f;
                            f2 = t43.g.getInterpolation(f5) * 1.1f;
                            childAt.setAlpha(t43.j.getInterpolation(f5));
                        } else {
                            childAt.setAlpha(1.0f);
                            float f6 = f4 - 200.0f;
                            f2 = f6 <= 100.0f ? 1.1f - (t43.i.getInterpolation(f6 / 100.0f) * 0.1f) : 1.0f;
                        }
                    } else {
                        f2 = 0.0f;
                    }
                    if (childAt instanceof j12) {
                        ((j12) childAt).a.setAttachScale(f2);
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
