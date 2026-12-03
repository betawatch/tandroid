// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class b19 extends View {
    public final /* synthetic */ c19 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b19(c19 c19Var, Context context) {
        super(context);
        this.a = c19Var;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        c19 c19Var = this.a;
        RectF rectF = c19Var.E;
        Bitmap bitmap = c19Var.H;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawBitmap(c19Var.H, (Rect) null, rectF, c19Var.y);
    }
}
