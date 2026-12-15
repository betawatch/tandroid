// default package

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cf0 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ hf0 b;
    public final /* synthetic */ Runnable[] c;
    public final /* synthetic */ vx5 d;
    public final /* synthetic */ int e;
    public final /* synthetic */ t3e[] f;

    public /* synthetic */ cf0(hf0 hf0Var, vx5 vx5Var, Runnable[] runnableArr, int i, t3e[] t3eVarArr) {
        this.b = hf0Var;
        this.d = vx5Var;
        this.c = runnableArr;
        this.e = i;
        this.f = t3eVarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                hf0 hf0Var = this.b;
                vx5 vx5Var = this.d;
                Runnable[] runnableArr = this.c;
                int i = this.e;
                t3e[] t3eVarArr = this.f;
                try {
                    GradientDrawable.Orientation orientation = hf0Var.getOrientation();
                    int[] iArr = hf0Var.a;
                    int i2 = vx5Var.a;
                    int i3 = vx5Var.b;
                    Rect d = hf0.d(orientation, i2, i3);
                    Bitmap createBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
                    Utilities.drawDitheredGradient(createBitmap, iArr, d.left, d.top, d.right, d.bottom);
                    bm.f3(new of((Object) hf0Var, (Object) runnableArr, (Object) createBitmap, (Object) vx5Var, i, (Object) t3eVarArr, (byte) 2));
                    return;
                } catch (Throwable th) {
                    bm.f3(new cf0(hf0Var, runnableArr, vx5Var, i, t3eVarArr));
                    throw th;
                }
            default:
                this.b.e(this.c, null, this.d, this.e, this.f);
                return;
        }
    }

    public /* synthetic */ cf0(hf0 hf0Var, Runnable[] runnableArr, vx5 vx5Var, int i, t3e[] t3eVarArr) {
        this.b = hf0Var;
        this.c = runnableArr;
        this.d = vx5Var;
        this.e = i;
        this.f = t3eVarArr;
    }
}
