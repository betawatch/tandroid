// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class u3f implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v3f b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ a81 d;
    public final /* synthetic */ TLRPC.TL_error e;

    public /* synthetic */ u3f(v3f v3fVar, TLObject tLObject, a81 a81Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 1;
        this.b = v3fVar;
        this.c = tLObject;
        this.d = a81Var;
        this.e = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hqb hqbVar = hqb.b;
        TLRPC.TL_error tL_error = this.e;
        TLObject tLObject = this.c;
        a81 a81Var = this.d;
        v3f v3fVar = this.b;
        switch (b) {
            case 0:
                w3f w3fVar = v3fVar.i;
                if (!emb.d(hqbVar, tLObject) || tL_error != null) {
                    w3fVar.getClass();
                    r2 = false;
                }
                a81Var.a(Boolean.valueOf(r2));
                w3fVar.getClass();
                break;
            case 1:
                w3f w3fVar2 = v3fVar.i;
                boolean z = tLObject instanceof ezc;
                if (z) {
                    gj7.w1(w3fVar2.a).f4((ezc) tLObject, false);
                }
                p51.a(w3fVar2.a).b();
                a81Var.a(Boolean.valueOf(z && tL_error == null));
                break;
            default:
                w3f w3fVar3 = v3fVar.i;
                if (!emb.d(hqbVar, tLObject) || tL_error != null) {
                    w3fVar3.getClass();
                    r2 = false;
                }
                a81Var.a(Boolean.valueOf(r2));
                w3fVar3.getClass();
                break;
        }
    }

    public /* synthetic */ u3f(v3f v3fVar, a81 a81Var, TLObject tLObject, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = v3fVar;
        this.d = a81Var;
        this.c = tLObject;
        this.e = tL_error;
    }
}
