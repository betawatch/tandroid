// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class fm extends CharacterStyle {
    public final /* synthetic */ byte a;
    public final Object b;

    public fm(yb9 yb9Var) {
        this.a = (byte) 1;
        this.b = yb9Var;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                textPaint.setTypeface(nm.o());
                int alpha = textPaint.getAlpha();
                textPaint.setColor(yle.u0(yle.h6, (ule) obj));
                textPaint.setAlpha(alpha);
                break;
            case 1:
                textPaint.setColor(yle.s(yle.q1(0.55f, textPaint.getColor()), yle.q1(0.4f, ((yb9) obj).M)));
                break;
            case 2:
                textPaint.setColor(yle.s(yle.q1(0.55f, textPaint.getColor()), yle.q1(0.4f, yle.u0(yle.xi, ((bw9) obj).a))));
                break;
            case 3:
                textPaint.setColor(((aqf) obj).t0);
                break;
            default:
                float[] fArr = ((isf) obj).f0;
                int i = -9577217;
                if (fArr != null) {
                    i = so2.f(fArr[8], ptf.q(-9577217, 0, fArr), ptf.q(-9577217, 3, fArr));
                }
                textPaint.setColor(i);
                break;
        }
    }

    public /* synthetic */ fm(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
