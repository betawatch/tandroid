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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class kn8 {
    public static kn8 j;
    public final jn8 a;
    public final Paint b;
    public Paint c;
    public final Drawable d;
    public final Drawable e;
    public in8 f;
    public in8 g;
    public final in8 h;
    public int i;

    public kn8() {
        jn8 jn8Var = new jn8(eve.uk, eve.vk, eve.wk, eve.xk, null);
        this.a = jn8Var;
        jn8 jn8Var2 = new jn8(eve.Ok, eve.Pk, -1, -1, null);
        this.b = jn8Var.f;
        this.e = a.b.getDrawable(R.drawable.msg_premium_liststar).mutate();
        this.f = c(a.b.getDrawable(R.drawable.msg_settings_premium), jn8Var);
        this.h = c(a.b.getDrawable(R.drawable.msg_settings_premium), jn8Var2);
        this.g = c(a.b.getDrawable(R.drawable.msg_premium_normal), jn8Var);
        this.d = a.b.getDrawable(R.drawable.msg_premium_liststar).mutate();
        jn8Var.a();
        b();
    }

    public static in8 c(Drawable drawable, jn8 jn8Var) {
        if (drawable == null) {
            return null;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int minimumHeight = drawable.getMinimumHeight();
        Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, minimumHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, intrinsicWidth, minimumHeight);
        drawable.draw(canvas);
        jn8Var.f.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        jn8Var.d(0, -intrinsicWidth, 0, intrinsicWidth, 0.0f, minimumHeight);
        canvas.drawRect(0.0f, 0.0f, intrinsicWidth, minimumHeight, jn8Var.f);
        jn8Var.f.setXfermode(null);
        int[] iArr = jn8Var.l;
        in8 in8Var = new in8(a.b.getResources(), createBitmap);
        in8Var.b = drawable;
        int[] iArr2 = new int[iArr.length];
        in8Var.a = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return in8Var;
    }

    public static kn8 d() {
        kn8 kn8Var = j;
        if (kn8Var != null) {
            return kn8Var;
        }
        kn8 kn8Var2 = new kn8();
        j = kn8Var2;
        return kn8Var2;
    }

    public final in8 a(in8 in8Var) {
        jn8 jn8Var = this.a;
        int[] iArr = jn8Var.l;
        int i = iArr[0];
        int[] iArr2 = in8Var.a;
        return (i == iArr2[0] && iArr[1] == iArr2[1] && iArr[2] == iArr2[2] && iArr[3] == iArr2[3]) ? in8Var : c(in8Var.b, jn8Var);
    }

    public final void b() {
        int i = eve.t9;
        if (eve.v0(null, i, false) != this.i) {
            this.i = eve.v0(null, i, false);
            this.e.setColorFilter(new PorterDuffColorFilter(this.i, PorterDuff.Mode.MULTIPLY));
        }
        this.f = a(this.f);
        this.g = a(this.g);
    }

    public final Paint e() {
        if (!rd7.w1(yhf.w0).R3()) {
            return this.b;
        }
        Paint paint = this.c;
        if (paint == null) {
            paint = new Paint(1);
            this.c = paint;
        }
        paint.setColor(eve.v0(null, eve.xi, false));
        return this.c;
    }

    public final void f(float f, float f2, int i, int i2) {
        this.a.d(0, f, 0, i, f2, i2);
    }
}
