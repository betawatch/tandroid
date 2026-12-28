// default package

import android.util.Log;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class ofg implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dgg b;

    public /* synthetic */ ofg(dgg dggVar, byte b) {
        this.a = b;
        this.b = dggVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dgg dggVar = this.b;
        switch (b) {
            case 0:
                el6 el6Var = dgg.i;
                Log.i(el6Var.a, el6Var.d("transfer with type = %d has timed out", Integer.valueOf(dggVar.e)));
                dggVar.b(101);
                break;
            default:
                zfg zfgVar = new zfg(dggVar);
                hia hiaVar = dggVar.f;
                dvh.h(hiaVar);
                hiaVar.a(zfgVar);
                break;
        }
    }
}
