// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class t69 extends View {
    public final /* synthetic */ u69 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t69(u69 u69Var, Context context) {
        super(context);
        this.a = u69Var;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        u69 u69Var = this.a;
        RectF rectF = u69Var.E;
        Bitmap bitmap = u69Var.H;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawBitmap(u69Var.H, (Rect) null, rectF, u69Var.y);
    }
}
