// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c85 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ kp7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ TLObject g;

    public /* synthetic */ c85(db5 db5Var, long j, ie[] ieVarArr, TLRPC.User user, boolean z, TL_phone.inviteToGroupCall invitetogroupcall) {
        this.d = db5Var;
        this.b = j;
        this.e = ieVarArr;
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
        kp7 kp7Var = this.d;
        switch (b) {
            case 0:
                db5 db5Var = (db5) kp7Var;
                ie[] ieVarArr = (ie[]) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                TL_phone.inviteToGroupCall invitetogroupcall = (TL_phone.inviteToGroupCall) tLObject2;
                long j = this.b;
                if (tLObject == null) {
                    hm.c3(new vt0(db5Var, ieVarArr, this.c, tL_error, j, invitetogroupcall));
                    break;
                } else {
                    ye7.t1(db5Var.n1.a).Z3((TLRPC.Updates) tLObject, false);
                    hm.c3(new gc7((Object) db5Var, j, (Object) ieVarArr, (Object) user, (byte) 11));
                    break;
                }
            default:
                ye7 ye7Var = (ye7) kp7Var;
                z31 z31Var = (z31) obj2;
                e eVar = (e) obj;
                TLRPC.TL_channels_editBanned tL_channels_editBanned = (TLRPC.TL_channels_editBanned) tLObject2;
                if (tL_error != null) {
                    hm.c3(new zc7((Object) ye7Var, (Object) tL_error, (Object) eVar, (Object) tL_channels_editBanned, this.c, (byte) 0));
                    break;
                } else {
                    ye7Var.Z3((TLRPC.Updates) tLObject, false);
                    hm.d3(new w97(ye7Var, this.b, (byte) 17), 1000L);
                    if (z31Var != null) {
                        hm.c3(z31Var);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ c85(ye7 ye7Var, long j, z31 z31Var, e eVar, TLRPC.TL_channels_editBanned tL_channels_editBanned, boolean z) {
        this.d = ye7Var;
        this.b = j;
        this.e = z31Var;
        this.f = eVar;
        this.g = tL_channels_editBanned;
        this.c = z;
    }
}
