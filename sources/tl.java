// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class tl extends CharacterStyle {
    public final /* synthetic */ byte a;
    public final Object b;

    public tl(rc9 rc9Var) {
        this.a = (byte) 1;
        this.b = rc9Var;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                textPaint.setTypeface(bm.o());
                int alpha = textPaint.getAlpha();
                textPaint.setColor(p0c.u0(p0c.h6, (k0c) obj));
                textPaint.setAlpha(alpha);
                break;
            case 1:
                textPaint.setColor(p0c.s(p0c.p1(0.55f, textPaint.getColor()), p0c.p1(0.4f, ((rc9) obj).J)));
                break;
            case 2:
                textPaint.setColor(p0c.s(p0c.p1(0.55f, textPaint.getColor()), p0c.p1(0.4f, p0c.u0(p0c.xi, ((dx9) obj).a))));
                break;
            case 3:
                textPaint.setColor(((x2d) obj).t0);
                break;
            default:
                float[] fArr = ((f5d) obj).c0;
                int i = -9577217;
                if (fArr != null) {
                    i = fp2.f(fArr[8], m6d.q(-9577217, 0, fArr), m6d.q(-9577217, 3, fArr));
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
