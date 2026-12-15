// default package

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cf0 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ hf0 b;
    public final /* synthetic */ Runnable[] c;
    public final /* synthetic */ sx5 d;
    public final /* synthetic */ int e;
    public final /* synthetic */ h3e[] f;

    public /* synthetic */ cf0(hf0 hf0Var, sx5 sx5Var, Runnable[] runnableArr, int i, h3e[] h3eVarArr) {
        this.b = hf0Var;
        this.d = sx5Var;
        this.c = runnableArr;
        this.e = i;
        this.f = h3eVarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                hf0 hf0Var = this.b;
                sx5 sx5Var = this.d;
                Runnable[] runnableArr = this.c;
                int i = this.e;
                h3e[] h3eVarArr = this.f;
                try {
                    GradientDrawable.Orientation orientation = hf0Var.getOrientation();
                    int[] iArr = hf0Var.a;
                    int i2 = sx5Var.a;
                    int i3 = sx5Var.b;
                    Rect d = hf0.d(orientation, i2, i3);
                    Bitmap createBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
                    Utilities.drawDitheredGradient(createBitmap, iArr, d.left, d.top, d.right, d.bottom);
                    bm.f3(new of((Object) hf0Var, (Object) runnableArr, (Object) createBitmap, (Object) sx5Var, i, (Object) h3eVarArr, (byte) 2));
                    return;
                } catch (Throwable th) {
                    bm.f3(new cf0(hf0Var, runnableArr, sx5Var, i, h3eVarArr));
                    throw th;
                }
            default:
                this.b.e(this.c, null, this.d, this.e, this.f);
                return;
        }
    }

    public /* synthetic */ cf0(hf0 hf0Var, Runnable[] runnableArr, sx5 sx5Var, int i, h3e[] h3eVarArr) {
        this.b = hf0Var;
        this.c = runnableArr;
        this.d = sx5Var;
        this.e = i;
        this.f = h3eVarArr;
    }
}
