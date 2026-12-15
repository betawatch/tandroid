// default package

import android.util.Log;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class gtd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ utd b;

    public /* synthetic */ gtd(utd utdVar, byte b) {
        this.a = b;
        this.b = utdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        utd utdVar = this.b;
        switch (b) {
            case 0:
                el6 el6Var = utd.i;
                Log.i(el6Var.a, el6Var.d("transfer with type = %d has timed out", Integer.valueOf(utdVar.e)));
                utdVar.b(101);
                break;
            default:
                c09 c09Var = new c09(utdVar, (byte) 29);
                jja jjaVar = utdVar.f;
                n7f.h(jjaVar);
                jjaVar.a(c09Var);
                break;
        }
    }
}
