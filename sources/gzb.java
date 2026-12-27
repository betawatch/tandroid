// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class gzb extends o58 {
    public final /* synthetic */ hzb C0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gzb(hzb hzbVar, Context context) {
        super(13, null, context);
        this.C0 = hzbVar;
    }

    @Override // o58, android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        int v0 = fqd.v0(null, fqd.d5, false);
        hzb hzbVar = this.C0;
        Paint paint = hzbVar.e;
        if (v0 != hzbVar.a) {
            hzbVar.a = v0;
            setTextColor(v0);
        }
        super.onDraw(canvas);
        float M = an.M(31.0f);
        paint.setColor(fqd.v0(null, fqd.b7, false));
        canvas.drawLine(an.M(2.0f), M, getMeasuredWidth() - an.M(2.0f), M, paint);
        float measuredHeight = getMeasuredHeight() - an.M(31.0f);
        canvas.drawLine(an.M(2.0f), measuredHeight, getMeasuredWidth() - an.M(2.0f), measuredHeight, paint);
    }
}
