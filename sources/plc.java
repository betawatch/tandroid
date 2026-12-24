// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class plc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qlc b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ r71 d;
    public final /* synthetic */ TLRPC.TL_error e;

    public /* synthetic */ plc(qlc qlcVar, TLObject tLObject, r71 r71Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 1;
        this.b = qlcVar;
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
        qlc qlcVar = this.b;
        switch (b) {
            case 0:
                rlc rlcVar = qlcVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    rlcVar.getClass();
                    r1 = false;
                }
                r71Var.a(Boolean.valueOf(r1));
                rlcVar.getClass();
                break;
            case 1:
                rlc rlcVar2 = qlcVar.i;
                boolean z = tLObject instanceof TLRPC.Updates;
                if (z) {
                    pk7.u1(rlcVar2.a).b4((TLRPC.Updates) tLObject, false);
                }
                e51.a(rlcVar2.a).b();
                r71Var.a(Boolean.valueOf(z && tL_error == null));
                break;
            default:
                rlc rlcVar3 = qlcVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    rlcVar3.getClass();
                    r1 = false;
                }
                r71Var.a(Boolean.valueOf(r1));
                rlcVar3.getClass();
                break;
        }
    }

    public /* synthetic */ plc(qlc qlcVar, r71 r71Var, TLObject tLObject, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = qlcVar;
        this.d = r71Var;
        this.c = tLObject;
        this.e = tL_error;
    }
}
