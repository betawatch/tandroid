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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class nn8 {
    public static nn8 j;
    public final mn8 a;
    public final Paint b;
    public Paint c;
    public final Drawable d;
    public final Drawable e;
    public ln8 f;
    public ln8 g;
    public final ln8 h;
    public int i;

    public nn8() {
        mn8 mn8Var = new mn8(brb.Ck, brb.Dk, brb.Ek, brb.Fk, null);
        this.a = mn8Var;
        mn8 mn8Var2 = new mn8(brb.Wk, brb.Xk, -1, -1, null);
        this.b = mn8Var.f;
        this.e = a.b.getDrawable(R.drawable.msg_premium_liststar).mutate();
        this.f = c(a.b.getDrawable(R.drawable.msg_settings_premium), mn8Var);
        this.h = c(a.b.getDrawable(R.drawable.msg_settings_premium), mn8Var2);
        this.g = c(a.b.getDrawable(R.drawable.msg_premium_normal), mn8Var);
        this.d = a.b.getDrawable(R.drawable.msg_premium_liststar).mutate();
        mn8Var.a();
        b();
    }

    public static ln8 c(Drawable drawable, mn8 mn8Var) {
        if (drawable == null) {
            return null;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int minimumHeight = drawable.getMinimumHeight();
        Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, minimumHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, intrinsicWidth, minimumHeight);
        drawable.draw(canvas);
        mn8Var.f.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        mn8Var.d(0, -intrinsicWidth, 0, intrinsicWidth, 0.0f, minimumHeight);
        canvas.drawRect(0.0f, 0.0f, intrinsicWidth, minimumHeight, mn8Var.f);
        mn8Var.f.setXfermode(null);
        int[] iArr = mn8Var.l;
        ln8 ln8Var = new ln8(a.b.getResources(), createBitmap);
        ln8Var.b = drawable;
        int[] iArr2 = new int[iArr.length];
        ln8Var.a = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return ln8Var;
    }

    public static nn8 d() {
        nn8 nn8Var = j;
        if (nn8Var != null) {
            return nn8Var;
        }
        nn8 nn8Var2 = new nn8();
        j = nn8Var2;
        return nn8Var2;
    }

    public final ln8 a(ln8 ln8Var) {
        mn8 mn8Var = this.a;
        int[] iArr = mn8Var.l;
        int i = iArr[0];
        int[] iArr2 = ln8Var.a;
        return (i == iArr2[0] && iArr[1] == iArr2[1] && iArr[2] == iArr2[2] && iArr[3] == iArr2[3]) ? ln8Var : c(ln8Var.b, mn8Var);
    }

    public final void b() {
        int i = brb.z9;
        if (brb.w0(null, i, false) != this.i) {
            this.i = brb.w0(null, i, false);
            this.e.setColorFilter(new PorterDuffColorFilter(this.i, PorterDuff.Mode.MULTIPLY));
        }
        this.f = a(this.f);
        this.g = a(this.g);
    }

    public final Paint e() {
        if (!ye7.t1(aec.t0).N3()) {
            return this.b;
        }
        Paint paint = this.c;
        if (paint == null) {
            paint = new Paint(1);
            this.c = paint;
        }
        paint.setColor(brb.w0(null, brb.Fi, false));
        return this.c;
    }

    public final void f(float f, float f2, int i, int i2) {
        this.a.d(0, f, 0, i, f2, i2);
    }
}
