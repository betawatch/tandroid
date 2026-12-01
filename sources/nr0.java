// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class nr0 extends sm4 {
    public final Paint V;
    public final /* synthetic */ rr0 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nr0(rr0 rr0Var, Context context) {
        super(context, null);
        this.W = rr0Var;
        this.V = new Paint();
    }

    @Override // sm4
    public final int getColumnsCount() {
        return this.W.d;
    }

    @Override // sm4
    public final int getViewType() {
        setIsSingleCell(false);
        return 27;
    }

    @Override // sm4, android.view.View
    public final void onDraw(Canvas canvas) {
        int v0 = ctb.v0(ctb.d6, this.W.a0.c);
        Paint paint = this.V;
        paint.setColor(v0);
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint);
        super.onDraw(canvas);
    }
}
