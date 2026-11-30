// default package

import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class qp2 {
    public static SpannableStringBuilder a(a77 a77Var, String str, String str2, boolean z, boolean z2) {
        TLRPC.Message message = a77Var.k;
        TLRPC.TL_messageActionChangeCommunity tL_messageActionChangeCommunity = (TLRPC.TL_messageActionChangeCommunity) message.action;
        boolean z3 = ig3.n(message.peer_id) == ig3.n(message.from_id);
        boolean z4 = tL_messageActionChangeCommunity.community_id == 0;
        if (z3) {
            if (z4) {
                return hl.T2(xd6.M0(z2 ? 2131751825 : z ? 2131751819 : 2131751813, null));
            }
            return hl.T2(xd6.a0(null, null, z2 ? 2131751827 : z ? 2131751821 : 2131751815, str));
        }
        if (a77Var.N3()) {
            if (z4) {
                return hl.T2(xd6.M0(z2 ? 2131751823 : z ? 2131751817 : 2131751811, null));
            }
            return hl.T2(xd6.a0(null, null, z2 ? 2131751824 : z ? 2131751818 : 2131751812, str));
        }
        if (z4) {
            return hl.T2(xd6.a0(null, null, z2 ? 2131751826 : z ? 2131751820 : 2131751814, str2));
        }
        return hl.T2(xd6.a0(null, null, z2 ? 2131751828 : z ? 2131751822 : 2131751816, str2, str));
    }

    public static int b(int i, long j) {
        TLRPC.Chat M0;
        long j2;
        TLRPC.User user;
        TLRPC.ChatFull N0;
        ArrayList<TL_communities.CommunityPeer> arrayList;
        if (j > 0) {
            TLRPC.User X1 = ef7.s1(i).X1(Long.valueOf(j));
            if (X1 == null) {
                return 0;
            }
            j2 = X1.linked_community_id;
            user = X1;
            M0 = null;
        } else {
            M0 = ef7.s1(i).M0(Long.valueOf(-j));
            if (M0 == null) {
                return 0;
            }
            j2 = M0.linked_community_id;
            user = null;
        }
        if (j2 != 0 && (N0 = ef7.s1(i).N0(j2)) != null && (arrayList = N0.linked_peers) != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                TL_communities.CommunityPeer communityPeer = arrayList.get(i2);
                i2++;
                TL_communities.CommunityPeer communityPeer2 = communityPeer;
                if (ig3.n(communityPeer2.peer) == j) {
                    return c(M0, user != null ? ef7.s1(i).S0(user.id) : null, user, communityPeer2);
                }
            }
        }
        return 0;
    }

    public static int c(TLRPC.Chat chat, TLRPC.Dialog dialog, TLRPC.User user, TL_communities.CommunityPeer communityPeer) {
        if (user != null) {
            if (dialog == null) {
                return 2;
            }
        } else {
            if (chat == null) {
                return 0;
            }
            if (!gd2.j0(chat)) {
                if (gd2.t0(chat) || communityPeer.can_view_history) {
                    return 2;
                }
                return (!uxd.a(communityPeer.flags, 1) || communityPeer.visible) ? 3 : 4;
            }
        }
        return 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void d(int i, long j, e eVar) {
        zm5 zm5Var;
        cv1 cv1Var;
        int i2;
        List list = null;
        if (hl.P1()) {
            zm5Var = null;
            cv1Var = null;
        } else {
            zm5Var = eVar.getParentLayout();
            if (zm5Var != null) {
                List fragmentStack = zm5Var.getFragmentStack();
                i2 = fragmentStack.size() - 2;
                while (true) {
                    if (i2 < 0) {
                        cv1Var = null;
                        i2 = -1;
                        break;
                    }
                    e eVar2 = (e) fragmentStack.get(i2);
                    if (eVar2 instanceof cv1) {
                        cv1Var = (cv1) eVar2;
                        if (cv1Var.a() == j) {
                            break;
                        }
                    }
                    i2--;
                }
                list = fragmentStack;
                boolean U = gd2.U(eVar.getCurrentAccount(), j);
                if (i2 != -1) {
                    if (!(eVar instanceof gk3)) {
                        eVar.finishFragment();
                    }
                    f(e31.Y(), i, U);
                    return;
                }
                for (int size = list.size() - 2; size > i2; size--) {
                    ((ActionBarLayout) zm5Var).c0((e) list.get(size), false);
                }
                eVar.finishFragment();
                hl.e3(new cp1(i, cv1Var, U), 250L);
                return;
            }
            cv1Var = null;
        }
        i2 = -1;
        boolean U2 = gd2.U(eVar.getCurrentAccount(), j);
        if (i2 != -1) {
        }
    }

    public static void e(id[] idVarArr, e eVar, int i, TLRPC.Chat chat) {
        byte b = 0;
        if (idVarArr[0] != null) {
            return;
        }
        ef7 s1 = ef7.s1(i);
        f fVar = new f((Object) idVarArr, (Object) eVar, i, (Object) chat, (byte) 5);
        TLRPC.TL_channels_getAdminedPublicChannels tL_channels_getAdminedPublicChannels = new TLRPC.TL_channels_getAdminedPublicChannels();
        tL_channels_getAdminedPublicChannels.for_community_peer = true;
        int sendRequestTyped = s1.getConnectionsManager().sendRequestTyped(tL_channels_getAdminedPublicChannels, new ic((byte) 0), new af2(s1, fVar, (byte) 28));
        ConnectionsManager.getInstance(i).bindRequestToGuid(sendRequestTyped, eVar.getClassGuid());
        id idVar = new id(3, null, eVar.getContext());
        idVarArr[0] = idVar;
        idVar.q(500L);
        idVarArr[0].setOnCancelListener(new ip2(i, sendRequestTyped, idVarArr, b));
    }

    public static void f(e31 e31Var, int i, boolean z) {
        int i2;
        int i3;
        String M0;
        if (i == 2) {
            i2 = R.raw.timer_toast;
            i3 = 24;
        } else {
            i2 = R.raw.contact_check;
            i3 = 36;
        }
        if (i == 0) {
            M0 = xd6.M0(2131751900, null);
        } else if (i == 1) {
            M0 = xd6.M0(z ? 2131751899 : 2131751898, null);
        } else {
            M0 = xd6.M0(2131751897, null);
        }
        e31Var.G(i2, i3, M0).j();
    }
}
