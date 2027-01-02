// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class eeb extends gt7 {
    public final /* synthetic */ feb C0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eeb(feb febVar, Context context) {
        super(13, null, context);
        this.C0 = febVar;
    }

    @Override // gt7, android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        int v0 = eve.v0(null, eve.d5, false);
        feb febVar = this.C0;
        Paint paint = febVar.e;
        if (v0 != febVar.a) {
            febVar.a = v0;
            setTextColor(v0);
        }
        super.onDraw(canvas);
        float M = pm.M(31.0f);
        paint.setColor(eve.v0(null, eve.b7, false));
        canvas.drawLine(pm.M(2.0f), M, getMeasuredWidth() - pm.M(2.0f), M, paint);
        float measuredHeight = getMeasuredHeight() - pm.M(31.0f);
        canvas.drawLine(pm.M(2.0f), measuredHeight, getMeasuredWidth() - pm.M(2.0f), measuredHeight, paint);
    }
}
