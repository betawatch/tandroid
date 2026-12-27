// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class sm extends CharacterStyle {
    public final /* synthetic */ byte a;
    public final Object b;

    public sm(gi9 gi9Var) {
        this.a = (byte) 1;
        this.b = gi9Var;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                textPaint.setTypeface(an.o());
                int alpha = textPaint.getAlpha();
                textPaint.setColor(fqd.u0(fqd.h6, (bqd) obj));
                textPaint.setAlpha(alpha);
                break;
            case 1:
                textPaint.setColor(fqd.s(fqd.q1(0.55f, textPaint.getColor()), fqd.q1(0.4f, ((gi9) obj).M)));
                break;
            case 2:
                textPaint.setColor(fqd.s(fqd.q1(0.55f, textPaint.getColor()), fqd.q1(0.4f, fqd.u0(fqd.xi, ((q2a) obj).a))));
                break;
            case 3:
                textPaint.setColor(((fue) obj).t0);
                break;
            default:
                float[] fArr = ((nwe) obj).f0;
                int i = -9577217;
                if (fArr != null) {
                    i = fr2.f(fArr[8], uxe.q(-9577217, 0, fArr), uxe.q(-9577217, 3, fArr));
                }
                textPaint.setColor(i);
                break;
        }
    }

    public /* synthetic */ sm(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
