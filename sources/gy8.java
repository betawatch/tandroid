// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class gy8 extends View {
    public final /* synthetic */ hy8 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gy8(hy8 hy8Var, Context context) {
        super(context);
        this.a = hy8Var;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        hy8 hy8Var = this.a;
        RectF rectF = hy8Var.E;
        Bitmap bitmap = hy8Var.H;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawBitmap(hy8Var.H, (Rect) null, rectF, hy8Var.y);
    }
}
