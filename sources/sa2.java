// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class sa2 extends pqb {
    public final /* synthetic */ byte a0 = 0;

    public sa2(fx8 fx8Var, Context context, rtb rtbVar) {
        super(18, rtbVar, context, false, false);
    }

    @Override // pqb
    public final int e(int i) {
        switch (this.a0) {
            case 1:
                RectF rectF = ProfileActivity.Z6;
                break;
        }
        return i;
    }

    @Override // pqb, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a0) {
            case 0:
                canvas.drawLine(of6.a0 ? 0.0f : ol.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (of6.a0 ? ol.M(20.0f) : 0), getMeasuredHeight() - 1, wtb.j0);
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    public /* synthetic */ sa2(Context context) {
        super(context);
    }
}
