// default package

import android.util.Log;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class b6e implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p6e b;

    public /* synthetic */ b6e(p6e p6eVar, byte b) {
        this.a = b;
        this.b = p6eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        p6e p6eVar = this.b;
        switch (b) {
            case 0:
                sr6 sr6Var = p6e.i;
                Log.i(sr6Var.a, sr6Var.d("transfer with type = %d has timed out", Integer.valueOf(p6eVar.e)));
                p6eVar.b(101);
                break;
            default:
                tld tldVar = new tld((Object) p6eVar, (byte) 6);
                xsa xsaVar = p6eVar.f;
                zkf.h(xsaVar);
                xsaVar.a(tldVar);
                break;
        }
    }
}
