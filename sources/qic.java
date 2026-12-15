// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class qic implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ric b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ u71 d;
    public final /* synthetic */ TLRPC.TL_error e;

    public /* synthetic */ qic(ric ricVar, TLObject tLObject, u71 u71Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 1;
        this.b = ricVar;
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
        ric ricVar = this.b;
        switch (b) {
            case 0:
                sic sicVar = ricVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    sicVar.getClass();
                    r1 = false;
                }
                u71Var.a(Boolean.valueOf(r1));
                sicVar.getClass();
                break;
            case 1:
                sic sicVar2 = ricVar.i;
                boolean z = tLObject instanceof TLRPC.Updates;
                if (z) {
                    ij7.s1(sicVar2.a).Z3((TLRPC.Updates) tLObject, false);
                }
                h51.a(sicVar2.a).b();
                u71Var.a(Boolean.valueOf(z && tL_error == null));
                break;
            default:
                sic sicVar3 = ricVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    sicVar3.getClass();
                    r1 = false;
                }
                u71Var.a(Boolean.valueOf(r1));
                sicVar3.getClass();
                break;
        }
    }

    public /* synthetic */ qic(ric ricVar, u71 u71Var, TLObject tLObject, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = ricVar;
        this.d = u71Var;
        this.c = tLObject;
        this.e = tL_error;
    }
}
