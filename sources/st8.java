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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class st8 {
    public static st8 j;
    public final rt8 a;
    public final Paint b;
    public Paint c;
    public final Drawable d;
    public final Drawable e;
    public qt8 f;
    public qt8 g;
    public final qt8 h;
    public int i;

    public st8() {
        rt8 rt8Var = new rt8(vxb.uk, vxb.vk, vxb.wk, vxb.xk, null);
        this.a = rt8Var;
        rt8 rt8Var2 = new rt8(vxb.Ok, vxb.Pk, -1, -1, null);
        this.b = rt8Var.f;
        this.e = a.b.getDrawable(R.drawable.msg_premium_liststar).mutate();
        this.f = c(a.b.getDrawable(R.drawable.msg_settings_premium), rt8Var);
        this.h = c(a.b.getDrawable(R.drawable.msg_settings_premium), rt8Var2);
        this.g = c(a.b.getDrawable(R.drawable.msg_premium_normal), rt8Var);
        this.d = a.b.getDrawable(R.drawable.msg_premium_liststar).mutate();
        rt8Var.a();
        b();
    }

    public static qt8 c(Drawable drawable, rt8 rt8Var) {
        if (drawable == null) {
            return null;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int minimumHeight = drawable.getMinimumHeight();
        Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, minimumHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, intrinsicWidth, minimumHeight);
        drawable.draw(canvas);
        rt8Var.f.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        rt8Var.d(0, -intrinsicWidth, 0, intrinsicWidth, 0.0f, minimumHeight);
        canvas.drawRect(0.0f, 0.0f, intrinsicWidth, minimumHeight, rt8Var.f);
        rt8Var.f.setXfermode(null);
        int[] iArr = rt8Var.l;
        qt8 qt8Var = new qt8(a.b.getResources(), createBitmap);
        qt8Var.b = drawable;
        int[] iArr2 = new int[iArr.length];
        qt8Var.a = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return qt8Var;
    }

    public static st8 d() {
        st8 st8Var = j;
        if (st8Var != null) {
            return st8Var;
        }
        st8 st8Var2 = new st8();
        j = st8Var2;
        return st8Var2;
    }

    public final qt8 a(qt8 qt8Var) {
        rt8 rt8Var = this.a;
        int[] iArr = rt8Var.l;
        int i = iArr[0];
        int[] iArr2 = qt8Var.a;
        return (i == iArr2[0] && iArr[1] == iArr2[1] && iArr[2] == iArr2[2] && iArr[3] == iArr2[3]) ? qt8Var : c(qt8Var.b, rt8Var);
    }

    public final void b() {
        int i = vxb.t9;
        if (vxb.v0(null, i, false) != this.i) {
            this.i = vxb.v0(null, i, false);
            this.e.setColorFilter(new PorterDuffColorFilter(this.i, PorterDuff.Mode.MULTIPLY));
        }
        this.f = a(this.f);
        this.g = a(this.g);
    }

    public final Paint e() {
        if (!ij7.s1(wkc.t0).N3()) {
            return this.b;
        }
        Paint paint = this.c;
        if (paint == null) {
            paint = new Paint(1);
            this.c = paint;
        }
        paint.setColor(vxb.v0(null, vxb.xi, false));
        return this.c;
    }

    public final void f(float f, float f2, int i, int i2) {
        this.a.d(0, f, 0, i, f2, i2);
    }
}
