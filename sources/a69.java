// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class a69 extends View {
    public final /* synthetic */ b69 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a69(b69 b69Var, Context context) {
        super(context);
        this.a = b69Var;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        b69 b69Var = this.a;
        RectF rectF = b69Var.H;
        Bitmap bitmap = b69Var.K;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawBitmap(b69Var.K, (Rect) null, rectF, b69Var.y);
    }
}
