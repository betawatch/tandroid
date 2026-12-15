// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eq2 implements vmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iq2 b;

    public /* synthetic */ eq2(iq2 iq2Var, byte b) {
        this.a = b;
        this.b = iq2Var;
    }

    @Override // vmc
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
                arrayList2.add(kic.l(uv7.V1, iq2Var.s));
                if (bf2.y(1, iq2Var.J)) {
                    TLRPC.Chat chat = iq2Var.J;
                    kic c = kic.c(uv7.W1, R.drawable.outline_profile_photo, ki6.M0((chat == null || (chatPhoto = chat.photo) == null || (chatPhoto instanceof TLRPC.TL_chatPhotoEmpty)) ? 2131751810 : 2131751811, null));
                    c.r = true;
                    arrayList2.add(c);
                    arrayList2.add(kic.G(2, bm.M(14.0f)));
                    arrayList2.add(kic.u(0, ki6.M0(2131751833, null)));
                    arrayList2.add(kic.j(7, iq2Var.r));
                    arrayList2.add(kic.G(1, bm.M(14.0f)));
                }
                if (bf2.w(2, iq2Var.J)) {
                    arrayList2.add(kic.u(3, ki6.M0(2131751831, null)));
                    kic z = kic.z(uv7.f2, ki6.M0(2131751802, null), ki6.M0(2131751801, null));
                    z.N(iq2Var.n);
                    arrayList2.add(z);
                    kic z2 = kic.z(uv7.g2, ki6.M0(2131751800, null), ki6.M0(2131751799, null));
                    z2.N(!iq2Var.n);
                    arrayList2.add(z2);
                    arrayList2.add(kic.G(4, bm.M(14.0f)));
                }
                if (bf2.N(iq2Var.J)) {
                    String M0 = ki6.M0(2131751924, null);
                    TLRPC.ChatFull chatFull = iq2Var.K;
                    arrayList2.add(kic.d(uv7.X1, R.drawable.msg_admins, M0, chatFull != null ? Integer.toString(chatFull.admins_count) : ""));
                    String M02 = ki6.M0(2131751854, null);
                    TLRPC.ChatFull chatFull2 = iq2Var.K;
                    arrayList2.add(kic.d(uv7.Y1, R.drawable.community_requests_outline_24, M02, chatFull2 != null ? Integer.toString(chatFull2.requests_pending) : ""));
                    String M03 = ki6.M0(2131751840, null);
                    TLRPC.ChatFull chatFull3 = iq2Var.K;
                    arrayList2.add(kic.d(uv7.Z1, R.drawable.msg_user_remove, M03, chatFull3 != null ? Integer.toString(chatFull3.kicked_count) : ""));
                }
                arrayList2.add(kic.G(5, bm.M(14.0f)));
                kic c2 = kic.c(uv7.b2, R.drawable.msg_groups_create, ki6.M0(2131751877, null));
                c2.r = true;
                arrayList2.add(c2);
                TLRPC.ChatFull chatFull4 = iq2Var.K;
                if (chatFull4 != null && (arrayList = chatFull4.linked_peers) != null) {
                    int size = arrayList.size();
                    while (i < size) {
                        TL_communities.CommunityPeer communityPeer = arrayList.get(i);
                        i++;
                        arrayList2.add(kic.x(iq2Var.getMessagesController().b2(si3.n(communityPeer.peer))));
                    }
                    break;
                }
                break;
        }
    }
}
