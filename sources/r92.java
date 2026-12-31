// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class r92 extends rre {
    public final /* synthetic */ byte e0 = 0;

    public r92(ww8 ww8Var, Context context, wue wueVar) {
        super(18, wueVar, context, false, false);
    }

    @Override // rre
    public final int e(int i) {
        switch (this.e0) {
            case 1:
                RectF rectF = ProfileActivity.o7;
                break;
        }
        return i;
    }

    @Override // rre, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.e0) {
            case 0:
                canvas.drawLine(rf6.a0 ? 0.0f : pm.M(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (rf6.a0 ? pm.M(20.0f) : 0), getMeasuredHeight() - 1, ave.h0);
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    public /* synthetic */ r92(Context context) {
        super(context);
    }
}
