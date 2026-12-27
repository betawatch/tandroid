// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class si1 extends b6b {
    public final /* synthetic */ ui1 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public si1(ui1 ui1Var, Context context) {
        super(context, null);
        this.a0 = ui1Var;
    }

    public final void R(Canvas canvas, RectF rectF) {
        boolean z;
        long uptimeMillis = SystemClock.uptimeMillis();
        ui1 ui1Var = this.a0;
        if (ui1Var.w.f1()) {
            canvas.save();
            canvas.clipRect(rectF);
            drawChild(canvas, ui1Var.w, uptimeMillis);
            canvas.restore();
            return;
        }
        canvas.save();
        canvas.clipRect(rectF);
        canvas.translate(0.0f, ui1Var.w.getY());
        ui1Var.w.getClass();
        int i = 0;
        while (true) {
            int childCount = ui1Var.w.getChildCount();
            cw cwVar = ui1Var.w;
            if (i >= childCount) {
                cwVar.getClass();
                canvas.restore();
                return;
            }
            View childAt = cwVar.getChildAt(i);
            RectF rectF2 = ui1Var.T0;
            if (rectF == null || ui1Var.w == null || childAt == null) {
                z = false;
            } else {
                rectF2.set(childAt.getX(), ui1Var.w.getY() + childAt.getY(), childAt.getX() + childAt.getWidth(), ui1Var.w.getY() + childAt.getY() + childAt.getHeight());
                z = !rectF2.intersect(rectF);
            }
            if (!z) {
                if (childAt instanceof wf2) {
                    canvas.save();
                    canvas.translate(childAt.getX(), childAt.getY());
                    wf2 wf2Var = (wf2) childAt;
                    if (wf2Var.M0()) {
                        canvas.save();
                        canvas.translate(0.0f, wf2Var.c0);
                        wf2Var.N0(canvas, true, false);
                        canvas.restore();
                    }
                    canvas.restore();
                    ui1Var.w.drawChild(canvas, childAt, uptimeMillis);
                    if (wf2Var.t2()) {
                        canvas.save();
                        canvas.translate(wf2Var.getX(), wf2Var.getY());
                        wf2Var.k1(canvas);
                        canvas.restore();
                    }
                } else {
                    boolean z2 = childAt instanceof zn1;
                    cw cwVar2 = ui1Var.w;
                    if (z2) {
                        cwVar2.drawChild(canvas, childAt, uptimeMillis);
                        canvas.save();
                        canvas.translate(childAt.getX(), childAt.getY());
                        ((zn1) childAt).G(canvas);
                        canvas.restore();
                    } else {
                        cwVar2.drawChild(canvas, childAt, uptimeMillis);
                    }
                }
            }
            i++;
        }
    }
}
