// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class az4 implements yjc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ az4(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    @Override // yjc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        TLRPC.Updates updates = null;
        long j = this.b;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                ((vg) obj3).a(((gz4) obj4).b(j), (TLRPC.TL_error) obj2);
                break;
            case 1:
                q06 q06Var = (q06) obj4;
                TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = (TLRPC.TL_messages_importChatInvite) obj3;
                TLRPC.ChatInviteJoinResult chatInviteJoinResult = (TLRPC.ChatInviteJoinResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultOk) {
                    updates = ((TLRPC.TL_chatInviteJoinResultOk) chatInviteJoinResult).updates;
                    kh7.s1(q06Var.a).Z3(updates, false);
                } else if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultWebView) {
                    pl.e3(new l06(q06Var, (TLRPC.TL_chatInviteJoinResultWebView) chatInviteJoinResult, this.b, (byte) 1));
                }
                pl.e3(new ia5(q06Var, tL_error, updates, tL_messages_importChatInvite, (byte) 8));
                break;
            case 2:
                kh7 kh7Var = (kh7) obj4;
                tq2 tq2Var = (tq2) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (bool != null) {
                    kh7Var.e3(0, j, true);
                }
                tq2Var.a(bool, tL_error2);
                break;
            case 3:
                kh7 kh7Var2 = (kh7) obj4;
                tq2 tq2Var2 = (tq2) obj3;
                TLRPC.Bool bool2 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (bool2 != null) {
                    kh7Var2.e3(0, j, true);
                }
                tq2Var2.a(bool2, tL_error3);
                break;
            case 4:
                vl6 vl6Var = (vl6) obj3;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                ((qd) obj4).dismiss();
                if (tL_error4 == null) {
                    vl6Var.a(Long.valueOf(j), auth_authorization, null);
                    break;
                } else {
                    vl6Var.a(Long.valueOf(j), null, tL_error4.text);
                    break;
                }
            case 5:
                dk9 dk9Var = (dk9) obj4;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                g1b g1bVar = (g1b) obj;
                k11 k11Var = (k11) obj2;
                k11Var.d();
                o4b.u(dk9Var.a, g1bVar.a).f(g1bVar.b, tL_starGiftUnique, this.b, null, true, new p((Object) dk9Var, (Object) k11Var, (Object) tL_starGiftUnique, (byte) 26));
                break;
            default:
                ((d6b) obj4).T0((rfc) obj3, this.b, (Boolean) obj, (String) obj2);
                break;
        }
    }

    public /* synthetic */ az4(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
