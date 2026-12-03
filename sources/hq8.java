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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class hq8 {
    public static hq8 j;
    public final gq8 a;
    public final Paint b;
    public Paint c;
    public final Drawable d;
    public final Drawable e;
    public fq8 f;
    public fq8 g;
    public final fq8 h;
    public int i;

    public hq8() {
        gq8 gq8Var = new gq8(xtb.Ck, xtb.Dk, xtb.Ek, xtb.Fk, null);
        this.a = gq8Var;
        gq8 gq8Var2 = new gq8(xtb.Wk, xtb.Xk, -1, -1, null);
        this.b = gq8Var.f;
        this.e = a.b.getDrawable(R.drawable.msg_premium_liststar).mutate();
        this.f = c(a.b.getDrawable(R.drawable.msg_settings_premium), gq8Var);
        this.h = c(a.b.getDrawable(R.drawable.msg_settings_premium), gq8Var2);
        this.g = c(a.b.getDrawable(R.drawable.msg_premium_normal), gq8Var);
        this.d = a.b.getDrawable(R.drawable.msg_premium_liststar).mutate();
        gq8Var.a();
        b();
    }

    public static fq8 c(Drawable drawable, gq8 gq8Var) {
        if (drawable == null) {
            return null;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int minimumHeight = drawable.getMinimumHeight();
        Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, minimumHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, intrinsicWidth, minimumHeight);
        drawable.draw(canvas);
        gq8Var.f.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        gq8Var.d(0, -intrinsicWidth, 0, intrinsicWidth, 0.0f, minimumHeight);
        canvas.drawRect(0.0f, 0.0f, intrinsicWidth, minimumHeight, gq8Var.f);
        gq8Var.f.setXfermode(null);
        int[] iArr = gq8Var.l;
        fq8 fq8Var = new fq8(a.b.getResources(), createBitmap);
        fq8Var.b = drawable;
        int[] iArr2 = new int[iArr.length];
        fq8Var.a = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return fq8Var;
    }

    public static hq8 d() {
        hq8 hq8Var = j;
        if (hq8Var != null) {
            return hq8Var;
        }
        hq8 hq8Var2 = new hq8();
        j = hq8Var2;
        return hq8Var2;
    }

    public final fq8 a(fq8 fq8Var) {
        gq8 gq8Var = this.a;
        int[] iArr = gq8Var.l;
        int i = iArr[0];
        int[] iArr2 = fq8Var.a;
        return (i == iArr2[0] && iArr[1] == iArr2[1] && iArr[2] == iArr2[2] && iArr[3] == iArr2[3]) ? fq8Var : c(fq8Var.b, gq8Var);
    }

    public final void b() {
        int i = xtb.z9;
        if (xtb.w0(null, i, false) != this.i) {
            this.i = xtb.w0(null, i, false);
            this.e.setColorFilter(new PorterDuffColorFilter(this.i, PorterDuff.Mode.MULTIPLY));
        }
        this.f = a(this.f);
        this.g = a(this.g);
    }

    public final Paint e() {
        if (!zg7.s1(ygc.t0).L3()) {
            return this.b;
        }
        Paint paint = this.c;
        if (paint == null) {
            paint = new Paint(1);
            this.c = paint;
        }
        paint.setColor(xtb.w0(null, xtb.Fi, false));
        return this.c;
    }

    public final void f(float f, float f2, int i, int i2) {
        this.a.d(0, f, 0, i, f2, i2);
    }
}
