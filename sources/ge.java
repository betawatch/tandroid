// default package

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Point;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ge implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bf b;

    public /* synthetic */ ge(bf bfVar, byte b) {
        this.a = b;
        this.b = bfVar;
    }

    @Override // yjf
    public final void a(Object obj) {
        byte b = this.a;
        bf bfVar = this.b;
        switch (b) {
            case 0:
                Bitmap bitmap = (Bitmap) obj;
                if (bitmap != null) {
                    f45 f45Var = new f45();
                    bfVar.F0 = f45Var;
                    f45Var.b(bitmap);
                    Matrix matrix = new Matrix();
                    Point point = pm.q;
                    matrix.setScale(point.x / bitmap.getWidth(), ((point.y + pm.m) + pm.n) / bitmap.getHeight());
                    bfVar.F0.c(matrix);
                    bfVar.G0.set(matrix);
                    f45 f45Var2 = bfVar.F0;
                    en0 en0Var = new en0(f45Var2, f45Var2, f45Var2);
                    oe oeVar = bfVar.b1;
                    hn0 hn0Var = new hn0(bfVar.S0);
                    hn0Var.e = new he(bfVar);
                    hn0Var.d(0, 0);
                    hn0Var.f(0, 0);
                    hn0Var.e(0, 0);
                    bfVar.H0 = en0Var.c(oeVar, hn0Var, false);
                    bfVar.b1.invalidate();
                    break;
                }
                break;
            case 1:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                pm.h3(new mj6((Object) bfVar, obj, (byte) 18));
                break;
            default:
                String str = (String) obj;
                if (str == null) {
                    bfVar.r(300L);
                    break;
                } else {
                    bjf.j(bjf.k(), str);
                    break;
                }
        }
    }
}
