// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class tec implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uec b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ g71 d;
    public final /* synthetic */ TLRPC.TL_error e;

    public /* synthetic */ tec(uec uecVar, TLObject tLObject, g71 g71Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 1;
        this.b = uecVar;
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
        uec uecVar = this.b;
        switch (b) {
            case 0:
                vec vecVar = uecVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    vecVar.getClass();
                    r1 = false;
                }
                g71Var.a(Boolean.valueOf(r1));
                vecVar.getClass();
                break;
            case 1:
                vec vecVar2 = uecVar.i;
                boolean z = tLObject instanceof TLRPC.Updates;
                if (z) {
                    zg7.s1(vecVar2.a).X3((TLRPC.Updates) tLObject, false);
                }
                w41.a(vecVar2.a).b();
                g71Var.a(Boolean.valueOf(z && tL_error == null));
                break;
            default:
                vec vecVar3 = uecVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    vecVar3.getClass();
                    r1 = false;
                }
                g71Var.a(Boolean.valueOf(r1));
                vecVar3.getClass();
                break;
        }
    }

    public /* synthetic */ tec(uec uecVar, g71 g71Var, TLObject tLObject, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = uecVar;
        this.d = g71Var;
        this.c = tLObject;
        this.e = tL_error;
    }
}
