// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class fc2 extends b3c {
    public final /* synthetic */ byte e0 = 0;

    public fc2(s79 s79Var, Context context, e79 e79Var) {
        super(18, e79Var, context, false, false);
    }

    @Override // b3c
    public final int e(int i) {
        switch (this.e0) {
            case 1:
                RectF rectF = ProfileActivity.v7;
                break;
        }
        return i;
    }

    @Override // b3c, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.e0) {
            case 0:
                canvas.drawLine(on6.a0 ? 0.0f : cm.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (on6.a0 ? cm.M(20.0f) : 0), getMeasuredHeight() - 1, j6c.h0);
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    public /* synthetic */ fc2(Context context) {
        super(context);
    }
}
