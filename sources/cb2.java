// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class cb2 extends pub {
    public final /* synthetic */ byte b0 = 0;

    public cb2(v09 v09Var, Context context, f09 f09Var) {
        super(18, f09Var, context, false, false);
    }

    @Override // pub
    public final int e(int i) {
        switch (this.b0) {
            case 1:
                RectF rectF = ProfileActivity.s7;
                break;
        }
        return i;
    }

    @Override // pub, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.b0) {
            case 0:
                canvas.drawLine(fi6.a0 ? 0.0f : bm.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (fi6.a0 ? bm.M(20.0f) : 0), getMeasuredHeight() - 1, vxb.h0);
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
