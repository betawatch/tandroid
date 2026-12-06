package org.telegram.ui.Components;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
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
    public final nvb y;

    public CheckBoxSquare(nvb nvbVar, Context context, boolean z) {
        super(context);
        this.y = nvbVar;
        if (svb.o0 == null) {
            svb.Q(context);
        }
        boolean z2 = this.r;
        this.s = z2 ? svb.y5 : svb.Y6;
        this.w = z2 ? svb.w5 : svb.W6;
        this.x = z2 ? svb.x5 : svb.X6;
        this.a = new RectF();
        Bitmap createBitmap = Bitmap.createBitmap(ul.M(18.0f), ul.M(18.0f), Bitmap.Config.ARGB_4444);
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
        nvb nvbVar = this.y;
        int w0 = svb.w0(i, nvbVar);
        int w02 = svb.w0(this.w, nvbVar);
        float f3 = this.d;
        if (f3 <= 0.5f) {
            f2 = f3 / 0.5f;
            svb.o0.setColor(Color.rgb(Color.red(w0) + ((int) ((Color.red(w02) - Color.red(w0)) * f2)), Color.green(w0) + ((int) ((Color.green(w02) - Color.green(w0)) * f2)), Color.blue(w0) + ((int) ((Color.blue(w02) - Color.blue(w0)) * f2))));
            f = f2;
        } else {
            svb.o0.setColor(w02);
            f = 2.0f - (f3 / 0.5f);
            f2 = 1.0f;
        }
        if (this.n) {
            svb.o0.setColor(svb.w0(this.r ? svb.z5 : svb.Z6, nvbVar));
        }
        float M = ul.M(1.0f) * f;
        RectF rectF = this.a;
        rectF.set(M, M, ul.M(18.0f) - M, ul.M(18.0f) - M);
        Bitmap bitmap = this.b;
        bitmap.eraseColor(0);
        float M2 = ul.M(4.0f);
        float M3 = ul.M(4.0f);
        Paint paint = svb.o0;
        Canvas canvas2 = this.c;
        canvas2.drawRoundRect(rectF, M2, M3, paint);
        if (f2 != 1.0f) {
            float min = Math.min(ul.M(7.0f), (ul.M(7.0f) * f2) + M);
            rectF.set(ul.M(1.33f) + min, ul.M(1.33f) + min, ul.M(16.66f) - min, ul.M(16.66f) - min);
            canvas2.drawRoundRect(rectF, ul.M(3.0f), ul.M(3.0f), svb.m0);
        }
        if (this.d > 0.5f) {
            svb.n0.setColor(svb.w0(this.x, nvbVar));
            float f4 = 1.0f - f;
            canvas2.drawLine(ul.M(7.0f), (int) ul.O(13.0f), (int) (ul.M(7.0f) - (ul.M(3.0f) * f4)), (int) (ul.O(13.0f) - (ul.M(3.0f) * f4)), svb.n0);
            canvas2.drawLine((int) ul.O(7.0f), (int) ul.O(13.0f), (int) ((ul.M(7.0f) * f4) + ul.O(7.0f)), (int) (ul.O(13.0f) - (ul.M(7.0f) * f4)), svb.n0);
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
