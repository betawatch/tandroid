// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ax4 implements ggc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ax4(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    @Override // ggc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        TLRPC.Updates updates = null;
        long j = this.b;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                ((ng) obj3).a(((gx4) obj4).b(j), (TLRPC.TL_error) obj2);
                break;
            case 1:
                ny5 ny5Var = (ny5) obj4;
                TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = (TLRPC.TL_messages_importChatInvite) obj3;
                TLRPC.ChatInviteJoinResult chatInviteJoinResult = (TLRPC.ChatInviteJoinResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultOk) {
                    updates = ((TLRPC.TL_chatInviteJoinResultOk) chatInviteJoinResult).updates;
                    ef7.s1(ny5Var.a).Y3(updates, false);
                } else if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultWebView) {
                    hl.d3(new iy5(ny5Var, (TLRPC.TL_chatInviteJoinResultWebView) chatInviteJoinResult, this.b, (byte) 1));
                }
                hl.d3(new h85(ny5Var, tL_error, updates, tL_messages_importChatInvite, (byte) 8));
                break;
            case 2:
                ef7 ef7Var = (ef7) obj4;
                mp2 mp2Var = (mp2) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (bool != null) {
                    ef7Var.e3(0, j, true);
                }
                mp2Var.a(bool, tL_error2);
                break;
            case 3:
                ef7 ef7Var2 = (ef7) obj4;
                mp2 mp2Var2 = (mp2) obj3;
                TLRPC.Bool bool2 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (bool2 != null) {
                    ef7Var2.e3(0, j, true);
                }
                mp2Var2.a(bool2, tL_error3);
                break;
            case 4:
                sj6 sj6Var = (sj6) obj3;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                ((id) obj4).dismiss();
                if (tL_error4 == null) {
                    sj6Var.a(Long.valueOf(j), auth_authorization, null);
                    break;
                } else {
                    sj6Var.a(Long.valueOf(j), null, tL_error4.text);
                    break;
                }
            case 5:
                dh9 dh9Var = (dh9) obj4;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                vxa vxaVar = (vxa) obj;
                m01 m01Var = (m01) obj2;
                m01Var.d();
                e1b.u(dh9Var.a, vxaVar.a).f(vxaVar.b, tL_starGiftUnique, this.b, null, true, new p((Object) dh9Var, (Object) m01Var, (Object) tL_starGiftUnique, (byte) 26));
                break;
            default:
                ((t2b) obj4).Z0((acc) obj3, this.b, (Boolean) obj, (String) obj2);
                break;
        }
    }

    public /* synthetic */ ax4(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
