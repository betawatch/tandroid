// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class gd2 extends c5c {
    public final /* synthetic */ byte e0 = 0;

    public gd2(e99 e99Var, Context context, h8c h8cVar) {
        super(18, h8cVar, context, false, false);
    }

    @Override // c5c
    public final int e(int i) {
        switch (this.e0) {
            case 1:
                RectF rectF = ProfileActivity.o7;
                break;
        }
        return i;
    }

    @Override // c5c, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.e0) {
            case 0:
                canvas.drawLine(xo6.a0 ? 0.0f : cn.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (xo6.a0 ? cn.M(20.0f) : 0), getMeasuredHeight() - 1, l8c.h0);
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    public /* synthetic */ gd2(Context context) {
        super(context);
    }
}
