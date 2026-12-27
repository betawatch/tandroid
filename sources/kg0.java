// default package

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kg0 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ pg0 b;
    public final /* synthetic */ Runnable[] c;
    public final /* synthetic */ x36 d;
    public final /* synthetic */ int e;
    public final /* synthetic */ zyf[] f;

    public /* synthetic */ kg0(pg0 pg0Var, x36 x36Var, Runnable[] runnableArr, int i, zyf[] zyfVarArr) {
        this.b = pg0Var;
        this.d = x36Var;
        this.c = runnableArr;
        this.e = i;
        this.f = zyfVarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                pg0 pg0Var = this.b;
                x36 x36Var = this.d;
                Runnable[] runnableArr = this.c;
                int i = this.e;
                zyf[] zyfVarArr = this.f;
                try {
                    GradientDrawable.Orientation orientation = pg0Var.getOrientation();
                    int[] iArr = pg0Var.a;
                    int i2 = x36Var.a;
                    int i3 = x36Var.b;
                    Rect d = pg0.d(orientation, i2, i3);
                    Bitmap createBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
                    Utilities.drawDitheredGradient(createBitmap, iArr, d.left, d.top, d.right, d.bottom);
                    an.h3(new og((Object) pg0Var, (Object) runnableArr, (Object) createBitmap, (Object) x36Var, i, (Object) zyfVarArr, (byte) 2));
                    return;
                } catch (Throwable th) {
                    an.h3(new kg0(pg0Var, runnableArr, x36Var, i, zyfVarArr));
                    throw th;
                }
            default:
                this.b.e(this.c, null, this.d, this.e, this.f);
                return;
        }
    }

    public /* synthetic */ kg0(pg0 pg0Var, Runnable[] runnableArr, x36 x36Var, int i, zyf[] zyfVarArr) {
        this.b = pg0Var;
        this.c = runnableArr;
        this.d = x36Var;
        this.e = i;
        this.f = zyfVarArr;
    }
}
