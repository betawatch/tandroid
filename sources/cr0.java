// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class cr0 extends ul4 {
    public final Paint V;
    public final /* synthetic */ gr0 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cr0(gr0 gr0Var, Context context) {
        super(context, null);
        this.W = gr0Var;
        this.V = new Paint();
    }

    @Override // ul4
    public final int getColumnsCount() {
        return this.W.d;
    }

    @Override // ul4
    public final int getViewType() {
        setIsSingleCell(false);
        return 27;
    }

    @Override // ul4, android.view.View
    public final void onDraw(Canvas canvas) {
        int v0 = xrb.v0(xrb.d6, this.W.a0.c);
        Paint paint = this.V;
        paint.setColor(v0);
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint);
        super.onDraw(canvas);
    }
}
