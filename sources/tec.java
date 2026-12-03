// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class tec implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uec b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ h71 d;
    public final /* synthetic */ TLRPC.TL_error e;

    public /* synthetic */ tec(uec uecVar, TLObject tLObject, h71 h71Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 1;
        this.b = uecVar;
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
        uec uecVar = this.b;
        switch (b) {
            case 0:
                vec vecVar = uecVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    vecVar.getClass();
                    r1 = false;
                }
                h71Var.a(Boolean.valueOf(r1));
                vecVar.getClass();
                break;
            case 1:
                vec vecVar2 = uecVar.i;
                boolean z = tLObject instanceof TLRPC.Updates;
                if (z) {
                    ah7.s1(vecVar2.a).Z3((TLRPC.Updates) tLObject, false);
                }
                x41.a(vecVar2.a).b();
                h71Var.a(Boolean.valueOf(z && tL_error == null));
                break;
            default:
                vec vecVar3 = uecVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    vecVar3.getClass();
                    r1 = false;
                }
                h71Var.a(Boolean.valueOf(r1));
                vecVar3.getClass();
                break;
        }
    }

    public /* synthetic */ tec(uec uecVar, h71 h71Var, TLObject tLObject, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = uecVar;
        this.d = h71Var;
        this.c = tLObject;
        this.e = tL_error;
    }
}
