// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class bo4 extends View {
    public final RectF a;
    private final Path b;
    public final lj4 c;
    public long d;
    public final /* synthetic */ do4 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bo4(do4 do4Var, Activity activity) {
        super(activity);
        this.e = do4Var;
        this.a = new RectF();
        this.b = new Path();
        this.c = new lj4(this, (byte) 7);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        co4 co4Var;
        do4 do4Var = this.e;
        boolean z = do4Var.e;
        sj8 sj8Var = do4Var.b;
        long duration = sj8Var.getDuration();
        if (duration > 0 && ave.e2 != null) {
            float a = o3i.a(sj8Var.k() / duration, 0.0f, 1.0f);
            float O = pm.O(1.5f);
            ts9 p0 = z ? sj8Var.p0() : null;
            if (p0 != null) {
                p0.h(0.0f, 0.0f, getWidth(), O, a, this.b);
                canvas.drawPath(this.b, ave.e2);
            } else {
                RectF rectF = this.a;
                rectF.set(O, O, getWidth() - O, getHeight() - O);
                canvas.drawArc(rectF, -90.0f, a * 360.0f, false, ave.e2);
            }
        }
        if (z && sj8Var.M() && (co4Var = do4Var.k) != null) {
            co4Var.invalidate();
        }
        lj4 lj4Var = this.c;
        removeCallbacks(lj4Var);
        if (do4Var.O) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - this.d > 500) {
            this.d = elapsedRealtime;
            do4Var.u();
        }
        if (sj8Var.g()) {
            postInvalidateOnAnimation();
        } else {
            postDelayed(lj4Var, 250L);
        }
    }
}
