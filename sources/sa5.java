// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class sa5 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ut7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ TLObject g;

    public /* synthetic */ sa5(td5 td5Var, long j, wd[] wdVarArr, TLRPC.User user, boolean z, TL_phone.inviteToGroupCall invitetogroupcall) {
        this.d = td5Var;
        this.b = j;
        this.e = wdVarArr;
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
        ut7 ut7Var = this.d;
        switch (b) {
            case 0:
                td5 td5Var = (td5) ut7Var;
                wd[] wdVarArr = (wd[]) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                TL_phone.inviteToGroupCall invitetogroupcall = (TL_phone.inviteToGroupCall) tLObject2;
                long j = this.b;
                if (tLObject == null) {
                    ul.e3(new yt0(td5Var, wdVarArr, this.c, tL_error, j, invitetogroupcall));
                    break;
                } else {
                    qh7.s1(td5Var.j1.a).Z3((TLRPC.Updates) tLObject, false);
                    ul.e3(new ye7((Object) td5Var, j, (Object) wdVarArr, (Object) user, (byte) 11));
                    break;
                }
            default:
                qh7 qh7Var = (qh7) ut7Var;
                d41 d41Var = (d41) obj2;
                e eVar = (e) obj;
                TLRPC.TL_channels_editBanned tL_channels_editBanned = (TLRPC.TL_channels_editBanned) tLObject2;
                if (tL_error != null) {
                    ul.e3(new pf7((Object) qh7Var, (Object) tL_error, (Object) eVar, (Object) tL_channels_editBanned, this.c, (byte) 0));
                    break;
                } else {
                    qh7Var.Z3((TLRPC.Updates) tLObject, false);
                    ul.f3(new pc7(qh7Var, this.b, (byte) 16), 1000L);
                    if (d41Var != null) {
                        ul.e3(d41Var);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ sa5(qh7 qh7Var, long j, d41 d41Var, e eVar, TLRPC.TL_channels_editBanned tL_channels_editBanned, boolean z) {
        this.d = qh7Var;
        this.b = j;
        this.e = d41Var;
        this.f = eVar;
        this.g = tL_channels_editBanned;
        this.c = z;
    }
}
