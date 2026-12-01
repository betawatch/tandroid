// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class nr0 extends rm4 {
    public final Paint V;
    public final /* synthetic */ rr0 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nr0(rr0 rr0Var, Context context) {
        super(context, null);
        this.W = rr0Var;
        this.V = new Paint();
    }

    @Override // rm4
    public final int getColumnsCount() {
        return this.W.d;
    }

    @Override // rm4
    public final int getViewType() {
        setIsSingleCell(false);
        return 27;
    }

    @Override // rm4, android.view.View
    public final void onDraw(Canvas canvas) {
        int v0 = etb.v0(etb.d6, this.W.a0.c);
        Paint paint = this.V;
        paint.setColor(v0);
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint);
        super.onDraw(canvas);
    }
}
