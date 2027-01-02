// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class n02 extends gp {
    public final /* synthetic */ byte b;
    public final /* synthetic */ f12 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n02(f12 f12Var, byte b) {
        super("translation", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = f12Var;
                super("openProgress", (byte) 0);
                break;
            default:
                this.c = f12Var;
                break;
        }
    }

    @Override // gp
    public final void c(Object obj, float f) {
        float f2;
        byte b = this.b;
        f12 f12Var = this.c;
        switch (b) {
            case 0:
                f12Var.l1 = f;
                t02 t02Var = f12Var.L1;
                if (t02Var != null) {
                    if ((t02Var instanceof x52) || (f12Var.K1 instanceof x52)) {
                        int max = Math.max(t02Var.getWidth(), f12Var.K1.getWidth());
                        boolean z = f12Var.L1 instanceof x52;
                        t02 t02Var2 = f12Var.K1;
                        if (z) {
                            t02Var2.setTranslationX((-max) * f);
                            f12Var.L1.setTranslationX((1.0f - f) * max);
                        } else {
                            t02Var2.setTranslationX(max * f);
                            f12Var.L1.setTranslationX((1.0f - f) * (-max));
                        }
                    } else {
                        t02Var.setAlpha(f);
                        f12Var.K1.setAlpha(1.0f - f);
                        f12Var.L1.D(f);
                        f12Var.K1.D(1.0f - Math.min(1.0f, f / 0.7f));
                        tz tzVar = f12Var.i3;
                        if (tzVar.m) {
                            tzVar.n = f;
                            tzVar.o = f;
                        }
                    }
                    f12Var.d.invalidate();
                    break;
                }
                break;
            default:
                d02 d02Var = f12Var.F2;
                int childCount = d02Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    float f3 = (3 - i) * 32.0f;
                    View childAt = d02Var.getChildAt(i);
                    if (f > f3) {
                        float f4 = f - f3;
                        if (f4 <= 200.0f) {
                            float f5 = f4 / 200.0f;
                            f2 = q33.g.getInterpolation(f5) * 1.1f;
                            childAt.setAlpha(q33.j.getInterpolation(f5));
                        } else {
                            childAt.setAlpha(1.0f);
                            float f6 = f4 - 200.0f;
                            f2 = f6 <= 100.0f ? 1.1f - (q33.i.getInterpolation(f6 / 100.0f) * 0.1f) : 1.0f;
                        }
                    } else {
                        f2 = 0.0f;
                    }
                    if (childAt instanceof w02) {
                        ((w02) childAt).a.setAttachScale(f2);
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
