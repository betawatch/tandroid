// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class n0c extends c68 {
    public final /* synthetic */ o0c C0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0c(o0c o0cVar, Context context) {
        super(13, null, context);
        this.C0 = o0cVar;
    }

    @Override // c68, android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        int v0 = ord.v0(null, ord.d5, false);
        o0c o0cVar = this.C0;
        Paint paint = o0cVar.e;
        if (v0 != o0cVar.a) {
            o0cVar.a = v0;
            setTextColor(v0);
        }
        super.onDraw(canvas);
        float M = an.M(31.0f);
        paint.setColor(ord.v0(null, ord.b7, false));
        canvas.drawLine(an.M(2.0f), M, getMeasuredWidth() - an.M(2.0f), M, paint);
        float measuredHeight = getMeasuredHeight() - an.M(31.0f);
        canvas.drawLine(an.M(2.0f), measuredHeight, getMeasuredWidth() - an.M(2.0f), measuredHeight, paint);
    }
}
