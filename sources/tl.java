// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class tl extends CharacterStyle {
    public final /* synthetic */ byte a;
    public final Object b;

    public tl(wa9 wa9Var) {
        this.a = (byte) 1;
        this.b = wa9Var;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                textPaint.setTypeface(bm.o());
                int alpha = textPaint.getAlpha();
                textPaint.setColor(gyb.u0(gyb.h6, (cyb) obj));
                textPaint.setAlpha(alpha);
                break;
            case 1:
                textPaint.setColor(gyb.s(gyb.p1(0.55f, textPaint.getColor()), gyb.p1(0.4f, ((wa9) obj).J)));
                break;
            case 2:
                textPaint.setColor(gyb.s(gyb.p1(0.55f, textPaint.getColor()), gyb.p1(0.4f, gyb.u0(gyb.xi, ((jv9) obj).a))));
                break;
            case 3:
                textPaint.setColor(((qzc) obj).t0);
                break;
            default:
                float[] fArr = ((y1d) obj).b0;
                int i = -9577217;
                if (fArr != null) {
                    i = hp2.f(fArr[8], g3d.p(-9577217, 0, fArr), g3d.p(-9577217, 3, fArr));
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
