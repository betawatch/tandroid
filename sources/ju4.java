// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class ju4 extends View {
    public final RectF a;
    private final Path b;
    public final ap4 c;
    public long d;
    public final /* synthetic */ lu4 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ju4(lu4 lu4Var, Activity activity) {
        super(activity);
        this.e = lu4Var;
        this.a = new RectF();
        this.b = new Path();
        this.c = new ap4(this, (byte) 8);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        ku4 ku4Var;
        lu4 lu4Var = this.e;
        boolean z = lu4Var.e;
        eu8 eu8Var = lu4Var.b;
        long duration = eu8Var.getDuration();
        if (duration > 0 && fqd.e2 != null) {
            float a = lzg.a(eu8Var.j() / duration, 0.0f, 1.0f);
            float O = an.O(1.5f);
            h5a r0 = z ? eu8Var.r0() : null;
            if (r0 != null) {
                r0.h(0.0f, 0.0f, getWidth(), O, a, this.b);
                canvas.drawPath(this.b, fqd.e2);
            } else {
                RectF rectF = this.a;
                rectF.set(O, O, getWidth() - O, getHeight() - O);
                canvas.drawArc(rectF, -90.0f, a * 360.0f, false, fqd.e2);
            }
        }
        if (z && eu8Var.H() && (ku4Var = lu4Var.k) != null) {
            ku4Var.invalidate();
        }
        ap4 ap4Var = this.c;
        removeCallbacks(ap4Var);
        if (lu4Var.O) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - this.d > 500) {
            this.d = elapsedRealtime;
            lu4Var.u();
        }
        if (eu8Var.g()) {
            postInvalidateOnAnimation();
        } else {
            postDelayed(ap4Var, 250L);
        }
    }
}
