// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class pqa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.Document b;
    public final /* synthetic */ int c;
    public final /* synthetic */ z77 d;
    public final /* synthetic */ hc2 e;
    public final /* synthetic */ dpd f;

    public /* synthetic */ pqa(TLRPC.Document document, int i, z77 z77Var, hc2 hc2Var, dpd dpdVar, byte b) {
        this.a = b;
        this.b = document;
        this.c = i;
        this.d = z77Var;
        this.e = hc2Var;
        this.f = dpdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dpd dpdVar = this.f;
        hc2 hc2Var = this.e;
        z77 z77Var = this.d;
        int i = this.c;
        TLRPC.Document document = this.b;
        switch (b) {
            case 0:
                ls3.q(i).a(le4.t(null, document), z77Var, hc2Var);
                le4.I(i).a0(document, dpdVar, 1, 1);
                break;
            default:
                ls3.q(i).a(le4.t(null, document), z77Var, hc2Var);
                le4.I(i).a0(document, dpdVar, 1, 1);
                break;
        }
    }
}
