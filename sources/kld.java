// default package

import android.util.Log;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class kld implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yld b;

    public /* synthetic */ kld(yld yldVar, byte b) {
        this.a = b;
        this.b = yldVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yld yldVar = this.b;
        switch (b) {
            case 0:
                hg6 hg6Var = yld.i;
                Log.i(hg6Var.a, hg6Var.d("transfer with type = %d has timed out", Integer.valueOf(yldVar.e)));
                yldVar.b(101);
                break;
            default:
                obd obdVar = new obd((Object) yldVar, (byte) 3);
                uca ucaVar = yldVar.f;
                hze.h(ucaVar);
                ucaVar.a(obdVar);
                break;
        }
    }
}
