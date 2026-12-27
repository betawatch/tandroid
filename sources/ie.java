// default package

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Point;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ie implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ df b;

    public /* synthetic */ ie(df dfVar, byte b) {
        this.a = b;
        this.b = dfVar;
    }

    @Override // ege
    public final void a(Object obj) {
        byte b = this.a;
        df dfVar = this.b;
        switch (b) {
            case 0:
                Bitmap bitmap = (Bitmap) obj;
                if (bitmap != null) {
                    za5 za5Var = new za5();
                    dfVar.F0 = za5Var;
                    za5Var.b(bitmap);
                    Matrix matrix = new Matrix();
                    Point point = an.q;
                    matrix.setScale(point.x / bitmap.getWidth(), ((point.y + an.m) + an.n) / bitmap.getHeight());
                    dfVar.F0.c(matrix);
                    dfVar.G0.set(matrix);
                    za5 za5Var2 = dfVar.F0;
                    go0 go0Var = new go0(za5Var2, za5Var2, za5Var2);
                    qe qeVar = dfVar.b1;
                    jo0 jo0Var = new jo0(dfVar.S0);
                    jo0Var.e = new je(dfVar);
                    jo0Var.d(0, 0);
                    jo0Var.f(0, 0);
                    jo0Var.e(0, 0);
                    dfVar.H0 = go0Var.c(qeVar, jo0Var, false);
                    dfVar.b1.invalidate();
                    break;
                }
                break;
            case 1:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                an.h3(new bt6((Object) dfVar, obj, (byte) 15));
                break;
            default:
                String str = (String) obj;
                if (str == null) {
                    dfVar.r(300L);
                    break;
                } else {
                    gfe.j(gfe.k(), str);
                    break;
                }
        }
    }
}
