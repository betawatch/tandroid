// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class da5 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ as7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ TLObject g;

    public /* synthetic */ da5(ed5 ed5Var, long j, pd[] pdVarArr, TLRPC.User user, boolean z, TL_phone.inviteToGroupCall invitetogroupcall) {
        this.d = ed5Var;
        this.b = j;
        this.e = pdVarArr;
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
        as7 as7Var = this.d;
        switch (b) {
            case 0:
                ed5 ed5Var = (ed5) as7Var;
                pd[] pdVarArr = (pd[]) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                TL_phone.inviteToGroupCall invitetogroupcall = (TL_phone.inviteToGroupCall) tLObject2;
                long j = this.b;
                if (tLObject == null) {
                    ol.d3(new st0(ed5Var, pdVarArr, this.c, tL_error, j, invitetogroupcall));
                    break;
                } else {
                    zg7.s1(ed5Var.j1.a).X3((TLRPC.Updates) tLObject, false);
                    ol.d3(new fe7((Object) ed5Var, j, (Object) pdVarArr, (Object) user, (byte) 11));
                    break;
                }
            default:
                zg7 zg7Var = (zg7) as7Var;
                x31 x31Var = (x31) obj2;
                e eVar = (e) obj;
                TLRPC.TL_channels_editBanned tL_channels_editBanned = (TLRPC.TL_channels_editBanned) tLObject2;
                if (tL_error != null) {
                    ol.d3(new ze7((Object) zg7Var, (Object) tL_error, (Object) eVar, (Object) tL_channels_editBanned, this.c, (byte) 0));
                    break;
                } else {
                    zg7Var.X3((TLRPC.Updates) tLObject, false);
                    ol.e3(new wb7(zg7Var, this.b, (byte) 17), 1000L);
                    if (x31Var != null) {
                        ol.d3(x31Var);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ da5(zg7 zg7Var, long j, x31 x31Var, e eVar, TLRPC.TL_channels_editBanned tL_channels_editBanned, boolean z) {
        this.d = zg7Var;
        this.b = j;
        this.e = x31Var;
        this.f = eVar;
        this.g = tL_channels_editBanned;
        this.c = z;
    }
}
