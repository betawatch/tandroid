// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class sa2 extends dsb {
    public final /* synthetic */ byte a0 = 0;

    public sa2(my8 my8Var, Context context, hvb hvbVar) {
        super(18, hvbVar, context, false, false);
    }

    @Override // dsb
    public final int e(int i) {
        switch (this.a0) {
            case 1:
                RectF rectF = ProfileActivity.a7;
                break;
        }
        return i;
    }

    @Override // dsb, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a0) {
            case 0:
                canvas.drawLine(ag6.a0 ? 0.0f : pl.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ag6.a0 ? pl.M(20.0f) : 0), getMeasuredHeight() - 1, lvb.j0);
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
