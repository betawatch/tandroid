// default package

import android.util.Log;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
                saf.h(flaVar);
                flaVar.a(oq9Var);
                break;
        }
    }
}
