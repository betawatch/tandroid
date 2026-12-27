// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class ri1 extends c5b {
    public final /* synthetic */ ti1 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ri1(ti1 ti1Var, Context context) {
        super(context, null);
        this.a0 = ti1Var;
    }

    public final void R(Canvas canvas, RectF rectF) {
        boolean z;
        long uptimeMillis = SystemClock.uptimeMillis();
        ti1 ti1Var = this.a0;
        if (ti1Var.w.f1()) {
            canvas.save();
            canvas.clipRect(rectF);
            drawChild(canvas, ti1Var.w, uptimeMillis);
            canvas.restore();
            return;
        }
        canvas.save();
        canvas.clipRect(rectF);
        canvas.translate(0.0f, ti1Var.w.getY());
        ti1Var.w.getClass();
        int i = 0;
        while (true) {
            int childCount = ti1Var.w.getChildCount();
            cw cwVar = ti1Var.w;
            if (i >= childCount) {
                cwVar.getClass();
                canvas.restore();
                return;
            }
            View childAt = cwVar.getChildAt(i);
            RectF rectF2 = ti1Var.T0;
            if (rectF == null || ti1Var.w == null || childAt == null) {
                z = false;
            } else {
                rectF2.set(childAt.getX(), ti1Var.w.getY() + childAt.getY(), childAt.getX() + childAt.getWidth(), ti1Var.w.getY() + childAt.getY() + childAt.getHeight());
                z = !rectF2.intersect(rectF);
            }
            if (!z) {
                if (childAt instanceof vf2) {
                    canvas.save();
                    canvas.translate(childAt.getX(), childAt.getY());
                    vf2 vf2Var = (vf2) childAt;
                    if (vf2Var.M0()) {
                        canvas.save();
                        canvas.translate(0.0f, vf2Var.c0);
                        vf2Var.N0(canvas, true, false);
                        canvas.restore();
                    }
                    canvas.restore();
                    ti1Var.w.drawChild(canvas, childAt, uptimeMillis);
                    if (vf2Var.t2()) {
                        canvas.save();
                        canvas.translate(vf2Var.getX(), vf2Var.getY());
                        vf2Var.k1(canvas);
                        canvas.restore();
                    }
                } else {
                    boolean z2 = childAt instanceof yn1;
                    cw cwVar2 = ti1Var.w;
                    if (z2) {
                        cwVar2.drawChild(canvas, childAt, uptimeMillis);
                        canvas.save();
                        canvas.translate(childAt.getX(), childAt.getY());
                        ((yn1) childAt).G(canvas);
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
