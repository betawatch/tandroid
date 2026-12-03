// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qy4 implements iic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ qy4(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    @Override // iic
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        TLRPC.Updates updates = null;
        long j = this.b;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                ((ug) obj3).a(((wy4) obj4).b(j), (TLRPC.TL_error) obj2);
                break;
            case 1:
                f06 f06Var = (f06) obj4;
                TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = (TLRPC.TL_messages_importChatInvite) obj3;
                TLRPC.ChatInviteJoinResult chatInviteJoinResult = (TLRPC.ChatInviteJoinResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultOk) {
                    updates = ((TLRPC.TL_chatInviteJoinResultOk) chatInviteJoinResult).updates;
                    yg7.s1(f06Var.a).X3(updates, false);
                } else if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultWebView) {
                    ol.d3(new a06(f06Var, (TLRPC.TL_chatInviteJoinResultWebView) chatInviteJoinResult, this.b, (byte) 1));
                }
                ol.d3(new y95(f06Var, tL_error, updates, tL_messages_importChatInvite, (byte) 8));
                break;
            case 2:
                yg7 yg7Var = (yg7) obj4;
                sq2 sq2Var = (sq2) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (bool != null) {
                    yg7Var.d3(0, j, true);
                }
                sq2Var.a(bool, tL_error2);
                break;
            case 3:
                yg7 yg7Var2 = (yg7) obj4;
                sq2 sq2Var2 = (sq2) obj3;
                TLRPC.Bool bool2 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (bool2 != null) {
                    yg7Var2.d3(0, j, true);
                }
                sq2Var2.a(bool2, tL_error3);
                break;
            case 4:
                jl6 jl6Var = (jl6) obj3;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                ((pd) obj4).dismiss();
                if (tL_error4 == null) {
                    jl6Var.a(Long.valueOf(j), auth_authorization, null);
                    break;
                } else {
                    jl6Var.a(Long.valueOf(j), null, tL_error4.text);
                    break;
                }
            case 5:
                wi9 wi9Var = (wi9) obj4;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                sza szaVar = (sza) obj;
                j11 j11Var = (j11) obj2;
                j11Var.d();
                b3b.u(wi9Var.a, szaVar.a).f(szaVar.b, tL_starGiftUnique, this.b, null, true, new p((Object) wi9Var, (Object) j11Var, (Object) tL_starGiftUnique, (byte) 26));
                break;
            default:
                ((q4b) obj4).T0((bec) obj3, this.b, (Boolean) obj, (String) obj2);
                break;
        }
    }

    public /* synthetic */ qy4(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
