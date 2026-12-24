// default package

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Point;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ie implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ef b;

    public /* synthetic */ ie(ef efVar, byte b) {
        this.a = b;
        this.b = efVar;
    }

    @Override // kyc
    public final void a(Object obj) {
        byte b = this.a;
        ef efVar = this.b;
        switch (b) {
            case 0:
                Bitmap bitmap = (Bitmap) obj;
                if (bitmap != null) {
                    gb5 gb5Var = new gb5();
                    efVar.F0 = gb5Var;
                    gb5Var.b(bitmap);
                    Matrix matrix = new Matrix();
                    Point point = cn.q;
                    matrix.setScale(point.x / bitmap.getWidth(), ((point.y + cn.m) + cn.n) / bitmap.getHeight());
                    efVar.F0.c(matrix);
                    efVar.G0.set(matrix);
                    gb5 gb5Var2 = efVar.F0;
                    ko0 ko0Var = new ko0(gb5Var2, gb5Var2, gb5Var2);
                    qe qeVar = efVar.b1;
                    no0 no0Var = new no0(efVar.S0);
                    no0Var.e = new je(efVar);
                    no0Var.d(0, 0);
                    no0Var.f(0, 0);
                    no0Var.e(0, 0);
                    efVar.H0 = ko0Var.c(qeVar, no0Var, false);
                    efVar.b1.invalidate();
                    break;
                }
                break;
            default:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                cn.g3(new kt6((Object) efVar, obj, (byte) 16));
                break;
        }
    }
}
