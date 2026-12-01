// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public abstract class ig1 extends wra {
    public final /* synthetic */ kg1 m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ig1(kg1 kg1Var, Context context) {
        super(context, null);
        this.m0 = kg1Var;
    }

    public final void X(Canvas canvas, RectF rectF) {
        boolean z;
        long uptimeMillis = SystemClock.uptimeMillis();
        kg1 kg1Var = this.m0;
        if (kg1Var.w.d1()) {
            canvas.save();
            canvas.clipRect(rectF);
            drawChild(canvas, kg1Var.w, uptimeMillis);
            canvas.restore();
            return;
        }
        canvas.save();
        canvas.clipRect(rectF);
        canvas.translate(0.0f, kg1Var.w.getY());
        kg1Var.w.getClass();
        int i = 0;
        while (true) {
            int childCount = kg1Var.w.getChildCount();
            eu euVar = kg1Var.w;
            if (i >= childCount) {
                euVar.getClass();
                canvas.restore();
                return;
            }
            View childAt = euVar.getChildAt(i);
            RectF rectF2 = kg1Var.Q0;
            if (rectF == null || kg1Var.w == null || childAt == null) {
                z = false;
            } else {
                rectF2.set(childAt.getX(), kg1Var.w.getY() + childAt.getY(), childAt.getX() + childAt.getWidth(), kg1Var.w.getY() + childAt.getY() + childAt.getHeight());
                z = !rectF2.intersect(rectF);
            }
            if (!z) {
                if (childAt instanceof yc2) {
                    canvas.save();
                    canvas.translate(childAt.getX(), childAt.getY());
                    yc2 yc2Var = (yc2) childAt;
                    if (yc2Var.L0()) {
                        canvas.save();
                        canvas.translate(0.0f, yc2Var.W);
                        yc2Var.M0(canvas, true, false);
                        canvas.restore();
                    }
                    canvas.restore();
                    kg1Var.w.drawChild(canvas, childAt, uptimeMillis);
                    if (yc2Var.l2()) {
                        canvas.save();
                        canvas.translate(yc2Var.getX(), yc2Var.getY());
                        yc2Var.i1(canvas);
                        canvas.restore();
                    }
                } else {
                    boolean z2 = childAt instanceof rl1;
                    eu euVar2 = kg1Var.w;
                    if (z2) {
                        euVar2.drawChild(canvas, childAt, uptimeMillis);
                        canvas.save();
                        canvas.translate(childAt.getX(), childAt.getY());
                        ((rl1) childAt).I(canvas);
                        canvas.restore();
                    } else {
                        euVar2.drawChild(canvas, childAt, uptimeMillis);
                    }
                }
            }
            i++;
        }
    }
}
