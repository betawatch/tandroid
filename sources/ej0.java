// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.text.TextUtils;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ej0 {
    public Object a;
    public boolean b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public ej0(Context context, bj0 bj0Var, dkb dkbVar) {
        this.a = context;
        this.c = bj0Var;
        this.d = dkbVar;
        this.e = new dof(this, true);
        this.f = new dof(this, false);
    }

    public final void a() {
        this.a = null;
        if (((eca) this.f) != null) {
            Utilities.e.a((eca) this.f);
        }
        Bitmap bitmap = (Bitmap) this.c;
        if (bitmap != null && !bitmap.isRecycled()) {
            ((Bitmap) this.c).recycle();
        }
        this.c = null;
    }

    public final Bitmap b(or5 or5Var) {
        if (or5Var == null) {
            return null;
        }
        return c(or5Var.c, or5Var.a, or5Var.e, 0, false);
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
            if (((eca) this.f) != null) {
                return null;
            }
        }
        if (((eca) this.f) != null) {
            Utilities.e.a((eca) this.f);
        }
        this.a = str;
        vq3 vq3Var = Utilities.e;
        eca ecaVar = new eca(this, bitmap, i, i2, str, z);
        this.f = ecaVar;
        vq3Var.b(ecaVar);
        return (Bitmap) this.c;
    }

    public final Bitmap d(ImageReceiver imageReceiver) {
        if (imageReceiver == null) {
            return null;
        }
        return c(imageReceiver.n(), imageReceiver.R, imageReceiver.V, imageReceiver.W, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ej0(int i, Runnable runnable) {
        Paint paint = new Paint(1);
        this.d = paint;
        this.b = i;
        this.e = runnable;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }
}
