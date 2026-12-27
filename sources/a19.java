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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class a19 {
    public static a19 j;
    public final z09 a;
    public final Paint b;
    public Paint c;
    public final Drawable d;
    public final Drawable e;
    public y09 f;
    public y09 g;
    public final y09 h;
    public int i;

    public a19() {
        z09 z09Var = new z09(fqd.uk, fqd.vk, fqd.wk, fqd.xk, null);
        this.a = z09Var;
        z09 z09Var2 = new z09(fqd.Ok, fqd.Pk, -1, -1, null);
        this.b = z09Var.f;
        this.e = a.b.getDrawable(R.drawable.msg_premium_liststar).mutate();
        this.f = c(a.b.getDrawable(R.drawable.msg_settings_premium), z09Var);
        this.h = c(a.b.getDrawable(R.drawable.msg_settings_premium), z09Var2);
        this.g = c(a.b.getDrawable(R.drawable.msg_premium_normal), z09Var);
        this.d = a.b.getDrawable(R.drawable.msg_premium_liststar).mutate();
        z09Var.a();
        b();
    }

    public static y09 c(Drawable drawable, z09 z09Var) {
        if (drawable == null) {
            return null;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int minimumHeight = drawable.getMinimumHeight();
        Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, minimumHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, intrinsicWidth, minimumHeight);
        drawable.draw(canvas);
        z09Var.f.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        z09Var.d(0, -intrinsicWidth, 0, intrinsicWidth, 0.0f, minimumHeight);
        canvas.drawRect(0.0f, 0.0f, intrinsicWidth, minimumHeight, z09Var.f);
        z09Var.f.setXfermode(null);
        int[] iArr = z09Var.l;
        y09 y09Var = new y09(a.b.getResources(), createBitmap);
        y09Var.b = drawable;
        int[] iArr2 = new int[iArr.length];
        y09Var.a = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return y09Var;
    }

    public static a19 d() {
        a19 a19Var = j;
        if (a19Var != null) {
            return a19Var;
        }
        a19 a19Var2 = new a19();
        j = a19Var2;
        return a19Var2;
    }

    public final y09 a(y09 y09Var) {
        z09 z09Var = this.a;
        int[] iArr = z09Var.l;
        int i = iArr[0];
        int[] iArr2 = y09Var.a;
        return (i == iArr2[0] && iArr[1] == iArr2[1] && iArr[2] == iArr2[2] && iArr[3] == iArr2[3]) ? y09Var : c(y09Var.b, z09Var);
    }

    public final void b() {
        int i = fqd.t9;
        if (fqd.v0(null, i, false) != this.i) {
            this.i = fqd.v0(null, i, false);
            this.e.setColorFilter(new PorterDuffColorFilter(this.i, PorterDuff.Mode.MULTIPLY));
        }
        this.f = a(this.f);
        this.g = a(this.g);
    }

    public final Paint e() {
        if (!wp7.w1(aee.w0).T3()) {
            return this.b;
        }
        Paint paint = this.c;
        if (paint == null) {
            paint = new Paint(1);
            this.c = paint;
        }
        paint.setColor(fqd.v0(null, fqd.xi, false));
        return this.c;
    }

    public final void f(float f, float f2, int i, int i2) {
        this.a.d(0, f, 0, i, f2, i2);
    }
}
