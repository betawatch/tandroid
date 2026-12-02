// default package

import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class c22 extends eo {
    public final /* synthetic */ byte b;
    public final /* synthetic */ w22 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c22(w22 w22Var, byte b) {
        super("translation", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = w22Var;
                super("openProgress", (byte) 0);
                break;
            default:
                this.c = w22Var;
                break;
        }
    }

    @Override // eo
    public final void b(Object obj, float f) {
        float f2;
        byte b = this.b;
        w22 w22Var = this.c;
        switch (b) {
            case 0:
                w22Var.i1 = f;
                k22 k22Var = w22Var.I1;
                if (k22Var != null) {
                    if ((k22Var instanceof p72) || (w22Var.H1 instanceof p72)) {
                        int max = Math.max(k22Var.getWidth(), w22Var.H1.getWidth());
                        boolean z = w22Var.I1 instanceof p72;
                        k22 k22Var2 = w22Var.H1;
                        if (z) {
                            k22Var2.setTranslationX((-max) * f);
                            w22Var.I1.setTranslationX((1.0f - f) * max);
                        } else {
                            k22Var2.setTranslationX(max * f);
                            w22Var.I1.setTranslationX((1.0f - f) * (-max));
                        }
                    } else {
                        k22Var.setAlpha(f);
                        w22Var.H1.setAlpha(1.0f - f);
                        w22Var.I1.C(f);
                        w22Var.H1.C(1.0f - Math.min(1.0f, f / 0.7f));
                        xy xyVar = w22Var.f3;
                        if (xyVar.m) {
                            xyVar.n = f;
                            xyVar.o = f;
                        }
                    }
                    w22Var.d.invalidate();
                    break;
                }
                break;
            default:
                r12 r12Var = w22Var.C2;
                int childCount = r12Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    float f3 = (3 - i) * 32.0f;
                    View childAt = r12Var.getChildAt(i);
                    if (f > f3) {
                        float f4 = f - f3;
                        if (f4 <= 200.0f) {
                            float f5 = f4 / 200.0f;
                            f2 = j63.g.getInterpolation(f5) * 1.1f;
                            childAt.setAlpha(j63.j.getInterpolation(f5));
                        } else {
                            childAt.setAlpha(1.0f);
                            float f6 = f4 - 200.0f;
                            f2 = f6 <= 100.0f ? 1.1f - (j63.i.getInterpolation(f6 / 100.0f) * 0.1f) : 1.0f;
                        }
                    } else {
                        f2 = 0.0f;
                    }
                    if (childAt instanceof n22) {
                        ((n22) childAt).a.setAttachScale(f2);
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
