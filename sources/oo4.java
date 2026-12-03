// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class oo4 extends View {
    public final RectF a;
    public final vl4 b;
    public long c;
    public final /* synthetic */ ro4 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oo4(ro4 ro4Var, Activity activity) {
        super(activity);
        this.d = ro4Var;
        this.a = new RectF();
        this.b = new vl4(this, (byte) 4);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        ro4 ro4Var = this.d;
        oj8 oj8Var = ro4Var.b;
        long duration = oj8Var.getDuration();
        if (duration > 0 && wtb.k2 != null) {
            float a = yze.a(oj8Var.k() / duration, 0.0f, 1.0f);
            float O = pl.O(1.5f);
            RectF rectF = this.a;
            rectF.set(O, O, getWidth() - O, getHeight() - O);
            canvas.drawArc(rectF, -90.0f, a * 360.0f, false, wtb.k2);
        }
        vl4 vl4Var = this.b;
        removeCallbacks(vl4Var);
        if (ro4Var.N) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - this.c > 500) {
            this.c = elapsedRealtime;
            ro4Var.u();
        }
        if (oj8Var.g()) {
            postInvalidateOnAnimation();
        } else {
            postDelayed(vl4Var, 250L);
        }
    }
}
