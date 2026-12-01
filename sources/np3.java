// default package

import android.graphics.LinearGradient;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class np3 extends CharacterStyle implements UpdateAppearance {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ np3(Object obj, byte b) {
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
                op3 op3Var = (op3) obj;
                LinearGradient linearGradient = op3Var.k;
                if (linearGradient != null && op3Var.m > 0.0f) {
                    textPaint.setShader(linearGradient);
                    textPaint.setColor(-1);
                    break;
                }
                break;
            case 1:
                psc pscVar = (psc) obj;
                float f = (rsc.P3 - pscVar.c) / 360.0f;
                if (f <= 0.0f) {
                    A = pscVar.d;
                } else if (f >= 1.0f) {
                    A = 1.0f;
                } else {
                    float f2 = pscVar.d;
                    A = of4.A(1.0f, (float) Math.pow(1.0f - f, 3.0d), 1.0f - f2, f2);
                }
                float max = Math.max(0.0f, Math.min(1.0f, (((rsc.P3 - pscVar.c) / 1500.0f) - 0.2f) / 0.8f));
                float B = nsb.B(max, 2.0f, 3.0f, max * max);
                int alpha = textPaint.getAlpha();
                textPaint.setColor(yn2.f(B, rsc.Q3, rsc.R3));
                textPaint.setAlpha((int) (alpha * A));
                float f3 = rsc.S3;
                if (f3 > 0.0f && B < 1.0f) {
                    textPaint.setShadowLayer(f3, 0.0f, 0.0f, ctb.p1((1.0f - B) * 0.55f * A, rsc.Q3));
                    break;
                }
                break;
            default:
                btc btcVar = (btc) obj;
                float f4 = (ctc.c2 - btcVar.c) / 360.0f;
                if (f4 <= 0.0f) {
                    A2 = btcVar.d;
                } else if (f4 >= 1.0f) {
                    A2 = 1.0f;
                } else {
                    float f5 = btcVar.d;
                    A2 = of4.A(1.0f, (float) Math.pow(1.0f - f4, 3.0d), 1.0f - f5, f5);
                }
                float b2 = ctc.b((((ctc.c2 - btcVar.c) / 1900.0f) - 0.2f) / 0.8f);
                float B2 = nsb.B(b2, 2.0f, 3.0f, b2 * b2);
                int alpha2 = textPaint.getAlpha();
                textPaint.setColor(yn2.f(B2, ctc.Y1, ctc.Z1));
                textPaint.setAlpha((int) (alpha2 * A2));
                if (B2 < 1.0f) {
                    textPaint.setShadowLayer(ctc.a2, 0.0f, 0.0f, ctb.p1((1.0f - B2) * 0.55f * A2, ctc.Y1));
                    break;
                }
                break;
        }
    }
}
