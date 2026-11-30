package org.telegram.ui.Components;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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
    public final trb y;

    public CheckBoxSquare(trb trbVar, Context context, boolean z) {
        super(context);
        this.y = trbVar;
        if (xrb.o0 == null) {
            xrb.Q(context);
        }
        boolean z2 = this.r;
        this.s = z2 ? xrb.y5 : xrb.Y6;
        this.w = z2 ? xrb.w5 : xrb.W6;
        this.x = z2 ? xrb.x5 : xrb.X6;
        this.a = new RectF();
        Bitmap createBitmap = Bitmap.createBitmap(hl.M(18.0f), hl.M(18.0f), Bitmap.Config.ARGB_4444);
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
        trb trbVar = this.y;
        int v0 = xrb.v0(i, trbVar);
        int v02 = xrb.v0(this.w, trbVar);
        float f3 = this.d;
        if (f3 <= 0.5f) {
            f2 = f3 / 0.5f;
            xrb.o0.setColor(Color.rgb(Color.red(v0) + ((int) ((Color.red(v02) - Color.red(v0)) * f2)), Color.green(v0) + ((int) ((Color.green(v02) - Color.green(v0)) * f2)), Color.blue(v0) + ((int) ((Color.blue(v02) - Color.blue(v0)) * f2))));
            f = f2;
        } else {
            xrb.o0.setColor(v02);
            f = 2.0f - (f3 / 0.5f);
            f2 = 1.0f;
        }
        if (this.n) {
            xrb.o0.setColor(xrb.v0(this.r ? xrb.z5 : xrb.Z6, trbVar));
        }
        float M = hl.M(1.0f) * f;
        RectF rectF = this.a;
        rectF.set(M, M, hl.M(18.0f) - M, hl.M(18.0f) - M);
        Bitmap bitmap = this.b;
        bitmap.eraseColor(0);
        float M2 = hl.M(4.0f);
        float M3 = hl.M(4.0f);
        Paint paint = xrb.o0;
        Canvas canvas2 = this.c;
        canvas2.drawRoundRect(rectF, M2, M3, paint);
        if (f2 != 1.0f) {
            float min = Math.min(hl.M(7.0f), (hl.M(7.0f) * f2) + M);
            rectF.set(hl.M(1.33f) + min, hl.M(1.33f) + min, hl.M(16.66f) - min, hl.M(16.66f) - min);
            canvas2.drawRoundRect(rectF, hl.M(3.0f), hl.M(3.0f), xrb.m0);
        }
        if (this.d > 0.5f) {
            xrb.n0.setColor(xrb.v0(this.x, trbVar));
            float f4 = 1.0f - f;
            canvas2.drawLine(hl.M(7.0f), (int) hl.O(13.0f), (int) (hl.M(7.0f) - (hl.M(3.0f) * f4)), (int) (hl.O(13.0f) - (hl.M(3.0f) * f4)), xrb.n0);
            canvas2.drawLine((int) hl.O(7.0f), (int) hl.O(13.0f), (int) ((hl.M(7.0f) * f4) + hl.O(7.0f)), (int) (hl.O(13.0f) - (hl.M(7.0f) * f4)), xrb.n0);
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
