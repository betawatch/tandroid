// default package

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Point;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ee implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ze b;

    public /* synthetic */ ee(ze zeVar, byte b) {
        this.a = b;
        this.b = zeVar;
    }

    @Override // d8f
    public final void a(Object obj) {
        byte b = this.a;
        ze zeVar = this.b;
        switch (b) {
            case 0:
                Bitmap bitmap = (Bitmap) obj;
                if (bitmap != null) {
                    y65 y65Var = new y65();
                    zeVar.F0 = y65Var;
                    y65Var.b(bitmap);
                    Matrix matrix = new Matrix();
                    Point point = nm.q;
                    matrix.setScale(point.x / bitmap.getWidth(), ((point.y + nm.m) + nm.n) / bitmap.getHeight());
                    zeVar.F0.c(matrix);
                    zeVar.G0.set(matrix);
                    y65 y65Var2 = zeVar.F0;
                    kn0 kn0Var = new kn0(y65Var2, y65Var2, y65Var2);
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
                nm.h3(new vm6((Object) zeVar, obj, (byte) 15));
                break;
            default:
                String str = (String) obj;
                if (str == null) {
                    zeVar.r(300L);
                    break;
                } else {
                    f7f.j(f7f.k(), str);
                    break;
                }
        }
    }
}
