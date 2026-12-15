// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class pp4 extends View {
    public final RectF a;
    public final il4 b;
    public long c;
    public final /* synthetic */ rp4 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pp4(rp4 rp4Var, Activity activity) {
        super(activity);
        this.d = rp4Var;
        this.a = new RectF();
        this.b = new il4(this, (byte) 5);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        rp4 rp4Var = this.d;
        an8 an8Var = rp4Var.b;
        long duration = an8Var.getDuration();
        if (duration > 0 && vxb.e2 != null) {
            float a = c4f.a(an8Var.n() / duration, 0.0f, 1.0f);
            float O = bm.O(1.5f);
            RectF rectF = this.a;
            rectF.set(O, O, getWidth() - O, getHeight() - O);
            canvas.drawArc(rectF, -90.0f, a * 360.0f, false, vxb.e2);
        }
        il4 il4Var = this.b;
        removeCallbacks(il4Var);
        if (rp4Var.N) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - this.c > 500) {
            this.c = elapsedRealtime;
            rp4Var.u();
        }
        if (an8Var.k()) {
            postInvalidateOnAnimation();
        } else {
            postDelayed(il4Var, 250L);
        }
    }
}
