// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class op2 implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sp2 b;

    public /* synthetic */ op2(sp2 sp2Var, byte b) {
        this.a = b;
        this.b = sp2Var;
    }

    @Override // fkc
    public final void a(Object obj, Object obj2) {
        ArrayList<TL_communities.CommunityPeer> arrayList;
        TLRPC.ChatPhoto chatPhoto;
        byte b = this.a;
        int i = 0;
        sp2 sp2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    h41.b0(sp2Var).g0(tL_error, false);
                    break;
                }
                break;
            default:
                ArrayList arrayList2 = (ArrayList) obj;
                arrayList2.add(yfc.l(yt7.V1, sp2Var.s));
                if (se2.y(1, sp2Var.J)) {
                    TLRPC.Chat chat = sp2Var.J;
                    yfc c = yfc.c(yt7.W1, R.drawable.outline_profile_photo, fg6.M0((chat == null || (chatPhoto = chat.photo) == null || (chatPhoto instanceof TLRPC.TL_chatPhotoEmpty)) ? 2131751809 : 2131751810, null));
                    c.r = true;
                    arrayList2.add(c);
                    arrayList2.add(yfc.F(2, ul.M(14.0f)));
                    arrayList2.add(yfc.u(0, fg6.M0(2131751832, null)));
                    arrayList2.add(yfc.j(7, sp2Var.r));
                    arrayList2.add(yfc.F(1, ul.M(14.0f)));
                }
                if (se2.w(2, sp2Var.J)) {
                    arrayList2.add(yfc.u(3, fg6.M0(2131751830, null)));
                    yfc z = yfc.z(yt7.f2, fg6.M0(2131751801, null), fg6.M0(2131751800, null));
                    z.M(sp2Var.n);
                    arrayList2.add(z);
                    yfc z2 = yfc.z(yt7.g2, fg6.M0(2131751799, null), fg6.M0(2131751798, null));
                    z2.M(!sp2Var.n);
                    arrayList2.add(z2);
                    arrayList2.add(yfc.F(4, ul.M(14.0f)));
                }
                if (se2.N(sp2Var.J)) {
                    String M0 = fg6.M0(2131751923, null);
                    TLRPC.ChatFull chatFull = sp2Var.K;
                    arrayList2.add(yfc.d(yt7.X1, R.drawable.msg_admins, M0, chatFull != null ? Integer.toString(chatFull.admins_count) : ""));
                    String M02 = fg6.M0(2131751853, null);
                    TLRPC.ChatFull chatFull2 = sp2Var.K;
                    arrayList2.add(yfc.d(yt7.Y1, R.drawable.community_requests_outline_24, M02, chatFull2 != null ? Integer.toString(chatFull2.requests_pending) : ""));
                    String M03 = fg6.M0(2131751839, null);
                    TLRPC.ChatFull chatFull3 = sp2Var.K;
                    arrayList2.add(yfc.d(yt7.Z1, R.drawable.msg_user_remove, M03, chatFull3 != null ? Integer.toString(chatFull3.kicked_count) : ""));
                }
                arrayList2.add(yfc.F(5, ul.M(14.0f)));
                yfc c2 = yfc.c(yt7.b2, R.drawable.msg_groups_create, fg6.M0(2131751876, null));
                c2.r = true;
                arrayList2.add(c2);
                TLRPC.ChatFull chatFull4 = sp2Var.K;
                if (chatFull4 != null && (arrayList = chatFull4.linked_peers) != null) {
                    int size = arrayList.size();
                    while (i < size) {
                        TL_communities.CommunityPeer communityPeer = arrayList.get(i);
                        i++;
                        arrayList2.add(yfc.x(sp2Var.getMessagesController().b2(ai3.n(communityPeer.peer))));
                    }
                    break;
                }
                break;
        }
    }
}
