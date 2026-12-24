// default package

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cf0 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ hf0 b;
    public final /* synthetic */ Runnable[] c;
    public final /* synthetic */ iy5 d;
    public final /* synthetic */ int e;
    public final /* synthetic */ z6e[] f;

    public /* synthetic */ cf0(hf0 hf0Var, iy5 iy5Var, Runnable[] runnableArr, int i, z6e[] z6eVarArr) {
        this.b = hf0Var;
        this.d = iy5Var;
        this.c = runnableArr;
        this.e = i;
        this.f = z6eVarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                hf0 hf0Var = this.b;
                iy5 iy5Var = this.d;
                Runnable[] runnableArr = this.c;
                int i = this.e;
                z6e[] z6eVarArr = this.f;
                try {
                    GradientDrawable.Orientation orientation = hf0Var.getOrientation();
                    int[] iArr = hf0Var.a;
                    int i2 = iy5Var.a;
                    int i3 = iy5Var.b;
                    Rect d = hf0.d(orientation, i2, i3);
                    Bitmap createBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
                    Utilities.drawDitheredGradient(createBitmap, iArr, d.left, d.top, d.right, d.bottom);
                    bm.g3(new of((Object) hf0Var, (Object) runnableArr, (Object) createBitmap, (Object) iy5Var, i, (Object) z6eVarArr, (byte) 2));
                    return;
                } catch (Throwable th) {
                    bm.g3(new cf0(hf0Var, runnableArr, iy5Var, i, z6eVarArr));
                    throw th;
                }
            default:
                this.b.e(this.c, null, this.d, this.e, this.f);
                return;
        }
    }

    public /* synthetic */ cf0(hf0 hf0Var, Runnable[] runnableArr, iy5 iy5Var, int i, z6e[] z6eVarArr) {
        this.b = hf0Var;
        this.c = runnableArr;
        this.d = iy5Var;
        this.e = i;
        this.f = z6eVarArr;
    }
}
