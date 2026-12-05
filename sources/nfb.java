// default package

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class nfb {
    public final uc8 a;
    public final um b;
    public final TextPaint c;
    public final StaticLayout d;
    public final float e;
    public final float f;
    public float g;
    public boolean h;
    public int i;

    public nfb(wc8 wc8Var, uc8 uc8Var) {
        this.a = uc8Var;
        this.b = new um(wc8Var, 0L, 360L, j63.h);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        textPaint.setTextSize(pl.M(14.0f));
        textPaint.setColor(-1);
        textPaint.setShadowLayer(pl.M(3.0f), 0.0f, pl.M(1.0f), 805306368);
        StaticLayout staticLayout = new StaticLayout(ag6.M0(2131744075, null), textPaint, pl.q.x, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.d = staticLayout;
        this.e = staticLayout.getLineCount() > 0 ? staticLayout.getLineLeft(0) : 0.0f;
        this.f = staticLayout.getLineCount() > 0 ? staticLayout.getLineWidth(0) : 0.0f;
    }
}
