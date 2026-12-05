// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class igc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jgc b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ h71 d;
    public final /* synthetic */ TLRPC.TL_error e;

    public /* synthetic */ igc(jgc jgcVar, TLObject tLObject, h71 h71Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 1;
        this.b = jgcVar;
        this.c = tLObject;
        this.d = h71Var;
        this.e = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.e;
        TLObject tLObject = this.c;
        h71 h71Var = this.d;
        jgc jgcVar = this.b;
        switch (b) {
            case 0:
                kgc kgcVar = jgcVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    kgcVar.getClass();
                    r1 = false;
                }
                h71Var.a(Boolean.valueOf(r1));
                kgcVar.getClass();
                break;
            case 1:
                kgc kgcVar2 = jgcVar.i;
                boolean z = tLObject instanceof TLRPC.Updates;
                if (z) {
                    kh7.s1(kgcVar2.a).Z3((TLRPC.Updates) tLObject, false);
                }
                x41.a(kgcVar2.a).b();
                h71Var.a(Boolean.valueOf(z && tL_error == null));
                break;
            default:
                kgc kgcVar3 = jgcVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    kgcVar3.getClass();
                    r1 = false;
                }
                h71Var.a(Boolean.valueOf(r1));
                kgcVar3.getClass();
                break;
        }
    }

    public /* synthetic */ igc(jgc jgcVar, h71 h71Var, TLObject tLObject, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = jgcVar;
        this.d = h71Var;
        this.c = tLObject;
        this.e = tL_error;
    }
}
