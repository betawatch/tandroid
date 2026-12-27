// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class sm extends CharacterStyle {
    public final /* synthetic */ byte a;
    public final Object b;

    public sm(gj9 gj9Var) {
        this.a = (byte) 1;
        this.b = gj9Var;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                textPaint.setTypeface(an.o());
                int alpha = textPaint.getAlpha();
                textPaint.setColor(ord.u0(ord.h6, (krd) obj));
                textPaint.setAlpha(alpha);
                break;
            case 1:
                textPaint.setColor(ord.s(ord.q1(0.55f, textPaint.getColor()), ord.q1(0.4f, ((gj9) obj).M)));
                break;
            case 2:
                textPaint.setColor(ord.s(ord.q1(0.55f, textPaint.getColor()), ord.q1(0.4f, ord.u0(ord.xi, ((p3a) obj).a))));
                break;
            case 3:
                textPaint.setColor(((tve) obj).t0);
                break;
            default:
                float[] fArr = ((cye) obj).f0;
                int i = -9577217;
                if (fArr != null) {
                    i = gr2.f(fArr[8], jze.q(-9577217, 0, fArr), jze.q(-9577217, 3, fArr));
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
