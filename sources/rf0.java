// default package

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rf0 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ wf0 b;
    public final /* synthetic */ Runnable[] c;
    public final /* synthetic */ ly5 d;
    public final /* synthetic */ int e;
    public final /* synthetic */ crg[] f;

    public /* synthetic */ rf0(wf0 wf0Var, ly5 ly5Var, Runnable[] runnableArr, int i, crg[] crgVarArr) {
        this.b = wf0Var;
        this.d = ly5Var;
        this.c = runnableArr;
        this.e = i;
        this.f = crgVarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                wf0 wf0Var = this.b;
                ly5 ly5Var = this.d;
                Runnable[] runnableArr = this.c;
                int i = this.e;
                crg[] crgVarArr = this.f;
                try {
                    GradientDrawable.Orientation orientation = wf0Var.getOrientation();
                    int[] iArr = wf0Var.a;
                    int i2 = ly5Var.a;
                    int i3 = ly5Var.b;
                    Rect d = wf0.d(orientation, i2, i3);
                    Bitmap createBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
                    Utilities.drawDitheredGradient(createBitmap, iArr, d.left, d.top, d.right, d.bottom);
                    nm.h3(new pg((Object) wf0Var, (Object) runnableArr, (Object) createBitmap, (Object) ly5Var, i, (Object) crgVarArr, (byte) 2));
                    return;
                } catch (Throwable th) {
                    nm.h3(new rf0(wf0Var, runnableArr, ly5Var, i, crgVarArr));
                    throw th;
                }
            default:
                this.b.e(this.c, null, this.d, this.e, this.f);
                return;
        }
    }

    public /* synthetic */ rf0(wf0 wf0Var, Runnable[] runnableArr, ly5 ly5Var, int i, crg[] crgVarArr) {
        this.b = wf0Var;
        this.c = runnableArr;
        this.d = ly5Var;
        this.e = i;
        this.f = crgVarArr;
    }
}
