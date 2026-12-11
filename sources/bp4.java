// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class bp4 extends View {
    public final RectF a;
    public final wk4 b;
    public long c;
    public final /* synthetic */ ep4 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bp4(ep4 ep4Var, Activity activity) {
        super(activity);
        this.d = ep4Var;
        this.a = new RectF();
        this.b = new wk4(this, (byte) 5);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        ep4 ep4Var = this.d;
        am8 am8Var = ep4Var.b;
        long duration = am8Var.getDuration();
        if (duration > 0 && jwb.k2 != null) {
            float a = i2f.a(am8Var.k() / duration, 0.0f, 1.0f);
            float O = am.O(1.5f);
            RectF rectF = this.a;
            rectF.set(O, O, getWidth() - O, getHeight() - O);
            canvas.drawArc(rectF, -90.0f, a * 360.0f, false, jwb.k2);
        }
        wk4 wk4Var = this.b;
        removeCallbacks(wk4Var);
        if (ep4Var.N) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - this.c > 500) {
            this.c = elapsedRealtime;
            ep4Var.u();
        }
        if (am8Var.f()) {
            postInvalidateOnAnimation();
        } else {
            postDelayed(wk4Var, 250L);
        }
    }
}
