// default package

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class bbb {
    public final v88 a;
    public final mn b;
    public final TextPaint c;
    public final StaticLayout d;
    public final float e;
    public final float f;
    public float g;
    public boolean h;
    public int i;

    public bbb(x88 x88Var, v88 v88Var) {
        this.a = v88Var;
        this.b = new mn(x88Var, 0L, 360L, r53.h);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        textPaint.setTextSize(hm.L(14.0f));
        textPaint.setColor(-1);
        textPaint.setShadowLayer(hm.L(3.0f), 0.0f, hm.L(1.0f), 805306368);
        StaticLayout staticLayout = new StaticLayout(nd6.M0(2131744102, null), textPaint, hm.q.x, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.d = staticLayout;
        this.e = staticLayout.getLineCount() > 0 ? staticLayout.getLineLeft(0) : 0.0f;
        this.f = staticLayout.getLineCount() > 0 ? staticLayout.getLineWidth(0) : 0.0f;
    }
}
