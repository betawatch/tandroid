// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class psc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qsc b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ j91 d;
    public final /* synthetic */ TLRPC.TL_error e;

    public /* synthetic */ psc(qsc qscVar, TLObject tLObject, j91 j91Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 1;
        this.b = qscVar;
        this.c = tLObject;
        this.d = j91Var;
        this.e = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.e;
        TLObject tLObject = this.c;
        j91 j91Var = this.d;
        qsc qscVar = this.b;
        switch (b) {
            case 0:
                rsc rscVar = qscVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    rscVar.getClass();
                    r1 = false;
                }
                j91Var.a(Boolean.valueOf(r1));
                rscVar.getClass();
                break;
            case 1:
                rsc rscVar2 = qscVar.i;
                boolean z = tLObject instanceof TLRPC.Updates;
                if (z) {
                    cq7.w1(rscVar2.a).e4((TLRPC.Updates) tLObject, false);
                }
                w61.a(rscVar2.a).b();
                j91Var.a(Boolean.valueOf(z && tL_error == null));
                break;
            default:
                rsc rscVar3 = qscVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    rscVar3.getClass();
                    r1 = false;
                }
                j91Var.a(Boolean.valueOf(r1));
                rscVar3.getClass();
                break;
        }
    }

    public /* synthetic */ psc(qsc qscVar, j91 j91Var, TLObject tLObject, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = qscVar;
        this.d = j91Var;
        this.c = tLObject;
        this.e = tL_error;
    }
}
