// default package

import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class urc implements hp5 {
    public final ViewGroup c;
    public final ri5 d;
    public final ViewGroup e;
    public boolean h;
    public final RectF a = new RectF();
    public final PointF b = new PointF();
    public final RectF f = new RectF();

    public urc(ViewGroup viewGroup, ViewGroup viewGroup2, ri5 ri5Var) {
        this.c = viewGroup;
        this.d = ri5Var;
        this.e = viewGroup2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // hp5
    public final void a(sob sobVar, RectF rectF) {
        ViewGroup viewGroup = this.c;
        ViewGroup viewGroup2 = this.e;
        PointF pointF = this.b;
        if (!gtc.b(viewGroup, viewGroup2, pointF)) {
            sobVar.b = true;
            return;
        }
        if (!(viewGroup instanceof hp5) || this.h) {
            sobVar.b = true;
            return;
        }
        sobVar.c(pointF.x);
        sobVar.c(pointF.y);
        RectF rectF2 = this.f;
        rectF2.set(rectF);
        rectF.offset(-pointF.x, -pointF.y);
        ((hp5) viewGroup).a(sobVar, rectF);
        rectF.set(rectF2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // hp5
    public final void e(Canvas canvas, RectF rectF) {
        long uptimeMillis = SystemClock.uptimeMillis();
        ViewGroup viewGroup = this.c;
        ViewGroup viewGroup2 = this.e;
        PointF pointF = this.b;
        if (gtc.b(viewGroup, viewGroup2, pointF)) {
            canvas.save();
            canvas.clipRect(rectF);
            canvas.translate(pointF.x, pointF.y);
            if (!(viewGroup instanceof hp5) || this.h) {
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    View childAt = viewGroup.getChildAt(i);
                    RectF rectF2 = this.a;
                    if (gtc.c(childAt, viewGroup2, rectF2) && rectF2.intersect(rectF)) {
                        ri5 ri5Var = this.d;
                        byte b = ri5Var.a;
                        Object obj = ri5Var.b;
                        switch (b) {
                            case 0:
                                ((dg9) obj).drawChild(canvas, childAt, uptimeMillis);
                                break;
                            case 1:
                                ProfileActivity profileActivity = (ProfileActivity) obj;
                                RectF rectF3 = ProfileActivity.s7;
                                if (childAt != profileActivity.O) {
                                    profileActivity.a.drawChild(canvas, childAt, uptimeMillis);
                                    break;
                                } else {
                                    break;
                                }
                            default:
                                ((m9c) obj).drawChild(canvas, childAt, uptimeMillis);
                                break;
                        }
                    }
                }
            } else {
                RectF rectF4 = this.f;
                rectF4.set(rectF);
                rectF.offset(-pointF.x, -pointF.y);
                ((hp5) viewGroup).e(canvas, rectF);
                rectF.set(rectF4);
            }
            canvas.restore();
        }
    }
}
