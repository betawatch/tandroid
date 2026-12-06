// default package

import android.graphics.LinearGradient;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class nq3 extends CharacterStyle implements UpdateAppearance {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ nq3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        float A;
        float A2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                oq3 oq3Var = (oq3) obj;
                LinearGradient linearGradient = oq3Var.k;
                if (linearGradient != null && oq3Var.m > 0.0f) {
                    textPaint.setShader(linearGradient);
                    textPaint.setColor(-1);
                    break;
                }
                break;
            case 1:
                ivc ivcVar = (ivc) obj;
                float f = (kvc.P3 - ivcVar.c) / 360.0f;
                if (f <= 0.0f) {
                    A = ivcVar.d;
                } else if (f >= 1.0f) {
                    A = 1.0f;
                } else {
                    float f2 = ivcVar.d;
                    A = xg4.A(1.0f, (float) Math.pow(1.0f - f, 3.0d), 1.0f - f2, f2);
                }
                float max = Math.max(0.0f, Math.min(1.0f, (((kvc.P3 - ivcVar.c) / 1500.0f) - 0.2f) / 0.8f));
                float B = pvb.B(max, 2.0f, 3.0f, max * max);
                int alpha = textPaint.getAlpha();
                textPaint.setColor(qo2.f(B, kvc.Q3, kvc.R3));
                textPaint.setAlpha((int) (alpha * A));
                float f3 = kvc.S3;
                if (f3 > 0.0f && B < 1.0f) {
                    textPaint.setShadowLayer(f3, 0.0f, 0.0f, svb.r1((1.0f - B) * 0.55f * A, kvc.Q3));
                    break;
                }
                break;
            default:
                uvc uvcVar = (uvc) obj;
                float f4 = (vvc.e2 - uvcVar.c) / 360.0f;
                if (f4 <= 0.0f) {
                    A2 = uvcVar.d;
                } else if (f4 >= 1.0f) {
                    A2 = 1.0f;
                } else {
                    float f5 = uvcVar.d;
                    A2 = xg4.A(1.0f, (float) Math.pow(1.0f - f4, 3.0d), 1.0f - f5, f5);
                }
                float b2 = vvc.b((((vvc.e2 - uvcVar.c) / 1900.0f) - 0.2f) / 0.8f);
                float B2 = pvb.B(b2, 2.0f, 3.0f, b2 * b2);
                int alpha2 = textPaint.getAlpha();
                textPaint.setColor(qo2.f(B2, vvc.a2, vvc.b2));
                textPaint.setAlpha((int) (alpha2 * A2));
                if (B2 < 1.0f) {
                    textPaint.setShadowLayer(vvc.c2, 0.0f, 0.0f, svb.r1((1.0f - B2) * 0.55f * A2, vvc.a2));
                    break;
                }
                break;
        }
    }
}
