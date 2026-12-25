// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class um extends CharacterStyle {
    public final /* synthetic */ byte a;
    public final Object b;

    public um(li9 li9Var) {
        this.a = (byte) 1;
        this.b = li9Var;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                textPaint.setTypeface(cn.o());
                int alpha = textPaint.getAlpha();
                textPaint.setColor(d7c.u0(d7c.h6, (z6c) obj));
                textPaint.setAlpha(alpha);
                break;
            case 1:
                textPaint.setColor(d7c.s(d7c.q1(0.55f, textPaint.getColor()), d7c.q1(0.4f, ((li9) obj).M)));
                break;
            case 2:
                textPaint.setColor(d7c.s(d7c.q1(0.55f, textPaint.getColor()), d7c.q1(0.4f, d7c.u0(d7c.xi, ((v2a) obj).a))));
                break;
            case 3:
                textPaint.setColor(((cbd) obj).t0);
                break;
            default:
                float[] fArr = ((kdd) obj).f0;
                int i = -9577217;
                if (fArr != null) {
                    i = mr2.f(fArr[8], red.q(-9577217, 0, fArr), red.q(-9577217, 3, fArr));
                }
                textPaint.setColor(i);
                break;
        }
    }

    public /* synthetic */ um(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
