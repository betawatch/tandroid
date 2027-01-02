// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class hm4 extends View {
    public final RectF a;
    private final Path b;
    public final sh4 c;
    public long d;
    public final /* synthetic */ jm4 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hm4(jm4 jm4Var, Activity activity) {
        super(activity);
        this.e = jm4Var;
        this.a = new RectF();
        this.b = new Path();
        this.c = new sh4(this, (byte) 7);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        im4 im4Var;
        jm4 jm4Var = this.e;
        boolean z = jm4Var.e;
        yg8 yg8Var = jm4Var.b;
        long duration = yg8Var.getDuration();
        if (duration > 0 && eve.e2 != null) {
            float a = s3i.a(yg8Var.l() / duration, 0.0f, 1.0f);
            float O = pm.O(1.5f);
            ko9 g0 = z ? yg8Var.g0() : null;
            if (g0 != null) {
                g0.h(0.0f, 0.0f, getWidth(), O, a, this.b);
                canvas.drawPath(this.b, eve.e2);
            } else {
                RectF rectF = this.a;
                rectF.set(O, O, getWidth() - O, getHeight() - O);
                canvas.drawArc(rectF, -90.0f, a * 360.0f, false, eve.e2);
            }
        }
        if (z && yg8Var.F() && (im4Var = jm4Var.k) != null) {
            im4Var.invalidate();
        }
        sh4 sh4Var = this.c;
        removeCallbacks(sh4Var);
        if (jm4Var.O) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - this.d > 500) {
            this.d = elapsedRealtime;
            jm4Var.u();
        }
        if (yg8Var.j()) {
            postInvalidateOnAnimation();
        } else {
            postDelayed(sh4Var, 250L);
        }
    }
}
