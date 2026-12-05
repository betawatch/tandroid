// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class hl extends CharacterStyle {
    public final /* synthetic */ byte a;
    public final Object b;

    public hl(k89 k89Var) {
        this.a = (byte) 1;
        this.b = k89Var;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                textPaint.setTypeface(pl.o());
                int alpha = textPaint.getAlpha();
                textPaint.setColor(lvb.v0(lvb.n6, (hvb) obj));
                textPaint.setAlpha(alpha);
                break;
            case 1:
                textPaint.setColor(lvb.v(lvb.p1(0.55f, textPaint.getColor()), lvb.p1(0.4f, ((k89) obj).J)));
                break;
            case 2:
                textPaint.setColor(lvb.v(lvb.p1(0.55f, textPaint.getColor()), lvb.p1(0.4f, lvb.v0(lvb.Fi, ((zs9) obj).a))));
                break;
            case 3:
                textPaint.setColor(((twc) obj).t0);
                break;
            default:
                float[] fArr = ((czc) obj).b0;
                int i = -9577217;
                if (fArr != null) {
                    i = mo2.f(fArr[8], i0d.p(-9577217, 0, fArr), i0d.p(-9577217, 3, fArr));
                }
                textPaint.setColor(i);
                break;
        }
    }

    public /* synthetic */ hl(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
