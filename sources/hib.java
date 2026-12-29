// default package

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class hib {
    public final rg8 a;
    public final sn b;
    public final TextPaint c;
    public final StaticLayout d;
    public final float e;
    public final float f;
    public float g;
    public boolean h;
    public int i;

    public hib(tg8 tg8Var, rg8 rg8Var) {
        this.a = rg8Var;
        this.b = new sn(tg8Var, 0L, 360L, i63.h);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        textPaint.setTextSize(nm.M(14.0f));
        textPaint.setColor(-1);
        textPaint.setShadowLayer(nm.M(3.0f), 0.0f, nm.M(1.0f), 805306368);
        StaticLayout staticLayout = new StaticLayout(fj6.M0(2131743896, null), textPaint, nm.q.x, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.d = staticLayout;
        this.e = staticLayout.getLineCount() > 0 ? staticLayout.getLineLeft(0) : 0.0f;
        this.f = staticLayout.getLineCount() > 0 ? staticLayout.getLineWidth(0) : 0.0f;
    }
}
