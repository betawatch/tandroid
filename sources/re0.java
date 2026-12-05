// default package

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class re0 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ we0 b;
    public final /* synthetic */ Runnable[] c;
    public final /* synthetic */ pv5 d;
    public final /* synthetic */ int e;
    public final /* synthetic */ z0e[] f;

    public /* synthetic */ re0(we0 we0Var, pv5 pv5Var, Runnable[] runnableArr, int i, z0e[] z0eVarArr) {
        this.b = we0Var;
        this.d = pv5Var;
        this.c = runnableArr;
        this.e = i;
        this.f = z0eVarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                we0 we0Var = this.b;
                pv5 pv5Var = this.d;
                Runnable[] runnableArr = this.c;
                int i = this.e;
                z0e[] z0eVarArr = this.f;
                try {
                    GradientDrawable.Orientation orientation = we0Var.getOrientation();
                    int[] iArr = we0Var.a;
                    int i2 = pv5Var.a;
                    int i3 = pv5Var.b;
                    Rect d = we0.d(orientation, i2, i3);
                    Bitmap createBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
                    Utilities.drawDitheredGradient(createBitmap, iArr, d.left, d.top, d.right, d.bottom);
                    pl.e3(new bf((Object) we0Var, (Object) runnableArr, (Object) createBitmap, (Object) pv5Var, i, (Object) z0eVarArr, (byte) 2));
                    return;
                } catch (Throwable th) {
                    pl.e3(new re0(we0Var, runnableArr, pv5Var, i, z0eVarArr));
                    throw th;
                }
            default:
                this.b.e(this.c, null, this.d, this.e, this.f);
                return;
        }
    }

    public /* synthetic */ re0(we0 we0Var, Runnable[] runnableArr, pv5 pv5Var, int i, z0e[] z0eVarArr) {
        this.b = we0Var;
        this.c = runnableArr;
        this.d = pv5Var;
        this.e = i;
        this.f = z0eVarArr;
    }
}
