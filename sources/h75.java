// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h75 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ap7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ TLObject g;

    public /* synthetic */ h75(ha5 ha5Var, long j, hd[] hdVarArr, TLRPC.User user, boolean z, TL_phone.inviteToGroupCall invitetogroupcall) {
        this.d = ha5Var;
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
        ap7 ap7Var = this.d;
        switch (b) {
            case 0:
                ha5 ha5Var = (ha5) ap7Var;
                hd[] hdVarArr = (hd[]) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                TL_phone.inviteToGroupCall invitetogroupcall = (TL_phone.inviteToGroupCall) tLObject2;
                long j = this.b;
                if (tLObject == null) {
                    gl.d3(new us0(ha5Var, hdVarArr, this.c, tL_error, j, invitetogroupcall));
                    break;
                } else {
                    ce7.s1(ha5Var.n1.a).Y3((TLRPC.Updates) tLObject, false);
                    gl.d3(new jb7((Object) ha5Var, j, (Object) hdVarArr, (Object) user, (byte) 11));
                    break;
                }
            default:
                ce7 ce7Var = (ce7) ap7Var;
                a31 a31Var = (a31) obj2;
                e eVar = (e) obj;
                TLRPC.TL_channels_editBanned tL_channels_editBanned = (TLRPC.TL_channels_editBanned) tLObject2;
                if (tL_error != null) {
                    gl.d3(new dc7((Object) ce7Var, (Object) tL_error, (Object) eVar, (Object) tL_channels_editBanned, this.c, (byte) 0));
                    break;
                } else {
                    ce7Var.Y3((TLRPC.Updates) tLObject, false);
                    gl.e3(new a97(ce7Var, this.b, (byte) 17), 1000L);
                    if (a31Var != null) {
                        gl.d3(a31Var);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ h75(ce7 ce7Var, long j, a31 a31Var, e eVar, TLRPC.TL_channels_editBanned tL_channels_editBanned, boolean z) {
        this.d = ce7Var;
        this.b = j;
        this.e = a31Var;
        this.f = eVar;
        this.g = tL_channels_editBanned;
        this.c = z;
    }
}
