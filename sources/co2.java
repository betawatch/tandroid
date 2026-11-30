// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class co2 implements zec {
    public final /* synthetic */ byte a;
    public final /* synthetic */ go2 b;

    public /* synthetic */ co2(go2 go2Var, byte b) {
        this.a = b;
        this.b = go2Var;
    }

    @Override // zec
    public final void a(Object obj, Object obj2) {
        ArrayList<TL_communities.CommunityPeer> arrayList;
        TLRPC.ChatPhoto chatPhoto;
        byte b = this.a;
        int i = 0;
        go2 go2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    e31.b0(go2Var).g0(tL_error, false);
                    break;
                }
                break;
            default:
                ArrayList arrayList2 = (ArrayList) obj;
                arrayList2.add(tac.l(ep7.V1, go2Var.s));
                if (fd2.y(1, go2Var.J)) {
                    TLRPC.Chat chat = go2Var.J;
                    tac c = tac.c(ep7.W1, R.drawable.outline_profile_photo, sc6.M0((chat == null || (chatPhoto = chat.photo) == null || (chatPhoto instanceof TLRPC.TL_chatPhotoEmpty)) ? 2131751808 : 2131751809, null));
                    c.r = true;
                    arrayList2.add(c);
                    arrayList2.add(tac.E(2, gl.M(14.0f)));
                    arrayList2.add(tac.t(0, sc6.M0(2131751831, null)));
                    arrayList2.add(tac.j(7, go2Var.r));
                    arrayList2.add(tac.E(1, gl.M(14.0f)));
                }
                if (fd2.w(2, go2Var.J)) {
                    arrayList2.add(tac.t(3, sc6.M0(2131751829, null)));
                    tac y = tac.y(ep7.f2, sc6.M0(2131751800, null), sc6.M0(2131751799, null));
                    y.L(go2Var.n);
                    arrayList2.add(y);
                    tac y2 = tac.y(ep7.g2, sc6.M0(2131751798, null), sc6.M0(2131751797, null));
                    y2.L(!go2Var.n);
                    arrayList2.add(y2);
                    arrayList2.add(tac.E(4, gl.M(14.0f)));
                }
                if (fd2.N(go2Var.J)) {
                    String M0 = sc6.M0(2131751922, null);
                    TLRPC.ChatFull chatFull = go2Var.K;
                    arrayList2.add(tac.d(ep7.X1, R.drawable.msg_admins, M0, chatFull != null ? Integer.toString(chatFull.admins_count) : ""));
                    String M02 = sc6.M0(2131751852, null);
                    TLRPC.ChatFull chatFull2 = go2Var.K;
                    arrayList2.add(tac.d(ep7.Y1, R.drawable.community_requests_outline_24, M02, chatFull2 != null ? Integer.toString(chatFull2.requests_pending) : ""));
                    String M03 = sc6.M0(2131751838, null);
                    TLRPC.ChatFull chatFull3 = go2Var.K;
                    arrayList2.add(tac.d(ep7.Z1, R.drawable.msg_user_remove, M03, chatFull3 != null ? Integer.toString(chatFull3.kicked_count) : ""));
                }
                arrayList2.add(tac.E(5, gl.M(14.0f)));
                tac c2 = tac.c(ep7.b2, R.drawable.msg_groups_create, sc6.M0(2131751875, null));
                c2.r = true;
                arrayList2.add(c2);
                TLRPC.ChatFull chatFull4 = go2Var.K;
                if (chatFull4 != null && (arrayList = chatFull4.linked_peers) != null) {
                    int size = arrayList.size();
                    while (i < size) {
                        TL_communities.CommunityPeer communityPeer = arrayList.get(i);
                        i++;
                        arrayList2.add(tac.w(go2Var.getMessagesController().b2(fg3.n(communityPeer.peer))));
                    }
                    break;
                }
                break;
        }
    }
}
