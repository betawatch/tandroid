// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class c49 extends pub {
    public final r9b b0;
    public final int c0;
    public final dl8 d0;

    public c49(Context context, int i, f09 f09Var) {
        super(context, f09Var);
        this.b0 = new r9b(1, 15);
        this.d0 = new dl8(this, (byte) 28);
        this.c0 = i == 1 ? vxb.Ok : vxb.vk;
    }

    @Override // pub, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean e = we6.e(131072);
        dl8 dl8Var = this.d0;
        if (e) {
            r9b r9bVar = this.b0;
            r9bVar.d();
            r9bVar.a(canvas, vxb.v0(null, this.c0, false));
            tj2.d().a(15, dl8Var);
        } else {
            tj2.d().g(dl8Var);
        }
        super.dispatchDraw(canvas);
    }

    @Override // pub, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        tj2.d().g(this.d0);
    }

    @Override // pub, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        db9 db9Var = this.e;
        float width = (db9Var.getWidth() / 2.0f) + db9Var.getX();
        float height = ((db9Var.getHeight() / 2.0f) + (db9Var.getY() + db9Var.getPaddingTop())) - bm.M(3.0f);
        RectF rectF = bm.P;
        rectF.set(width - bm.M(16.0f), height - bm.M(16.0f), width + bm.M(16.0f), height + bm.M(16.0f));
        this.b0.g(rectF);
    }
}
