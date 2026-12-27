// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ds2 implements xfe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hs2 b;

    public /* synthetic */ ds2(hs2 hs2Var, byte b) {
        this.a = b;
        this.b = hs2Var;
    }

    @Override // xfe
    public final void a(Object obj, Object obj2) {
        ArrayList<TL_communities.CommunityPeer> arrayList;
        TLRPC.ChatPhoto chatPhoto;
        byte b = this.a;
        int i = 0;
        hs2 hs2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    w51.b0(hs2Var).g0(tL_error, false);
                    break;
                }
                break;
            default:
                ArrayList arrayList2 = (ArrayList) obj;
                arrayList2.add(zae.l(q28.V1, hs2Var.s));
                if (xg2.y(1, hs2Var.M)) {
                    TLRPC.Chat chat = hs2Var.M;
                    zae c = zae.c(q28.W1, R.drawable.outline_profile_photo, oo6.M0((chat == null || (chatPhoto = chat.photo) == null || (chatPhoto instanceof TLRPC.TL_chatPhotoEmpty)) ? 2131751774 : 2131751775, null));
                    c.r = true;
                    arrayList2.add(c);
                    arrayList2.add(zae.G(2, an.M(14.0f)));
                    arrayList2.add(zae.u(0, oo6.M0(2131751797, null)));
                    arrayList2.add(zae.j(7, hs2Var.r));
                    arrayList2.add(zae.G(1, an.M(14.0f)));
                }
                if (xg2.w(2, hs2Var.M)) {
                    arrayList2.add(zae.u(3, oo6.M0(2131751795, null)));
                    zae z = zae.z(q28.f2, oo6.M0(2131751766, null), oo6.M0(2131751765, null));
                    z.N(hs2Var.n);
                    arrayList2.add(z);
                    zae z2 = zae.z(q28.g2, oo6.M0(2131751764, null), oo6.M0(2131751763, null));
                    z2.N(!hs2Var.n);
                    arrayList2.add(z2);
                    arrayList2.add(zae.G(4, an.M(14.0f)));
                }
                if (xg2.N(hs2Var.M)) {
                    String M0 = oo6.M0(2131751888, null);
                    TLRPC.ChatFull chatFull = hs2Var.N;
                    arrayList2.add(zae.d(q28.X1, R.drawable.msg_admins, M0, chatFull != null ? Integer.toString(chatFull.admins_count) : ""));
                    String M02 = oo6.M0(2131751818, null);
                    TLRPC.ChatFull chatFull2 = hs2Var.N;
                    arrayList2.add(zae.d(q28.Y1, R.drawable.community_requests_outline_24, M02, chatFull2 != null ? Integer.toString(chatFull2.requests_pending) : ""));
                    String M03 = oo6.M0(2131751804, null);
                    TLRPC.ChatFull chatFull3 = hs2Var.N;
                    arrayList2.add(zae.d(q28.Z1, R.drawable.msg_user_remove, M03, chatFull3 != null ? Integer.toString(chatFull3.kicked_count) : ""));
                }
                arrayList2.add(zae.G(5, an.M(14.0f)));
                zae c2 = zae.c(q28.b2, R.drawable.msg_groups_create, oo6.M0(2131751841, null));
                c2.r = true;
                arrayList2.add(c2);
                TLRPC.ChatFull chatFull4 = hs2Var.N;
                if (chatFull4 != null && (arrayList = chatFull4.linked_peers) != null) {
                    int size = arrayList.size();
                    while (i < size) {
                        TL_communities.CommunityPeer communityPeer = arrayList.get(i);
                        i++;
                        arrayList2.add(zae.x(hs2Var.getMessagesController().f2(cm3.n(communityPeer.peer))));
                    }
                    break;
                }
                break;
        }
    }
}
