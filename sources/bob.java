// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class bob extends ww7 {
    public final /* synthetic */ cob z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bob(cob cobVar, Context context) {
        super(13, null, context);
        this.z0 = cobVar;
    }

    @Override // ww7, android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        int x0 = svb.x0(null, svb.j5, false);
        cob cobVar = this.z0;
        Paint paint = cobVar.e;
        if (x0 != cobVar.a) {
            cobVar.a = x0;
            setTextColor(x0);
        }
        super.onDraw(canvas);
        float M = ul.M(31.0f);
        paint.setColor(svb.x0(null, svb.h7, false));
        canvas.drawLine(ul.M(2.0f), M, getMeasuredWidth() - ul.M(2.0f), M, paint);
        float measuredHeight = getMeasuredHeight() - ul.M(31.0f);
        canvas.drawLine(ul.M(2.0f), measuredHeight, getMeasuredWidth() - ul.M(2.0f), measuredHeight, paint);
    }
}
