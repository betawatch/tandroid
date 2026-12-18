// default package

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nf0 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ sf0 b;
    public final /* synthetic */ Runnable[] c;
    public final /* synthetic */ a36 d;
    public final /* synthetic */ int e;
    public final /* synthetic */ nee[] f;

    public /* synthetic */ nf0(sf0 sf0Var, a36 a36Var, Runnable[] runnableArr, int i, nee[] neeVarArr) {
        this.b = sf0Var;
        this.d = a36Var;
        this.c = runnableArr;
        this.e = i;
        this.f = neeVarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                sf0 sf0Var = this.b;
                a36 a36Var = this.d;
                Runnable[] runnableArr = this.c;
                int i = this.e;
                nee[] neeVarArr = this.f;
                try {
                    GradientDrawable.Orientation orientation = sf0Var.getOrientation();
                    int[] iArr = sf0Var.a;
                    int i2 = a36Var.a;
                    int i3 = a36Var.b;
                    Rect d = sf0.d(orientation, i2, i3);
                    Bitmap createBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
                    Utilities.drawDitheredGradient(createBitmap, iArr, d.left, d.top, d.right, d.bottom);
                    cm.f3(new pf((Object) sf0Var, (Object) runnableArr, (Object) createBitmap, (Object) a36Var, i, (Object) neeVarArr, (byte) 2));
                    return;
                } catch (Throwable th) {
                    cm.f3(new nf0(sf0Var, runnableArr, a36Var, i, neeVarArr));
                    throw th;
                }
            default:
                this.b.e(this.c, null, this.d, this.e, this.f);
                return;
        }
    }

    public /* synthetic */ nf0(sf0 sf0Var, Runnable[] runnableArr, a36 a36Var, int i, nee[] neeVarArr) {
        this.b = sf0Var;
        this.c = runnableArr;
        this.d = a36Var;
        this.e = i;
        this.f = neeVarArr;
    }
}
