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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class mq2 {
    public static SpannableStringBuilder a(s67 s67Var, String str, String str2, boolean z, boolean z2) {
        TLRPC.Message message = s67Var.k;
        TLRPC.TL_messageActionChangeCommunity tL_messageActionChangeCommunity = (TLRPC.TL_messageActionChangeCommunity) message.action;
        boolean z3 = fh3.n(message.peer_id) == fh3.n(message.from_id);
        boolean z4 = tL_messageActionChangeCommunity.community_id == 0;
        if (z3) {
            if (z4) {
                return hm.S2(nd6.M0(z2 ? 2131751801 : z ? 2131751795 : 2131751789, null));
            }
            return hm.S2(nd6.a0(null, null, z2 ? 2131751803 : z ? 2131751797 : 2131751791, str));
        }
        if (s67Var.N3()) {
            if (z4) {
                return hm.S2(nd6.M0(z2 ? 2131751799 : z ? 2131751793 : 2131751787, null));
            }
            return hm.S2(nd6.a0(null, null, z2 ? 2131751800 : z ? 2131751794 : 2131751788, str));
        }
        if (z4) {
            return hm.S2(nd6.a0(null, null, z2 ? 2131751802 : z ? 2131751796 : 2131751790, str2));
        }
        return hm.S2(nd6.a0(null, null, z2 ? 2131751804 : z ? 2131751798 : 2131751792, str2, str));
    }

    public static int b(int i, long j) {
        TLRPC.Chat N0;
        long j2;
        TLRPC.User user;
        TLRPC.ChatFull O0;
        ArrayList<TL_communities.CommunityPeer> arrayList;
        if (j > 0) {
            TLRPC.User Y1 = ye7.t1(i).Y1(Long.valueOf(j));
            if (Y1 == null) {
                return 0;
            }
            j2 = Y1.linked_community_id;
            user = Y1;
            N0 = null;
        } else {
            N0 = ye7.t1(i).N0(Long.valueOf(-j));
            if (N0 == null) {
                return 0;
            }
            j2 = N0.linked_community_id;
            user = null;
        }
        if (j2 != 0 && (O0 = ye7.t1(i).O0(j2)) != null && (arrayList = O0.linked_peers) != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                TL_communities.CommunityPeer communityPeer = arrayList.get(i2);
                i2++;
                TL_communities.CommunityPeer communityPeer2 = communityPeer;
                if (fh3.n(communityPeer2.peer) == j) {
                    return c(N0, user != null ? ye7.t1(i).T0(user.id) : null, user, communityPeer2);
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
            if (!de2.j0(chat)) {
                if (de2.t0(chat) || communityPeer.can_view_history) {
                    return 2;
                }
                return (!nwd.a(communityPeer.flags, 1) || communityPeer.visible) ? 3 : 4;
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
        qm5 qm5Var;
        zv1 zv1Var;
        int i2;
        List list = null;
        if (hm.O1()) {
            qm5Var = null;
            zv1Var = null;
        } else {
            qm5Var = eVar.getParentLayout();
            if (qm5Var != null) {
                List fragmentStack = qm5Var.getFragmentStack();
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
                boolean U = de2.U(eVar.getCurrentAccount(), j);
                if (i2 != -1) {
                    if (!(eVar instanceof bl3)) {
                        eVar.finishFragment();
                    }
                    f(d41.Y(), i, U);
                    return;
                }
                for (int size = list.size() - 2; size > i2; size--) {
                    ((ActionBarLayout) qm5Var).c0((e) list.get(size), false);
                }
                eVar.finishFragment();
                hm.d3(new aq1(i, zv1Var, U), 250L);
                return;
            }
            zv1Var = null;
        }
        i2 = -1;
        boolean U2 = de2.U(eVar.getCurrentAccount(), j);
        if (i2 != -1) {
        }
    }

    public static void e(ie[] ieVarArr, e eVar, int i, TLRPC.Chat chat) {
        byte b = 0;
        if (ieVarArr[0] != null) {
            return;
        }
        ye7 t1 = ye7.t1(i);
        f fVar = new f((Object) ieVarArr, (Object) eVar, i, (Object) chat, (byte) 5);
        TLRPC.TL_channels_getAdminedPublicChannels tL_channels_getAdminedPublicChannels = new TLRPC.TL_channels_getAdminedPublicChannels();
        tL_channels_getAdminedPublicChannels.for_community_peer = true;
        int sendRequestTyped = t1.getConnectionsManager().sendRequestTyped(tL_channels_getAdminedPublicChannels, new lc((byte) 0), new yb7(t1, fVar, b));
        ConnectionsManager.getInstance(i).bindRequestToGuid(sendRequestTyped, eVar.getClassGuid());
        ie ieVar = new ie(3, null, eVar.getContext());
        ieVarArr[0] = ieVar;
        ieVar.q(500L);
        ieVarArr[0].setOnCancelListener(new eq2(i, sendRequestTyped, ieVarArr, b));
    }

    public static void f(d41 d41Var, int i, boolean z) {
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
            M0 = nd6.M0(2131751876, null);
        } else if (i == 1) {
            M0 = nd6.M0(z ? 2131751875 : 2131751874, null);
        } else {
            M0 = nd6.M0(2131751873, null);
        }
        d41Var.G(i2, i3, M0).j();
    }
}
