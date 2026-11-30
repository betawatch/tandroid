// default package

import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class d12 extends rn {
    public final /* synthetic */ byte b;
    public final /* synthetic */ s12 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d12(s12 s12Var, byte b) {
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

    /* JADX WARN: Code restructure failed: missing block: B:39:0x009c, code lost:
    
        if (r7.v2 == r0) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009f  */
    @Override // rn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Object obj, float f) {
        int i;
        k12 k12Var;
        h72 h72Var;
        float f2;
        byte b = this.b;
        s12 s12Var = this.c;
        int i2 = 0;
        switch (b) {
            case 0:
                s12Var.X1 = f;
                k12 k12Var2 = s12Var.w2;
                if (k12Var2 != null) {
                    if ((k12Var2 instanceof j62) || (s12Var.v2 instanceof j62)) {
                        int max = Math.max(k12Var2.getWidth(), s12Var.v2.getWidth());
                        boolean z = s12Var.w2 instanceof j62;
                        k12 k12Var3 = s12Var.v2;
                        if (z) {
                            k12Var3.setTranslationX((-max) * f);
                            s12Var.w2.setTranslationX((1.0f - f) * max);
                        } else {
                            k12Var3.setTranslationX(max * f);
                            s12Var.w2.setTranslationX((1.0f - f) * (-max));
                        }
                    } else {
                        k12Var2.setAlpha(f);
                        s12Var.w2.v(f);
                        k12 k12Var4 = s12Var.w2;
                        h72 h72Var2 = s12Var.g2;
                        if (k12Var4 != h72Var2) {
                            if (s12Var.v2 == h72Var2) {
                                i = 0;
                            }
                            k12Var = s12Var.w2;
                            h72Var = s12Var.h2;
                            if (k12Var == h72Var) {
                                break;
                            } else {
                                i2 = 1;
                            }
                            s12Var.L1(i2);
                            s12Var.w2.setTranslationY(hl.M(78.0f) * f);
                            s12Var.v2.v(1.0f - Math.min(1.0f, f / 0.7f));
                            s12Var.v2.m(s12Var.i4);
                        } else {
                            i = 1;
                        }
                        s12Var.L1(i);
                        k12Var = s12Var.w2;
                        h72Var = s12Var.h2;
                        if (k12Var == h72Var) {
                        }
                        s12Var.L1(i2);
                        s12Var.w2.setTranslationY(hl.M(78.0f) * f);
                        s12Var.v2.v(1.0f - Math.min(1.0f, f / 0.7f));
                        s12Var.v2.m(s12Var.i4);
                    }
                    if (s12Var.q3 != null) {
                        s12Var.L1(1);
                    }
                    s12Var.b.invalidate();
                    break;
                }
                break;
            default:
                r02 r02Var = s12Var.v3;
                int childCount = r02Var.getChildCount();
                while (i2 < childCount) {
                    float f3 = (3 - i2) * 32.0f;
                    View childAt = r02Var.getChildAt(i2);
                    if (f > f3) {
                        float f4 = f - f3;
                        if (f4 <= 200.0f) {
                            float f5 = f4 / 200.0f;
                            f2 = v43.g.getInterpolation(f5) * 1.1f;
                            childAt.setAlpha(v43.j.getInterpolation(f5));
                        } else {
                            childAt.setAlpha(1.0f);
                            float f6 = f4 - 200.0f;
                            f2 = f6 <= 100.0f ? 1.1f - (v43.i.getInterpolation(f6 / 100.0f) * 0.1f) : 1.0f;
                        }
                    } else {
                        f2 = 0.0f;
                    }
                    if (childAt instanceof n12) {
                        ((n12) childAt).a.setAttachScale(f2);
                    }
                    i2++;
                }
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.b) {
            case 0:
                return Float.valueOf(this.c.X1);
            default:
                return Float.valueOf(0.0f);
        }
    }
}
