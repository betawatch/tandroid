// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_messages_importChatInvite;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class e55 implements vwc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ e55(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    @Override // vwc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        TLRPC.Updates updates = null;
        long j = this.b;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                ((ii) obj3).a(((k55) obj4).b(j), (TLRPC.TL_error) obj2);
                break;
            case 1:
                i96 i96Var = (i96) obj4;
                TLMethod_messages_importChatInvite tLMethod_messages_importChatInvite = (TLMethod_messages_importChatInvite) obj3;
                TLRPC.ChatInviteJoinResult chatInviteJoinResult = (TLRPC.ChatInviteJoinResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultOk) {
                    updates = ((TLRPC.TL_chatInviteJoinResultOk) chatInviteJoinResult).updates;
                    cq7.w1(i96Var.a).e4(updates, false);
                } else if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultWebView) {
                    cn.g3(new d96(i96Var, (TLRPC.TL_chatInviteJoinResultWebView) chatInviteJoinResult, this.b, (byte) 1));
                }
                cn.g3(new ti5((Object) i96Var, (Object) tL_error, (Object) updates, (Object) tLMethod_messages_importChatInvite, (byte) 7));
                break;
            case 2:
                cq7 cq7Var = (cq7) obj4;
                tt2 tt2Var = (tt2) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (bool != null) {
                    cq7Var.j3(0, j, true);
                }
                tt2Var.a(bool, tL_error2);
                break;
            case 3:
                cq7 cq7Var2 = (cq7) obj4;
                tt2 tt2Var2 = (tt2) obj3;
                TLRPC.Bool bool2 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (bool2 != null) {
                    cq7Var2.j3(0, j, true);
                }
                tt2Var2.a(bool2, tL_error3);
                break;
            case 4:
                uu6 uu6Var = (uu6) obj3;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                ((ef) obj4).dismiss();
                if (tL_error4 == null) {
                    uu6Var.a(Long.valueOf(j), auth_authorization, null);
                    break;
                } else {
                    uu6Var.a(Long.valueOf(j), null, tL_error4.text);
                    break;
                }
            case 5:
                yt9 yt9Var = (yt9) obj4;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                qcb qcbVar = (qcb) obj;
                j31 j31Var = (j31) obj2;
                j31Var.d();
                zfb.u(yt9Var.a, qcbVar.a).f(qcbVar.b, tL_starGiftUnique, this.b, null, true, new o((Object) yt9Var, (Object) j31Var, (Object) tL_starGiftUnique, (byte) 27));
                break;
            default:
                ((ohb) obj4).U0((yrc) obj3, this.b, (Boolean) obj, (String) obj2);
                break;
        }
    }

    public /* synthetic */ e55(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
