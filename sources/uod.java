// default package

import android.util.Log;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class uod implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ipd b;

    public /* synthetic */ uod(ipd ipdVar, byte b) {
        this.a = b;
        this.b = ipdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ipd ipdVar = this.b;
        switch (b) {
            case 0:
                ki6 ki6Var = ipd.i;
                Log.i(ki6Var.a, ki6Var.d("transfer with type = %d has timed out", Integer.valueOf(ipdVar.e)));
                ipdVar.b(101);
                break;
            default:
                wed wedVar = new wed((Object) ipdVar, (byte) 3);
                ofa ofaVar = ipdVar.f;
                u2f.h(ofaVar);
                ofaVar.a(wedVar);
                break;
        }
    }
}
