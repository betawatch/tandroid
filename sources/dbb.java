// default package

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class dbb {
    public final vb8 a;
    public final un b;
    public final TextPaint c;
    public final StaticLayout d;
    public final float e;
    public final float f;
    public float g;
    public boolean h;
    public int i;

    public dbb(xb8 xb8Var, vb8 vb8Var) {
        this.a = vb8Var;
        this.b = new un(xb8Var, 0L, 360L, t43.h);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        textPaint.setTextSize(pm.M(14.0f));
        textPaint.setColor(-1);
        textPaint.setShadowLayer(pm.M(3.0f), 0.0f, pm.M(1.0f), 805306368);
        StaticLayout staticLayout = new StaticLayout(rf6.M0(2131743894, null), textPaint, pm.q.x, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.d = staticLayout;
        this.e = staticLayout.getLineCount() > 0 ? staticLayout.getLineLeft(0) : 0.0f;
        this.f = staticLayout.getLineCount() > 0 ? staticLayout.getLineWidth(0) : 0.0f;
    }
}
