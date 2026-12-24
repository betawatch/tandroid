// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class jd9 extends View {
    public final /* synthetic */ kd9 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jd9(kd9 kd9Var, Context context) {
        super(context);
        this.a = kd9Var;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        kd9 kd9Var = this.a;
        RectF rectF = kd9Var.H;
        Bitmap bitmap = kd9Var.K;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawBitmap(kd9Var.K, (Rect) null, rectF, kd9Var.y);
    }
}
