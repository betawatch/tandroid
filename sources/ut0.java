// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ut0 extends ht4 {
    public final Paint b0;
    public final /* synthetic */ yt0 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ut0(yt0 yt0Var, Context context) {
        super(context, null);
        this.c0 = yt0Var;
        this.b0 = new Paint();
    }

    @Override // ht4
    public final int getColumnsCount() {
        return this.c0.b;
    }

    @Override // ht4
    public final int getViewType() {
        setIsSingleCell(false);
        return 27;
    }

    @Override // ht4, android.view.View
    public final void onDraw(Canvas canvas) {
        int u0 = fqd.u0(fqd.X5, this.c0.J.c);
        Paint paint = this.b0;
        paint.setColor(u0);
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint);
        super.onDraw(canvas);
    }
}
