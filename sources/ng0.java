// default package

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ng0 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ sg0 b;
    public final /* synthetic */ Runnable[] c;
    public final /* synthetic */ h46 d;
    public final /* synthetic */ int e;
    public final /* synthetic */ dhe[] f;

    public /* synthetic */ ng0(sg0 sg0Var, h46 h46Var, Runnable[] runnableArr, int i, dhe[] dheVarArr) {
        this.b = sg0Var;
        this.d = h46Var;
        this.c = runnableArr;
        this.e = i;
        this.f = dheVarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                sg0 sg0Var = this.b;
                h46 h46Var = this.d;
                Runnable[] runnableArr = this.c;
                int i = this.e;
                dhe[] dheVarArr = this.f;
                try {
                    GradientDrawable.Orientation orientation = sg0Var.getOrientation();
                    int[] iArr = sg0Var.a;
                    int i2 = h46Var.a;
                    int i3 = h46Var.b;
                    Rect d = sg0.d(orientation, i2, i3);
                    Bitmap createBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
                    Utilities.drawDitheredGradient(createBitmap, iArr, d.left, d.top, d.right, d.bottom);
                    cn.g3(new pg((Object) sg0Var, (Object) runnableArr, (Object) createBitmap, (Object) h46Var, i, (Object) dheVarArr, (byte) 2));
                    return;
                } catch (Throwable th) {
                    cn.g3(new ng0(sg0Var, runnableArr, h46Var, i, dheVarArr));
                    throw th;
                }
            default:
                this.b.e(this.c, null, this.d, this.e, this.f);
                return;
        }
    }

    public /* synthetic */ ng0(sg0 sg0Var, Runnable[] runnableArr, h46 h46Var, int i, dhe[] dheVarArr) {
        this.b = sg0Var;
        this.c = runnableArr;
        this.d = h46Var;
        this.e = i;
        this.f = dheVarArr;
    }
}
