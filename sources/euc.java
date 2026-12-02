// default package

import android.view.View;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final /* synthetic */ class euc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iuc b;

    public /* synthetic */ euc(iuc iucVar, byte b) {
        this.a = b;
        this.b = iucVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        iuc iucVar = this.b;
        switch (b) {
            case 0:
                rl1 rl1Var = iucVar.a;
                if (rl1Var.getParent() instanceof View) {
                    ((View) rl1Var.getParent()).invalidate();
                    break;
                }
                break;
            default:
                iucVar.p();
                break;
        }
    }
}
