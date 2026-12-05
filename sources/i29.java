// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class i29 extends View {
    public final /* synthetic */ j29 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i29(j29 j29Var, Context context) {
        super(context);
        this.a = j29Var;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        j29 j29Var = this.a;
        RectF rectF = j29Var.E;
        Bitmap bitmap = j29Var.H;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawBitmap(j29Var.H, (Rect) null, rectF, j29Var.y);
    }
}
