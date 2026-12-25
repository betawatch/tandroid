// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class jc9 extends View {
    public final /* synthetic */ kc9 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jc9(kc9 kc9Var, Context context) {
        super(context);
        this.a = kc9Var;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        kc9 kc9Var = this.a;
        RectF rectF = kc9Var.H;
        Bitmap bitmap = kc9Var.K;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawBitmap(kc9Var.K, (Rect) null, rectF, kc9Var.y);
    }
}
