// default package

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bf0 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ gf0 b;
    public final /* synthetic */ Runnable[] c;
    public final /* synthetic */ yw5 d;
    public final /* synthetic */ int e;
    public final /* synthetic */ w1e[] f;

    public /* synthetic */ bf0(gf0 gf0Var, yw5 yw5Var, Runnable[] runnableArr, int i, w1e[] w1eVarArr) {
        this.b = gf0Var;
        this.d = yw5Var;
        this.c = runnableArr;
        this.e = i;
        this.f = w1eVarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                gf0 gf0Var = this.b;
                yw5 yw5Var = this.d;
                Runnable[] runnableArr = this.c;
                int i = this.e;
                w1e[] w1eVarArr = this.f;
                try {
                    GradientDrawable.Orientation orientation = gf0Var.getOrientation();
                    int[] iArr = gf0Var.a;
                    int i2 = yw5Var.a;
                    int i3 = yw5Var.b;
                    Rect d = gf0.d(orientation, i2, i3);
                    Bitmap createBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
                    Utilities.drawDitheredGradient(createBitmap, iArr, d.left, d.top, d.right, d.bottom);
                    bm.f3(new of((Object) gf0Var, (Object) runnableArr, (Object) createBitmap, (Object) yw5Var, i, (Object) w1eVarArr, (byte) 2));
                    return;
                } catch (Throwable th) {
                    bm.f3(new bf0(gf0Var, runnableArr, yw5Var, i, w1eVarArr));
                    throw th;
                }
            default:
                this.b.e(this.c, null, this.d, this.e, this.f);
                return;
        }
    }

    public /* synthetic */ bf0(gf0 gf0Var, Runnable[] runnableArr, yw5 yw5Var, int i, w1e[] w1eVarArr) {
        this.b = gf0Var;
        this.c = runnableArr;
        this.d = yw5Var;
        this.e = i;
        this.f = w1eVarArr;
    }
}
