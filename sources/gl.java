// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class gl extends CharacterStyle {
    public final /* synthetic */ byte a;
    public final Object b;

    public gl(b79 b79Var) {
        this.a = (byte) 1;
        this.b = b79Var;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                textPaint.setTypeface(ol.o());
                int alpha = textPaint.getAlpha();
                textPaint.setColor(xtb.v0(xtb.n6, (stb) obj));
                textPaint.setAlpha(alpha);
                break;
            case 1:
                textPaint.setColor(xtb.v(xtb.p1(0.55f, textPaint.getColor()), xtb.p1(0.4f, ((b79) obj).J)));
                break;
            case 2:
                textPaint.setColor(xtb.v(xtb.p1(0.55f, textPaint.getColor()), xtb.p1(0.4f, xtb.v0(xtb.Fi, ((ur9) obj).a))));
                break;
            case 3:
                textPaint.setColor(((dvc) obj).t0);
                break;
            default:
                float[] fArr = ((lxc) obj).b0;
                int i = -9577217;
                if (fArr != null) {
                    i = lo2.f(fArr[8], tyc.p(-9577217, 0, fArr), tyc.p(-9577217, 3, fArr));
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
