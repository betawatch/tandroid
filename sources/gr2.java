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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public abstract class gr2 {
    public static SpannableStringBuilder a(pa7 pa7Var, String str, String str2, boolean z, boolean z2) {
        TLRPC.Message message = pa7Var.k;
        TLRPC.TL_messageActionChangeCommunity tL_messageActionChangeCommunity = (TLRPC.TL_messageActionChangeCommunity) message.action;
        boolean z3 = gi3.n(message.peer_id) == gi3.n(message.from_id);
        boolean z4 = tL_messageActionChangeCommunity.community_id == 0;
        if (z3) {
            if (z4) {
                return bm.V2(kh6.M0(z2 ? 2131751826 : z ? 2131751820 : 2131751814, null));
            }
            return bm.V2(kh6.a0(null, null, z2 ? 2131751828 : z ? 2131751822 : 2131751816, str));
        }
        if (pa7Var.O3()) {
            if (z4) {
                return bm.V2(kh6.M0(z2 ? 2131751824 : z ? 2131751818 : 2131751812, null));
            }
            return bm.V2(kh6.a0(null, null, z2 ? 2131751825 : z ? 2131751819 : 2131751813, str));
        }
        if (z4) {
            return bm.V2(kh6.a0(null, null, z2 ? 2131751827 : z ? 2131751821 : 2131751815, str2));
        }
        return bm.V2(kh6.a0(null, null, z2 ? 2131751829 : z ? 2131751823 : 2131751817, str2, str));
    }

    public static int b(int i, long j) {
        TLRPC.Chat M0;
        long j2;
        TLRPC.User user;
        TLRPC.ChatFull N0;
        ArrayList<TL_communities.CommunityPeer> arrayList;
        if (j > 0) {
            TLRPC.User X1 = xi7.s1(i).X1(Long.valueOf(j));
            if (X1 == null) {
                return 0;
            }
            j2 = X1.linked_community_id;
            user = X1;
            M0 = null;
        } else {
            M0 = xi7.s1(i).M0(Long.valueOf(-j));
            if (M0 == null) {
                return 0;
            }
            j2 = M0.linked_community_id;
            user = null;
        }
        if (j2 != 0 && (N0 = xi7.s1(i).N0(j2)) != null && (arrayList = N0.linked_peers) != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                TL_communities.CommunityPeer communityPeer = arrayList.get(i2);
                i2++;
                TL_communities.CommunityPeer communityPeer2 = communityPeer;
                if (gi3.n(communityPeer2.peer) == j) {
                    return c(M0, user != null ? xi7.s1(i).S0(user.id) : null, user, communityPeer2);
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
            if (!we2.j0(chat)) {
                if (we2.t0(chat) || communityPeer.can_view_history) {
                    return 2;
                }
                return (!o2e.a(communityPeer.flags, 1) || communityPeer.visible) ? 3 : 4;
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
        jq5 jq5Var;
        kw1 kw1Var;
        int i2;
        List list = null;
        if (bm.R1()) {
            jq5Var = null;
            kw1Var = null;
        } else {
            jq5Var = eVar.getParentLayout();
            if (jq5Var != null) {
                List fragmentStack = jq5Var.getFragmentStack();
                i2 = fragmentStack.size() - 2;
                while (true) {
                    if (i2 < 0) {
                        kw1Var = null;
                        i2 = -1;
                        break;
                    }
                    e eVar2 = (e) fragmentStack.get(i2);
                    if (eVar2 instanceof kw1) {
                        kw1Var = (kw1) eVar2;
                        if (kw1Var.a() == j) {
                            break;
                        }
                    }
                    i2--;
                }
                list = fragmentStack;
                boolean U = we2.U(eVar.getCurrentAccount(), j);
                if (i2 != -1) {
                    if (!(eVar instanceof bm3)) {
                        eVar.finishFragment();
                    }
                    f(m41.Y(), i, U);
                    return;
                }
                for (int size = list.size() - 2; size > i2; size--) {
                    ((ActionBarLayout) jq5Var).c0((e) list.get(size), false);
                }
                eVar.finishFragment();
                bm.g3(new kq1(i, kw1Var, U), 250L);
                return;
            }
            kw1Var = null;
        }
        i2 = -1;
        boolean U2 = we2.U(eVar.getCurrentAccount(), j);
        if (i2 != -1) {
        }
    }

    public static void e(de[] deVarArr, e eVar, int i, TLRPC.Chat chat) {
        byte b = 0;
        if (deVarArr[0] != null) {
            return;
        }
        xi7 s1 = xi7.s1(i);
        f fVar = new f((Object) deVarArr, (Object) eVar, i, (Object) chat, (byte) 5);
        TLRPC.TL_channels_getAdminedPublicChannels tL_channels_getAdminedPublicChannels = new TLRPC.TL_channels_getAdminedPublicChannels();
        tL_channels_getAdminedPublicChannels.for_community_peer = true;
        int sendRequestTyped = s1.getConnectionsManager().sendRequestTyped(tL_channels_getAdminedPublicChannels, new tc((byte) 0), new pg2(s1, fVar, (byte) 28));
        ConnectionsManager.getInstance(i).bindRequestToGuid(sendRequestTyped, eVar.getClassGuid());
        de deVar = new de(3, null, eVar.getContext());
        deVarArr[0] = deVar;
        deVar.r(500L);
        deVarArr[0].setOnCancelListener(new yq2(i, sendRequestTyped, deVarArr, b));
    }

    public static void f(m41 m41Var, int i, boolean z) {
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
            M0 = kh6.M0(2131751901, null);
        } else if (i == 1) {
            M0 = kh6.M0(z ? 2131751900 : 2131751899, null);
        } else {
            M0 = kh6.M0(2131751898, null);
        }
        m41Var.G(i2, i3, M0).j();
    }
}
