// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class hs0 extends po4 {
    public final Paint V;
    public final /* synthetic */ ls0 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hs0(ls0 ls0Var, Context context) {
        super(context, null);
        this.W = ls0Var;
        this.V = new Paint();
    }

    @Override // po4
    public final int getColumnsCount() {
        return this.W.b;
    }

    @Override // po4
    public final int getViewType() {
        setIsSingleCell(false);
        return 27;
    }

    @Override // po4, android.view.View
    public final void onDraw(Canvas canvas) {
        int u0 = p0c.u0(p0c.X5, this.W.G.c);
        Paint paint = this.V;
        paint.setColor(u0);
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint);
        super.onDraw(canvas);
    }
}
