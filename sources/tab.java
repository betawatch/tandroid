// default package

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class tab {
    public final k88 a;
    public final lm b;
    public final TextPaint c;
    public final StaticLayout d;
    public final float e;
    public final float f;
    public float g;
    public boolean h;
    public int i;

    public tab(m88 m88Var, k88 k88Var) {
        this.a = k88Var;
        this.b = new lm(m88Var, 0L, 360L, t43.h);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        textPaint.setTextSize(gl.M(14.0f));
        textPaint.setColor(-1);
        textPaint.setShadowLayer(gl.M(3.0f), 0.0f, gl.M(1.0f), 805306368);
        StaticLayout staticLayout = new StaticLayout(sc6.M0(2131744126, null), textPaint, gl.q.x, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.d = staticLayout;
        this.e = staticLayout.getLineCount() > 0 ? staticLayout.getLineLeft(0) : 0.0f;
        this.f = staticLayout.getLineCount() > 0 ? staticLayout.getLineWidth(0) : 0.0f;
    }
}
