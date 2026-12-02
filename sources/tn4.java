// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class tn4 extends View {
    public final RectF a;
    public final lj4 b;
    public long c;
    public final /* synthetic */ wn4 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tn4(wn4 wn4Var, Activity activity) {
        super(activity);
        this.d = wn4Var;
        this.a = new RectF();
        this.b = new lj4(this, (byte) 5);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        wn4 wn4Var = this.d;
        yi8 yi8Var = wn4Var.b;
        long duration = yi8Var.getDuration();
        if (duration > 0 && etb.k2 != null) {
            float a = bze.a(yi8Var.k() / duration, 0.0f, 1.0f);
            float O = gl.O(1.5f);
            RectF rectF = this.a;
            rectF.set(O, O, getWidth() - O, getHeight() - O);
            canvas.drawArc(rectF, -90.0f, a * 360.0f, false, etb.k2);
        }
        lj4 lj4Var = this.b;
        removeCallbacks(lj4Var);
        if (wn4Var.N) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - this.c > 500) {
            this.c = elapsedRealtime;
            wn4Var.u();
        }
        if (yi8Var.g()) {
            postInvalidateOnAnimation();
        } else {
            postDelayed(lj4Var, 250L);
        }
    }
}
