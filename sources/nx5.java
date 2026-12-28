// default package

import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nx5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s b;
    public final /* synthetic */ int c;

    public /* synthetic */ nx5(s sVar, int i, byte b) {
        this.a = b;
        this.b = sVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        xx5 xx5Var;
        byte b = this.a;
        int i = this.c;
        s sVar = this.b;
        switch (b) {
            case 0:
                if (i == sVar.J1 && (xx5Var = sVar.a) != null) {
                    ((qm1) xx5Var).b.Md.a(false, true);
                    break;
                }
                break;
            default:
                if (i == sVar.J1) {
                    sVar.v();
                    sVar.setVisibility(4);
                    break;
                }
                break;
        }
    }
}
