// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class qbe implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rbe b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ e91 d;
    public final /* synthetic */ TLRPC.TL_error e;

    public /* synthetic */ qbe(rbe rbeVar, TLObject tLObject, e91 e91Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 1;
        this.b = rbeVar;
        this.c = tLObject;
        this.d = e91Var;
        this.e = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.e;
        TLObject tLObject = this.c;
        e91 e91Var = this.d;
        rbe rbeVar = this.b;
        switch (b) {
            case 0:
                sbe sbeVar = rbeVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    sbeVar.getClass();
                    r1 = false;
                }
                e91Var.a(Boolean.valueOf(r1));
                sbeVar.getClass();
                break;
            case 1:
                sbe sbeVar2 = rbeVar.i;
                boolean z = tLObject instanceof TLRPC.Updates;
                if (z) {
                    wp7.w1(sbeVar2.a).f4((TLRPC.Updates) tLObject, false);
                }
                r61.a(sbeVar2.a).b();
                e91Var.a(Boolean.valueOf(z && tL_error == null));
                break;
            default:
                sbe sbeVar3 = rbeVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    sbeVar3.getClass();
                    r1 = false;
                }
                e91Var.a(Boolean.valueOf(r1));
                sbeVar3.getClass();
                break;
        }
    }

    public /* synthetic */ qbe(rbe rbeVar, e91 e91Var, TLObject tLObject, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = rbeVar;
        this.d = e91Var;
        this.c = tLObject;
        this.e = tL_error;
    }
}
