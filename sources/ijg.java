// default package

import android.util.Log;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class ijg implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xjg b;

    public /* synthetic */ ijg(xjg xjgVar, byte b) {
        this.a = b;
        this.b = xjgVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xjg xjgVar = this.b;
        switch (b) {
            case 0:
                zl6 zl6Var = xjg.i;
                Log.i(zl6Var.a, zl6Var.d("transfer with type = %d has timed out", Integer.valueOf(xjgVar.e)));
                xjgVar.b(101);
                break;
            default:
                tjg tjgVar = new tjg(xjgVar);
                bka bkaVar = xjgVar.f;
                ryh.h(bkaVar);
                bkaVar.a(tjgVar);
                break;
        }
    }
}
