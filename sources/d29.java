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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class d29 {
    public static d29 j;
    public final c29 a;
    public final Paint b;
    public Paint c;
    public final Drawable d;
    public final Drawable e;
    public b29 f;
    public b29 g;
    public final b29 h;
    public int i;

    public d29() {
        c29 c29Var = new c29(l8c.uk, l8c.vk, l8c.wk, l8c.xk, null);
        this.a = c29Var;
        c29 c29Var2 = new c29(l8c.Ok, l8c.Pk, -1, -1, null);
        this.b = c29Var.f;
        this.e = a.b.getDrawable(R.drawable.msg_premium_liststar).mutate();
        this.f = c(a.b.getDrawable(R.drawable.msg_settings_premium), c29Var);
        this.h = c(a.b.getDrawable(R.drawable.msg_settings_premium), c29Var2);
        this.g = c(a.b.getDrawable(R.drawable.msg_premium_normal), c29Var);
        this.d = a.b.getDrawable(R.drawable.msg_premium_liststar).mutate();
        c29Var.a();
        b();
    }

    public static b29 c(Drawable drawable, c29 c29Var) {
        if (drawable == null) {
            return null;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int minimumHeight = drawable.getMinimumHeight();
        Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, minimumHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, intrinsicWidth, minimumHeight);
        drawable.draw(canvas);
        c29Var.f.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        c29Var.d(0, -intrinsicWidth, 0, intrinsicWidth, 0.0f, minimumHeight);
        canvas.drawRect(0.0f, 0.0f, intrinsicWidth, minimumHeight, c29Var.f);
        c29Var.f.setXfermode(null);
        int[] iArr = c29Var.l;
        b29 b29Var = new b29(a.b.getResources(), createBitmap);
        b29Var.b = drawable;
        int[] iArr2 = new int[iArr.length];
        b29Var.a = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return b29Var;
    }

    public static d29 d() {
        d29 d29Var = j;
        if (d29Var != null) {
            return d29Var;
        }
        d29 d29Var2 = new d29();
        j = d29Var2;
        return d29Var2;
    }

    public final b29 a(b29 b29Var) {
        c29 c29Var = this.a;
        int[] iArr = c29Var.l;
        int i = iArr[0];
        int[] iArr2 = b29Var.a;
        return (i == iArr2[0] && iArr[1] == iArr2[1] && iArr[2] == iArr2[2] && iArr[3] == iArr2[3]) ? b29Var : c(b29Var.b, c29Var);
    }

    public final void b() {
        int i = l8c.t9;
        if (l8c.v0(null, i, false) != this.i) {
            this.i = l8c.v0(null, i, false);
            this.e.setColorFilter(new PorterDuffColorFilter(this.i, PorterDuff.Mode.MULTIPLY));
        }
        this.f = a(this.f);
        this.g = a(this.g);
    }

    public final Paint e() {
        if (!pq7.v1(hwc.w0).R3()) {
            return this.b;
        }
        Paint paint = this.c;
        if (paint == null) {
            paint = new Paint(1);
            this.c = paint;
        }
        paint.setColor(l8c.v0(null, l8c.xi, false));
        return this.c;
    }

    public final void f(float f, float f2, int i, int i2) {
        this.a.d(0, f, 0, i, f2, i2);
    }
}
