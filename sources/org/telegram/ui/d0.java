package org.telegram.ui;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.Crop.CropAreaView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class d0 extends View {
    public ImageReceiver a;
    public ImageReceiver b;
    public View c;
    public ta8 d;
    Path e;
    public Drawable f;

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int measuredWidth = getMeasuredWidth() >> 1;
        int measuredHeight = getMeasuredHeight() - hm.L(30.0f);
        int L = measuredWidth - hm.L(46.0f);
        int L2 = hm.L(46.0f) + measuredWidth;
        ImageReceiver imageReceiver = this.a;
        imageReceiver.i0(L - hm.L(30.0f), measuredHeight - hm.L(30.0f), hm.L(60.0f), hm.L(60.0f));
        this.b.i0(L2 - hm.L(30.0f), measuredHeight - hm.L(30.0f), hm.L(60.0f), hm.L(60.0f));
        Drawable drawable = this.f;
        drawable.setBounds(bq1.A(2, measuredWidth, drawable), bq1.y(2, measuredHeight, drawable), bq1.w(2, measuredWidth, drawable), bq1.i(2, measuredHeight, drawable));
        drawable.draw(canvas);
        this.e.reset();
        this.e.addCircle(L2, measuredHeight, hm.L(30.0f), Path.Direction.CW);
        imageReceiver.h(canvas, null);
        if (this.c != null) {
            float L3 = hm.L(60.0f);
            CropAreaView cropAreaView = this.d.b.a;
            float f = L3 / cropAreaView.a;
            float top = (0.0f - this.d.getTop()) - cropAreaView.c;
            float left = (0.0f - this.d.getLeft()) - cropAreaView.b;
            canvas.save();
            canvas.clipPath(this.e);
            canvas.scale(f, f, 0.0f, 0.0f);
            canvas.translate(left, top);
            canvas.translate((L2 - hm.L(30.0f)) / f, (measuredHeight - hm.L(30.0f)) / f);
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
        this.a.q0(hm.L(30.0f));
        this.b.q0(hm.L(30.0f));
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(86.0f), TLObject.FLAG_30));
    }
}
