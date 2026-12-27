// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class fc9 extends View {
    public final /* synthetic */ gc9 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fc9(gc9 gc9Var, Context context) {
        super(context);
        this.a = gc9Var;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        gc9 gc9Var = this.a;
        RectF rectF = gc9Var.H;
        Bitmap bitmap = gc9Var.K;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawBitmap(gc9Var.K, (Rect) null, rectF, gc9Var.y);
    }
}
