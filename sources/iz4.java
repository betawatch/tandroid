// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class iz4 implements qkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ iz4(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    @Override // qkc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        TLRPC.Updates updates = null;
        long j = this.b;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                ((gh) obj3).a(((oz4) obj4).b(j), (TLRPC.TL_error) obj2);
                break;
            case 1:
                x16 x16Var = (x16) obj4;
                TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = (TLRPC.TL_messages_importChatInvite) obj3;
                TLRPC.ChatInviteJoinResult chatInviteJoinResult = (TLRPC.ChatInviteJoinResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultOk) {
                    updates = ((TLRPC.TL_chatInviteJoinResultOk) chatInviteJoinResult).updates;
                    li7.s1(x16Var.a).Z3(updates, false);
                } else if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultWebView) {
                    am.f3(new s16(x16Var, (TLRPC.TL_chatInviteJoinResultWebView) chatInviteJoinResult, this.b, (byte) 1));
                }
                am.f3(new tb5(x16Var, tL_error, updates, tL_messages_importChatInvite, (byte) 8));
                break;
            case 2:
                li7 li7Var = (li7) obj4;
                br2 br2Var = (br2) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (bool != null) {
                    li7Var.e3(0, j, true);
                }
                br2Var.a(bool, tL_error2);
                break;
            case 3:
                li7 li7Var2 = (li7) obj4;
                br2 br2Var2 = (br2) obj3;
                TLRPC.Bool bool2 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (bool2 != null) {
                    li7Var2.e3(0, j, true);
                }
                br2Var2.a(bool2, tL_error3);
                break;
            case 4:
                fn6 fn6Var = (fn6) obj3;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                ((ce) obj4).dismiss();
                if (tL_error4 == null) {
                    fn6Var.a(Long.valueOf(j), auth_authorization, null);
                    break;
                } else {
                    fn6Var.a(Long.valueOf(j), null, tL_error4.text);
                    break;
                }
            case 5:
                al9 al9Var = (al9) obj4;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                f2b f2bVar = (f2b) obj;
                u11 u11Var = (u11) obj2;
                u11Var.d();
                o5b.u(al9Var.a, f2bVar.a).f(f2bVar.b, tL_starGiftUnique, this.b, null, true, new p((Object) al9Var, (Object) u11Var, (Object) tL_starGiftUnique, (byte) 26));
                break;
            default:
                ((e7b) obj4).T0((ggc) obj3, this.b, (Boolean) obj, (String) obj2);
                break;
        }
    }

    public /* synthetic */ iz4(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
