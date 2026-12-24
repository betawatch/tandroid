// default package

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class jkb {
    public final tg8 a;
    public final gn b;
    public final TextPaint c;
    public final StaticLayout d;
    public final float e;
    public final float f;
    public float g;
    public boolean h;
    public int i;

    public jkb(vg8 vg8Var, tg8 tg8Var) {
        this.a = tg8Var;
        this.b = new gn(vg8Var, 0L, 360L, a73.h);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        textPaint.setTextSize(bm.M(14.0f));
        textPaint.setColor(-1);
        textPaint.setShadowLayer(bm.M(3.0f), 0.0f, bm.M(1.0f), 805306368);
        StaticLayout staticLayout = new StaticLayout(wi6.M0(2131743958, null), textPaint, bm.q.x, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.d = staticLayout;
        this.e = staticLayout.getLineCount() > 0 ? staticLayout.getLineLeft(0) : 0.0f;
        this.f = staticLayout.getLineCount() > 0 ? staticLayout.getLineWidth(0) : 0.0f;
    }
}
