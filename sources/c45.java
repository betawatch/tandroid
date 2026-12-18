// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class c45 implements rvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ c45(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    @Override // rvc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        TLRPC.Updates updates = null;
        long j = this.b;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                ((ih) obj3).a(((i45) obj4).b(j), (TLRPC.TL_error) obj2);
                break;
            case 1:
                d86 d86Var = (d86) obj4;
                TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = (TLRPC.TL_messages_importChatInvite) obj3;
                TLRPC.ChatInviteJoinResult chatInviteJoinResult = (TLRPC.ChatInviteJoinResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultOk) {
                    updates = ((TLRPC.TL_chatInviteJoinResultOk) chatInviteJoinResult).updates;
                    ep7.s1(d86Var.a).Z3(updates, false);
                } else if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultWebView) {
                    cm.f3(new y76(d86Var, (TLRPC.TL_chatInviteJoinResultWebView) chatInviteJoinResult, this.b, (byte) 1));
                }
                cm.f3(new yf5(d86Var, tL_error, updates, tL_messages_importChatInvite, (byte) 9));
                break;
            case 2:
                ep7 ep7Var = (ep7) obj4;
                ss2 ss2Var = (ss2) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (bool != null) {
                    ep7Var.e3(0, j, true);
                }
                ss2Var.a(bool, tL_error2);
                break;
            case 3:
                ep7 ep7Var2 = (ep7) obj4;
                ss2 ss2Var2 = (ss2) obj3;
                TLRPC.Bool bool2 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (bool2 != null) {
                    ep7Var2.e3(0, j, true);
                }
                ss2Var2.a(bool2, tL_error3);
                break;
            case 4:
                nt6 nt6Var = (nt6) obj3;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                ((ee) obj4).dismiss();
                if (tL_error4 == null) {
                    nt6Var.a(Long.valueOf(j), auth_authorization, null);
                    break;
                } else {
                    nt6Var.a(Long.valueOf(j), null, tL_error4.text);
                    break;
                }
            case 5:
                ht9 ht9Var = (ht9) obj4;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                sbb sbbVar = (sbb) obj;
                k21 k21Var = (k21) obj2;
                k21Var.d();
                afb.u(ht9Var.a, sbbVar.a).f(sbbVar.b, tL_starGiftUnique, this.b, null, true, new o((Object) ht9Var, (Object) k21Var, (Object) tL_starGiftUnique, (byte) 26));
                break;
            default:
                ((qgb) obj4).T0((zqc) obj3, this.b, (Boolean) obj, (String) obj2);
                break;
        }
    }

    public /* synthetic */ c45(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
