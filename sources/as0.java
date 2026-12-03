// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class as0 extends mn4 {
    public final Paint V;
    public final /* synthetic */ es0 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public as0(es0 es0Var, Context context) {
        super(context, null);
        this.W = es0Var;
        this.V = new Paint();
    }

    @Override // mn4
    public final int getColumnsCount() {
        return this.W.d;
    }

    @Override // mn4
    public final int getViewType() {
        setIsSingleCell(false);
        return 27;
    }

    @Override // mn4, android.view.View
    public final void onDraw(Canvas canvas) {
        int v0 = wtb.v0(wtb.d6, this.W.a0.c);
        Paint paint = this.V;
        paint.setColor(v0);
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint);
        super.onDraw(canvas);
    }
}
