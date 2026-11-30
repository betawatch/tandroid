// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class rm4 extends View {
    public final RectF a;
    public final lm4 b;
    public long c;
    public final /* synthetic */ um4 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rm4(um4 um4Var, Activity activity) {
        super(activity);
        this.d = um4Var;
        this.a = new RectF();
        this.b = new lm4(this, (byte) 2);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        um4 um4Var = this.d;
        lg8 lg8Var = um4Var.b;
        long duration = lg8Var.getDuration();
        if (duration > 0 && pqb.k2 != null) {
            float a = bwe.a(lg8Var.k() / duration, 0.0f, 1.0f);
            float O = gl.O(1.5f);
            RectF rectF = this.a;
            rectF.set(O, O, getWidth() - O, getHeight() - O);
            canvas.drawArc(rectF, -90.0f, a * 360.0f, false, pqb.k2);
        }
        lm4 lm4Var = this.b;
        removeCallbacks(lm4Var);
        if (um4Var.N) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - this.c > 500) {
            this.c = elapsedRealtime;
            um4Var.u();
        }
        if (lg8Var.i()) {
            postInvalidateOnAnimation();
        } else {
            postDelayed(lm4Var, 250L);
        }
    }
}
