// default package

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class td0 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ yd0 b;
    public final /* synthetic */ Runnable[] c;
    public final /* synthetic */ ls5 d;
    public final /* synthetic */ int e;
    public final /* synthetic */ hvd[] f;

    public /* synthetic */ td0(yd0 yd0Var, ls5 ls5Var, Runnable[] runnableArr, int i, hvd[] hvdVarArr) {
        this.b = yd0Var;
        this.d = ls5Var;
        this.c = runnableArr;
        this.e = i;
        this.f = hvdVarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                yd0 yd0Var = this.b;
                ls5 ls5Var = this.d;
                Runnable[] runnableArr = this.c;
                int i = this.e;
                hvd[] hvdVarArr = this.f;
                try {
                    GradientDrawable.Orientation orientation = yd0Var.getOrientation();
                    int[] iArr = yd0Var.a;
                    int i2 = ls5Var.a;
                    int i3 = ls5Var.b;
                    Rect d = yd0.d(orientation, i2, i3);
                    Bitmap createBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
                    Utilities.drawDitheredGradient(createBitmap, iArr, d.left, d.top, d.right, d.bottom);
                    gl.d3(new se((Object) yd0Var, (Object) runnableArr, (Object) createBitmap, (Object) ls5Var, i, (Object) hvdVarArr, (byte) 2));
                    return;
                } catch (Throwable th) {
                    gl.d3(new td0(yd0Var, runnableArr, ls5Var, i, hvdVarArr));
                    throw th;
                }
            default:
                this.b.e(this.c, null, this.d, this.e, this.f);
                return;
        }
    }

    public /* synthetic */ td0(yd0 yd0Var, Runnable[] runnableArr, ls5 ls5Var, int i, hvd[] hvdVarArr) {
        this.b = yd0Var;
        this.c = runnableArr;
        this.d = ls5Var;
        this.e = i;
        this.f = hvdVarArr;
    }
}
