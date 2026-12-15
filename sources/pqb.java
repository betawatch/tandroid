// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class pqb extends py7 {
    public final /* synthetic */ qqb z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pqb(qqb qqbVar, Context context) {
        super(13, null, context);
        this.z0 = qqbVar;
    }

    @Override // py7, android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        int v0 = eyb.v0(null, eyb.d5, false);
        qqb qqbVar = this.z0;
        Paint paint = qqbVar.e;
        if (v0 != qqbVar.a) {
            qqbVar.a = v0;
            setTextColor(v0);
        }
        super.onDraw(canvas);
        float M = bm.M(31.0f);
        paint.setColor(eyb.v0(null, eyb.b7, false));
        canvas.drawLine(bm.M(2.0f), M, getMeasuredWidth() - bm.M(2.0f), M, paint);
        float measuredHeight = getMeasuredHeight() - bm.M(31.0f);
        canvas.drawLine(bm.M(2.0f), measuredHeight, getMeasuredWidth() - bm.M(2.0f), measuredHeight, paint);
    }
}
