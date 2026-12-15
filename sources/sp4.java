// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class sp4 extends View {
    public final RectF a;
    public final ll4 b;
    public long c;
    public final /* synthetic */ up4 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sp4(up4 up4Var, Activity activity) {
        super(activity);
        this.d = up4Var;
        this.a = new RectF();
        this.b = new ll4(this, (byte) 5);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        up4 up4Var = this.d;
        en8 en8Var = up4Var.b;
        long duration = en8Var.getDuration();
        if (duration > 0 && eyb.e2 != null) {
            float a = o4f.a(en8Var.n() / duration, 0.0f, 1.0f);
            float O = bm.O(1.5f);
            RectF rectF = this.a;
            rectF.set(O, O, getWidth() - O, getHeight() - O);
            canvas.drawArc(rectF, -90.0f, a * 360.0f, false, eyb.e2);
        }
        ll4 ll4Var = this.b;
        removeCallbacks(ll4Var);
        if (up4Var.N) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - this.c > 500) {
            this.c = elapsedRealtime;
            up4Var.u();
        }
        if (en8Var.k()) {
            postInvalidateOnAnimation();
        } else {
            postDelayed(ll4Var, 250L);
        }
    }
}
