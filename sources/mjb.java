// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class mjb extends vv7 {
    public final /* synthetic */ njb C0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mjb(njb njbVar, Context context) {
        super(13, null, context);
        this.C0 = njbVar;
    }

    @Override // vv7, android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        int v0 = ave.v0(null, ave.d5, false);
        njb njbVar = this.C0;
        Paint paint = njbVar.e;
        if (v0 != njbVar.a) {
            njbVar.a = v0;
            setTextColor(v0);
        }
        super.onDraw(canvas);
        float M = pm.M(31.0f);
        paint.setColor(ave.v0(null, ave.b7, false));
        canvas.drawLine(pm.M(2.0f), M, getMeasuredWidth() - pm.M(2.0f), M, paint);
        float measuredHeight = getMeasuredHeight() - pm.M(31.0f);
        canvas.drawLine(pm.M(2.0f), measuredHeight, getMeasuredWidth() - pm.M(2.0f), measuredHeight, paint);
    }
}
