// default package

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class bf0 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ gf0 b;
    public final /* synthetic */ Runnable[] c;
    public final /* synthetic */ ww5 d;
    public final /* synthetic */ int e;
    public final /* synthetic */ p1e[] f;

    public /* synthetic */ bf0(gf0 gf0Var, ww5 ww5Var, Runnable[] runnableArr, int i, p1e[] p1eVarArr) {
        this.b = gf0Var;
        this.d = ww5Var;
        this.c = runnableArr;
        this.e = i;
        this.f = p1eVarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                gf0 gf0Var = this.b;
                ww5 ww5Var = this.d;
                Runnable[] runnableArr = this.c;
                int i = this.e;
                p1e[] p1eVarArr = this.f;
                try {
                    GradientDrawable.Orientation orientation = gf0Var.getOrientation();
                    int[] iArr = gf0Var.a;
                    int i2 = ww5Var.a;
                    int i3 = ww5Var.b;
                    Rect d = gf0.d(orientation, i2, i3);
                    Bitmap createBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
                    Utilities.drawDitheredGradient(createBitmap, iArr, d.left, d.top, d.right, d.bottom);
                    am.f3(new nf((Object) gf0Var, (Object) runnableArr, (Object) createBitmap, (Object) ww5Var, i, (Object) p1eVarArr, (byte) 2));
                    return;
                } catch (Throwable th) {
                    am.f3(new bf0(gf0Var, runnableArr, ww5Var, i, p1eVarArr));
                    throw th;
                }
            default:
                this.b.e(this.c, null, this.d, this.e, this.f);
                return;
        }
    }

    public /* synthetic */ bf0(gf0 gf0Var, Runnable[] runnableArr, ww5 ww5Var, int i, p1e[] p1eVarArr) {
        this.b = gf0Var;
        this.c = runnableArr;
        this.d = ww5Var;
        this.e = i;
        this.f = p1eVarArr;
    }
}
