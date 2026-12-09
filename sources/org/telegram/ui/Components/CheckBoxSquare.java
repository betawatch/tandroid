package org.telegram.ui.Components;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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
    public final iwb y;

    public CheckBoxSquare(iwb iwbVar, Context context, boolean z) {
        super(context);
        this.y = iwbVar;
        if (nwb.o0 == null) {
            nwb.Q(context);
        }
        boolean z2 = this.r;
        this.s = z2 ? nwb.y5 : nwb.Y6;
        this.w = z2 ? nwb.w5 : nwb.W6;
        this.x = z2 ? nwb.x5 : nwb.X6;
        this.a = new RectF();
        Bitmap createBitmap = Bitmap.createBitmap(bm.M(18.0f), bm.M(18.0f), Bitmap.Config.ARGB_4444);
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
        iwb iwbVar = this.y;
        int w0 = nwb.w0(i, iwbVar);
        int w02 = nwb.w0(this.w, iwbVar);
        float f3 = this.d;
        if (f3 <= 0.5f) {
            f2 = f3 / 0.5f;
            nwb.o0.setColor(Color.rgb(Color.red(w0) + ((int) ((Color.red(w02) - Color.red(w0)) * f2)), Color.green(w0) + ((int) ((Color.green(w02) - Color.green(w0)) * f2)), Color.blue(w0) + ((int) ((Color.blue(w02) - Color.blue(w0)) * f2))));
            f = f2;
        } else {
            nwb.o0.setColor(w02);
            f = 2.0f - (f3 / 0.5f);
            f2 = 1.0f;
        }
        if (this.n) {
            nwb.o0.setColor(nwb.w0(this.r ? nwb.z5 : nwb.Z6, iwbVar));
        }
        float M = bm.M(1.0f) * f;
        RectF rectF = this.a;
        rectF.set(M, M, bm.M(18.0f) - M, bm.M(18.0f) - M);
        Bitmap bitmap = this.b;
        bitmap.eraseColor(0);
        float M2 = bm.M(4.0f);
        float M3 = bm.M(4.0f);
        Paint paint = nwb.o0;
        Canvas canvas2 = this.c;
        canvas2.drawRoundRect(rectF, M2, M3, paint);
        if (f2 != 1.0f) {
            float min = Math.min(bm.M(7.0f), (bm.M(7.0f) * f2) + M);
            rectF.set(bm.M(1.33f) + min, bm.M(1.33f) + min, bm.M(16.66f) - min, bm.M(16.66f) - min);
            canvas2.drawRoundRect(rectF, bm.M(3.0f), bm.M(3.0f), nwb.m0);
        }
        if (this.d > 0.5f) {
            nwb.n0.setColor(nwb.w0(this.x, iwbVar));
            float f4 = 1.0f - f;
            canvas2.drawLine(bm.M(7.0f), (int) bm.O(13.0f), (int) (bm.M(7.0f) - (bm.M(3.0f) * f4)), (int) (bm.O(13.0f) - (bm.M(3.0f) * f4)), nwb.n0);
            canvas2.drawLine((int) bm.O(7.0f), (int) bm.O(13.0f), (int) ((bm.M(7.0f) * f4) + bm.O(7.0f)), (int) (bm.O(13.0f) - (bm.M(7.0f) * f4)), nwb.n0);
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
