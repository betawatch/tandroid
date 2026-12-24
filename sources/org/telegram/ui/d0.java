package org.telegram.ui;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.Crop.CropAreaView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class d0 extends View {
    public ImageReceiver a;
    public ImageReceiver b;
    public View c;
    public fp8 d;
    Path e;
    public Drawable f;

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int measuredWidth = getMeasuredWidth() >> 1;
        int measuredHeight = getMeasuredHeight() - cn.M(30.0f);
        int M = measuredWidth - cn.M(46.0f);
        int M2 = cn.M(46.0f) + measuredWidth;
        ImageReceiver imageReceiver = this.a;
        imageReceiver.h0(M - cn.M(30.0f), measuredHeight - cn.M(30.0f), cn.M(60.0f), cn.M(60.0f));
        this.b.h0(M2 - cn.M(30.0f), measuredHeight - cn.M(30.0f), cn.M(60.0f), cn.M(60.0f));
        Drawable drawable = this.f;
        drawable.setBounds(ds1.z(2, measuredWidth, drawable), ds1.y(2, measuredHeight, drawable), ds1.w(2, measuredWidth, drawable), ds1.j(2, measuredHeight, drawable));
        drawable.draw(canvas);
        this.e.reset();
        this.e.addCircle(M2, measuredHeight, cn.M(30.0f), Path.Direction.CW);
        imageReceiver.g(canvas);
        if (this.c != null) {
            float M3 = cn.M(60.0f);
            CropAreaView cropAreaView = this.d.b.a;
            float f = M3 / cropAreaView.a;
            float top = (0.0f - this.d.getTop()) - cropAreaView.c;
            float left = (0.0f - this.d.getLeft()) - cropAreaView.b;
            canvas.save();
            canvas.clipPath(this.e);
            canvas.scale(f, f, 0.0f, 0.0f);
            canvas.translate(left, top);
            canvas.translate((M2 - cn.M(30.0f)) / f, (measuredHeight - cn.M(30.0f)) / f);
            PhotoViewer.r0().j4 = true;
            this.c.draw(canvas);
            PhotoViewer.r0().j4 = false;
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
        this.a.p0(cn.M(30.0f));
        this.b.p0(cn.M(30.0f));
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(86.0f), TLObject.FLAG_30));
    }
}
