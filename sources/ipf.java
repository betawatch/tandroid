// default package

import android.util.Log;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class ipf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wpf b;

    public /* synthetic */ ipf(wpf wpfVar, byte b) {
        this.a = b;
        this.b = wpfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wpf wpfVar = this.b;
        switch (b) {
            case 0:
                lr6 lr6Var = wpf.i;
                Log.i(lr6Var.a, lr6Var.d("transfer with type = %d has timed out", Integer.valueOf(wpfVar.e)));
                wpfVar.b(101);
                break;
            default:
                rff rffVar = new rff((Object) wpfVar, (byte) 3);
                psa psaVar = wpfVar.f;
                g4h.h(psaVar);
                psaVar.a(rffVar);
                break;
        }
    }
}
