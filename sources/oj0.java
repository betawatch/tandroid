// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.text.TextUtils;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class oj0 {
    public Object a;
    public boolean b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public oj0(Context context, mj0 mj0Var, zob zobVar) {
        this.a = context;
        this.c = mj0Var;
        this.d = zobVar;
        this.e = new juf(this, true);
        this.f = new juf(this, false);
    }

    public final void a() {
        this.a = null;
        if (((kga) this.f) != null) {
            Utilities.e.a((kga) this.f);
        }
        Bitmap bitmap = (Bitmap) this.c;
        if (bitmap != null && !bitmap.isRecycled()) {
            ((Bitmap) this.c).recycle();
        }
        this.c = null;
    }

    public final Bitmap b(iu5 iu5Var) {
        if (iu5Var == null) {
            return null;
        }
        return c(iu5Var.c, iu5Var.a, iu5Var.e, 0, false);
    }

    public final Bitmap c(Bitmap bitmap, String str, int i, int i2, boolean z) {
        if (bitmap == null || bitmap.isRecycled()) {
            return null;
        }
        if (TextUtils.equals((String) this.a, str)) {
            Bitmap bitmap2 = (Bitmap) this.c;
            if (bitmap2 != null) {
                return bitmap2;
            }
            if (((kga) this.f) != null) {
                return null;
            }
        }
        if (((kga) this.f) != null) {
            Utilities.e.a((kga) this.f);
        }
        this.a = str;
        wr3 wr3Var = Utilities.e;
        kga kgaVar = new kga(this, bitmap, i, i2, str, z);
        this.f = kgaVar;
        wr3Var.b(kgaVar);
        return (Bitmap) this.c;
    }

    public final Bitmap d(ImageReceiver imageReceiver) {
        if (imageReceiver == null) {
            return null;
        }
        return c(imageReceiver.m(), imageReceiver.R, imageReceiver.V, imageReceiver.W, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public oj0(int i, Runnable runnable) {
        Paint paint = new Paint(1);
        this.d = paint;
        this.b = i;
        this.e = runnable;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }
}
