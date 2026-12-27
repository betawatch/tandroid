// default package

import android.util.Log;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class tnf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hof b;

    public /* synthetic */ tnf(hof hofVar, byte b) {
        this.a = b;
        this.b = hofVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hof hofVar = this.b;
        switch (b) {
            case 0:
                jr6 jr6Var = hof.i;
                Log.i(jr6Var.a, jr6Var.d("transfer with type = %d has timed out", Integer.valueOf(hofVar.e)));
                hofVar.b(101);
                break;
            default:
                cef cefVar = new cef((Object) hofVar, (byte) 3);
                qra qraVar = hofVar.f;
                t2h.h(qraVar);
                qraVar.a(cefVar);
                break;
        }
    }
}
