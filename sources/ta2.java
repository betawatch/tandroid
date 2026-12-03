// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ta2 extends qqb {
    public final /* synthetic */ byte a0 = 0;

    public ta2(gx8 gx8Var, Context context, stb stbVar) {
        super(18, stbVar, context, false, false);
    }

    @Override // qqb
    public final int e(int i) {
        switch (this.a0) {
            case 1:
                RectF rectF = ProfileActivity.a7;
                break;
        }
        return i;
    }

    @Override // qqb, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a0) {
            case 0:
                canvas.drawLine(qf6.a0 ? 0.0f : pl.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (qf6.a0 ? pl.M(20.0f) : 0), getMeasuredHeight() - 1, wtb.j0);
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    public /* synthetic */ ta2(Context context) {
        super(context);
    }
}
