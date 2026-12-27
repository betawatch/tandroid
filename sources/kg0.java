// default package

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kg0 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ pg0 b;
    public final /* synthetic */ Runnable[] c;
    public final /* synthetic */ z36 d;
    public final /* synthetic */ int e;
    public final /* synthetic */ k0g[] f;

    public /* synthetic */ kg0(pg0 pg0Var, z36 z36Var, Runnable[] runnableArr, int i, k0g[] k0gVarArr) {
        this.b = pg0Var;
        this.d = z36Var;
        this.c = runnableArr;
        this.e = i;
        this.f = k0gVarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                pg0 pg0Var = this.b;
                z36 z36Var = this.d;
                Runnable[] runnableArr = this.c;
                int i = this.e;
                k0g[] k0gVarArr = this.f;
                try {
                    GradientDrawable.Orientation orientation = pg0Var.getOrientation();
                    int[] iArr = pg0Var.a;
                    int i2 = z36Var.a;
                    int i3 = z36Var.b;
                    Rect d = pg0.d(orientation, i2, i3);
                    Bitmap createBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
                    Utilities.drawDitheredGradient(createBitmap, iArr, d.left, d.top, d.right, d.bottom);
                    an.h3(new og((Object) pg0Var, (Object) runnableArr, (Object) createBitmap, (Object) z36Var, i, (Object) k0gVarArr, (byte) 2));
                    return;
                } catch (Throwable th) {
                    an.h3(new kg0(pg0Var, runnableArr, z36Var, i, k0gVarArr));
                    throw th;
                }
            default:
                this.b.e(this.c, null, this.d, this.e, this.f);
                return;
        }
    }

    public /* synthetic */ kg0(pg0 pg0Var, Runnable[] runnableArr, z36 z36Var, int i, k0g[] k0gVarArr) {
        this.b = pg0Var;
        this.c = runnableArr;
        this.d = z36Var;
        this.e = i;
        this.f = k0gVarArr;
    }
}
