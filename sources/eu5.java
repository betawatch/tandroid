// default package

import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class eu5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s b;
    public final /* synthetic */ int c;

    public /* synthetic */ eu5(s sVar, int i, byte b) {
        this.a = b;
        this.b = sVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ou5 ou5Var;
        byte b = this.a;
        int i = this.c;
        s sVar = this.b;
        switch (b) {
            case 0:
                if (i == sVar.K1 && (ou5Var = sVar.a) != null) {
                    ((xl1) ou5Var).b.Md.a(false, true);
                    break;
                }
                break;
            default:
                if (i == sVar.K1) {
                    sVar.v();
                    sVar.setVisibility(4);
                    break;
                }
                break;
        }
    }
}
