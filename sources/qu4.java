// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class qu4 extends View {
    public final RectF a;
    private final Path b;
    public final dp4 c;
    public long d;
    public final /* synthetic */ su4 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qu4(su4 su4Var, Activity activity) {
        super(activity);
        this.e = su4Var;
        this.a = new RectF();
        this.b = new Path();
        this.c = new dp4(this, (byte) 9);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        ru4 ru4Var;
        su4 su4Var = this.e;
        boolean z = su4Var.e;
        iv8 iv8Var = su4Var.b;
        long duration = iv8Var.getDuration();
        if (duration > 0 && l8c.e2 != null) {
            float a = qhf.a(iv8Var.k() / duration, 0.0f, 1.0f);
            float O = cn.O(1.5f);
            p6a s0 = z ? iv8Var.s0() : null;
            if (s0 != null) {
                s0.h(0.0f, 0.0f, getWidth(), O, a, this.b);
                canvas.drawPath(this.b, l8c.e2);
            } else {
                RectF rectF = this.a;
                rectF.set(O, O, getWidth() - O, getHeight() - O);
                canvas.drawArc(rectF, -90.0f, a * 360.0f, false, l8c.e2);
            }
        }
        if (z && iv8Var.N() && (ru4Var = su4Var.k) != null) {
            ru4Var.invalidate();
        }
        dp4 dp4Var = this.c;
        removeCallbacks(dp4Var);
        if (su4Var.O) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - this.d > 500) {
            this.d = elapsedRealtime;
            su4Var.u();
        }
        if (iv8Var.g()) {
            postInvalidateOnAnimation();
        } else {
            postDelayed(dp4Var, 250L);
        }
    }
}
