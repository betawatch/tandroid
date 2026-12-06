// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class fs0 extends wn4 {
    public final Paint V;
    public final /* synthetic */ js0 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fs0(js0 js0Var, Context context) {
        super(context, null);
        this.W = js0Var;
        this.V = new Paint();
    }

    @Override // wn4
    public final int getColumnsCount() {
        return this.W.d;
    }

    @Override // wn4
    public final int getViewType() {
        setIsSingleCell(false);
        return 27;
    }

    @Override // wn4, android.view.View
    public final void onDraw(Canvas canvas) {
        int w0 = svb.w0(svb.d6, this.W.a0.c);
        Paint paint = this.V;
        paint.setColor(w0);
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint);
        super.onDraw(canvas);
    }
}
