// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class r29 extends View {
    public final /* synthetic */ s29 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r29(s29 s29Var, Context context) {
        super(context);
        this.a = s29Var;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        s29 s29Var = this.a;
        RectF rectF = s29Var.E;
        Bitmap bitmap = s29Var.H;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawBitmap(s29Var.H, (Rect) null, rectF, s29Var.y);
    }
}
