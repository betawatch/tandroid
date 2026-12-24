// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_messages_importChatInvite;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g55 implements dyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ g55(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    @Override // dyc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        TLRPC.Updates updates = null;
        long j = this.b;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                ((ii) obj3).a(((m55) obj4).b(j), (TLRPC.TL_error) obj2);
                break;
            case 1:
                l96 l96Var = (l96) obj4;
                TLMethod_messages_importChatInvite tLMethod_messages_importChatInvite = (TLMethod_messages_importChatInvite) obj3;
                TLRPC.ChatInviteJoinResult chatInviteJoinResult = (TLRPC.ChatInviteJoinResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultOk) {
                    updates = ((TLRPC.TL_chatInviteJoinResultOk) chatInviteJoinResult).updates;
                    pq7.v1(l96Var.a).d4(updates, false);
                } else if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultWebView) {
                    cn.g3(new g96(l96Var, (TLRPC.TL_chatInviteJoinResultWebView) chatInviteJoinResult, this.b, (byte) 1));
                }
                cn.g3(new xi5((Object) l96Var, (Object) tL_error, (Object) updates, (Object) tLMethod_messages_importChatInvite, (byte) 7));
                break;
            case 2:
                pq7 pq7Var = (pq7) obj4;
                vt2 vt2Var = (vt2) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (bool != null) {
                    pq7Var.i3(0, j, true);
                }
                vt2Var.a(bool, tL_error2);
                break;
            case 3:
                pq7 pq7Var2 = (pq7) obj4;
                vt2 vt2Var2 = (vt2) obj3;
                TLRPC.Bool bool2 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (bool2 != null) {
                    pq7Var2.i3(0, j, true);
                }
                vt2Var2.a(bool2, tL_error3);
                break;
            case 4:
                xu6 xu6Var = (xu6) obj3;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                ((ef) obj4).dismiss();
                if (tL_error4 == null) {
                    xu6Var.a(Long.valueOf(j), auth_authorization, null);
                    break;
                } else {
                    xu6Var.a(Long.valueOf(j), null, tL_error4.text);
                    break;
                }
            case 5:
                yu9 yu9Var = (yu9) obj4;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                pdb pdbVar = (pdb) obj;
                l31 l31Var = (l31) obj2;
                l31Var.d();
                ygb.u(yu9Var.a, pdbVar.a).f(pdbVar.b, tL_starGiftUnique, this.b, null, true, new o((Object) yu9Var, (Object) l31Var, (Object) tL_starGiftUnique, (byte) 27));
                break;
            default:
                ((nib) obj4).U0((htc) obj3, this.b, (Boolean) obj, (String) obj2);
                break;
        }
    }

    public /* synthetic */ g55(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
