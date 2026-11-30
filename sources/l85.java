// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l85 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ hq7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ TLObject g;

    public /* synthetic */ l85(lb5 lb5Var, long j, id[] idVarArr, TLRPC.User user, boolean z, TL_phone.inviteToGroupCall invitetogroupcall) {
        this.d = lb5Var;
        this.b = j;
        this.e = idVarArr;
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
        hq7 hq7Var = this.d;
        switch (b) {
            case 0:
                lb5 lb5Var = (lb5) hq7Var;
                id[] idVarArr = (id[]) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                TL_phone.inviteToGroupCall invitetogroupcall = (TL_phone.inviteToGroupCall) tLObject2;
                long j = this.b;
                if (tLObject == null) {
                    hl.d3(new us0(lb5Var, idVarArr, this.c, tL_error, j, invitetogroupcall));
                    break;
                } else {
                    ef7.s1(lb5Var.n1.a).Y3((TLRPC.Updates) tLObject, false);
                    hl.d3(new lc7((Object) lb5Var, j, (Object) idVarArr, (Object) user, (byte) 11));
                    break;
                }
            default:
                ef7 ef7Var = (ef7) hq7Var;
                a31 a31Var = (a31) obj2;
                e eVar = (e) obj;
                TLRPC.TL_channels_editBanned tL_channels_editBanned = (TLRPC.TL_channels_editBanned) tLObject2;
                if (tL_error != null) {
                    hl.d3(new fd7((Object) ef7Var, (Object) tL_error, (Object) eVar, (Object) tL_channels_editBanned, this.c, (byte) 0));
                    break;
                } else {
                    ef7Var.Y3((TLRPC.Updates) tLObject, false);
                    hl.e3(new ca7(ef7Var, this.b, (byte) 17), 1000L);
                    if (a31Var != null) {
                        hl.d3(a31Var);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ l85(ef7 ef7Var, long j, a31 a31Var, e eVar, TLRPC.TL_channels_editBanned tL_channels_editBanned, boolean z) {
        this.d = ef7Var;
        this.b = j;
        this.e = a31Var;
        this.f = eVar;
        this.g = tL_channels_editBanned;
        this.c = z;
    }
}
