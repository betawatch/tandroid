// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ha2 extends tnb {
    public final /* synthetic */ byte a0 = 0;

    public ha2(lu8 lu8Var, Context context, wqb wqbVar) {
        super(18, wqbVar, context, false, false);
    }

    @Override // tnb
    public final int e(int i) {
        switch (this.a0) {
            case 1:
                RectF rectF = ProfileActivity.e7;
                break;
        }
        return i;
    }

    @Override // tnb, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a0) {
            case 0:
                canvas.drawLine(nd6.a0 ? 0.0f : hm.L(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (nd6.a0 ? hm.L(20.0f) : 0), getMeasuredHeight() - 1, brb.j0);
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    public /* synthetic */ ha2(Context context) {
        super(context);
    }
}
