// default package

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Point;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ie implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ df b;

    public /* synthetic */ ie(df dfVar, byte b) {
        this.a = b;
        this.b = dfVar;
    }

    @Override // qhe
    public final void a(Object obj) {
        byte b = this.a;
        df dfVar = this.b;
        switch (b) {
            case 0:
                Bitmap bitmap = (Bitmap) obj;
                if (bitmap != null) {
                    ab5 ab5Var = new ab5();
                    dfVar.F0 = ab5Var;
                    ab5Var.b(bitmap);
                    Matrix matrix = new Matrix();
                    Point point = an.q;
                    matrix.setScale(point.x / bitmap.getWidth(), ((point.y + an.m) + an.n) / bitmap.getHeight());
                    dfVar.F0.c(matrix);
                    dfVar.G0.set(matrix);
                    ab5 ab5Var2 = dfVar.F0;
                    go0 go0Var = new go0(ab5Var2, ab5Var2, ab5Var2);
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
                an.h3(new dt6((Object) dfVar, obj, (byte) 16));
                break;
            default:
                String str = (String) obj;
                if (str == null) {
                    dfVar.r(300L);
                    break;
                } else {
                    tge.j(tge.k(), str);
                    break;
                }
        }
    }
}
