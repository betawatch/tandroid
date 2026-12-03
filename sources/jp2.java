// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jp2 implements iic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ np2 b;

    public /* synthetic */ jp2(np2 np2Var, byte b) {
        this.a = b;
        this.b = np2Var;
    }

    @Override // iic
    public final void a(Object obj, Object obj2) {
        ArrayList<TL_communities.CommunityPeer> arrayList;
        TLRPC.ChatPhoto chatPhoto;
        byte b = this.a;
        int i = 0;
        np2 np2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    b41.b0(np2Var).g0(tL_error, false);
                    break;
                }
                break;
            default:
                ArrayList arrayList2 = (ArrayList) obj;
                arrayList2.add(bec.l(ds7.V1, np2Var.s));
                if (ne2.y(1, np2Var.J)) {
                    TLRPC.Chat chat = np2Var.J;
                    bec c = bec.c(ds7.W1, R.drawable.outline_profile_photo, of6.M0((chat == null || (chatPhoto = chat.photo) == null || (chatPhoto instanceof TLRPC.TL_chatPhotoEmpty)) ? 2131751808 : 2131751809, null));
                    c.r = true;
                    arrayList2.add(c);
                    arrayList2.add(bec.F(2, ol.M(14.0f)));
                    arrayList2.add(bec.u(0, of6.M0(2131751831, null)));
                    arrayList2.add(bec.j(7, np2Var.r));
                    arrayList2.add(bec.F(1, ol.M(14.0f)));
                }
                if (ne2.w(2, np2Var.J)) {
                    arrayList2.add(bec.u(3, of6.M0(2131751829, null)));
                    bec z = bec.z(ds7.f2, of6.M0(2131751800, null), of6.M0(2131751799, null));
                    z.M(np2Var.n);
                    arrayList2.add(z);
                    bec z2 = bec.z(ds7.g2, of6.M0(2131751798, null), of6.M0(2131751797, null));
                    z2.M(!np2Var.n);
                    arrayList2.add(z2);
                    arrayList2.add(bec.F(4, ol.M(14.0f)));
                }
                if (ne2.N(np2Var.J)) {
                    String M0 = of6.M0(2131751922, null);
                    TLRPC.ChatFull chatFull = np2Var.K;
                    arrayList2.add(bec.d(ds7.X1, R.drawable.msg_admins, M0, chatFull != null ? Integer.toString(chatFull.admins_count) : ""));
                    String M02 = of6.M0(2131751852, null);
                    TLRPC.ChatFull chatFull2 = np2Var.K;
                    arrayList2.add(bec.d(ds7.Y1, R.drawable.community_requests_outline_24, M02, chatFull2 != null ? Integer.toString(chatFull2.requests_pending) : ""));
                    String M03 = of6.M0(2131751838, null);
                    TLRPC.ChatFull chatFull3 = np2Var.K;
                    arrayList2.add(bec.d(ds7.Z1, R.drawable.msg_user_remove, M03, chatFull3 != null ? Integer.toString(chatFull3.kicked_count) : ""));
                }
                arrayList2.add(bec.F(5, ol.M(14.0f)));
                bec c2 = bec.c(ds7.b2, R.drawable.msg_groups_create, of6.M0(2131751875, null));
                c2.r = true;
                arrayList2.add(c2);
                TLRPC.ChatFull chatFull4 = np2Var.K;
                if (chatFull4 != null && (arrayList = chatFull4.linked_peers) != null) {
                    int size = arrayList.size();
                    while (i < size) {
                        TL_communities.CommunityPeer communityPeer = arrayList.get(i);
                        i++;
                        arrayList2.add(bec.x(np2Var.getMessagesController().b2(uh3.n(communityPeer.peer))));
                    }
                    break;
                }
                break;
        }
    }
}
