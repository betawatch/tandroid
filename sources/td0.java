// default package

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class td0 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ yd0 b;
    public final /* synthetic */ Runnable[] c;
    public final /* synthetic */ ot5 d;
    public final /* synthetic */ int e;
    public final /* synthetic */ gxd[] f;

    public /* synthetic */ td0(yd0 yd0Var, ot5 ot5Var, Runnable[] runnableArr, int i, gxd[] gxdVarArr) {
        this.b = yd0Var;
        this.d = ot5Var;
        this.c = runnableArr;
        this.e = i;
        this.f = gxdVarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                yd0 yd0Var = this.b;
                ot5 ot5Var = this.d;
                Runnable[] runnableArr = this.c;
                int i = this.e;
                gxd[] gxdVarArr = this.f;
                try {
                    GradientDrawable.Orientation orientation = yd0Var.getOrientation();
                    int[] iArr = yd0Var.a;
                    int i2 = ot5Var.a;
                    int i3 = ot5Var.b;
                    Rect d = yd0.d(orientation, i2, i3);
                    Bitmap createBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
                    Utilities.drawDitheredGradient(createBitmap, iArr, d.left, d.top, d.right, d.bottom);
                    hl.d3(new te((Object) yd0Var, (Object) runnableArr, (Object) createBitmap, (Object) ot5Var, i, (Object) gxdVarArr, (byte) 2));
                    return;
                } catch (Throwable th) {
                    hl.d3(new td0(yd0Var, runnableArr, ot5Var, i, gxdVarArr));
                    throw th;
                }
            default:
                this.b.e(this.c, null, this.d, this.e, this.f);
                return;
        }
    }

    public /* synthetic */ td0(yd0 yd0Var, Runnable[] runnableArr, ot5 ot5Var, int i, gxd[] gxdVarArr) {
        this.b = yd0Var;
        this.c = runnableArr;
        this.d = ot5Var;
        this.e = i;
        this.f = gxdVarArr;
    }
}
