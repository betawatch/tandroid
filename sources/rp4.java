// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class rp4 extends View {
    public final RectF a;
    public final mn4 b;
    public long c;
    public final /* synthetic */ tp4 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rp4(tp4 tp4Var, Activity activity) {
        super(activity);
        this.d = tp4Var;
        this.a = new RectF();
        this.b = new mn4(this, (byte) 3);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        tp4 tp4Var = this.d;
        wo8 wo8Var = tp4Var.b;
        long duration = wo8Var.getDuration();
        if (duration > 0 && p0c.e2 != null) {
            float a = t7f.a(wo8Var.k() / duration, 0.0f, 1.0f);
            float O = bm.O(1.5f);
            RectF rectF = this.a;
            rectF.set(O, O, getWidth() - O, getHeight() - O);
            canvas.drawArc(rectF, -90.0f, a * 360.0f, false, p0c.e2);
        }
        mn4 mn4Var = this.b;
        removeCallbacks(mn4Var);
        if (tp4Var.N) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - this.c > 500) {
            this.c = elapsedRealtime;
            tp4Var.u();
        }
        if (wo8Var.i()) {
            postInvalidateOnAnimation();
        } else {
            postDelayed(mn4Var, 250L);
        }
    }
}
