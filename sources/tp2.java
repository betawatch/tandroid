// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tp2 implements zkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xp2 b;

    public /* synthetic */ tp2(xp2 xp2Var, byte b) {
        this.a = b;
        this.b = xp2Var;
    }

    @Override // zkc
    public final void a(Object obj, Object obj2) {
        ArrayList<TL_communities.CommunityPeer> arrayList;
        TLRPC.ChatPhoto chatPhoto;
        byte b = this.a;
        int i = 0;
        xp2 xp2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    m41.b0(xp2Var).g0(tL_error, false);
                    break;
                }
                break;
            default:
                ArrayList arrayList2 = (ArrayList) obj;
                arrayList2.add(sgc.l(dv7.V1, xp2Var.s));
                if (we2.y(1, xp2Var.J)) {
                    TLRPC.Chat chat = xp2Var.J;
                    sgc c = sgc.c(dv7.W1, R.drawable.outline_profile_photo, kh6.M0((chat == null || (chatPhoto = chat.photo) == null || (chatPhoto instanceof TLRPC.TL_chatPhotoEmpty)) ? 2131751809 : 2131751810, null));
                    c.r = true;
                    arrayList2.add(c);
                    arrayList2.add(sgc.F(2, bm.M(14.0f)));
                    arrayList2.add(sgc.u(0, kh6.M0(2131751832, null)));
                    arrayList2.add(sgc.j(7, xp2Var.r));
                    arrayList2.add(sgc.F(1, bm.M(14.0f)));
                }
                if (we2.w(2, xp2Var.J)) {
                    arrayList2.add(sgc.u(3, kh6.M0(2131751830, null)));
                    sgc z = sgc.z(dv7.f2, kh6.M0(2131751801, null), kh6.M0(2131751800, null));
                    z.M(xp2Var.n);
                    arrayList2.add(z);
                    sgc z2 = sgc.z(dv7.g2, kh6.M0(2131751799, null), kh6.M0(2131751798, null));
                    z2.M(!xp2Var.n);
                    arrayList2.add(z2);
                    arrayList2.add(sgc.F(4, bm.M(14.0f)));
                }
                if (we2.N(xp2Var.J)) {
                    String M0 = kh6.M0(2131751923, null);
                    TLRPC.ChatFull chatFull = xp2Var.K;
                    arrayList2.add(sgc.d(dv7.X1, R.drawable.msg_admins, M0, chatFull != null ? Integer.toString(chatFull.admins_count) : ""));
                    String M02 = kh6.M0(2131751853, null);
                    TLRPC.ChatFull chatFull2 = xp2Var.K;
                    arrayList2.add(sgc.d(dv7.Y1, R.drawable.community_requests_outline_24, M02, chatFull2 != null ? Integer.toString(chatFull2.requests_pending) : ""));
                    String M03 = kh6.M0(2131751839, null);
                    TLRPC.ChatFull chatFull3 = xp2Var.K;
                    arrayList2.add(sgc.d(dv7.Z1, R.drawable.msg_user_remove, M03, chatFull3 != null ? Integer.toString(chatFull3.kicked_count) : ""));
                }
                arrayList2.add(sgc.F(5, bm.M(14.0f)));
                sgc c2 = sgc.c(dv7.b2, R.drawable.msg_groups_create, kh6.M0(2131751876, null));
                c2.r = true;
                arrayList2.add(c2);
                TLRPC.ChatFull chatFull4 = xp2Var.K;
                if (chatFull4 != null && (arrayList = chatFull4.linked_peers) != null) {
                    int size = arrayList.size();
                    while (i < size) {
                        TL_communities.CommunityPeer communityPeer = arrayList.get(i);
                        i++;
                        arrayList2.add(sgc.x(xp2Var.getMessagesController().b2(gi3.n(communityPeer.peer))));
                    }
                    break;
                }
                break;
        }
    }
}
