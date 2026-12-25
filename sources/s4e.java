// default package

import android.util.Log;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class s4e implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g5e b;

    public /* synthetic */ s4e(g5e g5eVar, byte b) {
        this.a = b;
        this.b = g5eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        g5e g5eVar = this.b;
        switch (b) {
            case 0:
                pr6 pr6Var = g5e.i;
                Log.i(pr6Var.a, pr6Var.d("transfer with type = %d has timed out", Integer.valueOf(g5eVar.e)));
                g5eVar.b(101);
                break;
            default:
                kkd kkdVar = new kkd((Object) g5eVar, (byte) 6);
                xra xraVar = g5eVar.f;
                rjf.h(xraVar);
                xraVar.a(kkdVar);
                break;
        }
    }
}
