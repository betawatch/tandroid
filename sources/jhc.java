// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class jhc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ khc b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ r71 d;
    public final /* synthetic */ TLRPC.TL_error e;

    public /* synthetic */ jhc(khc khcVar, TLObject tLObject, r71 r71Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 1;
        this.b = khcVar;
        this.c = tLObject;
        this.d = r71Var;
        this.e = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.e;
        TLObject tLObject = this.c;
        r71 r71Var = this.d;
        khc khcVar = this.b;
        switch (b) {
            case 0:
                lhc lhcVar = khcVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    lhcVar.getClass();
                    r1 = false;
                }
                r71Var.a(Boolean.valueOf(r1));
                lhcVar.getClass();
                break;
            case 1:
                lhc lhcVar2 = khcVar.i;
                boolean z = tLObject instanceof TLRPC.Updates;
                if (z) {
                    xi7.s1(lhcVar2.a).Z3((TLRPC.Updates) tLObject, false);
                }
                h51.a(lhcVar2.a).b();
                r71Var.a(Boolean.valueOf(z && tL_error == null));
                break;
            default:
                lhc lhcVar3 = khcVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    lhcVar3.getClass();
                    r1 = false;
                }
                r71Var.a(Boolean.valueOf(r1));
                lhcVar3.getClass();
                break;
        }
    }

    public /* synthetic */ jhc(khc khcVar, r71 r71Var, TLObject tLObject, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = khcVar;
        this.d = r71Var;
        this.c = tLObject;
        this.e = tL_error;
    }
}
