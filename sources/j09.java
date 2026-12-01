// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class j09 extends View {
    public final /* synthetic */ k09 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j09(k09 k09Var, Context context) {
        super(context);
        this.a = k09Var;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        k09 k09Var = this.a;
        RectF rectF = k09Var.E;
        Bitmap bitmap = k09Var.H;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawBitmap(k09Var.H, (Rect) null, rectF, k09Var.y);
    }
}
