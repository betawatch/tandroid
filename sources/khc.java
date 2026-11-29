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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class khc extends View {
    public final io a;
    public final io b;
    public final Paint c;
    public final Paint d;
    public final Paint e;
    public boolean f;
    public final mn h;
    public final int[] n;

    public khc(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        Paint paint3 = new Paint(1);
        this.e = paint3;
        r53 r53Var = r53.h;
        this.h = new mn(this, 0L, 300L, r53Var);
        this.n = new int[]{op7.Z1, op7.O3, 360, 480, 720, 1080, 1440, 2160};
        io ioVar = new io(true, false, false);
        this.a = ioVar;
        ioVar.n(0.4f, 360L, r53Var);
        ioVar.x(hm.n1("fonts/num.otf"));
        ioVar.u(-1);
        ioVar.w(hm.N(10.6f));
        ioVar.setCallback(this);
        ioVar.b = 17;
        io ioVar2 = new io(true, false, false);
        this.b = ioVar2;
        ioVar2.n(0.2f, 360L, r53Var);
        ioVar2.x(hm.n1("fonts/num.otf"));
        ioVar2.u(-1);
        ioVar2.w(hm.N(8.6f));
        ioVar2.setCallback(this);
        ioVar2.b = 5;
        PorterDuff.Mode mode = PorterDuff.Mode.CLEAR;
        ioVar2.a.setXfermode(new PorterDuffXfermode(mode));
        ioVar2.N = hm.q.x;
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
        paint2.setColor(-1);
        paint3.setXfermode(new PorterDuffXfermode(mode));
    }

    public final void a(int i, boolean z, boolean z2) {
        this.f = !z || z2;
        io ioVar = this.b;
        io ioVar2 = this.a;
        if (z2) {
            ioVar2.t("GIF", true, true);
            ioVar.t("", true, true);
        } else {
            ioVar2.t(i >= 720 ? "HD" : "SD", true, true);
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
                ioVar.t("", true, true);
            } else if (length == 6) {
                ioVar.t("2K", TextUtils.isEmpty(ioVar.i), true);
            } else if (length == 7) {
                ioVar.t("4K", TextUtils.isEmpty(ioVar.i), true);
            } else {
                ioVar.t(String.valueOf(iArr[length]), TextUtils.isEmpty(ioVar.i), true);
            }
        }
        setClickable(!this.f);
        invalidate();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), op7.d4, 31);
        float B = yqb.B(this.h.d(this.f), 0.35f, 1.0f, 255.0f);
        int i = (int) B;
        Paint paint = this.c;
        paint.setAlpha(i);
        paint.setStrokeWidth(hm.N(1.33f));
        float N = hm.N(21.33f);
        float N2 = hm.N(6.0f);
        io ioVar = this.a;
        float max = Math.max(N, ioVar.c() + N2);
        float N3 = hm.N(17.33f);
        RectF rectF = hm.P;
        rectF.set((getWidth() - max) / 2.0f, (getHeight() - N3) / 2.0f, (getWidth() + max) / 2.0f, (getHeight() + N3) / 2.0f);
        canvas.drawRoundRect(rectF, hm.N(4.0f), hm.N(4.0f), paint);
        Rect rect = hm.Q;
        rect.set(0, (int) ((getHeight() - N3) / 2.0f), getWidth(), (int) ((getHeight() + N3) / 2.0f));
        ioVar.setBounds(rect);
        ioVar.C = i;
        ioVar.draw(canvas);
        io ioVar2 = this.b;
        rect.set((int) ((hm.N(16.0f) + (getWidth() / 2.0f)) - (ioVar2.c() + (hm.N(2.0f) * ioVar2.i()))), (int) ((getHeight() / 2.0f) - hm.N(14.0f)), (int) (hm.N(16.0f) + (getWidth() / 2.0f)), (int) (((getHeight() / 2.0f) - hm.N(14.0f)) + hm.N(8.33f)));
        rectF.set(rect);
        rectF.inset(-hm.N(1.33f), -hm.N(1.33f));
        canvas.drawRoundRect(rectF, hm.N(1.66f), hm.N(1.66f), this.e);
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), op7.d4, 31);
        rectF.set(rect);
        int i2 = (int) (ioVar2.i() * B);
        Paint paint2 = this.d;
        paint2.setAlpha(i2);
        canvas.drawRoundRect(rectF, hm.N(1.66f), hm.N(1.66f), paint2);
        rect.offset((int) (-hm.N(1.33f)), 0);
        canvas.save();
        ioVar2.setBounds(rect);
        ioVar2.draw(canvas);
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
