// default package

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class kf0 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ pf0 b;
    public final /* synthetic */ Runnable[] c;
    public final /* synthetic */ dt5 d;
    public final /* synthetic */ int e;
    public final /* synthetic */ i2h[] f;

    public /* synthetic */ kf0(pf0 pf0Var, dt5 dt5Var, Runnable[] runnableArr, int i, i2h[] i2hVarArr) {
        this.b = pf0Var;
        this.d = dt5Var;
        this.c = runnableArr;
        this.e = i;
        this.f = i2hVarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                pf0 pf0Var = this.b;
                dt5 dt5Var = this.d;
                Runnable[] runnableArr = this.c;
                int i = this.e;
                i2h[] i2hVarArr = this.f;
                try {
                    GradientDrawable.Orientation orientation = pf0Var.getOrientation();
                    int[] iArr = pf0Var.a;
                    int i2 = dt5Var.a;
                    int i3 = dt5Var.b;
                    Rect d = pf0.d(orientation, i2, i3);
                    Bitmap createBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
                    Utilities.drawDitheredGradient(createBitmap, iArr, d.left, d.top, d.right, d.bottom);
                    pm.h3(new ug((Object) pf0Var, (Object) runnableArr, (Object) createBitmap, (Object) dt5Var, i, (Object) i2hVarArr, (byte) 2));
                    return;
                } catch (Throwable th) {
                    pm.h3(new kf0(pf0Var, runnableArr, dt5Var, i, i2hVarArr));
                    throw th;
                }
            default:
                this.b.e(this.c, null, this.d, this.e, this.f);
                return;
        }
    }

    public /* synthetic */ kf0(pf0 pf0Var, Runnable[] runnableArr, dt5 dt5Var, int i, i2h[] i2hVarArr) {
        this.b = pf0Var;
        this.c = runnableArr;
        this.d = dt5Var;
        this.e = i;
        this.f = i2hVarArr;
    }
}
