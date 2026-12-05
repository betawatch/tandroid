// default package

import android.util.Log;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class kqd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yqd b;

    public /* synthetic */ kqd(yqd yqdVar, byte b) {
        this.a = b;
        this.b = yqdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yqd yqdVar = this.b;
        switch (b) {
            case 0:
                ui6 ui6Var = yqd.i;
                Log.i(ui6Var.a, ui6Var.d("transfer with type = %d has timed out", Integer.valueOf(yqdVar.e)));
                yqdVar.b(101);
                break;
            default:
                egd egdVar = new egd((Object) yqdVar, (byte) 4);
                vga vgaVar = yqdVar.f;
                n4f.h(vgaVar);
                vgaVar.a(egdVar);
                break;
        }
    }
}
