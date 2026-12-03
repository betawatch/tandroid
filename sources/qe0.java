// default package

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qe0 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ ve0 b;
    public final /* synthetic */ Runnable[] c;
    public final /* synthetic */ fv5 d;
    public final /* synthetic */ int e;
    public final /* synthetic */ jzd[] f;

    public /* synthetic */ qe0(ve0 ve0Var, fv5 fv5Var, Runnable[] runnableArr, int i, jzd[] jzdVarArr) {
        this.b = ve0Var;
        this.d = fv5Var;
        this.c = runnableArr;
        this.e = i;
        this.f = jzdVarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ve0 ve0Var = this.b;
                fv5 fv5Var = this.d;
                Runnable[] runnableArr = this.c;
                int i = this.e;
                jzd[] jzdVarArr = this.f;
                try {
                    GradientDrawable.Orientation orientation = ve0Var.getOrientation();
                    int[] iArr = ve0Var.a;
                    int i2 = fv5Var.a;
                    int i3 = fv5Var.b;
                    Rect d = ve0.d(orientation, i2, i3);
                    Bitmap createBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
                    Utilities.drawDitheredGradient(createBitmap, iArr, d.left, d.top, d.right, d.bottom);
                    ol.d3(new af((Object) ve0Var, (Object) runnableArr, (Object) createBitmap, (Object) fv5Var, i, (Object) jzdVarArr, (byte) 2));
                    return;
                } catch (Throwable th) {
                    ol.d3(new qe0(ve0Var, runnableArr, fv5Var, i, jzdVarArr));
                    throw th;
                }
            default:
                this.b.e(this.c, null, this.d, this.e, this.f);
                return;
        }
    }

    public /* synthetic */ qe0(ve0 ve0Var, Runnable[] runnableArr, fv5 fv5Var, int i, jzd[] jzdVarArr) {
        this.b = ve0Var;
        this.c = runnableArr;
        this.d = fv5Var;
        this.e = i;
        this.f = jzdVarArr;
    }
}
