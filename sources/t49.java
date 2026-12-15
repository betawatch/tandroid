// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class t49 extends View {
    public final /* synthetic */ u49 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t49(u49 u49Var, Context context) {
        super(context);
        this.a = u49Var;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        u49 u49Var = this.a;
        RectF rectF = u49Var.E;
        Bitmap bitmap = u49Var.H;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawBitmap(u49Var.H, (Rect) null, rectF, u49Var.y);
    }
}
