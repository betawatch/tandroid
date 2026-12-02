// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class og8 extends pmc {
    private final Path h0;
    public final um0 i0;
    public final /* synthetic */ PhotoViewer j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public og8(Context context, PhotoViewer photoViewer) {
        super(context);
        this.j0 = photoViewer;
        this.h0 = new Path();
        this.i0 = new um0(photoViewer.c0, this, 0, false);
    }

    @Override // pmc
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
        if (mka.Y && ((b = this.j0.m4) == 1 || b == 2 || b == 3)) {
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
