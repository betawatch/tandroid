// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class ou4 extends View {
    public final RectF a;
    private final Path b;
    public final yo4 c;
    public long d;
    public final /* synthetic */ qu4 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ou4(qu4 qu4Var, Activity activity) {
        super(activity);
        this.e = qu4Var;
        this.a = new RectF();
        this.b = new Path();
        this.c = new yo4(this, (byte) 10);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        pu4 pu4Var;
        qu4 qu4Var = this.e;
        boolean z = qu4Var.e;
        iu8 iu8Var = qu4Var.b;
        long duration = iu8Var.getDuration();
        if (duration > 0 && d7c.e2 != null) {
            float a = igf.a(iu8Var.k() / duration, 0.0f, 1.0f);
            float O = cn.O(1.5f);
            o5a s0 = z ? iu8Var.s0() : null;
            if (s0 != null) {
                s0.h(0.0f, 0.0f, getWidth(), O, a, this.b);
                canvas.drawPath(this.b, d7c.e2);
            } else {
                RectF rectF = this.a;
                rectF.set(O, O, getWidth() - O, getHeight() - O);
                canvas.drawArc(rectF, -90.0f, a * 360.0f, false, d7c.e2);
            }
        }
        if (z && iu8Var.N() && (pu4Var = qu4Var.k) != null) {
            pu4Var.invalidate();
        }
        yo4 yo4Var = this.c;
        removeCallbacks(yo4Var);
        if (qu4Var.O) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - this.d > 500) {
            this.d = elapsedRealtime;
            qu4Var.u();
        }
        if (iu8Var.g()) {
            postInvalidateOnAnimation();
        } else {
            postDelayed(yo4Var, 250L);
        }
    }
}
