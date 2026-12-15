// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class tl extends CharacterStyle {
    public final /* synthetic */ byte a;
    public final Object b;

    public tl(ua9 ua9Var) {
        this.a = (byte) 1;
        this.b = ua9Var;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                textPaint.setTypeface(bm.o());
                int alpha = textPaint.getAlpha();
                textPaint.setColor(eyb.u0(eyb.h6, (ayb) obj));
                textPaint.setAlpha(alpha);
                break;
            case 1:
                textPaint.setColor(eyb.s(eyb.p1(0.55f, textPaint.getColor()), eyb.p1(0.4f, ((ua9) obj).J)));
                break;
            case 2:
                textPaint.setColor(eyb.s(eyb.p1(0.55f, textPaint.getColor()), eyb.p1(0.4f, eyb.u0(eyb.xi, ((gv9) obj).a))));
                break;
            case 3:
                textPaint.setColor(((ozc) obj).t0);
                break;
            default:
                float[] fArr = ((w1d) obj).b0;
                int i = -9577217;
                if (fArr != null) {
                    i = hp2.f(fArr[8], e3d.p(-9577217, 0, fArr), e3d.p(-9577217, 3, fArr));
                }
                textPaint.setColor(i);
                break;
        }
    }

    public /* synthetic */ tl(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
