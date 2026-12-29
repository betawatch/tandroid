// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class nq4 extends View {
    public final RectF a;
    private final Path b;
    public final al4 c;
    public long d;
    public final /* synthetic */ pq4 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nq4(pq4 pq4Var, Activity activity) {
        super(activity);
        this.e = pq4Var;
        this.a = new RectF();
        this.b = new Path();
        this.c = new al4(this, (byte) 10);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        oq4 oq4Var;
        pq4 pq4Var = this.e;
        boolean z = pq4Var.e;
        mo8 mo8Var = pq4Var.b;
        long duration = mo8Var.getDuration();
        if (duration > 0 && yle.e2 != null) {
            float a = mvh.a(mo8Var.k() / duration, 0.0f, 1.0f);
            float O = nm.O(1.5f);
            sy9 b0 = z ? mo8Var.b0() : null;
            if (b0 != null) {
                b0.h(0.0f, 0.0f, getWidth(), O, a, this.b);
                canvas.drawPath(this.b, yle.e2);
            } else {
                RectF rectF = this.a;
                rectF.set(O, O, getWidth() - O, getHeight() - O);
                canvas.drawArc(rectF, -90.0f, a * 360.0f, false, yle.e2);
            }
        }
        if (z && mo8Var.E() && (oq4Var = pq4Var.k) != null) {
            oq4Var.invalidate();
        }
        al4 al4Var = this.c;
        removeCallbacks(al4Var);
        if (pq4Var.O) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - this.d > 500) {
            this.d = elapsedRealtime;
            pq4Var.u();
        }
        if (mo8Var.g()) {
            postInvalidateOnAnimation();
        } else {
            postDelayed(al4Var, 250L);
        }
    }
}
