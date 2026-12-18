// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class qrc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rrc b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ l81 d;
    public final /* synthetic */ TLRPC.TL_error e;

    public /* synthetic */ qrc(rrc rrcVar, TLObject tLObject, l81 l81Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 1;
        this.b = rrcVar;
        this.c = tLObject;
        this.d = l81Var;
        this.e = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.e;
        TLObject tLObject = this.c;
        l81 l81Var = this.d;
        rrc rrcVar = this.b;
        switch (b) {
            case 0:
                src srcVar = rrcVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    srcVar.getClass();
                    r1 = false;
                }
                l81Var.a(Boolean.valueOf(r1));
                srcVar.getClass();
                break;
            case 1:
                src srcVar2 = rrcVar.i;
                boolean z = tLObject instanceof TLRPC.Updates;
                if (z) {
                    ep7.s1(srcVar2.a).Z3((TLRPC.Updates) tLObject, false);
                }
                y51.a(srcVar2.a).b();
                l81Var.a(Boolean.valueOf(z && tL_error == null));
                break;
            default:
                src srcVar3 = rrcVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    srcVar3.getClass();
                    r1 = false;
                }
                l81Var.a(Boolean.valueOf(r1));
                srcVar3.getClass();
                break;
        }
    }

    public /* synthetic */ qrc(rrc rrcVar, l81 l81Var, TLObject tLObject, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = rrcVar;
        this.d = l81Var;
        this.c = tLObject;
        this.e = tL_error;
    }
}
