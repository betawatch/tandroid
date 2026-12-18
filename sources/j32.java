// default package

import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class j32 extends to {
    public final /* synthetic */ byte b;
    public final /* synthetic */ d42 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j32(d42 d42Var, byte b) {
        super("translation", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = d42Var;
                super("openProgress", (byte) 0);
                break;
            default:
                this.c = d42Var;
                break;
        }
    }

    @Override // to
    public final void b(Object obj, float f) {
        float f2;
        byte b = this.b;
        d42 d42Var = this.c;
        switch (b) {
            case 0:
                d42Var.l1 = f;
                r32 r32Var = d42Var.L1;
                if (r32Var != null) {
                    if ((r32Var instanceof y82) || (d42Var.K1 instanceof y82)) {
                        int max = Math.max(r32Var.getWidth(), d42Var.K1.getWidth());
                        boolean z = d42Var.L1 instanceof y82;
                        r32 r32Var2 = d42Var.K1;
                        if (z) {
                            r32Var2.setTranslationX((-max) * f);
                            d42Var.L1.setTranslationX((1.0f - f) * max);
                        } else {
                            r32Var2.setTranslationX(max * f);
                            d42Var.L1.setTranslationX((1.0f - f) * (-max));
                        }
                    } else {
                        r32Var.setAlpha(f);
                        d42Var.K1.setAlpha(1.0f - f);
                        d42Var.L1.D(f);
                        d42Var.K1.D(1.0f - Math.min(1.0f, f / 0.7f));
                        nz nzVar = d42Var.i3;
                        if (nzVar.m) {
                            nzVar.n = f;
                            nzVar.o = f;
                        }
                    }
                    d42Var.d.invalidate();
                    break;
                }
                break;
            default:
                y22 y22Var = d42Var.F2;
                int childCount = y22Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    float f3 = (3 - i) * 32.0f;
                    View childAt = y22Var.getChildAt(i);
                    if (f > f3) {
                        float f4 = f - f3;
                        if (f4 <= 200.0f) {
                            float f5 = f4 / 200.0f;
                            f2 = i83.g.getInterpolation(f5) * 1.1f;
                            childAt.setAlpha(i83.j.getInterpolation(f5));
                        } else {
                            childAt.setAlpha(1.0f);
                            float f6 = f4 - 200.0f;
                            f2 = f6 <= 100.0f ? 1.1f - (i83.i.getInterpolation(f6 / 100.0f) * 0.1f) : 1.0f;
                        }
                    } else {
                        f2 = 0.0f;
                    }
                    if (childAt instanceof u32) {
                        ((u32) childAt).a.setAttachScale(f2);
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
