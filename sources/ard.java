// default package

import android.util.Log;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class ard implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ prd b;

    public /* synthetic */ ard(prd prdVar, byte b) {
        this.a = b;
        this.b = prdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        prd prdVar = this.b;
        switch (b) {
            case 0:
                dk6 dk6Var = prd.i;
                Log.i(dk6Var.a, dk6Var.d("transfer with type = %d has timed out", Integer.valueOf(prdVar.e)));
                prdVar.b(101);
                break;
            default:
                lrd lrdVar = new lrd(prdVar);
                tha thaVar = prdVar.f;
                f5f.h(thaVar);
                thaVar.a(lrdVar);
                break;
        }
    }
}
