// default package

import android.util.Log;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class m3e implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a4e b;

    public /* synthetic */ m3e(a4e a4eVar, byte b) {
        this.a = b;
        this.b = a4eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a4e a4eVar = this.b;
        switch (b) {
            case 0:
                jq6 jq6Var = a4e.i;
                Log.i(jq6Var.a, jq6Var.d("transfer with type = %d has timed out", Integer.valueOf(a4eVar.e)));
                a4eVar.b(101);
                break;
            default:
                pf9 pf9Var = new pf9((Object) a4eVar, (byte) 27);
                gra graVar = a4eVar.f;
                mif.h(graVar);
                graVar.a(pf9Var);
                break;
        }
    }
}
