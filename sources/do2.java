// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class do2 implements ggc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ho2 b;

    public /* synthetic */ do2(ho2 ho2Var, byte b) {
        this.a = b;
        this.b = ho2Var;
    }

    @Override // ggc
    public final void a(Object obj, Object obj2) {
        ArrayList<TL_communities.CommunityPeer> arrayList;
        TLRPC.ChatPhoto chatPhoto;
        byte b = this.a;
        int i = 0;
        ho2 ho2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    e31.b0(ho2Var).g0(tL_error, false);
                    break;
                }
                break;
            default:
                ArrayList arrayList2 = (ArrayList) obj;
                arrayList2.add(acc.l(lq7.V1, ho2Var.s));
                if (gd2.y(1, ho2Var.J)) {
                    TLRPC.Chat chat = ho2Var.J;
                    acc c = acc.c(lq7.W1, R.drawable.outline_profile_photo, xd6.M0((chat == null || (chatPhoto = chat.photo) == null || (chatPhoto instanceof TLRPC.TL_chatPhotoEmpty)) ? 2131751808 : 2131751809, null));
                    c.r = true;
                    arrayList2.add(c);
                    arrayList2.add(acc.E(2, hl.M(14.0f)));
                    arrayList2.add(acc.t(0, xd6.M0(2131751831, null)));
                    arrayList2.add(acc.j(7, ho2Var.r));
                    arrayList2.add(acc.E(1, hl.M(14.0f)));
                }
                if (gd2.w(2, ho2Var.J)) {
                    arrayList2.add(acc.t(3, xd6.M0(2131751829, null)));
                    acc y = acc.y(lq7.f2, xd6.M0(2131751800, null), xd6.M0(2131751799, null));
                    y.L(ho2Var.n);
                    arrayList2.add(y);
                    acc y2 = acc.y(lq7.g2, xd6.M0(2131751798, null), xd6.M0(2131751797, null));
                    y2.L(!ho2Var.n);
                    arrayList2.add(y2);
                    arrayList2.add(acc.E(4, hl.M(14.0f)));
                }
                if (gd2.N(ho2Var.J)) {
                    String M0 = xd6.M0(2131751922, null);
                    TLRPC.ChatFull chatFull = ho2Var.K;
                    arrayList2.add(acc.d(lq7.X1, R.drawable.msg_admins, M0, chatFull != null ? Integer.toString(chatFull.admins_count) : ""));
                    String M02 = xd6.M0(2131751852, null);
                    TLRPC.ChatFull chatFull2 = ho2Var.K;
                    arrayList2.add(acc.d(lq7.Y1, R.drawable.community_requests_outline_24, M02, chatFull2 != null ? Integer.toString(chatFull2.requests_pending) : ""));
                    String M03 = xd6.M0(2131751838, null);
                    TLRPC.ChatFull chatFull3 = ho2Var.K;
                    arrayList2.add(acc.d(lq7.Z1, R.drawable.msg_user_remove, M03, chatFull3 != null ? Integer.toString(chatFull3.kicked_count) : ""));
                }
                arrayList2.add(acc.E(5, hl.M(14.0f)));
                acc c2 = acc.c(lq7.b2, R.drawable.msg_groups_create, xd6.M0(2131751875, null));
                c2.r = true;
                arrayList2.add(c2);
                TLRPC.ChatFull chatFull4 = ho2Var.K;
                if (chatFull4 != null && (arrayList = chatFull4.linked_peers) != null) {
                    int size = arrayList.size();
                    while (i < size) {
                        TL_communities.CommunityPeer communityPeer = arrayList.get(i);
                        i++;
                        arrayList2.add(acc.w(ho2Var.getMessagesController().b2(ig3.n(communityPeer.peer))));
                    }
                    break;
                }
                break;
        }
    }
}
