// default package

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class iib {
    public final df8 a;
    public final gn b;
    public final TextPaint c;
    public final StaticLayout d;
    public final float e;
    public final float f;
    public float g;
    public boolean h;
    public int i;

    public iib(ff8 ff8Var, df8 df8Var) {
        this.a = df8Var;
        this.b = new gn(ff8Var, 0L, 360L, f73.h);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        textPaint.setTextSize(bm.M(14.0f));
        textPaint.setColor(-1);
        textPaint.setShadowLayer(bm.M(3.0f), 0.0f, bm.M(1.0f), 805306368);
        StaticLayout staticLayout = new StaticLayout(ii6.M0(2131744037, null), textPaint, bm.q.x, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.d = staticLayout;
        this.e = staticLayout.getLineCount() > 0 ? staticLayout.getLineLeft(0) : 0.0f;
        this.f = staticLayout.getLineCount() > 0 ? staticLayout.getLineWidth(0) : 0.0f;
    }
}
