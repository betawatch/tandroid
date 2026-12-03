// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class sec implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tec b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ g71 d;
    public final /* synthetic */ TLRPC.TL_error e;

    public /* synthetic */ sec(tec tecVar, TLObject tLObject, g71 g71Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 1;
        this.b = tecVar;
        this.c = tLObject;
        this.d = g71Var;
        this.e = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.e;
        TLObject tLObject = this.c;
        g71 g71Var = this.d;
        tec tecVar = this.b;
        switch (b) {
            case 0:
                uec uecVar = tecVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    uecVar.getClass();
                    r1 = false;
                }
                g71Var.a(Boolean.valueOf(r1));
                uecVar.getClass();
                break;
            case 1:
                uec uecVar2 = tecVar.i;
                boolean z = tLObject instanceof TLRPC.Updates;
                if (z) {
                    yg7.s1(uecVar2.a).X3((TLRPC.Updates) tLObject, false);
                }
                w41.a(uecVar2.a).b();
                g71Var.a(Boolean.valueOf(z && tL_error == null));
                break;
            default:
                uec uecVar3 = tecVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    uecVar3.getClass();
                    r1 = false;
                }
                g71Var.a(Boolean.valueOf(r1));
                uecVar3.getClass();
                break;
        }
    }

    public /* synthetic */ sec(tec tecVar, g71 g71Var, TLObject tLObject, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = tecVar;
        this.d = g71Var;
        this.c = tLObject;
        this.e = tL_error;
    }
}
