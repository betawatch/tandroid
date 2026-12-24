package org.telegram.ui;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.Crop.CropAreaView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class d0 extends View {
    public ImageReceiver a;
    public ImageReceiver b;
    public View c;
    public si8 d;
    Path e;
    public Drawable f;

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int measuredWidth = getMeasuredWidth() >> 1;
        int measuredHeight = getMeasuredHeight() - bm.M(30.0f);
        int M = measuredWidth - bm.M(46.0f);
        int M2 = bm.M(46.0f) + measuredWidth;
        ImageReceiver imageReceiver = this.a;
        imageReceiver.g0(M - bm.M(30.0f), measuredHeight - bm.M(30.0f), bm.M(60.0f), bm.M(60.0f));
        this.b.g0(M2 - bm.M(30.0f), measuredHeight - bm.M(30.0f), bm.M(60.0f), bm.M(60.0f));
        Drawable drawable = this.f;
        drawable.setBounds(xr1.A(2, measuredWidth, drawable), xr1.z(2, measuredHeight, drawable), xr1.x(2, measuredWidth, drawable), xr1.m(2, measuredHeight, drawable));
        drawable.draw(canvas);
        this.e.reset();
        this.e.addCircle(M2, measuredHeight, bm.M(30.0f), Path.Direction.CW);
        imageReceiver.g(canvas);
        if (this.c != null) {
            float M3 = bm.M(60.0f);
            CropAreaView cropAreaView = this.d.b.a;
            float f = M3 / cropAreaView.a;
            float top = (0.0f - this.d.getTop()) - cropAreaView.c;
            float left = (0.0f - this.d.getLeft()) - cropAreaView.b;
            canvas.save();
            canvas.clipPath(this.e);
            canvas.scale(f, f, 0.0f, 0.0f);
            canvas.translate(left, top);
            canvas.translate((M2 - bm.M(30.0f)) / f, (measuredHeight - bm.M(30.0f)) / f);
            PhotoViewer.s0().g4 = true;
            this.c.draw(canvas);
            PhotoViewer.s0().g4 = false;
            canvas.restore();
        }
        super.draw(canvas);
        this.c.invalidate();
        invalidate();
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.H();
        this.b.H();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.J();
        this.b.J();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        this.a.o0(bm.M(30.0f));
        this.b.o0(bm.M(30.0f));
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(86.0f), TLObject.FLAG_30));
    }
}
