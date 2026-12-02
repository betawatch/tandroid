// default package

import android.view.View;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
