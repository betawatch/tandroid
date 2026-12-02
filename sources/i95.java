// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i95 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ kr7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ TLObject g;

    public /* synthetic */ i95(jc5 jc5Var, long j, hd[] hdVarArr, TLRPC.User user, boolean z, TL_phone.inviteToGroupCall invitetogroupcall) {
        this.d = jc5Var;
        this.b = j;
        this.e = hdVarArr;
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
        kr7 kr7Var = this.d;
        switch (b) {
            case 0:
                jc5 jc5Var = (jc5) kr7Var;
                hd[] hdVarArr = (hd[]) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                TL_phone.inviteToGroupCall invitetogroupcall = (TL_phone.inviteToGroupCall) tLObject2;
                long j = this.b;
                if (tLObject == null) {
                    gl.d3(new gt0(jc5Var, hdVarArr, this.c, tL_error, j, invitetogroupcall));
                    break;
                } else {
                    fg7.s1(jc5Var.j1.a).Y3((TLRPC.Updates) tLObject, false);
                    gl.d3(new md7((Object) jc5Var, j, (Object) hdVarArr, (Object) user, (byte) 11));
                    break;
                }
            default:
                fg7 fg7Var = (fg7) kr7Var;
                l31 l31Var = (l31) obj2;
                e eVar = (e) obj;
                TLRPC.TL_channels_editBanned tL_channels_editBanned = (TLRPC.TL_channels_editBanned) tLObject2;
                if (tL_error != null) {
                    gl.d3(new ge7((Object) fg7Var, (Object) tL_error, (Object) eVar, (Object) tL_channels_editBanned, this.c, (byte) 0));
                    break;
                } else {
                    fg7Var.Y3((TLRPC.Updates) tLObject, false);
                    gl.e3(new db7(fg7Var, this.b, (byte) 17), 1000L);
                    if (l31Var != null) {
                        gl.d3(l31Var);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ i95(fg7 fg7Var, long j, l31 l31Var, e eVar, TLRPC.TL_channels_editBanned tL_channels_editBanned, boolean z) {
        this.d = fg7Var;
        this.b = j;
        this.e = l31Var;
        this.f = eVar;
        this.g = tL_channels_editBanned;
        this.c = z;
    }
}
