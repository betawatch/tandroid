// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ks2 implements vwc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ os2 b;

    public /* synthetic */ ks2(os2 os2Var, byte b) {
        this.a = b;
        this.b = os2Var;
    }

    @Override // vwc
    public final void a(Object obj, Object obj2) {
        ArrayList<TL_communities.CommunityPeer> arrayList;
        TLRPC.ChatPhoto chatPhoto;
        byte b = this.a;
        int i = 0;
        os2 os2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    b61.b0(os2Var).g0(tL_error, false);
                    break;
                }
                break;
            default:
                ArrayList arrayList2 = (ArrayList) obj;
                arrayList2.add(yrc.l(v28.V1, os2Var.s));
                if (fh2.y(1, os2Var.M)) {
                    TLRPC.Chat chat = os2Var.M;
                    yrc c = yrc.c(v28.W1, R.drawable.outline_profile_photo, uo6.M0((chat == null || (chatPhoto = chat.photo) == null || (chatPhoto instanceof TLRPC.TL_chatPhotoEmpty)) ? 2131751774 : 2131751775, null));
                    c.r = true;
                    arrayList2.add(c);
                    arrayList2.add(yrc.G(2, cn.M(14.0f)));
                    arrayList2.add(yrc.u(0, uo6.M0(2131751797, null)));
                    arrayList2.add(yrc.j(7, os2Var.r));
                    arrayList2.add(yrc.G(1, cn.M(14.0f)));
                }
                if (fh2.w(2, os2Var.M)) {
                    arrayList2.add(yrc.u(3, uo6.M0(2131751795, null)));
                    yrc z = yrc.z(v28.f2, uo6.M0(2131751766, null), uo6.M0(2131751765, null));
                    z.N(os2Var.n);
                    arrayList2.add(z);
                    yrc z2 = yrc.z(v28.g2, uo6.M0(2131751764, null), uo6.M0(2131751763, null));
                    z2.N(!os2Var.n);
                    arrayList2.add(z2);
                    arrayList2.add(yrc.G(4, cn.M(14.0f)));
                }
                if (fh2.N(os2Var.M)) {
                    String M0 = uo6.M0(2131751888, null);
                    TLRPC.ChatFull chatFull = os2Var.N;
                    arrayList2.add(yrc.d(v28.X1, R.drawable.msg_admins, M0, chatFull != null ? Integer.toString(chatFull.admins_count) : ""));
                    String M02 = uo6.M0(2131751818, null);
                    TLRPC.ChatFull chatFull2 = os2Var.N;
                    arrayList2.add(yrc.d(v28.Y1, R.drawable.community_requests_outline_24, M02, chatFull2 != null ? Integer.toString(chatFull2.requests_pending) : ""));
                    String M03 = uo6.M0(2131751804, null);
                    TLRPC.ChatFull chatFull3 = os2Var.N;
                    arrayList2.add(yrc.d(v28.Z1, R.drawable.msg_user_remove, M03, chatFull3 != null ? Integer.toString(chatFull3.kicked_count) : ""));
                }
                arrayList2.add(yrc.G(5, cn.M(14.0f)));
                yrc c2 = yrc.c(v28.b2, R.drawable.msg_groups_create, uo6.M0(2131751841, null));
                c2.r = true;
                arrayList2.add(c2);
                TLRPC.ChatFull chatFull4 = os2Var.N;
                if (chatFull4 != null && (arrayList = chatFull4.linked_peers) != null) {
                    int size = arrayList.size();
                    while (i < size) {
                        TL_communities.CommunityPeer communityPeer = arrayList.get(i);
                        i++;
                        arrayList2.add(yrc.x(os2Var.getMessagesController().f2(im3.n(communityPeer.peer))));
                    }
                    break;
                }
                break;
        }
    }
}
