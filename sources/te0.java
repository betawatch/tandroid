// default package

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class te0 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ ye0 b;
    public final /* synthetic */ Runnable[] c;
    public final /* synthetic */ gt5 d;
    public final /* synthetic */ int e;
    public final /* synthetic */ vvd[] f;

    public /* synthetic */ te0(ye0 ye0Var, gt5 gt5Var, Runnable[] runnableArr, int i, vvd[] vvdVarArr) {
        this.b = ye0Var;
        this.d = gt5Var;
        this.c = runnableArr;
        this.e = i;
        this.f = vvdVarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ye0 ye0Var = this.b;
                gt5 gt5Var = this.d;
                Runnable[] runnableArr = this.c;
                int i = this.e;
                vvd[] vvdVarArr = this.f;
                try {
                    GradientDrawable.Orientation orientation = ye0Var.getOrientation();
                    int[] iArr = ye0Var.a;
                    int i2 = gt5Var.a;
                    int i3 = gt5Var.b;
                    Rect d = ye0.d(orientation, i2, i3);
                    Bitmap createBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
                    Utilities.drawDitheredGradient(createBitmap, iArr, d.left, d.top, d.right, d.bottom);
                    hm.c3(new uf((Object) ye0Var, (Object) runnableArr, (Object) createBitmap, (Object) gt5Var, i, (Object) vvdVarArr, (byte) 2));
                    return;
                } catch (Throwable th) {
                    hm.c3(new te0(ye0Var, runnableArr, gt5Var, i, vvdVarArr));
                    throw th;
                }
            default:
                this.b.e(this.c, null, this.d, this.e, this.f);
                return;
        }
    }

    public /* synthetic */ te0(ye0 ye0Var, Runnable[] runnableArr, gt5 gt5Var, int i, vvd[] vvdVarArr) {
        this.b = ye0Var;
        this.c = runnableArr;
        this.d = gt5Var;
        this.e = i;
        this.f = vvdVarArr;
    }
}
