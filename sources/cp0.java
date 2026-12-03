// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class cp0 extends View {
    public final /* synthetic */ byte a = 0;
    public final sj2 b;

    public cp0(Activity activity) {
        super(activity);
        this.b = new sj2(ol.M(30.0f), ol.M(3.0f), wtb.w0(null, wtb.m5, false));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        sj2 sj2Var = this.b;
        switch (b) {
            case 0:
                sj2Var.setBounds(0, 0, getWidth(), getHeight());
                sj2Var.b(wtb.w0(null, wtb.m5, false));
                sj2Var.setAlpha(ds7.d4);
                sj2Var.draw(canvas);
                invalidate();
                super.onDraw(canvas);
                break;
            default:
                int M = ol.M(1.0f);
                sj2Var.setBounds(M, M, (getWidth() - M) - M, (getHeight() - M) - M);
                sj2Var.draw(canvas);
                invalidate();
                break;
        }
    }

    public cp0(Context context) {
        super(context);
        this.b = new sj2(ol.M(36.0f), ol.M(2.0f), -13522392);
    }
}
