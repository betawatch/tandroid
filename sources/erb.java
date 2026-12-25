// default package

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class erb {
    public final hm8 a;
    public final io b;
    public final TextPaint c;
    public final StaticLayout d;
    public final float e;
    public final float f;
    public float g;
    public boolean h;
    public int i;

    public erb(jm8 jm8Var, hm8 hm8Var) {
        this.a = hm8Var;
        this.b = new io(jm8Var, 0L, 360L, k93.h);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        textPaint.setTextSize(cn.M(14.0f));
        textPaint.setColor(-1);
        textPaint.setShadowLayer(cn.M(3.0f), 0.0f, cn.M(1.0f), 805306368);
        StaticLayout staticLayout = new StaticLayout(uo6.M0(2131743930, null), textPaint, cn.q.x, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.d = staticLayout;
        this.e = staticLayout.getLineCount() > 0 ? staticLayout.getLineLeft(0) : 0.0f;
        this.f = staticLayout.getLineCount() > 0 ? staticLayout.getLineWidth(0) : 0.0f;
    }
}
