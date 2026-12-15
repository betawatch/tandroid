// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ls0 extends ro4 {
    public final Paint V;
    public final /* synthetic */ ps0 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ls0(ps0 ps0Var, Context context) {
        super(context, null);
        this.W = ps0Var;
        this.V = new Paint();
    }

    @Override // ro4
    public final int getColumnsCount() {
        return this.W.d;
    }

    @Override // ro4
    public final int getViewType() {
        setIsSingleCell(false);
        return 27;
    }

    @Override // ro4, android.view.View
    public final void onDraw(Canvas canvas) {
        int u0 = eyb.u0(eyb.X5, this.W.a0.c);
        Paint paint = this.V;
        paint.setColor(u0);
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint);
        super.onDraw(canvas);
    }
}
