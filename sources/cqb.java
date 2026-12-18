// default package

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class cqb {
    public final vl8 a;
    public final hn b;
    public final TextPaint c;
    public final StaticLayout d;
    public final float e;
    public final float f;
    public float g;
    public boolean h;
    public int i;

    public cqb(xl8 xl8Var, vl8 vl8Var) {
        this.a = vl8Var;
        this.b = new hn(xl8Var, 0L, 360L, i83.h);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        textPaint.setTextSize(cm.M(14.0f));
        textPaint.setColor(-1);
        textPaint.setShadowLayer(cm.M(3.0f), 0.0f, cm.M(1.0f), 805306368);
        StaticLayout staticLayout = new StaticLayout(on6.M0(2131744001, null), textPaint, cm.q.x, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.d = staticLayout;
        this.e = staticLayout.getLineCount() > 0 ? staticLayout.getLineLeft(0) : 0.0f;
        this.f = staticLayout.getLineCount() > 0 ? staticLayout.getLineWidth(0) : 0.0f;
    }
}
