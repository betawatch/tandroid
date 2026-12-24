// default package

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class dsb {
    public final hn8 a;
    public final io b;
    public final TextPaint c;
    public final StaticLayout d;
    public final float e;
    public final float f;
    public float g;
    public boolean h;
    public int i;

    public dsb(jn8 jn8Var, hn8 hn8Var) {
        this.a = hn8Var;
        this.b = new io(jn8Var, 0L, 360L, m93.h);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        textPaint.setTextSize(cn.M(14.0f));
        textPaint.setColor(-1);
        textPaint.setShadowLayer(cn.M(3.0f), 0.0f, cn.M(1.0f), 805306368);
        StaticLayout staticLayout = new StaticLayout(xo6.M0(2131743927, null), textPaint, cn.q.x, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.d = staticLayout;
        this.e = staticLayout.getLineCount() > 0 ? staticLayout.getLineLeft(0) : 0.0f;
        this.f = staticLayout.getLineCount() > 0 ? staticLayout.getLineWidth(0) : 0.0f;
    }
}
