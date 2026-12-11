// default package

import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class h22 extends ro {
    public final /* synthetic */ byte b;
    public final /* synthetic */ b32 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h22(b32 b32Var, byte b) {
        super("translation", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = b32Var;
                super("openProgress", (byte) 0);
                break;
            default:
                this.c = b32Var;
                break;
        }
    }

    @Override // ro
    public final void c(Object obj, float f) {
        float f2;
        byte b = this.b;
        b32 b32Var = this.c;
        switch (b) {
            case 0:
                b32Var.i1 = f;
                p22 p22Var = b32Var.I1;
                if (p22Var != null) {
                    if ((p22Var instanceof v72) || (b32Var.H1 instanceof v72)) {
                        int max = Math.max(p22Var.getWidth(), b32Var.H1.getWidth());
                        boolean z = b32Var.I1 instanceof v72;
                        p22 p22Var2 = b32Var.H1;
                        if (z) {
                            p22Var2.setTranslationX((-max) * f);
                            b32Var.I1.setTranslationX((1.0f - f) * max);
                        } else {
                            p22Var2.setTranslationX(max * f);
                            b32Var.I1.setTranslationX((1.0f - f) * (-max));
                        }
                    } else {
                        p22Var.setAlpha(f);
                        b32Var.H1.setAlpha(1.0f - f);
                        b32Var.I1.D(f);
                        b32Var.H1.D(1.0f - Math.min(1.0f, f / 0.7f));
                        hz hzVar = b32Var.f3;
                        if (hzVar.m) {
                            hzVar.n = f;
                            hzVar.o = f;
                        }
                    }
                    b32Var.d.invalidate();
                    break;
                }
                break;
            default:
                w12 w12Var = b32Var.C2;
                int childCount = w12Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    float f3 = (3 - i) * 32.0f;
                    View childAt = w12Var.getChildAt(i);
                    if (f > f3) {
                        float f4 = f - f3;
                        if (f4 <= 200.0f) {
                            float f5 = f4 / 200.0f;
                            f2 = r63.g.getInterpolation(f5) * 1.1f;
                            childAt.setAlpha(r63.j.getInterpolation(f5));
                        } else {
                            childAt.setAlpha(1.0f);
                            float f6 = f4 - 200.0f;
                            f2 = f6 <= 100.0f ? 1.1f - (r63.i.getInterpolation(f6 / 100.0f) * 0.1f) : 1.0f;
                        }
                    } else {
                        f2 = 0.0f;
                    }
                    if (childAt instanceof s22) {
                        ((s22) childAt).a.setAttachScale(f2);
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
