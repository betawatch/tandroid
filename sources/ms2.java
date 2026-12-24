// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ms2 implements dyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qs2 b;

    public /* synthetic */ ms2(qs2 qs2Var, byte b) {
        this.a = b;
        this.b = qs2Var;
    }

    @Override // dyc
    public final void a(Object obj, Object obj2) {
        ArrayList<TL_communities.CommunityPeer> arrayList;
        TLRPC.ChatPhoto chatPhoto;
        byte b = this.a;
        int i = 0;
        qs2 qs2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    d61.b0(qs2Var).g0(tL_error, false);
                    break;
                }
                break;
            default:
                ArrayList arrayList2 = (ArrayList) obj;
                arrayList2.add(htc.l(j38.V1, qs2Var.s));
                if (hh2.y(1, qs2Var.M)) {
                    TLRPC.Chat chat = qs2Var.M;
                    htc c = htc.c(j38.W1, R.drawable.outline_profile_photo, xo6.M0((chat == null || (chatPhoto = chat.photo) == null || (chatPhoto instanceof TLRPC.TL_chatPhotoEmpty)) ? 2131751774 : 2131751775, null));
                    c.r = true;
                    arrayList2.add(c);
                    arrayList2.add(htc.G(2, cn.M(14.0f)));
                    arrayList2.add(htc.u(0, xo6.M0(2131751797, null)));
                    arrayList2.add(htc.j(7, qs2Var.r));
                    arrayList2.add(htc.G(1, cn.M(14.0f)));
                }
                if (hh2.w(2, qs2Var.M)) {
                    arrayList2.add(htc.u(3, xo6.M0(2131751795, null)));
                    htc z = htc.z(j38.f2, xo6.M0(2131751766, null), xo6.M0(2131751765, null));
                    z.N(qs2Var.n);
                    arrayList2.add(z);
                    htc z2 = htc.z(j38.g2, xo6.M0(2131751764, null), xo6.M0(2131751763, null));
                    z2.N(!qs2Var.n);
                    arrayList2.add(z2);
                    arrayList2.add(htc.G(4, cn.M(14.0f)));
                }
                if (hh2.N(qs2Var.M)) {
                    String M0 = xo6.M0(2131751888, null);
                    TLRPC.ChatFull chatFull = qs2Var.N;
                    arrayList2.add(htc.d(j38.X1, R.drawable.msg_admins, M0, chatFull != null ? Integer.toString(chatFull.admins_count) : ""));
                    String M02 = xo6.M0(2131751818, null);
                    TLRPC.ChatFull chatFull2 = qs2Var.N;
                    arrayList2.add(htc.d(j38.Y1, R.drawable.community_requests_outline_24, M02, chatFull2 != null ? Integer.toString(chatFull2.requests_pending) : ""));
                    String M03 = xo6.M0(2131751804, null);
                    TLRPC.ChatFull chatFull3 = qs2Var.N;
                    arrayList2.add(htc.d(j38.Z1, R.drawable.msg_user_remove, M03, chatFull3 != null ? Integer.toString(chatFull3.kicked_count) : ""));
                }
                arrayList2.add(htc.G(5, cn.M(14.0f)));
                htc c2 = htc.c(j38.b2, R.drawable.msg_groups_create, xo6.M0(2131751841, null));
                c2.r = true;
                arrayList2.add(c2);
                TLRPC.ChatFull chatFull4 = qs2Var.N;
                if (chatFull4 != null && (arrayList = chatFull4.linked_peers) != null) {
                    int size = arrayList.size();
                    while (i < size) {
                        TL_communities.CommunityPeer communityPeer = arrayList.get(i);
                        i++;
                        arrayList2.add(htc.x(qs2Var.getMessagesController().e2(km3.n(communityPeer.peer))));
                    }
                    break;
                }
                break;
        }
    }
}
