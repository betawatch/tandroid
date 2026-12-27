package org.telegram.ui.Components;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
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
    public final krd y;

    public CheckBoxSquare(krd krdVar, Context context, boolean z) {
        super(context);
        this.y = krdVar;
        if (ord.m0 == null) {
            ord.O(context);
        }
        boolean z2 = this.r;
        this.s = z2 ? ord.s5 : ord.S6;
        this.w = z2 ? ord.q5 : ord.Q6;
        this.x = z2 ? ord.r5 : ord.R6;
        this.a = new RectF();
        Bitmap createBitmap = Bitmap.createBitmap(an.M(18.0f), an.M(18.0f), Bitmap.Config.ARGB_4444);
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
        krd krdVar = this.y;
        int u0 = ord.u0(i, krdVar);
        int u02 = ord.u0(this.w, krdVar);
        float f3 = this.d;
        if (f3 <= 0.5f) {
            f2 = f3 / 0.5f;
            ord.m0.setColor(Color.rgb(Color.red(u0) + ((int) ((Color.red(u02) - Color.red(u0)) * f2)), Color.green(u0) + ((int) ((Color.green(u02) - Color.green(u0)) * f2)), Color.blue(u0) + ((int) ((Color.blue(u02) - Color.blue(u0)) * f2))));
            f = f2;
        } else {
            ord.m0.setColor(u02);
            f = 2.0f - (f3 / 0.5f);
            f2 = 1.0f;
        }
        if (this.n) {
            ord.m0.setColor(ord.u0(this.r ? ord.t5 : ord.T6, krdVar));
        }
        float M = an.M(1.0f) * f;
        RectF rectF = this.a;
        rectF.set(M, M, an.M(18.0f) - M, an.M(18.0f) - M);
        Bitmap bitmap = this.b;
        bitmap.eraseColor(0);
        float M2 = an.M(4.0f);
        float M3 = an.M(4.0f);
        Paint paint = ord.m0;
        Canvas canvas2 = this.c;
        canvas2.drawRoundRect(rectF, M2, M3, paint);
        if (f2 != 1.0f) {
            float min = Math.min(an.M(7.0f), (an.M(7.0f) * f2) + M);
            rectF.set(an.M(1.33f) + min, an.M(1.33f) + min, an.M(16.66f) - min, an.M(16.66f) - min);
            canvas2.drawRoundRect(rectF, an.M(3.0f), an.M(3.0f), ord.k0);
        }
        if (this.d > 0.5f) {
            ord.l0.setColor(ord.u0(this.x, krdVar));
            float f4 = 1.0f - f;
            canvas2.drawLine(an.M(7.0f), (int) an.O(13.0f), (int) (an.M(7.0f) - (an.M(3.0f) * f4)), (int) (an.O(13.0f) - (an.M(3.0f) * f4)), ord.l0);
            canvas2.drawLine((int) an.O(7.0f), (int) an.O(13.0f), (int) ((an.M(7.0f) * f4) + an.O(7.0f)), (int) (an.O(13.0f) - (an.M(7.0f) * f4)), ord.l0);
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
