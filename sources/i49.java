// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class i49 extends View {
    public final /* synthetic */ j49 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i49(j49 j49Var, Context context) {
        super(context);
        this.a = j49Var;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        j49 j49Var = this.a;
        RectF rectF = j49Var.H;
        Bitmap bitmap = j49Var.K;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawBitmap(j49Var.K, (Rect) null, rectF, j49Var.y);
    }
}
