// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class es2 implements jhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ is2 b;

    public /* synthetic */ es2(is2 is2Var, byte b) {
        this.a = b;
        this.b = is2Var;
    }

    @Override // jhe
    public final void a(Object obj, Object obj2) {
        ArrayList<TL_communities.CommunityPeer> arrayList;
        TLRPC.ChatPhoto chatPhoto;
        byte b = this.a;
        int i = 0;
        is2 is2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    x51.b0(is2Var).g0(tL_error, false);
                    break;
                }
                break;
            default:
                ArrayList arrayList2 = (ArrayList) obj;
                arrayList2.add(lce.l(e38.V1, is2Var.s));
                if (yg2.y(1, is2Var.M)) {
                    TLRPC.Chat chat = is2Var.M;
                    lce c = lce.c(e38.W1, R.drawable.outline_profile_photo, qo6.M0((chat == null || (chatPhoto = chat.photo) == null || (chatPhoto instanceof TLRPC.TL_chatPhotoEmpty)) ? 2131751774 : 2131751775, null));
                    c.r = true;
                    arrayList2.add(c);
                    arrayList2.add(lce.G(2, an.M(14.0f)));
                    arrayList2.add(lce.u(0, qo6.M0(2131751797, null)));
                    arrayList2.add(lce.j(7, is2Var.r));
                    arrayList2.add(lce.G(1, an.M(14.0f)));
                }
                if (yg2.w(2, is2Var.M)) {
                    arrayList2.add(lce.u(3, qo6.M0(2131751795, null)));
                    lce z = lce.z(e38.f2, qo6.M0(2131751766, null), qo6.M0(2131751765, null));
                    z.N(is2Var.n);
                    arrayList2.add(z);
                    lce z2 = lce.z(e38.g2, qo6.M0(2131751764, null), qo6.M0(2131751763, null));
                    z2.N(!is2Var.n);
                    arrayList2.add(z2);
                    arrayList2.add(lce.G(4, an.M(14.0f)));
                }
                if (yg2.N(is2Var.M)) {
                    String M0 = qo6.M0(2131751888, null);
                    TLRPC.ChatFull chatFull = is2Var.N;
                    arrayList2.add(lce.d(e38.X1, R.drawable.msg_admins, M0, chatFull != null ? Integer.toString(chatFull.admins_count) : ""));
                    String M02 = qo6.M0(2131751818, null);
                    TLRPC.ChatFull chatFull2 = is2Var.N;
                    arrayList2.add(lce.d(e38.Y1, R.drawable.community_requests_outline_24, M02, chatFull2 != null ? Integer.toString(chatFull2.requests_pending) : ""));
                    String M03 = qo6.M0(2131751804, null);
                    TLRPC.ChatFull chatFull3 = is2Var.N;
                    arrayList2.add(lce.d(e38.Z1, R.drawable.msg_user_remove, M03, chatFull3 != null ? Integer.toString(chatFull3.kicked_count) : ""));
                }
                arrayList2.add(lce.G(5, an.M(14.0f)));
                lce c2 = lce.c(e38.b2, R.drawable.msg_groups_create, qo6.M0(2131751841, null));
                c2.r = true;
                arrayList2.add(c2);
                TLRPC.ChatFull chatFull4 = is2Var.N;
                if (chatFull4 != null && (arrayList = chatFull4.linked_peers) != null) {
                    int size = arrayList.size();
                    while (i < size) {
                        TL_communities.CommunityPeer communityPeer = arrayList.get(i);
                        i++;
                        arrayList2.add(lce.x(is2Var.getMessagesController().f2(dm3.n(communityPeer.peer))));
                    }
                    break;
                }
                break;
        }
    }
}
