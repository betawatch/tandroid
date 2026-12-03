// default package

import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class d22 extends fo {
    public final /* synthetic */ byte b;
    public final /* synthetic */ x22 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d22(x22 x22Var, byte b) {
        super("translation", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = x22Var;
                super("openProgress", (byte) 0);
                break;
            default:
                this.c = x22Var;
                break;
        }
    }

    @Override // fo
    public final void c(Object obj, float f) {
        float f2;
        byte b = this.b;
        x22 x22Var = this.c;
        switch (b) {
            case 0:
                x22Var.i1 = f;
                l22 l22Var = x22Var.I1;
                if (l22Var != null) {
                    if ((l22Var instanceof q72) || (x22Var.H1 instanceof q72)) {
                        int max = Math.max(l22Var.getWidth(), x22Var.H1.getWidth());
                        boolean z = x22Var.I1 instanceof q72;
                        l22 l22Var2 = x22Var.H1;
                        if (z) {
                            l22Var2.setTranslationX((-max) * f);
                            x22Var.I1.setTranslationX((1.0f - f) * max);
                        } else {
                            l22Var2.setTranslationX(max * f);
                            x22Var.I1.setTranslationX((1.0f - f) * (-max));
                        }
                    } else {
                        l22Var.setAlpha(f);
                        x22Var.H1.setAlpha(1.0f - f);
                        x22Var.I1.C(f);
                        x22Var.H1.C(1.0f - Math.min(1.0f, f / 0.7f));
                        yy yyVar = x22Var.f3;
                        if (yyVar.m) {
                            yyVar.n = f;
                            yyVar.o = f;
                        }
                    }
                    x22Var.d.invalidate();
                    break;
                }
                break;
            default:
                s12 s12Var = x22Var.C2;
                int childCount = s12Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    float f3 = (3 - i) * 32.0f;
                    View childAt = s12Var.getChildAt(i);
                    if (f > f3) {
                        float f4 = f - f3;
                        if (f4 <= 200.0f) {
                            float f5 = f4 / 200.0f;
                            f2 = k63.g.getInterpolation(f5) * 1.1f;
                            childAt.setAlpha(k63.j.getInterpolation(f5));
                        } else {
                            childAt.setAlpha(1.0f);
                            float f6 = f4 - 200.0f;
                            f2 = f6 <= 100.0f ? 1.1f - (k63.i.getInterpolation(f6 / 100.0f) * 0.1f) : 1.0f;
                        }
                    } else {
                        f2 = 0.0f;
                    }
                    if (childAt instanceof o22) {
                        ((o22) childAt).a.setAttachScale(f2);
                    }
                }
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.b) {
            case 0:
                return Float.valueOf(this.c.i1);
            default:
                return Float.valueOf(0.0f);
        }
    }
}
