// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class s39 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ d49 b;

    public /* synthetic */ s39(d49 d49Var) {
        this.b = d49Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d49 d49Var = this.b;
        switch (b) {
            case 0:
                d49Var.e();
                break;
            default:
                d49Var.e();
                break;
        }
    }

    public /* synthetic */ s39(d49 d49Var, TLRPC.Document document) {
        this.b = d49Var;
    }
}
