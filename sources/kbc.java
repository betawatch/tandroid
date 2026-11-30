// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class kbc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lbc b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ j61 d;
    public final /* synthetic */ TLRPC.TL_error e;

    public /* synthetic */ kbc(lbc lbcVar, TLObject tLObject, j61 j61Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 1;
        this.b = lbcVar;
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
        lbc lbcVar = this.b;
        switch (b) {
            case 0:
                mbc mbcVar = lbcVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    mbcVar.getClass();
                    r1 = false;
                }
                j61Var.a(Boolean.valueOf(r1));
                mbcVar.getClass();
                break;
            case 1:
                mbc mbcVar2 = lbcVar.i;
                boolean z = tLObject instanceof TLRPC.Updates;
                if (z) {
                    ce7.s1(mbcVar2.a).Y3((TLRPC.Updates) tLObject, false);
                }
                z31.a(mbcVar2.a).b();
                j61Var.a(Boolean.valueOf(z && tL_error == null));
                break;
            default:
                mbc mbcVar3 = lbcVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    mbcVar3.getClass();
                    r1 = false;
                }
                j61Var.a(Boolean.valueOf(r1));
                mbcVar3.getClass();
                break;
        }
    }

    public /* synthetic */ kbc(lbc lbcVar, j61 j61Var, TLObject tLObject, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = lbcVar;
        this.d = j61Var;
        this.c = tLObject;
        this.e = tL_error;
    }
}
