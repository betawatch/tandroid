// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class a19 extends View {
    public final /* synthetic */ b19 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a19(b19 b19Var, Context context) {
        super(context);
        this.a = b19Var;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        b19 b19Var = this.a;
        RectF rectF = b19Var.E;
        Bitmap bitmap = b19Var.H;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawBitmap(b19Var.H, (Rect) null, rectF, b19Var.y);
    }
}
