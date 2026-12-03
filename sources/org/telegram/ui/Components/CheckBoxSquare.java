package org.telegram.ui.Components;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
    public final stb y;

    public CheckBoxSquare(stb stbVar, Context context, boolean z) {
        super(context);
        this.y = stbVar;
        if (xtb.o0 == null) {
            xtb.Q(context);
        }
        boolean z2 = this.r;
        this.s = z2 ? xtb.y5 : xtb.Y6;
        this.w = z2 ? xtb.w5 : xtb.W6;
        this.x = z2 ? xtb.x5 : xtb.X6;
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
        stb stbVar = this.y;
        int v0 = xtb.v0(i, stbVar);
        int v02 = xtb.v0(this.w, stbVar);
        float f3 = this.d;
        if (f3 <= 0.5f) {
            f2 = f3 / 0.5f;
            xtb.o0.setColor(Color.rgb(Color.red(v0) + ((int) ((Color.red(v02) - Color.red(v0)) * f2)), Color.green(v0) + ((int) ((Color.green(v02) - Color.green(v0)) * f2)), Color.blue(v0) + ((int) ((Color.blue(v02) - Color.blue(v0)) * f2))));
            f = f2;
        } else {
            xtb.o0.setColor(v02);
            f = 2.0f - (f3 / 0.5f);
            f2 = 1.0f;
        }
        if (this.n) {
            xtb.o0.setColor(xtb.v0(this.r ? xtb.z5 : xtb.Z6, stbVar));
        }
        float M = ol.M(1.0f) * f;
        RectF rectF = this.a;
        rectF.set(M, M, ol.M(18.0f) - M, ol.M(18.0f) - M);
        Bitmap bitmap = this.b;
        bitmap.eraseColor(0);
        float M2 = ol.M(4.0f);
        float M3 = ol.M(4.0f);
        Paint paint = xtb.o0;
        Canvas canvas2 = this.c;
        canvas2.drawRoundRect(rectF, M2, M3, paint);
        if (f2 != 1.0f) {
            float min = Math.min(ol.M(7.0f), (ol.M(7.0f) * f2) + M);
            rectF.set(ol.M(1.33f) + min, ol.M(1.33f) + min, ol.M(16.66f) - min, ol.M(16.66f) - min);
            canvas2.drawRoundRect(rectF, ol.M(3.0f), ol.M(3.0f), xtb.m0);
        }
        if (this.d > 0.5f) {
            xtb.n0.setColor(xtb.v0(this.x, stbVar));
            float f4 = 1.0f - f;
            canvas2.drawLine(ol.M(7.0f), (int) ol.O(13.0f), (int) (ol.M(7.0f) - (ol.M(3.0f) * f4)), (int) (ol.O(13.0f) - (ol.M(3.0f) * f4)), xtb.n0);
            canvas2.drawLine((int) ol.O(7.0f), (int) ol.O(13.0f), (int) ((ol.M(7.0f) * f4) + ol.O(7.0f)), (int) (ol.O(13.0f) - (ol.M(7.0f) * f4)), xtb.n0);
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
