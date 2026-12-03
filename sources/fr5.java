// default package

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class fr5 {
    public String a;
    public final boolean b;
    public Bitmap c;
    public Drawable d;
    public int e;

    public fr5(Bitmap bitmap, String str, int i) {
        this.c = bitmap;
        this.a = str;
        this.e = i;
        if (str != null) {
            br5.z().D(this.a);
        }
    }

    public final void a() {
        Bitmap bitmap;
        if (this.a == null) {
            if (this.b && (bitmap = this.c) != null) {
                bitmap.recycle();
            }
            this.c = null;
            this.d = null;
            return;
        }
        boolean l = br5.z().l(this.a);
        if (!br5.z().F(this.a, false) && l) {
            Bitmap bitmap2 = this.c;
            if (bitmap2 != null) {
                bitmap2.recycle();
            } else {
                Drawable drawable = this.d;
                if (drawable != null) {
                    if (drawable instanceof k79) {
                        ((k79) drawable).y(false);
                    } else if (drawable instanceof sm) {
                        ((sm) drawable).u();
                    } else if (drawable instanceof BitmapDrawable) {
                        ((BitmapDrawable) drawable).getBitmap().recycle();
                    }
                }
            }
        }
        this.a = null;
        this.c = null;
        this.d = null;
    }

    public fr5(Bitmap bitmap) {
        this.c = bitmap;
        this.b = true;
    }
}
