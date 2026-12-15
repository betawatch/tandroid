// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hc9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qc9 b;
    public final /* synthetic */ TLObject c;

    public /* synthetic */ hc9(qc9 qc9Var, TLObject tLObject, byte b) {
        this.a = b;
        this.b = qc9Var;
        this.c = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.c;
        qc9 qc9Var = this.b;
        switch (b) {
            case 0:
                rv7.f(qc9Var.b).d(new hc9(qc9Var, tLObject, (byte) 1));
                break;
            default:
                qc9Var.b(tLObject);
                break;
        }
    }
}
