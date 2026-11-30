// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class gz8 extends View {
    public final /* synthetic */ hz8 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gz8(hz8 hz8Var, Context context) {
        super(context);
        this.a = hz8Var;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        hz8 hz8Var = this.a;
        RectF rectF = hz8Var.E;
        Bitmap bitmap = hz8Var.H;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawBitmap(hz8Var.H, (Rect) null, rectF, hz8Var.y);
    }
}
