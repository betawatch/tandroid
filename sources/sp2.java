// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class sp2 implements qkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wp2 b;

    public /* synthetic */ sp2(wp2 wp2Var, byte b) {
        this.a = b;
        this.b = wp2Var;
    }

    @Override // qkc
    public final void a(Object obj, Object obj2) {
        ArrayList<TL_communities.CommunityPeer> arrayList;
        TLRPC.ChatPhoto chatPhoto;
        byte b = this.a;
        int i = 0;
        wp2 wp2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    m41.b0(wp2Var).g0(tL_error, false);
                    break;
                }
                break;
            default:
                ArrayList arrayList2 = (ArrayList) obj;
                arrayList2.add(ggc.l(ru7.V1, wp2Var.s));
                if (ve2.y(1, wp2Var.J)) {
                    TLRPC.Chat chat = wp2Var.J;
                    ggc c = ggc.c(ru7.W1, R.drawable.outline_profile_photo, jh6.M0((chat == null || (chatPhoto = chat.photo) == null || (chatPhoto instanceof TLRPC.TL_chatPhotoEmpty)) ? 2131751810 : 2131751811, null));
                    c.r = true;
                    arrayList2.add(c);
                    arrayList2.add(ggc.F(2, am.M(14.0f)));
                    arrayList2.add(ggc.u(0, jh6.M0(2131751833, null)));
                    arrayList2.add(ggc.j(7, wp2Var.r));
                    arrayList2.add(ggc.F(1, am.M(14.0f)));
                }
                if (ve2.w(2, wp2Var.J)) {
                    arrayList2.add(ggc.u(3, jh6.M0(2131751831, null)));
                    ggc z = ggc.z(ru7.f2, jh6.M0(2131751802, null), jh6.M0(2131751801, null));
                    z.M(wp2Var.n);
                    arrayList2.add(z);
                    ggc z2 = ggc.z(ru7.g2, jh6.M0(2131751800, null), jh6.M0(2131751799, null));
                    z2.M(!wp2Var.n);
                    arrayList2.add(z2);
                    arrayList2.add(ggc.F(4, am.M(14.0f)));
                }
                if (ve2.N(wp2Var.J)) {
                    String M0 = jh6.M0(2131751924, null);
                    TLRPC.ChatFull chatFull = wp2Var.K;
                    arrayList2.add(ggc.d(ru7.X1, R.drawable.msg_admins, M0, chatFull != null ? Integer.toString(chatFull.admins_count) : ""));
                    String M02 = jh6.M0(2131751854, null);
                    TLRPC.ChatFull chatFull2 = wp2Var.K;
                    arrayList2.add(ggc.d(ru7.Y1, R.drawable.community_requests_outline_24, M02, chatFull2 != null ? Integer.toString(chatFull2.requests_pending) : ""));
                    String M03 = jh6.M0(2131751840, null);
                    TLRPC.ChatFull chatFull3 = wp2Var.K;
                    arrayList2.add(ggc.d(ru7.Z1, R.drawable.msg_user_remove, M03, chatFull3 != null ? Integer.toString(chatFull3.kicked_count) : ""));
                }
                arrayList2.add(ggc.F(5, am.M(14.0f)));
                ggc c2 = ggc.c(ru7.b2, R.drawable.msg_groups_create, jh6.M0(2131751877, null));
                c2.r = true;
                arrayList2.add(c2);
                TLRPC.ChatFull chatFull4 = wp2Var.K;
                if (chatFull4 != null && (arrayList = chatFull4.linked_peers) != null) {
                    int size = arrayList.size();
                    while (i < size) {
                        TL_communities.CommunityPeer communityPeer = arrayList.get(i);
                        i++;
                        arrayList2.add(ggc.x(wp2Var.getMessagesController().b2(fi3.n(communityPeer.peer))));
                    }
                    break;
                }
                break;
        }
    }
}
