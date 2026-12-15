// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class cb2 extends avb {
    public final /* synthetic */ byte b0 = 0;

    public cb2(b19 b19Var, Context context, n09 n09Var) {
        super(18, n09Var, context, false, false);
    }

    @Override // avb
    public final int e(int i) {
        switch (this.b0) {
            case 1:
                RectF rectF = ProfileActivity.s7;
                break;
        }
        return i;
    }

    @Override // avb, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.b0) {
            case 0:
                canvas.drawLine(ki6.a0 ? 0.0f : bm.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ki6.a0 ? bm.M(20.0f) : 0), getMeasuredHeight() - 1, gyb.h0);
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
