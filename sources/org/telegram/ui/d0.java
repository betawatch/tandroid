package org.telegram.ui;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.Crop.CropAreaView;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class d0 extends View {
    public ImageReceiver a;
    public ImageReceiver b;
    public View c;
    public uc8 d;
    Path e;
    public Drawable f;

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int measuredWidth = getMeasuredWidth() >> 1;
        int measuredHeight = getMeasuredHeight() - gl.M(30.0f);
        int M = measuredWidth - gl.M(46.0f);
        int M2 = gl.M(46.0f) + measuredWidth;
        ImageReceiver imageReceiver = this.a;
        imageReceiver.i0(M - gl.M(30.0f), measuredHeight - gl.M(30.0f), gl.M(60.0f), gl.M(60.0f));
        this.b.i0(M2 - gl.M(30.0f), measuredHeight - gl.M(30.0f), gl.M(60.0f), gl.M(60.0f));
        Drawable drawable = this.f;
        drawable.setBounds(pp1.A(2, measuredWidth, drawable), pp1.y(2, measuredHeight, drawable), pp1.w(2, measuredWidth, drawable), pp1.i(2, measuredHeight, drawable));
        drawable.draw(canvas);
        this.e.reset();
        this.e.addCircle(M2, measuredHeight, gl.M(30.0f), Path.Direction.CW);
        imageReceiver.h(canvas, null);
        if (this.c != null) {
            float M3 = gl.M(60.0f);
            CropAreaView cropAreaView = this.d.b.a;
            float f = M3 / cropAreaView.a;
            float top = (0.0f - this.d.getTop()) - cropAreaView.c;
            float left = (0.0f - this.d.getLeft()) - cropAreaView.b;
            canvas.save();
            canvas.clipPath(this.e);
            canvas.scale(f, f, 0.0f, 0.0f);
            canvas.translate(left, top);
            canvas.translate((M2 - gl.M(30.0f)) / f, (measuredHeight - gl.M(30.0f)) / f);
            PhotoViewer.r0().g4 = true;
            this.c.draw(canvas);
            PhotoViewer.r0().g4 = false;
            canvas.restore();
        }
        super.draw(canvas);
        this.c.invalidate();
        invalidate();
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.I();
        this.b.I();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.K();
        this.b.K();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        this.a.q0(gl.M(30.0f));
        this.b.q0(gl.M(30.0f));
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(86.0f), TLObject.FLAG_30));
    }
}
