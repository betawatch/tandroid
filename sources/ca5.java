// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ca5 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ zr7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ TLObject g;

    public /* synthetic */ ca5(dd5 dd5Var, long j, pd[] pdVarArr, TLRPC.User user, boolean z, TL_phone.inviteToGroupCall invitetogroupcall) {
        this.d = dd5Var;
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
        zr7 zr7Var = this.d;
        switch (b) {
            case 0:
                dd5 dd5Var = (dd5) zr7Var;
                pd[] pdVarArr = (pd[]) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                TL_phone.inviteToGroupCall invitetogroupcall = (TL_phone.inviteToGroupCall) tLObject2;
                long j = this.b;
                if (tLObject == null) {
                    ol.d3(new st0(dd5Var, pdVarArr, this.c, tL_error, j, invitetogroupcall));
                    break;
                } else {
                    yg7.s1(dd5Var.j1.a).X3((TLRPC.Updates) tLObject, false);
                    ol.d3(new ee7((Object) dd5Var, j, (Object) pdVarArr, (Object) user, (byte) 11));
                    break;
                }
            default:
                yg7 yg7Var = (yg7) zr7Var;
                x31 x31Var = (x31) obj2;
                e eVar = (e) obj;
                TLRPC.TL_channels_editBanned tL_channels_editBanned = (TLRPC.TL_channels_editBanned) tLObject2;
                if (tL_error != null) {
                    ol.d3(new ye7((Object) yg7Var, (Object) tL_error, (Object) eVar, (Object) tL_channels_editBanned, this.c, (byte) 0));
                    break;
                } else {
                    yg7Var.X3((TLRPC.Updates) tLObject, false);
                    ol.e3(new vb7(yg7Var, this.b, (byte) 17), 1000L);
                    if (x31Var != null) {
                        ol.d3(x31Var);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ ca5(yg7 yg7Var, long j, x31 x31Var, e eVar, TLRPC.TL_channels_editBanned tL_channels_editBanned, boolean z) {
        this.d = yg7Var;
        this.b = j;
        this.e = x31Var;
        this.f = eVar;
        this.g = tL_channels_editBanned;
        this.c = z;
    }
}
