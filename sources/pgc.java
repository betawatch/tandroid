// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class pgc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qgc b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ m71 d;
    public final /* synthetic */ TLRPC.TL_error e;

    public /* synthetic */ pgc(qgc qgcVar, TLObject tLObject, m71 m71Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 1;
        this.b = qgcVar;
        this.c = tLObject;
        this.d = m71Var;
        this.e = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.e;
        TLObject tLObject = this.c;
        m71 m71Var = this.d;
        qgc qgcVar = this.b;
        switch (b) {
            case 0:
                rgc rgcVar = qgcVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    rgcVar.getClass();
                    r1 = false;
                }
                m71Var.a(Boolean.valueOf(r1));
                rgcVar.getClass();
                break;
            case 1:
                rgc rgcVar2 = qgcVar.i;
                boolean z = tLObject instanceof TLRPC.Updates;
                if (z) {
                    qh7.s1(rgcVar2.a).Z3((TLRPC.Updates) tLObject, false);
                }
                c51.a(rgcVar2.a).b();
                m71Var.a(Boolean.valueOf(z && tL_error == null));
                break;
            default:
                rgc rgcVar3 = qgcVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    rgcVar3.getClass();
                    r1 = false;
                }
                m71Var.a(Boolean.valueOf(r1));
                rgcVar3.getClass();
                break;
        }
    }

    public /* synthetic */ pgc(qgc qgcVar, m71 m71Var, TLObject tLObject, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = qgcVar;
        this.d = m71Var;
        this.c = tLObject;
        this.e = tL_error;
    }
}
