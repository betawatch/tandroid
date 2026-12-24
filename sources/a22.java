// default package

import android.view.View;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class a22 extends so {
    public final /* synthetic */ byte b;
    public final /* synthetic */ u22 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a22(u22 u22Var, byte b) {
        super("translation", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = u22Var;
                super("openProgress", (byte) 0);
                break;
            default:
                this.c = u22Var;
                break;
        }
    }

    @Override // so
    public final void c(Object obj, float f) {
        float f2;
        byte b = this.b;
        u22 u22Var = this.c;
        switch (b) {
            case 0:
                u22Var.i1 = f;
                i22 i22Var = u22Var.I1;
                if (i22Var != null) {
                    if ((i22Var instanceof q72) || (u22Var.H1 instanceof q72)) {
                        int max = Math.max(i22Var.getWidth(), u22Var.H1.getWidth());
                        boolean z = u22Var.I1 instanceof q72;
                        i22 i22Var2 = u22Var.H1;
                        if (z) {
                            i22Var2.setTranslationX((-max) * f);
                            u22Var.I1.setTranslationX((1.0f - f) * max);
                        } else {
                            i22Var2.setTranslationX(max * f);
                            u22Var.I1.setTranslationX((1.0f - f) * (-max));
                        }
                    } else {
                        i22Var.setAlpha(f);
                        u22Var.H1.setAlpha(1.0f - f);
                        u22Var.I1.E(f);
                        u22Var.H1.E(1.0f - Math.min(1.0f, f / 0.7f));
                        iz izVar = u22Var.f3;
                        if (izVar.m) {
                            izVar.n = f;
                            izVar.o = f;
                        }
                    }
                    u22Var.d.invalidate();
                    break;
                }
                break;
            default:
                p12 p12Var = u22Var.C2;
                int childCount = p12Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    float f3 = (3 - i) * 32.0f;
                    View childAt = p12Var.getChildAt(i);
                    if (f > f3) {
                        float f4 = f - f3;
                        if (f4 <= 200.0f) {
                            float f5 = f4 / 200.0f;
                            f2 = a73.g.getInterpolation(f5) * 1.1f;
                            childAt.setAlpha(a73.j.getInterpolation(f5));
                        } else {
                            childAt.setAlpha(1.0f);
                            float f6 = f4 - 200.0f;
                            f2 = f6 <= 100.0f ? 1.1f - (a73.i.getInterpolation(f6 / 100.0f) * 0.1f) : 1.0f;
                        }
                    } else {
                        f2 = 0.0f;
                    }
                    if (childAt instanceof l22) {
                        ((l22) childAt).a.setAttachScale(f2);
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
