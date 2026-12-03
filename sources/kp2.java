// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kp2 implements jic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ op2 b;

    public /* synthetic */ kp2(op2 op2Var, byte b) {
        this.a = b;
        this.b = op2Var;
    }

    @Override // jic
    public final void a(Object obj, Object obj2) {
        ArrayList<TL_communities.CommunityPeer> arrayList;
        TLRPC.ChatPhoto chatPhoto;
        byte b = this.a;
        int i = 0;
        op2 op2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    c41.b0(op2Var).g0(tL_error, false);
                    break;
                }
                break;
            default:
                ArrayList arrayList2 = (ArrayList) obj;
                arrayList2.add(cec.l(es7.V1, op2Var.s));
                if (oe2.y(1, op2Var.J)) {
                    TLRPC.Chat chat = op2Var.J;
                    cec c = cec.c(es7.W1, R.drawable.outline_profile_photo, qf6.M0((chat == null || (chatPhoto = chat.photo) == null || (chatPhoto instanceof TLRPC.TL_chatPhotoEmpty)) ? 2131751808 : 2131751809, null));
                    c.r = true;
                    arrayList2.add(c);
                    arrayList2.add(cec.F(2, pl.M(14.0f)));
                    arrayList2.add(cec.u(0, qf6.M0(2131751831, null)));
                    arrayList2.add(cec.j(7, op2Var.r));
                    arrayList2.add(cec.F(1, pl.M(14.0f)));
                }
                if (oe2.w(2, op2Var.J)) {
                    arrayList2.add(cec.u(3, qf6.M0(2131751829, null)));
                    cec z = cec.z(es7.f2, qf6.M0(2131751800, null), qf6.M0(2131751799, null));
                    z.M(op2Var.n);
                    arrayList2.add(z);
                    cec z2 = cec.z(es7.g2, qf6.M0(2131751798, null), qf6.M0(2131751797, null));
                    z2.M(!op2Var.n);
                    arrayList2.add(z2);
                    arrayList2.add(cec.F(4, pl.M(14.0f)));
                }
                if (oe2.N(op2Var.J)) {
                    String M0 = qf6.M0(2131751922, null);
                    TLRPC.ChatFull chatFull = op2Var.K;
                    arrayList2.add(cec.d(es7.X1, R.drawable.msg_admins, M0, chatFull != null ? Integer.toString(chatFull.admins_count) : ""));
                    String M02 = qf6.M0(2131751852, null);
                    TLRPC.ChatFull chatFull2 = op2Var.K;
                    arrayList2.add(cec.d(es7.Y1, R.drawable.community_requests_outline_24, M02, chatFull2 != null ? Integer.toString(chatFull2.requests_pending) : ""));
                    String M03 = qf6.M0(2131751838, null);
                    TLRPC.ChatFull chatFull3 = op2Var.K;
                    arrayList2.add(cec.d(es7.Z1, R.drawable.msg_user_remove, M03, chatFull3 != null ? Integer.toString(chatFull3.kicked_count) : ""));
                }
                arrayList2.add(cec.F(5, pl.M(14.0f)));
                cec c2 = cec.c(es7.b2, R.drawable.msg_groups_create, qf6.M0(2131751875, null));
                c2.r = true;
                arrayList2.add(c2);
                TLRPC.ChatFull chatFull4 = op2Var.K;
                if (chatFull4 != null && (arrayList = chatFull4.linked_peers) != null) {
                    int size = arrayList.size();
                    while (i < size) {
                        TL_communities.CommunityPeer communityPeer = arrayList.get(i);
                        i++;
                        arrayList2.add(cec.x(op2Var.getMessagesController().b2(vh3.n(communityPeer.peer))));
                    }
                    break;
                }
                break;
        }
    }
}
