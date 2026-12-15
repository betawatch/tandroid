// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ck8 extends wqc {
    private final Path h0;
    public final gn0 i0;
    public final /* synthetic */ PhotoViewer j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ck8(Context context, PhotoViewer photoViewer) {
        super(context);
        this.j0 = photoViewer;
        this.h0 = new Path();
        this.i0 = new gn0(photoViewer.c0, this, 0, false);
    }

    @Override // wqc
    public final void b(Canvas canvas, RectF rectF) {
        canvas.save();
        canvas.clipRect(rectF);
        float f = -getX();
        PhotoViewer photoViewer = this.j0;
        canvas.translate(f - photoViewer.Y7.getX(), (-getY()) - photoViewer.Y7.getY());
        photoViewer.Q(canvas, this.i0, -14803426, 855638016, false, true, false);
        canvas.restore();
    }

    @Override // android.view.View
    public final void invalidate() {
        byte b;
        if (goa.Y && ((b = this.j0.m4) == 1 || b == 2 || b == 3)) {
            return;
        }
        super.invalidate();
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            this.j0.f0.invalidate();
        }
    }
}
