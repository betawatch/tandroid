// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ls0 extends qo4 {
    public final Paint V;
    public final /* synthetic */ ps0 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ls0(ps0 ps0Var, Context context) {
        super(context, null);
        this.W = ps0Var;
        this.V = new Paint();
    }

    @Override // qo4
    public final int getColumnsCount() {
        return this.W.d;
    }

    @Override // qo4
    public final int getViewType() {
        setIsSingleCell(false);
        return 27;
    }

    @Override // qo4, android.view.View
    public final void onDraw(Canvas canvas) {
        int u0 = cyb.u0(cyb.X5, this.W.a0.c);
        Paint paint = this.V;
        paint.setColor(u0);
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint);
        super.onDraw(canvas);
    }
}
