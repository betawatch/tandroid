// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ul extends CharacterStyle {
    public final /* synthetic */ byte a;
    public final Object b;

    public ul(rh9 rh9Var) {
        this.a = (byte) 1;
        this.b = rh9Var;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                textPaint.setTypeface(cm.o());
                int alpha = textPaint.getAlpha();
                textPaint.setColor(j6c.u0(j6c.h6, (f6c) obj));
                textPaint.setAlpha(alpha);
                break;
            case 1:
                textPaint.setColor(j6c.s(j6c.p1(0.55f, textPaint.getColor()), j6c.p1(0.4f, ((rh9) obj).M)));
                break;
            case 2:
                textPaint.setColor(j6c.s(j6c.p1(0.55f, textPaint.getColor()), j6c.p1(0.4f, j6c.u0(j6c.xi, ((g2a) obj).a))));
                break;
            case 3:
                textPaint.setColor(((aad) obj).t0);
                break;
            default:
                float[] fArr = ((hcd) obj).f0;
                int i = -9577217;
                if (fArr != null) {
                    i = lq2.f(fArr[8], ndd.p(-9577217, 0, fArr), ndd.p(-9577217, 3, fArr));
                }
                textPaint.setColor(i);
                break;
        }
    }

    public /* synthetic */ ul(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
