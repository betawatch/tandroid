// default package

import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class d22 extends ep {
    public final /* synthetic */ byte b;
    public final /* synthetic */ v22 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d22(v22 v22Var, byte b) {
        super("translation", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = v22Var;
                super("openProgress", (byte) 0);
                break;
            default:
                this.c = v22Var;
                break;
        }
    }

    @Override // ep
    public final void c(Object obj, float f) {
        float f2;
        byte b = this.b;
        v22 v22Var = this.c;
        switch (b) {
            case 0:
                v22Var.l1 = f;
                j22 j22Var = v22Var.L1;
                if (j22Var != null) {
                    if ((j22Var instanceof o72) || (v22Var.K1 instanceof o72)) {
                        int max = Math.max(j22Var.getWidth(), v22Var.K1.getWidth());
                        boolean z = v22Var.L1 instanceof o72;
                        j22 j22Var2 = v22Var.K1;
                        if (z) {
                            j22Var2.setTranslationX((-max) * f);
                            v22Var.L1.setTranslationX((1.0f - f) * max);
                        } else {
                            j22Var2.setTranslationX(max * f);
                            v22Var.L1.setTranslationX((1.0f - f) * (-max));
                        }
                    } else {
                        j22Var.setAlpha(f);
                        v22Var.K1.setAlpha(1.0f - f);
                        v22Var.L1.D(f);
                        v22Var.K1.D(1.0f - Math.min(1.0f, f / 0.7f));
                        yz yzVar = v22Var.i3;
                        if (yzVar.m) {
                            yzVar.n = f;
                            yzVar.o = f;
                        }
                    }
                    v22Var.d.invalidate();
                    break;
                }
                break;
            default:
                t12 t12Var = v22Var.F2;
                int childCount = t12Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    float f3 = (3 - i) * 32.0f;
                    View childAt = t12Var.getChildAt(i);
                    if (f > f3) {
                        float f4 = f - f3;
                        if (f4 <= 200.0f) {
                            float f5 = f4 / 200.0f;
                            f2 = h63.g.getInterpolation(f5) * 1.1f;
                            childAt.setAlpha(h63.j.getInterpolation(f5));
                        } else {
                            childAt.setAlpha(1.0f);
                            float f6 = f4 - 200.0f;
                            f2 = f6 <= 100.0f ? 1.1f - (h63.i.getInterpolation(f6 / 100.0f) * 0.1f) : 1.0f;
                        }
                    } else {
                        f2 = 0.0f;
                    }
                    if (childAt instanceof m22) {
                        ((m22) childAt).a.setAttachScale(f2);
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
