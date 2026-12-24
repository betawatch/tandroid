// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cq2 implements vpc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gq2 b;

    public /* synthetic */ cq2(gq2 gq2Var, byte b) {
        this.a = b;
        this.b = gq2Var;
    }

    @Override // vpc
    public final void a(Object obj, Object obj2) {
        ArrayList<TL_communities.CommunityPeer> arrayList;
        TLRPC.ChatPhoto chatPhoto;
        byte b = this.a;
        int i = 0;
        gq2 gq2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    j41.b0(gq2Var).g0(tL_error, false);
                    break;
                }
                break;
            default:
                ArrayList arrayList2 = (ArrayList) obj;
                arrayList2.add(ykc.l(xw7.V1, gq2Var.s));
                if (bf2.y(1, gq2Var.J)) {
                    TLRPC.Chat chat = gq2Var.J;
                    ykc c = ykc.c(xw7.W1, R.drawable.outline_profile_photo, wi6.M0((chat == null || (chatPhoto = chat.photo) == null || (chatPhoto instanceof TLRPC.TL_chatPhotoEmpty)) ? 2131751807 : 2131751808, null));
                    c.r = true;
                    arrayList2.add(c);
                    arrayList2.add(ykc.G(2, bm.M(14.0f)));
                    arrayList2.add(ykc.u(0, wi6.M0(2131751830, null)));
                    arrayList2.add(ykc.j(7, gq2Var.r));
                    arrayList2.add(ykc.G(1, bm.M(14.0f)));
                }
                if (bf2.w(2, gq2Var.J)) {
                    arrayList2.add(ykc.u(3, wi6.M0(2131751828, null)));
                    ykc z = ykc.z(xw7.f2, wi6.M0(2131751799, null), wi6.M0(2131751798, null));
                    z.N(gq2Var.n);
                    arrayList2.add(z);
                    ykc z2 = ykc.z(xw7.g2, wi6.M0(2131751797, null), wi6.M0(2131751796, null));
                    z2.N(!gq2Var.n);
                    arrayList2.add(z2);
                    arrayList2.add(ykc.G(4, bm.M(14.0f)));
                }
                if (bf2.N(gq2Var.J)) {
                    String M0 = wi6.M0(2131751921, null);
                    TLRPC.ChatFull chatFull = gq2Var.K;
                    arrayList2.add(ykc.d(xw7.X1, R.drawable.msg_admins, M0, chatFull != null ? Integer.toString(chatFull.admins_count) : ""));
                    String M02 = wi6.M0(2131751851, null);
                    TLRPC.ChatFull chatFull2 = gq2Var.K;
                    arrayList2.add(ykc.d(xw7.Y1, R.drawable.community_requests_outline_24, M02, chatFull2 != null ? Integer.toString(chatFull2.requests_pending) : ""));
                    String M03 = wi6.M0(2131751837, null);
                    TLRPC.ChatFull chatFull3 = gq2Var.K;
                    arrayList2.add(ykc.d(xw7.Z1, R.drawable.msg_user_remove, M03, chatFull3 != null ? Integer.toString(chatFull3.kicked_count) : ""));
                }
                arrayList2.add(ykc.G(5, bm.M(14.0f)));
                ykc c2 = ykc.c(xw7.b2, R.drawable.msg_groups_create, wi6.M0(2131751874, null));
                c2.r = true;
                arrayList2.add(c2);
                TLRPC.ChatFull chatFull4 = gq2Var.K;
                if (chatFull4 != null && (arrayList = chatFull4.linked_peers) != null) {
                    int size = arrayList.size();
                    while (i < size) {
                        TL_communities.CommunityPeer communityPeer = arrayList.get(i);
                        i++;
                        arrayList2.add(ykc.x(gq2Var.getMessagesController().d2(qi3.n(communityPeer.peer))));
                    }
                    break;
                }
                break;
        }
    }
}
