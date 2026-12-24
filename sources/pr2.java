// default package

import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
import org.telegram.tlgen.TLMethod_channels_getAdminedPublicChannels;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public abstract class pr2 {
    public static SpannableStringBuilder a(fc7 fc7Var, String str, String str2, boolean z, boolean z2) {
        TLRPC.Message message = fc7Var.k;
        TLRPC.TL_messageActionChangeCommunity tL_messageActionChangeCommunity = (TLRPC.TL_messageActionChangeCommunity) message.action;
        boolean z3 = qi3.n(message.peer_id) == qi3.n(message.from_id);
        boolean z4 = tL_messageActionChangeCommunity.community_id == 0;
        if (z3) {
            if (z4) {
                return bm.W2(wi6.M0(z2 ? 2131751824 : z ? 2131751818 : 2131751812, null));
            }
            return bm.W2(wi6.a0(null, null, z2 ? 2131751826 : z ? 2131751820 : 2131751814, str));
        }
        if (fc7Var.X3()) {
            if (z4) {
                return bm.W2(wi6.M0(z2 ? 2131751822 : z ? 2131751816 : 2131751810, null));
            }
            return bm.W2(wi6.a0(null, null, z2 ? 2131751823 : z ? 2131751817 : 2131751811, str));
        }
        if (z4) {
            return bm.W2(wi6.a0(null, null, z2 ? 2131751825 : z ? 2131751819 : 2131751813, str2));
        }
        return bm.W2(wi6.a0(null, null, z2 ? 2131751827 : z ? 2131751821 : 2131751815, str2, str));
    }

    public static int b(int i, long j) {
        TLRPC.Chat M0;
        long j2;
        TLRPC.User user;
        TLRPC.ChatFull N0;
        ArrayList<TL_communities.CommunityPeer> arrayList;
        if (j > 0) {
            TLRPC.User Z1 = pk7.u1(i).Z1(Long.valueOf(j));
            if (Z1 == null) {
                return 0;
            }
            j2 = Z1.linked_community_id;
            user = Z1;
            M0 = null;
        } else {
            M0 = pk7.u1(i).M0(Long.valueOf(-j));
            if (M0 == null) {
                return 0;
            }
            j2 = M0.linked_community_id;
            user = null;
        }
        if (j2 != 0 && (N0 = pk7.u1(i).N0(j2)) != null && (arrayList = N0.linked_peers) != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                TL_communities.CommunityPeer communityPeer = arrayList.get(i2);
                i2++;
                TL_communities.CommunityPeer communityPeer2 = communityPeer;
                if (qi3.n(communityPeer2.peer) == j) {
                    return c(M0, user != null ? pk7.u1(i).S0(user.id) : null, user, communityPeer2);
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
            if (!bf2.j0(chat)) {
                if (bf2.t0(chat) || communityPeer.can_view_history) {
                    return 2;
                }
                return (!q7e.a(communityPeer.flags, 1) || communityPeer.visible) ? 3 : 4;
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
        tr5 tr5Var;
        zv1 zv1Var;
        int i2;
        List list = null;
        if (bm.S1()) {
            tr5Var = null;
            zv1Var = null;
        } else {
            tr5Var = eVar.getParentLayout();
            if (tr5Var != null) {
                List fragmentStack = tr5Var.getFragmentStack();
                i2 = fragmentStack.size() - 2;
                while (true) {
                    if (i2 < 0) {
                        zv1Var = null;
                        i2 = -1;
                        break;
                    }
                    e eVar2 = (e) fragmentStack.get(i2);
                    if (eVar2 instanceof zv1) {
                        zv1Var = (zv1) eVar2;
                        if (zv1Var.a() == j) {
                            break;
                        }
                    }
                    i2--;
                }
                list = fragmentStack;
                boolean U = bf2.U(eVar.getCurrentAccount(), j);
                if (i2 != -1) {
                    if (!(eVar instanceof om3)) {
                        eVar.finishFragment();
                    }
                    f(j41.Y(), i, U);
                    return;
                }
                for (int size = list.size() - 2; size > i2; size--) {
                    ((ActionBarLayout) tr5Var).b0((e) list.get(size), false);
                }
                eVar.finishFragment();
                bm.h3(new dq1(i, zv1Var, U), 250L);
                return;
            }
            zv1Var = null;
        }
        i2 = -1;
        boolean U2 = bf2.U(eVar.getCurrentAccount(), j);
        if (i2 != -1) {
        }
    }

    public static void e(de[] deVarArr, e eVar, int i, TLRPC.Chat chat) {
        byte b = 0;
        if (deVarArr[0] != null) {
            return;
        }
        pk7 u1 = pk7.u1(i);
        f fVar = new f((Object) deVarArr, (Object) eVar, i, (Object) chat, (byte) 5);
        TLMethod_channels_getAdminedPublicChannels tLMethod_channels_getAdminedPublicChannels = new TLMethod_channels_getAdminedPublicChannels();
        tLMethod_channels_getAdminedPublicChannels.for_community_peer = true;
        int sendRequestTyped = u1.getConnectionsManager().sendRequestTyped(tLMethod_channels_getAdminedPublicChannels, new tc((byte) 0), new xg2(u1, fVar, (byte) 27));
        ConnectionsManager.getInstance(i).bindRequestToGuid(sendRequestTyped, eVar.getClassGuid());
        de deVar = new de(3, null, eVar.getContext());
        deVarArr[0] = deVar;
        deVar.r(500L);
        deVarArr[0].setOnCancelListener(new hr2(i, sendRequestTyped, deVarArr, b));
    }

    public static void f(j41 j41Var, int i, boolean z) {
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
            M0 = wi6.M0(2131751899, null);
        } else if (i == 1) {
            M0 = wi6.M0(z ? 2131751898 : 2131751897, null);
        } else {
            M0 = wi6.M0(2131751896, null);
        }
        j41Var.G(i2, i3, M0).j();
    }
}
