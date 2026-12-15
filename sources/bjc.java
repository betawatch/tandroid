// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class bjc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cjc b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ u71 d;
    public final /* synthetic */ TLRPC.TL_error e;

    public /* synthetic */ bjc(cjc cjcVar, TLObject tLObject, u71 u71Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 1;
        this.b = cjcVar;
        this.c = tLObject;
        this.d = u71Var;
        this.e = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.e;
        TLObject tLObject = this.c;
        u71 u71Var = this.d;
        cjc cjcVar = this.b;
        switch (b) {
            case 0:
                djc djcVar = cjcVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    djcVar.getClass();
                    r1 = false;
                }
                u71Var.a(Boolean.valueOf(r1));
                djcVar.getClass();
                break;
            case 1:
                djc djcVar2 = cjcVar.i;
                boolean z = tLObject instanceof TLRPC.Updates;
                if (z) {
                    oj7.s1(djcVar2.a).Z3((TLRPC.Updates) tLObject, false);
                }
                h51.a(djcVar2.a).b();
                u71Var.a(Boolean.valueOf(z && tL_error == null));
                break;
            default:
                djc djcVar3 = cjcVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    djcVar3.getClass();
                    r1 = false;
                }
                u71Var.a(Boolean.valueOf(r1));
                djcVar3.getClass();
                break;
        }
    }

    public /* synthetic */ bjc(cjc cjcVar, u71 u71Var, TLObject tLObject, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = cjcVar;
        this.d = u71Var;
        this.c = tLObject;
        this.e = tL_error;
    }
}
