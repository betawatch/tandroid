// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class as0 extends vn4 {
    public final Paint V;
    public final /* synthetic */ es0 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public as0(es0 es0Var, Context context) {
        super(context, null);
        this.W = es0Var;
        this.V = new Paint();
    }

    @Override // vn4
    public final int getColumnsCount() {
        return this.W.d;
    }

    @Override // vn4
    public final int getViewType() {
        setIsSingleCell(false);
        return 27;
    }

    @Override // vn4, android.view.View
    public final void onDraw(Canvas canvas) {
        int v0 = lvb.v0(lvb.d6, this.W.a0.c);
        Paint paint = this.V;
        paint.setColor(v0);
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint);
        super.onDraw(canvas);
    }
}
