// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class gl extends CharacterStyle {
    public final /* synthetic */ byte a;
    public final Object b;

    public gl(a79 a79Var) {
        this.a = (byte) 1;
        this.b = a79Var;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                textPaint.setTypeface(ol.o());
                int alpha = textPaint.getAlpha();
                textPaint.setColor(wtb.v0(wtb.n6, (rtb) obj));
                textPaint.setAlpha(alpha);
                break;
            case 1:
                textPaint.setColor(wtb.v(wtb.p1(0.55f, textPaint.getColor()), wtb.p1(0.4f, ((a79) obj).J)));
                break;
            case 2:
                textPaint.setColor(wtb.v(wtb.p1(0.55f, textPaint.getColor()), wtb.p1(0.4f, wtb.v0(wtb.Fi, ((tr9) obj).a))));
                break;
            case 3:
                textPaint.setColor(((cvc) obj).t0);
                break;
            default:
                float[] fArr = ((kxc) obj).b0;
                int i = -9577217;
                if (fArr != null) {
                    i = lo2.f(fArr[8], syc.p(-9577217, 0, fArr), syc.p(-9577217, 3, fArr));
                }
                textPaint.setColor(i);
                break;
        }
    }

    public /* synthetic */ gl(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
