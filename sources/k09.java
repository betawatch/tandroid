// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class k09 extends View {
    public final /* synthetic */ l09 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k09(l09 l09Var, Context context) {
        super(context);
        this.a = l09Var;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        l09 l09Var = this.a;
        RectF rectF = l09Var.E;
        Bitmap bitmap = l09Var.H;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawBitmap(l09Var.H, (Rect) null, rectF, l09Var.y);
    }
}
