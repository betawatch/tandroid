// default package

import android.graphics.LinearGradient;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class uu3 extends CharacterStyle implements UpdateAppearance {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ uu3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        float z;
        float z2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                vu3 vu3Var = (vu3) obj;
                LinearGradient linearGradient = vu3Var.k;
                if (linearGradient != null && vu3Var.m > 0.0f) {
                    textPaint.setShader(linearGradient);
                    textPaint.setColor(-1);
                    break;
                }
                break;
            case 1:
                kse kseVar = (kse) obj;
                float f = (mse.W3 - kseVar.c) / 360.0f;
                if (f <= 0.0f) {
                    z = kseVar.d;
                } else if (f >= 1.0f) {
                    z = 1.0f;
                } else {
                    float f2 = kseVar.d;
                    z = jl4.z(1.0f, (float) Math.pow(1.0f - f, 3.0d), 1.0f - f2, f2);
                }
                float max = Math.max(0.0f, Math.min(1.0f, (((mse.W3 - kseVar.c) / 1500.0f) - 0.2f) / 0.8f));
                float B = uwb.B(max, 2.0f, 3.0f, max * max);
                int alpha = textPaint.getAlpha();
                textPaint.setColor(fr2.f(B, mse.X3, mse.Y3));
                textPaint.setAlpha((int) (alpha * z));
                float f3 = mse.Z3;
                if (f3 > 0.0f && B < 1.0f) {
                    textPaint.setShadowLayer(f3, 0.0f, 0.0f, fqd.q1((1.0f - B) * 0.55f * z, mse.X3));
                    break;
                }
                break;
            default:
                zse zseVar = (zse) obj;
                float f4 = (ate.h2 - zseVar.c) / 360.0f;
                if (f4 <= 0.0f) {
                    z2 = zseVar.d;
                } else if (f4 >= 1.0f) {
                    z2 = 1.0f;
                } else {
                    float f5 = zseVar.d;
                    z2 = jl4.z(1.0f, (float) Math.pow(1.0f - f4, 3.0d), 1.0f - f5, f5);
                }
                float b2 = ate.b((((ate.h2 - zseVar.c) / 1900.0f) - 0.2f) / 0.8f);
                float B2 = uwb.B(b2, 2.0f, 3.0f, b2 * b2);
                int alpha2 = textPaint.getAlpha();
                textPaint.setColor(fr2.f(B2, ate.d2, ate.e2));
                textPaint.setAlpha((int) (alpha2 * z2));
                if (B2 < 1.0f) {
                    textPaint.setShadowLayer(ate.f2, 0.0f, 0.0f, fqd.q1((1.0f - B2) * 0.55f * z2, ate.d2));
                    break;
                }
                break;
        }
    }
}
