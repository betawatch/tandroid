// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ut0 extends it4 {
    public final Paint b0;
    public final /* synthetic */ yt0 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ut0(yt0 yt0Var, Context context) {
        super(context, null);
        this.c0 = yt0Var;
        this.b0 = new Paint();
    }

    @Override // it4
    public final int getColumnsCount() {
        return this.c0.b;
    }

    @Override // it4
    public final int getViewType() {
        setIsSingleCell(false);
        return 27;
    }

    @Override // it4, android.view.View
    public final void onDraw(Canvas canvas) {
        int u0 = ord.u0(ord.X5, this.c0.J.c);
        Paint paint = this.b0;
        paint.setColor(u0);
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint);
        super.onDraw(canvas);
    }
}
