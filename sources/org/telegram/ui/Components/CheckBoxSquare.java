package org.telegram.ui.Components;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public class CheckBoxSquare extends View {
    public final RectF a;
    public final Bitmap b;
    public final Canvas c;
    public float d;
    public ObjectAnimator e;
    public boolean f;
    public boolean h;
    public boolean n;
    public final boolean r;
    public int s;
    public int w;
    public int x;
    public final rtb y;

    public CheckBoxSquare(rtb rtbVar, Context context, boolean z) {
        super(context);
        this.y = rtbVar;
        if (wtb.o0 == null) {
            wtb.Q(context);
        }
        boolean z2 = this.r;
        this.s = z2 ? wtb.y5 : wtb.Y6;
        this.w = z2 ? wtb.w5 : wtb.W6;
        this.x = z2 ? wtb.x5 : wtb.X6;
        this.a = new RectF();
        Bitmap createBitmap = Bitmap.createBitmap(ol.M(18.0f), ol.M(18.0f), Bitmap.Config.ARGB_4444);
        this.b = createBitmap;
        this.c = new Canvas(createBitmap);
        this.r = z;
    }

    public final void a(boolean z, boolean z2) {
        if (z == this.h) {
            return;
        }
        this.h = z;
        if (this.f && z2) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "progress", z ? 1.0f : 0.0f);
            this.e = ofFloat;
            ofFloat.setDuration(300L);
            this.e.start();
            return;
        }
        ObjectAnimator objectAnimator = this.e;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        setProgress(z ? 1.0f : 0.0f);
    }

    public float getProgress() {
        return this.d;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f = true;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f = false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        if (getVisibility() != 0) {
            return;
        }
        int i = this.s;
        rtb rtbVar = this.y;
        int v0 = wtb.v0(i, rtbVar);
        int v02 = wtb.v0(this.w, rtbVar);
        float f3 = this.d;
        if (f3 <= 0.5f) {
            f2 = f3 / 0.5f;
            wtb.o0.setColor(Color.rgb(Color.red(v0) + ((int) ((Color.red(v02) - Color.red(v0)) * f2)), Color.green(v0) + ((int) ((Color.green(v02) - Color.green(v0)) * f2)), Color.blue(v0) + ((int) ((Color.blue(v02) - Color.blue(v0)) * f2))));
            f = f2;
        } else {
            wtb.o0.setColor(v02);
            f = 2.0f - (f3 / 0.5f);
            f2 = 1.0f;
        }
        if (this.n) {
            wtb.o0.setColor(wtb.v0(this.r ? wtb.z5 : wtb.Z6, rtbVar));
        }
        float M = ol.M(1.0f) * f;
        RectF rectF = this.a;
        rectF.set(M, M, ol.M(18.0f) - M, ol.M(18.0f) - M);
        Bitmap bitmap = this.b;
        bitmap.eraseColor(0);
        float M2 = ol.M(4.0f);
        float M3 = ol.M(4.0f);
        Paint paint = wtb.o0;
        Canvas canvas2 = this.c;
        canvas2.drawRoundRect(rectF, M2, M3, paint);
        if (f2 != 1.0f) {
            float min = Math.min(ol.M(7.0f), (ol.M(7.0f) * f2) + M);
            rectF.set(ol.M(1.33f) + min, ol.M(1.33f) + min, ol.M(16.66f) - min, ol.M(16.66f) - min);
            canvas2.drawRoundRect(rectF, ol.M(3.0f), ol.M(3.0f), wtb.m0);
        }
        if (this.d > 0.5f) {
            wtb.n0.setColor(wtb.v0(this.x, rtbVar));
            float f4 = 1.0f - f;
            canvas2.drawLine(ol.M(7.0f), (int) ol.O(13.0f), (int) (ol.M(7.0f) - (ol.M(3.0f) * f4)), (int) (ol.O(13.0f) - (ol.M(3.0f) * f4)), wtb.n0);
            canvas2.drawLine((int) ol.O(7.0f), (int) ol.O(13.0f), (int) ((ol.M(7.0f) * f4) + ol.O(7.0f)), (int) (ol.O(13.0f) - (ol.M(7.0f) * f4)), wtb.n0);
        }
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    public void setDisabled(boolean z) {
        this.n = z;
        invalidate();
    }

    public void setProgress(float f) {
        if (this.d == f) {
            return;
        }
        this.d = f;
        invalidate();
    }
}
