// default package

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class re0 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ we0 b;
    public final /* synthetic */ Runnable[] c;
    public final /* synthetic */ hv5 d;
    public final /* synthetic */ int e;
    public final /* synthetic */ jzd[] f;

    public /* synthetic */ re0(we0 we0Var, hv5 hv5Var, Runnable[] runnableArr, int i, jzd[] jzdVarArr) {
        this.b = we0Var;
        this.d = hv5Var;
        this.c = runnableArr;
        this.e = i;
        this.f = jzdVarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                we0 we0Var = this.b;
                hv5 hv5Var = this.d;
                Runnable[] runnableArr = this.c;
                int i = this.e;
                jzd[] jzdVarArr = this.f;
                try {
                    GradientDrawable.Orientation orientation = we0Var.getOrientation();
                    int[] iArr = we0Var.a;
                    int i2 = hv5Var.a;
                    int i3 = hv5Var.b;
                    Rect d = we0.d(orientation, i2, i3);
                    Bitmap createBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
                    Utilities.drawDitheredGradient(createBitmap, iArr, d.left, d.top, d.right, d.bottom);
                    pl.e3(new bf((Object) we0Var, (Object) runnableArr, (Object) createBitmap, (Object) hv5Var, i, (Object) jzdVarArr, (byte) 2));
                    return;
                } catch (Throwable th) {
                    pl.e3(new re0(we0Var, runnableArr, hv5Var, i, jzdVarArr));
                    throw th;
                }
            default:
                this.b.e(this.c, null, this.d, this.e, this.f);
                return;
        }
    }

    public /* synthetic */ re0(we0 we0Var, Runnable[] runnableArr, hv5 hv5Var, int i, jzd[] jzdVarArr) {
        this.b = we0Var;
        this.c = runnableArr;
        this.d = hv5Var;
        this.e = i;
        this.f = jzdVarArr;
    }
}
