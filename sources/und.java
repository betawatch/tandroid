// default package

import android.util.Log;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class und implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iod b;

    public /* synthetic */ und(iod iodVar, byte b) {
        this.a = b;
        this.b = iodVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        iod iodVar = this.b;
        switch (b) {
            case 0:
                ph6 ph6Var = iod.i;
                Log.i(ph6Var.a, ph6Var.d("transfer with type = %d has timed out", Integer.valueOf(iodVar.e)));
                iodVar.b(101);
                break;
            default:
                ic9 ic9Var = new ic9(iodVar, (byte) 28);
                yea yeaVar = iodVar.f;
                w1f.h(yeaVar);
                yeaVar.a(ic9Var);
                break;
        }
    }
}
