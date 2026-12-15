// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class eqb extends ly7 {
    public final /* synthetic */ fqb z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eqb(fqb fqbVar, Context context) {
        super(13, null, context);
        this.z0 = fqbVar;
    }

    @Override // ly7, android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        int v0 = vxb.v0(null, vxb.d5, false);
        fqb fqbVar = this.z0;
        Paint paint = fqbVar.e;
        if (v0 != fqbVar.a) {
            fqbVar.a = v0;
            setTextColor(v0);
        }
        super.onDraw(canvas);
        float M = bm.M(31.0f);
        paint.setColor(vxb.v0(null, vxb.b7, false));
        canvas.drawLine(bm.M(2.0f), M, getMeasuredWidth() - bm.M(2.0f), M, paint);
        float measuredHeight = getMeasuredHeight() - bm.M(31.0f);
        canvas.drawLine(bm.M(2.0f), measuredHeight, getMeasuredWidth() - bm.M(2.0f), measuredHeight, paint);
    }
}
