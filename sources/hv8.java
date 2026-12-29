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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class hv8 {
    public static hv8 j;
    public final gv8 a;
    public final Paint b;
    public Paint c;
    public final Drawable d;
    public final Drawable e;
    public fv8 f;
    public fv8 g;
    public final fv8 h;
    public int i;

    public hv8() {
        gv8 gv8Var = new gv8(yle.uk, yle.vk, yle.wk, yle.xk, null);
        this.a = gv8Var;
        gv8 gv8Var2 = new gv8(yle.Ok, yle.Pk, -1, -1, null);
        this.b = gv8Var.f;
        this.e = a.b.getDrawable(R.drawable.msg_premium_liststar).mutate();
        this.f = c(a.b.getDrawable(R.drawable.msg_settings_premium), gv8Var);
        this.h = c(a.b.getDrawable(R.drawable.msg_settings_premium), gv8Var2);
        this.g = c(a.b.getDrawable(R.drawable.msg_premium_normal), gv8Var);
        this.d = a.b.getDrawable(R.drawable.msg_premium_liststar).mutate();
        gv8Var.a();
        b();
    }

    public static fv8 c(Drawable drawable, gv8 gv8Var) {
        if (drawable == null) {
            return null;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int minimumHeight = drawable.getMinimumHeight();
        Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, minimumHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, intrinsicWidth, minimumHeight);
        drawable.draw(canvas);
        gv8Var.f.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        gv8Var.d(0, -intrinsicWidth, 0, intrinsicWidth, 0.0f, minimumHeight);
        canvas.drawRect(0.0f, 0.0f, intrinsicWidth, minimumHeight, gv8Var.f);
        gv8Var.f.setXfermode(null);
        int[] iArr = gv8Var.l;
        fv8 fv8Var = new fv8(a.b.getResources(), createBitmap);
        fv8Var.b = drawable;
        int[] iArr2 = new int[iArr.length];
        fv8Var.a = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return fv8Var;
    }

    public static hv8 d() {
        hv8 hv8Var = j;
        if (hv8Var != null) {
            return hv8Var;
        }
        hv8 hv8Var2 = new hv8();
        j = hv8Var2;
        return hv8Var2;
    }

    public final fv8 a(fv8 fv8Var) {
        gv8 gv8Var = this.a;
        int[] iArr = gv8Var.l;
        int i = iArr[0];
        int[] iArr2 = fv8Var.a;
        return (i == iArr2[0] && iArr[1] == iArr2[1] && iArr[2] == iArr2[2] && iArr[3] == iArr2[3]) ? fv8Var : c(fv8Var.b, gv8Var);
    }

    public final void b() {
        int i = yle.t9;
        if (yle.v0(null, i, false) != this.i) {
            this.i = yle.v0(null, i, false);
            this.e.setColorFilter(new PorterDuffColorFilter(this.i, PorterDuff.Mode.MULTIPLY));
        }
        this.f = a(this.f);
        this.g = a(this.g);
    }

    public final Paint e() {
        if (!mk7.w1(t9f.w0).R3()) {
            return this.b;
        }
        Paint paint = this.c;
        if (paint == null) {
            paint = new Paint(1);
            this.c = paint;
        }
        paint.setColor(yle.v0(null, yle.xi, false));
        return this.c;
    }

    public final void f(float f, float f2, int i, int i2) {
        this.a.d(0, f, 0, i, f2, i2);
    }
}
