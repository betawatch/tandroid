// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class tnb extends pw7 {
    public final /* synthetic */ unb z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tnb(unb unbVar, Context context) {
        super(13, null, context);
        this.z0 = unbVar;
    }

    @Override // pw7, android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        int w0 = lvb.w0(null, lvb.j5, false);
        unb unbVar = this.z0;
        Paint paint = unbVar.e;
        if (w0 != unbVar.a) {
            unbVar.a = w0;
            setTextColor(w0);
        }
        super.onDraw(canvas);
        float M = pl.M(31.0f);
        paint.setColor(lvb.w0(null, lvb.h7, false));
        canvas.drawLine(pl.M(2.0f), M, getMeasuredWidth() - pl.M(2.0f), M, paint);
        float measuredHeight = getMeasuredHeight() - pl.M(31.0f);
        canvas.drawLine(pl.M(2.0f), measuredHeight, getMeasuredWidth() - pl.M(2.0f), measuredHeight, paint);
    }
}
