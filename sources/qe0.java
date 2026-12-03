// default package

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class qe0 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ ve0 b;
    public final /* synthetic */ Runnable[] c;
    public final /* synthetic */ gv5 d;
    public final /* synthetic */ int e;
    public final /* synthetic */ kzd[] f;

    public /* synthetic */ qe0(ve0 ve0Var, gv5 gv5Var, Runnable[] runnableArr, int i, kzd[] kzdVarArr) {
        this.b = ve0Var;
        this.d = gv5Var;
        this.c = runnableArr;
        this.e = i;
        this.f = kzdVarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ve0 ve0Var = this.b;
                gv5 gv5Var = this.d;
                Runnable[] runnableArr = this.c;
                int i = this.e;
                kzd[] kzdVarArr = this.f;
                try {
                    GradientDrawable.Orientation orientation = ve0Var.getOrientation();
                    int[] iArr = ve0Var.a;
                    int i2 = gv5Var.a;
                    int i3 = gv5Var.b;
                    Rect d = ve0.d(orientation, i2, i3);
                    Bitmap createBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
                    Utilities.drawDitheredGradient(createBitmap, iArr, d.left, d.top, d.right, d.bottom);
                    ol.d3(new af((Object) ve0Var, (Object) runnableArr, (Object) createBitmap, (Object) gv5Var, i, (Object) kzdVarArr, (byte) 2));
                    return;
                } catch (Throwable th) {
                    ol.d3(new qe0(ve0Var, runnableArr, gv5Var, i, kzdVarArr));
                    throw th;
                }
            default:
                this.b.e(this.c, null, this.d, this.e, this.f);
                return;
        }
    }

    public /* synthetic */ qe0(ve0 ve0Var, Runnable[] runnableArr, gv5 gv5Var, int i, kzd[] kzdVarArr) {
        this.b = ve0Var;
        this.c = runnableArr;
        this.d = gv5Var;
        this.e = i;
        this.f = kzdVarArr;
    }
}
