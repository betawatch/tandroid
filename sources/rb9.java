// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class rb9 extends View {
    public final /* synthetic */ sb9 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rb9(sb9 sb9Var, Context context) {
        super(context);
        this.a = sb9Var;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        sb9 sb9Var = this.a;
        RectF rectF = sb9Var.H;
        Bitmap bitmap = sb9Var.K;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawBitmap(sb9Var.K, (Rect) null, rectF, sb9Var.y);
    }
}
