// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class kq8 {
    public static kq8 j;
    public final jq8 a;
    public final Paint b;
    public Paint c;
    public final Drawable d;
    public final Drawable e;
    public iq8 f;
    public iq8 g;
    public final iq8 h;
    public int i;

    public kq8() {
        jq8 jq8Var = new jq8(ave.uk, ave.vk, ave.wk, ave.xk, null);
        this.a = jq8Var;
        jq8 jq8Var2 = new jq8(ave.Ok, ave.Pk, -1, -1, null);
        this.b = jq8Var.f;
        this.e = a.b.getDrawable(R.drawable.msg_premium_liststar).mutate();
        this.f = c(a.b.getDrawable(R.drawable.msg_settings_premium), jq8Var);
        this.h = c(a.b.getDrawable(R.drawable.msg_settings_premium), jq8Var2);
        this.g = c(a.b.getDrawable(R.drawable.msg_premium_normal), jq8Var);
        this.d = a.b.getDrawable(R.drawable.msg_premium_liststar).mutate();
        jq8Var.a();
        b();
    }

    public static iq8 c(Drawable drawable, jq8 jq8Var) {
        if (drawable == null) {
            return null;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int minimumHeight = drawable.getMinimumHeight();
        Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, minimumHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, intrinsicWidth, minimumHeight);
        drawable.draw(canvas);
        jq8Var.f.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        jq8Var.d(0, -intrinsicWidth, 0, intrinsicWidth, 0.0f, minimumHeight);
        canvas.drawRect(0.0f, 0.0f, intrinsicWidth, minimumHeight, jq8Var.f);
        jq8Var.f.setXfermode(null);
        int[] iArr = jq8Var.l;
        iq8 iq8Var = new iq8(a.b.getResources(), createBitmap);
        iq8Var.b = drawable;
        int[] iArr2 = new int[iArr.length];
        iq8Var.a = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return iq8Var;
    }

    public static kq8 d() {
        kq8 kq8Var = j;
        if (kq8Var != null) {
            return kq8Var;
        }
        kq8 kq8Var2 = new kq8();
        j = kq8Var2;
        return kq8Var2;
    }

    public final iq8 a(iq8 iq8Var) {
        jq8 jq8Var = this.a;
        int[] iArr = jq8Var.l;
        int i = iArr[0];
        int[] iArr2 = iq8Var.a;
        return (i == iArr2[0] && iArr[1] == iArr2[1] && iArr[2] == iArr2[2] && iArr[3] == iArr2[3]) ? iq8Var : c(iq8Var.b, jq8Var);
    }

    public final void b() {
        int i = ave.t9;
        if (ave.v0(null, i, false) != this.i) {
            this.i = ave.v0(null, i, false);
            this.e.setColorFilter(new PorterDuffColorFilter(this.i, PorterDuff.Mode.MULTIPLY));
        }
        this.f = a(this.f);
        this.g = a(this.g);
    }

    public final Paint e() {
        if (!gg7.w1(zhf.w0).R3()) {
            return this.b;
        }
        Paint paint = this.c;
        if (paint == null) {
            paint = new Paint(1);
            this.c = paint;
        }
        paint.setColor(ave.v0(null, ave.xi, false));
        return this.c;
    }

    public final void f(float f, float f2, int i, int i2) {
        this.a.d(0, f, 0, i, f2, i2);
    }
}
