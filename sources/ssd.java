// default package

import android.util.Log;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class ssd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gtd b;

    public /* synthetic */ ssd(gtd gtdVar, byte b) {
        this.a = b;
        this.b = gtdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gtd gtdVar = this.b;
        switch (b) {
            case 0:
                zk6 zk6Var = gtd.i;
                Log.i(zk6Var.a, zk6Var.d("transfer with type = %d has timed out", Integer.valueOf(gtdVar.e)));
                gtdVar.b(101);
                break;
            default:
                uz8 uz8Var = new uz8(gtdVar, (byte) 29);
                dja djaVar = gtdVar.f;
                z6f.h(djaVar);
                djaVar.a(uz8Var);
                break;
        }
    }
}
