// default package

import android.util.Log;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class oqd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ drd b;

    public /* synthetic */ oqd(drd drdVar, byte b) {
        this.a = b;
        this.b = drdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        drd drdVar = this.b;
        switch (b) {
            case 0:
                zi6 zi6Var = drd.i;
                Log.i(zi6Var.a, zi6Var.d("transfer with type = %d has timed out", Integer.valueOf(drdVar.e)));
                drdVar.b(101);
                break;
            default:
                rgd rgdVar = new rgd((Object) drdVar, (byte) 3);
                gha ghaVar = drdVar.f;
                r4f.h(ghaVar);
                ghaVar.a(rgdVar);
                break;
        }
    }
}
