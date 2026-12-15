// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class cb2 extends yub {
    public final /* synthetic */ byte b0 = 0;

    public cb2(z09 z09Var, Context context, l09 l09Var) {
        super(18, l09Var, context, false, false);
    }

    @Override // yub
    public final int e(int i) {
        switch (this.b0) {
            case 1:
                RectF rectF = ProfileActivity.s7;
                break;
        }
        return i;
    }

    @Override // yub, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.b0) {
            case 0:
                canvas.drawLine(ii6.a0 ? 0.0f : bm.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ii6.a0 ? bm.M(20.0f) : 0), getMeasuredHeight() - 1, eyb.h0);
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    public /* synthetic */ cb2(Context context) {
        super(context);
    }
}
