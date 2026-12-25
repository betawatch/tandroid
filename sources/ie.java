// default package

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Point;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ie implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ef b;

    public /* synthetic */ ie(ef efVar, byte b) {
        this.a = b;
        this.b = efVar;
    }

    @Override // cxc
    public final void a(Object obj) {
        byte b = this.a;
        ef efVar = this.b;
        switch (b) {
            case 0:
                Bitmap bitmap = (Bitmap) obj;
                if (bitmap != null) {
                    eb5 eb5Var = new eb5();
                    efVar.F0 = eb5Var;
                    eb5Var.b(bitmap);
                    Matrix matrix = new Matrix();
                    Point point = cn.q;
                    matrix.setScale(point.x / bitmap.getWidth(), ((point.y + cn.m) + cn.n) / bitmap.getHeight());
                    efVar.F0.c(matrix);
                    efVar.G0.set(matrix);
                    eb5 eb5Var2 = efVar.F0;
                    jo0 jo0Var = new jo0(eb5Var2, eb5Var2, eb5Var2);
                    qe qeVar = efVar.b1;
                    mo0 mo0Var = new mo0(efVar.S0);
                    mo0Var.e = new je(efVar);
                    mo0Var.d(0, 0);
                    mo0Var.f(0, 0);
                    mo0Var.e(0, 0);
                    efVar.H0 = jo0Var.c(qeVar, mo0Var, false);
                    efVar.b1.invalidate();
                    break;
                }
                break;
            case 1:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                cn.g3(new ht6((Object) efVar, obj, (byte) 15));
                break;
            default:
                String str = (String) obj;
                if (str == null) {
                    efVar.r(300L);
                    break;
                } else {
                    fwc.j(fwc.k(), str);
                    break;
                }
        }
    }
}
