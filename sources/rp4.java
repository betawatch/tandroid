// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class rp4 extends View {
    public final RectF a;
    public final kl4 b;
    public long c;
    public final /* synthetic */ tp4 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rp4(tp4 tp4Var, Activity activity) {
        super(activity);
        this.d = tp4Var;
        this.a = new RectF();
        this.b = new kl4(this, (byte) 5);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        tp4 tp4Var = this.d;
        dn8 dn8Var = tp4Var.b;
        long duration = dn8Var.getDuration();
        if (duration > 0 && cyb.e2 != null) {
            float a = m4f.a(dn8Var.n() / duration, 0.0f, 1.0f);
            float O = bm.O(1.5f);
            RectF rectF = this.a;
            rectF.set(O, O, getWidth() - O, getHeight() - O);
            canvas.drawArc(rectF, -90.0f, a * 360.0f, false, cyb.e2);
        }
        kl4 kl4Var = this.b;
        removeCallbacks(kl4Var);
        if (tp4Var.N) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - this.c > 500) {
            this.c = elapsedRealtime;
            tp4Var.u();
        }
        if (dn8Var.k()) {
            postInvalidateOnAnimation();
        } else {
            postDelayed(kl4Var, 250L);
        }
    }
}
