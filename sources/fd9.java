// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class fd9 extends View {
    public final /* synthetic */ gd9 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fd9(gd9 gd9Var, Context context) {
        super(context);
        this.a = gd9Var;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        gd9 gd9Var = this.a;
        RectF rectF = gd9Var.H;
        Bitmap bitmap = gd9Var.K;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawBitmap(gd9Var.K, (Rect) null, rectF, gd9Var.y);
    }
}
