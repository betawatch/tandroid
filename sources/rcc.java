// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class rcc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ scc b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ j61 d;
    public final /* synthetic */ TLRPC.TL_error e;

    public /* synthetic */ rcc(scc sccVar, TLObject tLObject, j61 j61Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 1;
        this.b = sccVar;
        this.c = tLObject;
        this.d = j61Var;
        this.e = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.e;
        TLObject tLObject = this.c;
        j61 j61Var = this.d;
        scc sccVar = this.b;
        switch (b) {
            case 0:
                tcc tccVar = sccVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    tccVar.getClass();
                    r1 = false;
                }
                j61Var.a(Boolean.valueOf(r1));
                tccVar.getClass();
                break;
            case 1:
                tcc tccVar2 = sccVar.i;
                boolean z = tLObject instanceof TLRPC.Updates;
                if (z) {
                    ef7.s1(tccVar2.a).Y3((TLRPC.Updates) tLObject, false);
                }
                z31.a(tccVar2.a).b();
                j61Var.a(Boolean.valueOf(z && tL_error == null));
                break;
            default:
                tcc tccVar3 = sccVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    tccVar3.getClass();
                    r1 = false;
                }
                j61Var.a(Boolean.valueOf(r1));
                tccVar3.getClass();
                break;
        }
    }

    public /* synthetic */ rcc(scc sccVar, j61 j61Var, TLObject tLObject, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = sccVar;
        this.d = j61Var;
        this.c = tLObject;
        this.e = tL_error;
    }
}
