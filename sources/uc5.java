// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uc5 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ nv7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ TLObject g;

    public /* synthetic */ uc5(uf5 uf5Var, long j, de[] deVarArr, TLRPC.User user, boolean z, TL_phone.inviteToGroupCall invitetogroupcall) {
        this.d = uf5Var;
        this.b = j;
        this.e = deVarArr;
        this.f = user;
        this.c = z;
        this.g = invitetogroupcall;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        TLObject tLObject2 = this.g;
        Object obj = this.f;
        Object obj2 = this.e;
        nv7 nv7Var = this.d;
        switch (b) {
            case 0:
                uf5 uf5Var = (uf5) nv7Var;
                de[] deVarArr = (de[]) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                TL_phone.inviteToGroupCall invitetogroupcall = (TL_phone.inviteToGroupCall) tLObject2;
                long j = this.b;
                if (tLObject == null) {
                    bm.f3(new du0(uf5Var, deVarArr, this.c, tL_error, j, invitetogroupcall));
                    break;
                } else {
                    lj7.s1(uf5Var.j1.a).Z3((TLRPC.Updates) tLObject, false);
                    bm.f3(new rg7((Object) uf5Var, j, (Object) deVarArr, (Object) user, (byte) 11));
                    break;
                }
            default:
                lj7 lj7Var = (lj7) nv7Var;
                i41 i41Var = (i41) obj2;
                e eVar = (e) obj;
                TLRPC.TL_channels_editBanned tL_channels_editBanned = (TLRPC.TL_channels_editBanned) tLObject2;
                if (tL_error != null) {
                    bm.f3(new ih7((Object) lj7Var, (Object) tL_error, (Object) eVar, (Object) tL_channels_editBanned, this.c, (byte) 0));
                    break;
                } else {
                    lj7Var.Z3((TLRPC.Updates) tLObject, false);
                    bm.g3(new ie7(lj7Var, this.b, (byte) 16), 1000L);
                    if (i41Var != null) {
                        bm.f3(i41Var);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ uc5(lj7 lj7Var, long j, i41 i41Var, e eVar, TLRPC.TL_channels_editBanned tL_channels_editBanned, boolean z) {
        this.d = lj7Var;
        this.b = j;
        this.e = i41Var;
        this.f = eVar;
        this.g = tL_channels_editBanned;
        this.c = z;
    }
}
