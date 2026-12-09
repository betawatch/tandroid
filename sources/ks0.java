// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ks0 extends bo4 {
    public final Paint V;
    public final /* synthetic */ os0 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ks0(os0 os0Var, Context context) {
        super(context, null);
        this.W = os0Var;
        this.V = new Paint();
    }

    @Override // bo4
    public final int getColumnsCount() {
        return this.W.d;
    }

    @Override // bo4
    public final int getViewType() {
        setIsSingleCell(false);
        return 27;
    }

    @Override // bo4, android.view.View
    public final void onDraw(Canvas canvas) {
        int w0 = nwb.w0(nwb.d6, this.W.a0.c);
        Paint paint = this.V;
        paint.setColor(w0);
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint);
        super.onDraw(canvas);
    }
}
