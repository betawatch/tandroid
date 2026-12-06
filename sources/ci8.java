// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ci8 extends loc {
    private final Path h0;
    public final an0 i0;
    public final /* synthetic */ PhotoViewer j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ci8(Context context, PhotoViewer photoViewer) {
        super(context);
        this.j0 = photoViewer;
        this.h0 = new Path();
        this.i0 = new an0(photoViewer.c0, this, 0, false);
    }

    @Override // loc
    public final void b(Canvas canvas, RectF rectF) {
        canvas.save();
        canvas.clipRect(rectF);
        float f = -getX();
        PhotoViewer photoViewer = this.j0;
        canvas.translate(f - photoViewer.X7.getX(), (-getY()) - photoViewer.X7.getY());
        photoViewer.Q(canvas, this.i0, -14803426, 855638016, false, true, false);
        canvas.restore();
    }

    @Override // android.view.View
    public final void invalidate() {
        byte b;
        if (fma.Y && ((b = this.j0.m4) == 1 || b == 2 || b == 3)) {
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
