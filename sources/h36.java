// default package

import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class h36 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s b;
    public final /* synthetic */ int c;

    public /* synthetic */ h36(s sVar, int i, byte b) {
        this.a = b;
        this.b = sVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q36 q36Var;
        byte b = this.a;
        int i = this.c;
        s sVar = this.b;
        switch (b) {
            case 0:
                if (i == sVar.J1 && (q36Var = sVar.a) != null) {
                    ((fo1) q36Var).b.Ld.a(false, true);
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
