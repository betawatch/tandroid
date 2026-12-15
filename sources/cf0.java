// default package

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cf0 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ hf0 b;
    public final /* synthetic */ Runnable[] c;
    public final /* synthetic */ xx5 d;
    public final /* synthetic */ int e;
    public final /* synthetic */ v3e[] f;

    public /* synthetic */ cf0(hf0 hf0Var, xx5 xx5Var, Runnable[] runnableArr, int i, v3e[] v3eVarArr) {
        this.b = hf0Var;
        this.d = xx5Var;
        this.c = runnableArr;
        this.e = i;
        this.f = v3eVarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                hf0 hf0Var = this.b;
                xx5 xx5Var = this.d;
                Runnable[] runnableArr = this.c;
                int i = this.e;
                v3e[] v3eVarArr = this.f;
                try {
                    GradientDrawable.Orientation orientation = hf0Var.getOrientation();
                    int[] iArr = hf0Var.a;
                    int i2 = xx5Var.a;
                    int i3 = xx5Var.b;
                    Rect d = hf0.d(orientation, i2, i3);
                    Bitmap createBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
                    Utilities.drawDitheredGradient(createBitmap, iArr, d.left, d.top, d.right, d.bottom);
                    bm.f3(new of((Object) hf0Var, (Object) runnableArr, (Object) createBitmap, (Object) xx5Var, i, (Object) v3eVarArr, (byte) 2));
                    return;
                } catch (Throwable th) {
                    bm.f3(new cf0(hf0Var, runnableArr, xx5Var, i, v3eVarArr));
                    throw th;
                }
            default:
                this.b.e(this.c, null, this.d, this.e, this.f);
                return;
        }
    }

    public /* synthetic */ cf0(hf0 hf0Var, Runnable[] runnableArr, xx5 xx5Var, int i, v3e[] v3eVarArr) {
        this.b = hf0Var;
        this.c = runnableArr;
        this.d = xx5Var;
        this.e = i;
        this.f = v3eVarArr;
    }
}
