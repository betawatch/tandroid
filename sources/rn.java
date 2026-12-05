// default package

import android.graphics.Canvas;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class rn {
    public final lm a;
    public final StaticLayout b;
    public final float c;
    public final int d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;
    public final /* synthetic */ un i;

    public rn(un unVar, StaticLayout staticLayout, float f, int i) {
        this.i = unVar;
        this.b = staticLayout;
        this.d = i;
        this.c = f;
        this.e = (staticLayout == null || staticLayout.getLineCount() <= 0) ? 0.0f : staticLayout.getLineLeft(0);
        this.f = (staticLayout == null || staticLayout.getLineCount() <= 0) ? 0.0f : staticLayout.getLineWidth(0);
        this.g = (staticLayout == null || staticLayout.getLineCount() <= 0) ? 0.0f : staticLayout.getLineBaseline(0);
        this.h = staticLayout != null ? staticLayout.getHeight() - this.g : 0.0f;
        if (unVar.getCallback() instanceof View) {
            this.a = pm.update(unVar.p, (View) unVar.getCallback(), this.a, staticLayout);
        }
    }

    public final void a(Canvas canvas, float f) {
        un unVar = this.i;
        int i = unVar.C;
        TextPaint textPaint = unVar.a;
        int max = Math.max(0, Math.min(rt7.d4, (int) (i * f)));
        if (max != 0) {
            textPaint.setAlpha(rt7.d4);
            if (unVar.V) {
                textPaint.setShadowLayer(unVar.W, 0.0f, unVar.X, unVar.Y);
            }
            int saveLayerAlpha = max < 255 ? canvas.saveLayerAlpha(null, max, 31) : -1;
            this.b.draw(canvas);
            pm.drawAnimatedEmojis(canvas, this.b, this.a, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f, unVar.b0);
            if (saveLayerAlpha != -1) {
                canvas.restoreToCount(saveLayerAlpha);
            }
        }
    }
}
