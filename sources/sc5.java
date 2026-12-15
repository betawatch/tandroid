// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sc5 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ kv7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ TLObject g;

    public /* synthetic */ sc5(sf5 sf5Var, long j, de[] deVarArr, TLRPC.User user, boolean z, TL_phone.inviteToGroupCall invitetogroupcall) {
        this.d = sf5Var;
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
        kv7 kv7Var = this.d;
        switch (b) {
            case 0:
                sf5 sf5Var = (sf5) kv7Var;
                de[] deVarArr = (de[]) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                TL_phone.inviteToGroupCall invitetogroupcall = (TL_phone.inviteToGroupCall) tLObject2;
                long j = this.b;
                if (tLObject == null) {
                    bm.f3(new du0(sf5Var, deVarArr, this.c, tL_error, j, invitetogroupcall));
                    break;
                } else {
                    ij7.s1(sf5Var.j1.a).Z3((TLRPC.Updates) tLObject, false);
                    bm.f3(new og7((Object) sf5Var, j, (Object) deVarArr, (Object) user, (byte) 11));
                    break;
                }
            default:
                ij7 ij7Var = (ij7) kv7Var;
                i41 i41Var = (i41) obj2;
                e eVar = (e) obj;
                TLRPC.TL_channels_editBanned tL_channels_editBanned = (TLRPC.TL_channels_editBanned) tLObject2;
                if (tL_error != null) {
                    bm.f3(new fh7((Object) ij7Var, (Object) tL_error, (Object) eVar, (Object) tL_channels_editBanned, this.c, (byte) 0));
                    break;
                } else {
                    ij7Var.Z3((TLRPC.Updates) tLObject, false);
                    bm.g3(new fe7(ij7Var, this.b, (byte) 16), 1000L);
                    if (i41Var != null) {
                        bm.f3(i41Var);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ sc5(ij7 ij7Var, long j, i41 i41Var, e eVar, TLRPC.TL_channels_editBanned tL_channels_editBanned, boolean z) {
        this.d = ij7Var;
        this.b = j;
        this.e = i41Var;
        this.f = eVar;
        this.g = tL_channels_editBanned;
        this.c = z;
    }
}
