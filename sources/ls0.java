// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ls0 extends oo4 {
    public final Paint V;
    public final /* synthetic */ ps0 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ls0(ps0 ps0Var, Context context) {
        super(context, null);
        this.W = ps0Var;
        this.V = new Paint();
    }

    @Override // oo4
    public final int getColumnsCount() {
        return this.W.d;
    }

    @Override // oo4
    public final int getViewType() {
        setIsSingleCell(false);
        return 27;
    }

    @Override // oo4, android.view.View
    public final void onDraw(Canvas canvas) {
        int u0 = vxb.u0(vxb.X5, this.W.a0.c);
        Paint paint = this.V;
        paint.setColor(u0);
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint);
        super.onDraw(canvas);
    }
}
