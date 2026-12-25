// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class fd2 extends w3c {
    public final /* synthetic */ byte e0 = 0;

    public fd2(h89 h89Var, Context context, z6c z6cVar) {
        super(18, z6cVar, context, false, false);
    }

    @Override // w3c
    public final int e(int i) {
        switch (this.e0) {
            case 1:
                RectF rectF = ProfileActivity.o7;
                break;
        }
        return i;
    }

    @Override // w3c, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.e0) {
            case 0:
                canvas.drawLine(uo6.a0 ? 0.0f : cn.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (uo6.a0 ? cn.M(20.0f) : 0), getMeasuredHeight() - 1, d7c.h0);
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    public /* synthetic */ fd2(Context context) {
        super(context);
    }
}
