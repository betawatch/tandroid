// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class ku4 extends View {
    public final RectF a;
    private final Path b;
    public final bp4 c;
    public long d;
    public final /* synthetic */ mu4 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ku4(mu4 mu4Var, Activity activity) {
        super(activity);
        this.e = mu4Var;
        this.a = new RectF();
        this.b = new Path();
        this.c = new bp4(this, (byte) 8);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        lu4 lu4Var;
        mu4 mu4Var = this.e;
        boolean z = mu4Var.e;
        ev8 ev8Var = mu4Var.b;
        long duration = ev8Var.getDuration();
        if (duration > 0 && ord.e2 != null) {
            float a = x0h.a(ev8Var.j() / duration, 0.0f, 1.0f);
            float O = an.O(1.5f);
            g6a s0 = z ? ev8Var.s0() : null;
            if (s0 != null) {
                s0.h(0.0f, 0.0f, getWidth(), O, a, this.b);
                canvas.drawPath(this.b, ord.e2);
            } else {
                RectF rectF = this.a;
                rectF.set(O, O, getWidth() - O, getHeight() - O);
                canvas.drawArc(rectF, -90.0f, a * 360.0f, false, ord.e2);
            }
        }
        if (z && ev8Var.H() && (lu4Var = mu4Var.k) != null) {
            lu4Var.invalidate();
        }
        bp4 bp4Var = this.c;
        removeCallbacks(bp4Var);
        if (mu4Var.O) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - this.d > 500) {
            this.d = elapsedRealtime;
            mu4Var.u();
        }
        if (ev8Var.g()) {
            postInvalidateOnAnimation();
        } else {
            postDelayed(bp4Var, 250L);
        }
    }
}
