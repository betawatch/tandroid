// default package

import android.util.Log;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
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
                ii6 ii6Var = ipd.i;
                Log.i(ii6Var.a, ii6Var.d("transfer with type = %d has timed out", Integer.valueOf(ipdVar.e)));
                ipdVar.b(101);
                break;
            default:
                wed wedVar = new wed((Object) ipdVar, (byte) 3);
                nfa nfaVar = ipdVar.f;
                u2f.h(nfaVar);
                nfaVar.a(wedVar);
                break;
        }
    }
}
