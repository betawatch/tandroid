// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class qh5 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ r18 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ TLObject g;

    public /* synthetic */ qh5(rk5 rk5Var, long j, ee[] eeVarArr, TLRPC.User user, boolean z, TL_phone.inviteToGroupCall invitetogroupcall) {
        this.d = rk5Var;
        this.b = j;
        this.e = eeVarArr;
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
        r18 r18Var = this.d;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) r18Var;
                ee[] eeVarArr = (ee[]) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                TL_phone.inviteToGroupCall invitetogroupcall = (TL_phone.inviteToGroupCall) tLObject2;
                long j = this.b;
                if (tLObject == null) {
                    cm.f3(new ru0(rk5Var, eeVarArr, this.c, tL_error, j, invitetogroupcall));
                    break;
                } else {
                    ep7.s1(rk5Var.m1.a).Z3((TLRPC.Updates) tLObject, false);
                    cm.f3(new jm7((Object) rk5Var, j, (Object) eeVarArr, (Object) user, (byte) 11));
                    break;
                }
            default:
                ep7 ep7Var = (ep7) r18Var;
                m21 m21Var = (m21) obj2;
                e eVar = (e) obj;
                TLRPC.TL_channels_editBanned tL_channels_editBanned = (TLRPC.TL_channels_editBanned) tLObject2;
                if (tL_error != null) {
                    cm.f3(new bn7((Object) ep7Var, (Object) tL_error, (Object) eVar, (Object) tL_channels_editBanned, this.c, (byte) 0));
                    break;
                } else {
                    ep7Var.Z3((TLRPC.Updates) tLObject, false);
                    cm.g3(new bk7(ep7Var, this.b, (byte) 16), 1000L);
                    if (m21Var != null) {
                        cm.f3(m21Var);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ qh5(ep7 ep7Var, long j, m21 m21Var, e eVar, TLRPC.TL_channels_editBanned tL_channels_editBanned, boolean z) {
        this.d = ep7Var;
        this.b = j;
        this.e = m21Var;
        this.f = eVar;
        this.g = tL_channels_editBanned;
        this.c = z;
    }
}
