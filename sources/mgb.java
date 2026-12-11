// default package

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class mgb {
    public final xd8 a;
    public final fn b;
    public final TextPaint c;
    public final StaticLayout d;
    public final float e;
    public final float f;
    public float g;
    public boolean h;
    public int i;

    public mgb(zd8 zd8Var, xd8 xd8Var) {
        this.a = xd8Var;
        this.b = new fn(zd8Var, 0L, 360L, r63.h);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        textPaint.setTextSize(am.M(14.0f));
        textPaint.setColor(-1);
        textPaint.setShadowLayer(am.M(3.0f), 0.0f, am.M(1.0f), 805306368);
        StaticLayout staticLayout = new StaticLayout(jh6.M0(2131744053, null), textPaint, am.q.x, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.d = staticLayout;
        this.e = staticLayout.getLineCount() > 0 ? staticLayout.getLineLeft(0) : 0.0f;
        this.f = staticLayout.getLineCount() > 0 ? staticLayout.getLineWidth(0) : 0.0f;
    }
}
