// default package

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class sl extends CharacterStyle {
    public final /* synthetic */ byte a;
    public final Object b;

    public sl(p99 p99Var) {
        this.a = (byte) 1;
        this.b = p99Var;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                textPaint.setTypeface(am.o());
                int alpha = textPaint.getAlpha();
                textPaint.setColor(jwb.w0(jwb.n6, (ewb) obj));
                textPaint.setAlpha(alpha);
                break;
            case 1:
                textPaint.setColor(jwb.v(jwb.r1(0.55f, textPaint.getColor()), jwb.r1(0.4f, ((p99) obj).J)));
                break;
            case 2:
                textPaint.setColor(jwb.v(jwb.r1(0.55f, textPaint.getColor()), jwb.r1(0.4f, jwb.w0(jwb.Di, ((xt9) obj).a))));
                break;
            case 3:
                textPaint.setColor(((kxc) obj).t0);
                break;
            default:
                float[] fArr = ((tzc) obj).b0;
                int i = -9577217;
                if (fArr != null) {
                    i = vo2.f(fArr[8], z0d.p(-9577217, 0, fArr), z0d.p(-9577217, 3, fArr));
                }
                textPaint.setColor(i);
                break;
        }
    }

    public /* synthetic */ sl(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
