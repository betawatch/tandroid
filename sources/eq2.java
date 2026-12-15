// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eq2 implements jmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iq2 b;

    public /* synthetic */ eq2(iq2 iq2Var, byte b) {
        this.a = b;
        this.b = iq2Var;
    }

    @Override // jmc
    public final void a(Object obj, Object obj2) {
        ArrayList<TL_communities.CommunityPeer> arrayList;
        TLRPC.ChatPhoto chatPhoto;
        byte b = this.a;
        int i = 0;
        iq2 iq2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    m41.b0(iq2Var).g0(tL_error, false);
                    break;
                }
                break;
            default:
                ArrayList arrayList2 = (ArrayList) obj;
                arrayList2.add(zhc.l(ov7.V1, iq2Var.s));
                if (bf2.y(1, iq2Var.J)) {
                    TLRPC.Chat chat = iq2Var.J;
                    zhc c = zhc.c(ov7.W1, R.drawable.outline_profile_photo, fi6.M0((chat == null || (chatPhoto = chat.photo) == null || (chatPhoto instanceof TLRPC.TL_chatPhotoEmpty)) ? 2131751810 : 2131751811, null));
                    c.r = true;
                    arrayList2.add(c);
                    arrayList2.add(zhc.G(2, bm.M(14.0f)));
                    arrayList2.add(zhc.u(0, fi6.M0(2131751833, null)));
                    arrayList2.add(zhc.j(7, iq2Var.r));
                    arrayList2.add(zhc.G(1, bm.M(14.0f)));
                }
                if (bf2.w(2, iq2Var.J)) {
                    arrayList2.add(zhc.u(3, fi6.M0(2131751831, null)));
                    zhc z = zhc.z(ov7.f2, fi6.M0(2131751802, null), fi6.M0(2131751801, null));
                    z.N(iq2Var.n);
                    arrayList2.add(z);
                    zhc z2 = zhc.z(ov7.g2, fi6.M0(2131751800, null), fi6.M0(2131751799, null));
                    z2.N(!iq2Var.n);
                    arrayList2.add(z2);
                    arrayList2.add(zhc.G(4, bm.M(14.0f)));
                }
                if (bf2.N(iq2Var.J)) {
                    String M0 = fi6.M0(2131751924, null);
                    TLRPC.ChatFull chatFull = iq2Var.K;
                    arrayList2.add(zhc.d(ov7.X1, R.drawable.msg_admins, M0, chatFull != null ? Integer.toString(chatFull.admins_count) : ""));
                    String M02 = fi6.M0(2131751854, null);
                    TLRPC.ChatFull chatFull2 = iq2Var.K;
                    arrayList2.add(zhc.d(ov7.Y1, R.drawable.community_requests_outline_24, M02, chatFull2 != null ? Integer.toString(chatFull2.requests_pending) : ""));
                    String M03 = fi6.M0(2131751840, null);
                    TLRPC.ChatFull chatFull3 = iq2Var.K;
                    arrayList2.add(zhc.d(ov7.Z1, R.drawable.msg_user_remove, M03, chatFull3 != null ? Integer.toString(chatFull3.kicked_count) : ""));
                }
                arrayList2.add(zhc.G(5, bm.M(14.0f)));
                zhc c2 = zhc.c(ov7.b2, R.drawable.msg_groups_create, fi6.M0(2131751877, null));
                c2.r = true;
                arrayList2.add(c2);
                TLRPC.ChatFull chatFull4 = iq2Var.K;
                if (chatFull4 != null && (arrayList = chatFull4.linked_peers) != null) {
                    int size = arrayList.size();
                    while (i < size) {
                        TL_communities.CommunityPeer communityPeer = arrayList.get(i);
                        i++;
                        arrayList2.add(zhc.x(iq2Var.getMessagesController().b2(ri3.n(communityPeer.peer))));
                    }
                    break;
                }
                break;
        }
    }
}
