// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class r39 extends View {
    public final /* synthetic */ s39 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r39(s39 s39Var, Context context) {
        super(context);
        this.a = s39Var;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        s39 s39Var = this.a;
        RectF rectF = s39Var.E;
        Bitmap bitmap = s39Var.H;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawBitmap(s39Var.H, (Rect) null, rectF, s39Var.y);
    }
}
