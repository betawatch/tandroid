// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class c49 extends View {
    public final /* synthetic */ d49 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c49(d49 d49Var, Context context) {
        super(context);
        this.a = d49Var;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        d49 d49Var = this.a;
        RectF rectF = d49Var.E;
        Bitmap bitmap = d49Var.H;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawBitmap(d49Var.H, (Rect) null, rectF, d49Var.y);
    }
}
