// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class fa2 extends xpb {
    public final /* synthetic */ byte a0 = 0;

    public fa2(pw8 pw8Var, Context context, atb atbVar) {
        super(18, atbVar, context, false, false);
    }

    @Override // xpb
    public final int e(int i) {
        switch (this.a0) {
            case 1:
                RectF rectF = ProfileActivity.Z6;
                break;
        }
        return i;
    }

    @Override // xpb, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a0) {
            case 0:
                canvas.drawLine(ue6.a0 ? 0.0f : gl.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ue6.a0 ? gl.M(20.0f) : 0), getMeasuredHeight() - 1, etb.j0);
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    public /* synthetic */ fa2(Context context) {
        super(context);
    }
}
