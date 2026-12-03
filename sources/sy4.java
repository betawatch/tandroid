// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sy4 implements jic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ sy4(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    @Override // jic
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        TLRPC.Updates updates = null;
        long j = this.b;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                ((vg) obj3).a(((yy4) obj4).b(j), (TLRPC.TL_error) obj2);
                break;
            case 1:
                h06 h06Var = (h06) obj4;
                TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = (TLRPC.TL_messages_importChatInvite) obj3;
                TLRPC.ChatInviteJoinResult chatInviteJoinResult = (TLRPC.ChatInviteJoinResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultOk) {
                    updates = ((TLRPC.TL_chatInviteJoinResultOk) chatInviteJoinResult).updates;
                    ah7.s1(h06Var.a).Z3(updates, false);
                } else if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultWebView) {
                    pl.e3(new c06(h06Var, (TLRPC.TL_chatInviteJoinResultWebView) chatInviteJoinResult, this.b, (byte) 1));
                }
                pl.e3(new aa5(h06Var, tL_error, updates, tL_messages_importChatInvite, (byte) 8));
                break;
            case 2:
                ah7 ah7Var = (ah7) obj4;
                tq2 tq2Var = (tq2) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (bool != null) {
                    ah7Var.e3(0, j, true);
                }
                tq2Var.a(bool, tL_error2);
                break;
            case 3:
                ah7 ah7Var2 = (ah7) obj4;
                tq2 tq2Var2 = (tq2) obj3;
                TLRPC.Bool bool2 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (bool2 != null) {
                    ah7Var2.e3(0, j, true);
                }
                tq2Var2.a(bool2, tL_error3);
                break;
            case 4:
                ll6 ll6Var = (ll6) obj3;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                ((qd) obj4).dismiss();
                if (tL_error4 == null) {
                    ll6Var.a(Long.valueOf(j), auth_authorization, null);
                    break;
                } else {
                    ll6Var.a(Long.valueOf(j), null, tL_error4.text);
                    break;
                }
            case 5:
                xi9 xi9Var = (xi9) obj4;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                tza tzaVar = (tza) obj;
                k11 k11Var = (k11) obj2;
                k11Var.d();
                c3b.u(xi9Var.a, tzaVar.a).f(tzaVar.b, tL_starGiftUnique, this.b, null, true, new p((Object) xi9Var, (Object) k11Var, (Object) tL_starGiftUnique, (byte) 26));
                break;
            default:
                ((r4b) obj4).T0((cec) obj3, this.b, (Boolean) obj, (String) obj2);
                break;
        }
    }

    public /* synthetic */ sy4(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
