// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class l92 extends pob {
    public final /* synthetic */ byte a0 = 0;

    public l92(lv8 lv8Var, Context context, trb trbVar) {
        super(18, trbVar, context, false, false);
    }

    @Override // pob
    public final int e(int i) {
        switch (this.a0) {
            case 1:
                RectF rectF = ProfileActivity.Z6;
                break;
        }
        return i;
    }

    @Override // pob, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a0) {
            case 0:
                canvas.drawLine(xd6.a0 ? 0.0f : hl.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (xd6.a0 ? hl.M(20.0f) : 0), getMeasuredHeight() - 1, xrb.j0);
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    public /* synthetic */ l92(Context context) {
        super(context);
    }
}
