// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class hm extends CharacterStyle {
    public final /* synthetic */ byte a;
    public final Object b;

    public hm(d39 d39Var) {
        this.a = (byte) 1;
        this.b = d39Var;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                textPaint.setTypeface(pm.o());
                int alpha = textPaint.getAlpha();
                textPaint.setColor(eve.u0(eve.h6, (ave) obj));
                textPaint.setAlpha(alpha);
                break;
            case 1:
                textPaint.setColor(eve.s(eve.q1(0.55f, textPaint.getColor()), eve.q1(0.4f, ((d39) obj).M)));
                break;
            case 2:
                textPaint.setColor(eve.s(eve.q1(0.55f, textPaint.getColor()), eve.q1(0.4f, eve.u0(eve.xi, ((wl9) obj).a))));
                break;
            case 3:
                textPaint.setColor(((byf) obj).t0);
                break;
            default:
                float[] fArr = ((e0g) obj).f0;
                int i = -9577217;
                if (fArr != null) {
                    i = im2.f(fArr[8], l1g.q(-9577217, 0, fArr), l1g.q(-9577217, 3, fArr));
                }
                textPaint.setColor(i);
                break;
        }
    }

    public /* synthetic */ hm(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
