// default package

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Point;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ee implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ze b;

    public /* synthetic */ ee(ze zeVar, byte b) {
        this.a = b;
        this.b = zeVar;
    }

    @Override // ubf
    public final void a(Object obj) {
        byte b = this.a;
        ze zeVar = this.b;
        switch (b) {
            case 0:
                Bitmap bitmap = (Bitmap) obj;
                if (bitmap != null) {
                    z65 z65Var = new z65();
                    zeVar.F0 = z65Var;
                    z65Var.b(bitmap);
                    Matrix matrix = new Matrix();
                    Point point = nm.q;
                    matrix.setScale(point.x / bitmap.getWidth(), ((point.y + nm.m) + nm.n) / bitmap.getHeight());
                    zeVar.F0.c(matrix);
                    zeVar.G0.set(matrix);
                    z65 z65Var2 = zeVar.F0;
                    kn0 kn0Var = new kn0(z65Var2, z65Var2, z65Var2);
                    me meVar = zeVar.b1;
                    nn0 nn0Var = new nn0(zeVar.S0);
                    nn0Var.e = new fe(zeVar);
                    nn0Var.d(0, 0);
                    nn0Var.f(0, 0);
                    nn0Var.e(0, 0);
                    zeVar.H0 = kn0Var.c(meVar, nn0Var, false);
                    zeVar.b1.invalidate();
                    break;
                }
                break;
            case 1:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                nm.h3(new dn6((Object) zeVar, obj, (byte) 18));
                break;
            default:
                String str = (String) obj;
                if (str == null) {
                    zeVar.r(300L);
                    break;
                } else {
                    yaf.j(yaf.k(), str);
                    break;
                }
        }
    }
}
