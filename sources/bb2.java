// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class bb2 extends gxb {
    public final /* synthetic */ byte b0 = 0;

    public bb2(n29 n29Var, Context context, k0c k0cVar) {
        super(18, k0cVar, context, false, false);
    }

    @Override // gxb
    public final int e(int i) {
        switch (this.b0) {
            case 1:
                RectF rectF = ProfileActivity.g7;
                break;
        }
        return i;
    }

    @Override // gxb, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.b0) {
            case 0:
                canvas.drawLine(wi6.a0 ? 0.0f : bm.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (wi6.a0 ? bm.M(20.0f) : 0), getMeasuredHeight() - 1, p0c.h0);
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    public /* synthetic */ bb2(Context context) {
        super(context);
    }
}
