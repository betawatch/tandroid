// default package

import android.util.Log;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class pwd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dxd b;

    public /* synthetic */ pwd(dxd dxdVar, byte b) {
        this.a = b;
        this.b = dxdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dxd dxdVar = this.b;
        switch (b) {
            case 0:
                ql6 ql6Var = dxd.i;
                Log.i(ql6Var.a, ql6Var.d("transfer with type = %d has timed out", Integer.valueOf(dxdVar.e)));
                dxdVar.b(101);
                break;
            default:
                oq9 oq9Var = new oq9((Object) dxdVar, (byte) 21);
                fla flaVar = dxdVar.f;
                raf.h(flaVar);
                flaVar.a(oq9Var);
                break;
        }
    }
}
