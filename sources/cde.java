// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class cde implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dde b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ f91 d;
    public final /* synthetic */ TLRPC.TL_error e;

    public /* synthetic */ cde(dde ddeVar, TLObject tLObject, f91 f91Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 1;
        this.b = ddeVar;
        this.c = tLObject;
        this.d = f91Var;
        this.e = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.e;
        TLObject tLObject = this.c;
        f91 f91Var = this.d;
        dde ddeVar = this.b;
        switch (b) {
            case 0:
                ede edeVar = ddeVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    edeVar.getClass();
                    r1 = false;
                }
                f91Var.a(Boolean.valueOf(r1));
                edeVar.getClass();
                break;
            case 1:
                ede edeVar2 = ddeVar.i;
                boolean z = tLObject instanceof TLRPC.Updates;
                if (z) {
                    kq7.w1(edeVar2.a).f4((TLRPC.Updates) tLObject, false);
                }
                s61.a(edeVar2.a).b();
                f91Var.a(Boolean.valueOf(z && tL_error == null));
                break;
            default:
                ede edeVar3 = ddeVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    edeVar3.getClass();
                    r1 = false;
                }
                f91Var.a(Boolean.valueOf(r1));
                edeVar3.getClass();
                break;
        }
    }

    public /* synthetic */ cde(dde ddeVar, f91 f91Var, TLObject tLObject, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = ddeVar;
        this.d = f91Var;
        this.c = tLObject;
        this.e = tL_error;
    }
}
