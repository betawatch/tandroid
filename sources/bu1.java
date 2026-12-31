// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class bu1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iu1 b;
    public final /* synthetic */ iqb c;

    public /* synthetic */ bu1(iu1 iu1Var, iqb iqbVar, byte b) {
        this.a = b;
        this.b = iu1Var;
        this.c = iqbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        iqb iqbVar = this.c;
        iu1 iu1Var = this.b;
        switch (b) {
            case 0:
                j41.b0(iu1Var.a).Q(R.raw.contact_check, 36, rf6.a0(null, null, 2131742145, iqbVar.title)).k(true);
                break;
            case 1:
                iu1Var.j(iqbVar);
                break;
            case 2:
                iu1Var.a(iqbVar);
                break;
            default:
                iu1Var.a.La(iqbVar);
                break;
        }
    }
}
