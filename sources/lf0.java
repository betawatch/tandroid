// default package

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class lf0 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ qf0 b;
    public final /* synthetic */ Runnable[] c;
    public final /* synthetic */ cv5 d;
    public final /* synthetic */ int e;
    public final /* synthetic */ p2h[] f;

    public /* synthetic */ lf0(qf0 qf0Var, cv5 cv5Var, Runnable[] runnableArr, int i, p2h[] p2hVarArr) {
        this.b = qf0Var;
        this.d = cv5Var;
        this.c = runnableArr;
        this.e = i;
        this.f = p2hVarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                qf0 qf0Var = this.b;
                cv5 cv5Var = this.d;
                Runnable[] runnableArr = this.c;
                int i = this.e;
                p2h[] p2hVarArr = this.f;
                try {
                    GradientDrawable.Orientation orientation = qf0Var.getOrientation();
                    int[] iArr = qf0Var.a;
                    int i2 = cv5Var.a;
                    int i3 = cv5Var.b;
                    Rect d = qf0.d(orientation, i2, i3);
                    Bitmap createBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
                    Utilities.drawDitheredGradient(createBitmap, iArr, d.left, d.top, d.right, d.bottom);
                    pm.h3(new rg((Object) qf0Var, (Object) runnableArr, (Object) createBitmap, (Object) cv5Var, i, (Object) p2hVarArr, (byte) 2));
                    return;
                } catch (Throwable th) {
                    pm.h3(new lf0(qf0Var, runnableArr, cv5Var, i, p2hVarArr));
                    throw th;
                }
            default:
                this.b.e(this.c, null, this.d, this.e, this.f);
                return;
        }
    }

    public /* synthetic */ lf0(qf0 qf0Var, Runnable[] runnableArr, cv5 cv5Var, int i, p2h[] p2hVarArr) {
        this.b = qf0Var;
        this.c = runnableArr;
        this.d = cv5Var;
        this.e = i;
        this.f = p2hVarArr;
    }
}
