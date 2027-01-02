// default package

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Point;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ge implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bf b;

    public /* synthetic */ ge(bf bfVar, byte b) {
        this.a = b;
        this.b = bfVar;
    }

    @Override // xjf
    public final void a(Object obj) {
        byte b = this.a;
        bf bfVar = this.b;
        switch (b) {
            case 0:
                Bitmap bitmap = (Bitmap) obj;
                if (bitmap != null) {
                    j25 j25Var = new j25();
                    bfVar.F0 = j25Var;
                    j25Var.b(bitmap);
                    Matrix matrix = new Matrix();
                    Point point = pm.q;
                    matrix.setScale(point.x / bitmap.getWidth(), ((point.y + pm.m) + pm.n) / bitmap.getHeight());
                    bfVar.F0.c(matrix);
                    bfVar.G0.set(matrix);
                    j25 j25Var2 = bfVar.F0;
                    bn0 bn0Var = new bn0(j25Var2, j25Var2, j25Var2);
                    oe oeVar = bfVar.b1;
                    en0 en0Var = new en0(bfVar.S0);
                    en0Var.e = new he(bfVar);
                    en0Var.d(0, 0);
                    en0Var.f(0, 0);
                    en0Var.e(0, 0);
                    bfVar.H0 = bn0Var.c(oeVar, en0Var, false);
                    bfVar.b1.invalidate();
                    break;
                }
                break;
            case 1:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                pm.h3(new hh6((Object) bfVar, obj, (byte) 18));
                break;
            default:
                String str = (String) obj;
                if (str == null) {
                    bfVar.r(300L);
                    break;
                } else {
                    ajf.j(ajf.k(), str);
                    break;
                }
        }
    }
}
