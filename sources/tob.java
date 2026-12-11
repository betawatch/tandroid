// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class tob extends ox7 {
    public final /* synthetic */ uob z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tob(uob uobVar, Context context) {
        super(13, null, context);
        this.z0 = uobVar;
    }

    @Override // ox7, android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        int x0 = jwb.x0(null, jwb.j5, false);
        uob uobVar = this.z0;
        Paint paint = uobVar.e;
        if (x0 != uobVar.a) {
            uobVar.a = x0;
            setTextColor(x0);
        }
        super.onDraw(canvas);
        float M = am.M(31.0f);
        paint.setColor(jwb.x0(null, jwb.h7, false));
        canvas.drawLine(am.M(2.0f), M, getMeasuredWidth() - am.M(2.0f), M, paint);
        float measuredHeight = getMeasuredHeight() - am.M(31.0f);
        canvas.drawLine(am.M(2.0f), measuredHeight, getMeasuredWidth() - am.M(2.0f), measuredHeight, paint);
    }
}
