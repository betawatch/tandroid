// default package

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class u5b {
    public final d98 a;
    public final un b;
    public final TextPaint c;
    public final StaticLayout d;
    public final float e;
    public final float f;
    public float g;
    public boolean h;
    public int i;

    public u5b(f98 f98Var, d98 d98Var) {
        this.a = d98Var;
        this.b = new un(f98Var, 0L, 360L, q33.h);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        textPaint.setTextSize(pm.M(14.0f));
        textPaint.setColor(-1);
        textPaint.setShadowLayer(pm.M(3.0f), 0.0f, pm.M(1.0f), 805306368);
        StaticLayout staticLayout = new StaticLayout(md6.M0(2131743841, null), textPaint, pm.q.x, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.d = staticLayout;
        this.e = staticLayout.getLineCount() > 0 ? staticLayout.getLineLeft(0) : 0.0f;
        this.f = staticLayout.getLineCount() > 0 ? staticLayout.getLineWidth(0) : 0.0f;
    }
}
