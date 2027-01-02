package org.telegram.ui.Components;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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
    public final ave y;

    public CheckBoxSquare(ave aveVar, Context context, boolean z) {
        super(context);
        this.y = aveVar;
        if (eve.m0 == null) {
            eve.O(context);
        }
        boolean z2 = this.r;
        this.s = z2 ? eve.s5 : eve.S6;
        this.w = z2 ? eve.q5 : eve.Q6;
        this.x = z2 ? eve.r5 : eve.R6;
        this.a = new RectF();
        Bitmap createBitmap = Bitmap.createBitmap(pm.M(18.0f), pm.M(18.0f), Bitmap.Config.ARGB_4444);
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
        ave aveVar = this.y;
        int u0 = eve.u0(i, aveVar);
        int u02 = eve.u0(this.w, aveVar);
        float f3 = this.d;
        if (f3 <= 0.5f) {
            f2 = f3 / 0.5f;
            eve.m0.setColor(Color.rgb(Color.red(u0) + ((int) ((Color.red(u02) - Color.red(u0)) * f2)), Color.green(u0) + ((int) ((Color.green(u02) - Color.green(u0)) * f2)), Color.blue(u0) + ((int) ((Color.blue(u02) - Color.blue(u0)) * f2))));
            f = f2;
        } else {
            eve.m0.setColor(u02);
            f = 2.0f - (f3 / 0.5f);
            f2 = 1.0f;
        }
        if (this.n) {
            eve.m0.setColor(eve.u0(this.r ? eve.t5 : eve.T6, aveVar));
        }
        float M = pm.M(1.0f) * f;
        RectF rectF = this.a;
        rectF.set(M, M, pm.M(18.0f) - M, pm.M(18.0f) - M);
        Bitmap bitmap = this.b;
        bitmap.eraseColor(0);
        float M2 = pm.M(4.0f);
        float M3 = pm.M(4.0f);
        Paint paint = eve.m0;
        Canvas canvas2 = this.c;
        canvas2.drawRoundRect(rectF, M2, M3, paint);
        if (f2 != 1.0f) {
            float min = Math.min(pm.M(7.0f), (pm.M(7.0f) * f2) + M);
            rectF.set(pm.M(1.33f) + min, pm.M(1.33f) + min, pm.M(16.66f) - min, pm.M(16.66f) - min);
            canvas2.drawRoundRect(rectF, pm.M(3.0f), pm.M(3.0f), eve.k0);
        }
        if (this.d > 0.5f) {
            eve.l0.setColor(eve.u0(this.x, aveVar));
            float f4 = 1.0f - f;
            canvas2.drawLine(pm.M(7.0f), (int) pm.O(13.0f), (int) (pm.M(7.0f) - (pm.M(3.0f) * f4)), (int) (pm.O(13.0f) - (pm.M(3.0f) * f4)), eve.l0);
            canvas2.drawLine((int) pm.O(7.0f), (int) pm.O(13.0f), (int) ((pm.M(7.0f) * f4) + pm.O(7.0f)), (int) (pm.O(13.0f) - (pm.M(7.0f) * f4)), eve.l0);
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
