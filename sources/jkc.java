// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class jkc extends View {
    public final tn a;
    public final tn b;
    public final Paint c;
    public final Paint d;
    public final Paint e;
    public boolean f;
    public final tm h;
    public final int[] n;

    public jkc(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        Paint paint3 = new Paint(1);
        this.e = paint3;
        j63 j63Var = j63.h;
        this.h = new tm(this, 0L, 300L, j63Var);
        this.n = new int[]{es7.Z1, es7.O3, 360, 480, 720, 1080, 1440, 2160};
        tn tnVar = new tn(true, false, false);
        this.a = tnVar;
        tnVar.n(0.4f, 360L, j63Var);
        tnVar.x(ol.o1("fonts/num.otf"));
        tnVar.u(-1);
        tnVar.w(ol.O(10.6f));
        tnVar.setCallback(this);
        tnVar.b = 17;
        tn tnVar2 = new tn(true, false, false);
        this.b = tnVar2;
        tnVar2.n(0.2f, 360L, j63Var);
        tnVar2.x(ol.o1("fonts/num.otf"));
        tnVar2.u(-1);
        tnVar2.w(ol.O(8.6f));
        tnVar2.setCallback(this);
        tnVar2.b = 5;
        PorterDuff.Mode mode = PorterDuff.Mode.CLEAR;
        tnVar2.a.setXfermode(new PorterDuffXfermode(mode));
        tnVar2.N = ol.q.x;
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
        paint2.setColor(-1);
        paint3.setXfermode(new PorterDuffXfermode(mode));
    }

    public final void a(int i, boolean z, boolean z2) {
        this.f = !z || z2;
        tn tnVar = this.b;
        tn tnVar2 = this.a;
        if (z2) {
            tnVar2.t("GIF", true, true);
            tnVar.t("", true, true);
        } else {
            tnVar2.t(i >= 720 ? "HD" : "SD", true, true);
            int[] iArr = this.n;
            int length = iArr.length - 1;
            while (true) {
                if (length < 0) {
                    length = -1;
                    break;
                } else if (i >= iArr[length]) {
                    break;
                } else {
                    length--;
                }
            }
            if (length < 0) {
                tnVar.t("", true, true);
            } else if (length == 6) {
                tnVar.t("2K", TextUtils.isEmpty(tnVar.i), true);
            } else if (length == 7) {
                tnVar.t("4K", TextUtils.isEmpty(tnVar.i), true);
            } else {
                tnVar.t(String.valueOf(iArr[length]), TextUtils.isEmpty(tnVar.i), true);
            }
        }
        setClickable(!this.f);
        invalidate();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), es7.d4, 31);
        float B = utb.B(this.h.d(this.f), 0.35f, 1.0f, 255.0f);
        int i = (int) B;
        Paint paint = this.c;
        paint.setAlpha(i);
        paint.setStrokeWidth(ol.O(1.33f));
        float O = ol.O(21.33f);
        float O2 = ol.O(6.0f);
        tn tnVar = this.a;
        float max = Math.max(O, tnVar.c() + O2);
        float O3 = ol.O(17.33f);
        RectF rectF = ol.P;
        rectF.set((getWidth() - max) / 2.0f, (getHeight() - O3) / 2.0f, (getWidth() + max) / 2.0f, (getHeight() + O3) / 2.0f);
        canvas.drawRoundRect(rectF, ol.O(4.0f), ol.O(4.0f), paint);
        Rect rect = ol.Q;
        rect.set(0, (int) ((getHeight() - O3) / 2.0f), getWidth(), (int) ((getHeight() + O3) / 2.0f));
        tnVar.setBounds(rect);
        tnVar.C = i;
        tnVar.draw(canvas);
        tn tnVar2 = this.b;
        rect.set((int) ((ol.O(16.0f) + (getWidth() / 2.0f)) - (tnVar2.c() + (ol.O(2.0f) * tnVar2.i()))), (int) ((getHeight() / 2.0f) - ol.O(14.0f)), (int) (ol.O(16.0f) + (getWidth() / 2.0f)), (int) (((getHeight() / 2.0f) - ol.O(14.0f)) + ol.O(8.33f)));
        rectF.set(rect);
        rectF.inset(-ol.O(1.33f), -ol.O(1.33f));
        canvas.drawRoundRect(rectF, ol.O(1.66f), ol.O(1.66f), this.e);
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), es7.d4, 31);
        rectF.set(rect);
        int i2 = (int) (tnVar2.i() * B);
        Paint paint2 = this.d;
        paint2.setAlpha(i2);
        canvas.drawRoundRect(rectF, ol.O(1.66f), ol.O(1.66f), paint2);
        rect.offset((int) (-ol.O(1.33f)), 0);
        canvas.save();
        tnVar2.setBounds(rect);
        tnVar2.draw(canvas);
        canvas.restore();
        canvas.restore();
        canvas.restore();
    }

    public void setPhotoState(boolean z) {
        this.f = false;
        this.a.t(z ? "HD" : "SD", true, true);
        this.b.t("", false, true);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.a == drawable || this.b == drawable || super.verifyDrawable(drawable);
    }
}
