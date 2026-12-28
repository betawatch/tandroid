// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class mq4 extends View {
    public final RectF a;
    private final Path b;
    public final zk4 c;
    public long d;
    public final /* synthetic */ oq4 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mq4(oq4 oq4Var, Activity activity) {
        super(activity);
        this.e = oq4Var;
        this.a = new RectF();
        this.b = new Path();
        this.c = new zk4(this, (byte) 10);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        nq4 nq4Var;
        oq4 oq4Var = this.e;
        boolean z = oq4Var.e;
        um8 um8Var = oq4Var.b;
        long duration = um8Var.getDuration();
        if (duration > 0 && aje.e2 != null) {
            float a = trh.a(um8Var.k() / duration, 0.0f, 1.0f);
            float O = nm.O(1.5f);
            yw9 a0 = z ? um8Var.a0() : null;
            if (a0 != null) {
                a0.h(0.0f, 0.0f, getWidth(), O, a, this.b);
                canvas.drawPath(this.b, aje.e2);
            } else {
                RectF rectF = this.a;
                rectF.set(O, O, getWidth() - O, getHeight() - O);
                canvas.drawArc(rectF, -90.0f, a * 360.0f, false, aje.e2);
            }
        }
        if (z && um8Var.E() && (nq4Var = oq4Var.k) != null) {
            nq4Var.invalidate();
        }
        zk4 zk4Var = this.c;
        removeCallbacks(zk4Var);
        if (oq4Var.O) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - this.d > 500) {
            this.d = elapsedRealtime;
            oq4Var.u();
        }
        if (um8Var.g()) {
            postInvalidateOnAnimation();
        } else {
            postDelayed(zk4Var, 250L);
        }
    }
}
