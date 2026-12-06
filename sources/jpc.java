// default package

import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class jpc implements hn5 {
    public final ViewGroup c;
    public final qg5 d;
    public final ViewGroup e;
    public boolean h;
    public final RectF a = new RectF();
    public final PointF b = new PointF();
    public final RectF f = new RectF();

    public jpc(ViewGroup viewGroup, ViewGroup viewGroup2, qg5 qg5Var) {
        this.c = viewGroup;
        this.d = qg5Var;
        this.e = viewGroup2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // hn5
    public final void a(imb imbVar, RectF rectF) {
        ViewGroup viewGroup = this.c;
        ViewGroup viewGroup2 = this.e;
        PointF pointF = this.b;
        if (!wqc.b(viewGroup, viewGroup2, pointF)) {
            imbVar.b = true;
            return;
        }
        if (!(viewGroup instanceof hn5) || this.h) {
            imbVar.b = true;
            return;
        }
        imbVar.c(pointF.x);
        imbVar.c(pointF.y);
        RectF rectF2 = this.f;
        rectF2.set(rectF);
        rectF.offset(-pointF.x, -pointF.y);
        ((hn5) viewGroup).a(imbVar, rectF);
        rectF.set(rectF2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // hn5
    public final void f(Canvas canvas, RectF rectF) {
        long uptimeMillis = SystemClock.uptimeMillis();
        ViewGroup viewGroup = this.c;
        ViewGroup viewGroup2 = this.e;
        PointF pointF = this.b;
        if (wqc.b(viewGroup, viewGroup2, pointF)) {
            canvas.save();
            canvas.clipRect(rectF);
            canvas.translate(pointF.x, pointF.y);
            if (!(viewGroup instanceof hn5) || this.h) {
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    View childAt = viewGroup.getChildAt(i);
                    RectF rectF2 = this.a;
                    if (wqc.c(childAt, viewGroup2, rectF2) && rectF2.intersect(rectF)) {
                        qg5 qg5Var = this.d;
                        byte b = qg5Var.a;
                        Object obj = qg5Var.b;
                        switch (b) {
                            case 0:
                                ((ce9) obj).drawChild(canvas, childAt, uptimeMillis);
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
                                ((y6c) obj).drawChild(canvas, childAt, uptimeMillis);
                                break;
                        }
                    }
                }
            } else {
                RectF rectF4 = this.f;
                rectF4.set(rectF);
                rectF.offset(-pointF.x, -pointF.y);
                ((hn5) viewGroup).f(canvas, rectF);
                rectF.set(rectF4);
            }
            canvas.restore();
        }
    }
}
