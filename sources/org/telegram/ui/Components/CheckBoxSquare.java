package org.telegram.ui.Components;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
    public final ule y;

    public CheckBoxSquare(ule uleVar, Context context, boolean z) {
        super(context);
        this.y = uleVar;
        if (yle.m0 == null) {
            yle.O(context);
        }
        boolean z2 = this.r;
        this.s = z2 ? yle.s5 : yle.S6;
        this.w = z2 ? yle.q5 : yle.Q6;
        this.x = z2 ? yle.r5 : yle.R6;
        this.a = new RectF();
        Bitmap createBitmap = Bitmap.createBitmap(nm.M(18.0f), nm.M(18.0f), Bitmap.Config.ARGB_4444);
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
        ule uleVar = this.y;
        int u0 = yle.u0(i, uleVar);
        int u02 = yle.u0(this.w, uleVar);
        float f3 = this.d;
        if (f3 <= 0.5f) {
            f2 = f3 / 0.5f;
            yle.m0.setColor(Color.rgb(Color.red(u0) + ((int) ((Color.red(u02) - Color.red(u0)) * f2)), Color.green(u0) + ((int) ((Color.green(u02) - Color.green(u0)) * f2)), Color.blue(u0) + ((int) ((Color.blue(u02) - Color.blue(u0)) * f2))));
            f = f2;
        } else {
            yle.m0.setColor(u02);
            f = 2.0f - (f3 / 0.5f);
            f2 = 1.0f;
        }
        if (this.n) {
            yle.m0.setColor(yle.u0(this.r ? yle.t5 : yle.T6, uleVar));
        }
        float M = nm.M(1.0f) * f;
        RectF rectF = this.a;
        rectF.set(M, M, nm.M(18.0f) - M, nm.M(18.0f) - M);
        Bitmap bitmap = this.b;
        bitmap.eraseColor(0);
        float M2 = nm.M(4.0f);
        float M3 = nm.M(4.0f);
        Paint paint = yle.m0;
        Canvas canvas2 = this.c;
        canvas2.drawRoundRect(rectF, M2, M3, paint);
        if (f2 != 1.0f) {
            float min = Math.min(nm.M(7.0f), (nm.M(7.0f) * f2) + M);
            rectF.set(nm.M(1.33f) + min, nm.M(1.33f) + min, nm.M(16.66f) - min, nm.M(16.66f) - min);
            canvas2.drawRoundRect(rectF, nm.M(3.0f), nm.M(3.0f), yle.k0);
        }
        if (this.d > 0.5f) {
            yle.l0.setColor(yle.u0(this.x, uleVar));
            float f4 = 1.0f - f;
            canvas2.drawLine(nm.M(7.0f), (int) nm.O(13.0f), (int) (nm.M(7.0f) - (nm.M(3.0f) * f4)), (int) (nm.O(13.0f) - (nm.M(3.0f) * f4)), yle.l0);
            canvas2.drawLine((int) nm.O(7.0f), (int) nm.O(13.0f), (int) ((nm.M(7.0f) * f4) + nm.O(7.0f)), (int) (nm.O(13.0f) - (nm.M(7.0f) * f4)), yle.l0);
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
