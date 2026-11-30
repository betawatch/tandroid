// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class k92 extends hnb {
    public final /* synthetic */ byte a0 = 0;

    public k92(cu8 cu8Var, Context context, kqb kqbVar) {
        super(18, kqbVar, context, false, false);
    }

    @Override // hnb
    public final int e(int i) {
        switch (this.a0) {
            case 1:
                RectF rectF = ProfileActivity.Z6;
                break;
        }
        return i;
    }

    @Override // hnb, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a0) {
            case 0:
                canvas.drawLine(sc6.a0 ? 0.0f : gl.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (sc6.a0 ? gl.M(20.0f) : 0), getMeasuredHeight() - 1, pqb.j0);
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    public /* synthetic */ k92(Context context) {
        super(context);
    }
}
