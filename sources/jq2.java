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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public abstract class jq2 {
    public static SpannableStringBuilder a(a87 a87Var, String str, String str2, boolean z, boolean z2) {
        TLRPC.Message message = a87Var.k;
        TLRPC.TL_messageActionChangeCommunity tL_messageActionChangeCommunity = (TLRPC.TL_messageActionChangeCommunity) message.action;
        boolean z3 = bh3.n(message.peer_id) == bh3.n(message.from_id);
        boolean z4 = tL_messageActionChangeCommunity.community_id == 0;
        if (z3) {
            if (z4) {
                return gl.T2(ve6.M0(z2 ? 2131751825 : z ? 2131751819 : 2131751813, null));
            }
            return gl.T2(ve6.a0(null, null, z2 ? 2131751827 : z ? 2131751821 : 2131751815, str));
        }
        if (a87Var.N3()) {
            if (z4) {
                return gl.T2(ve6.M0(z2 ? 2131751823 : z ? 2131751817 : 2131751811, null));
            }
            return gl.T2(ve6.a0(null, null, z2 ? 2131751824 : z ? 2131751818 : 2131751812, str));
        }
        if (z4) {
            return gl.T2(ve6.a0(null, null, z2 ? 2131751826 : z ? 2131751820 : 2131751814, str2));
        }
        return gl.T2(ve6.a0(null, null, z2 ? 2131751828 : z ? 2131751822 : 2131751816, str2, str));
    }

    public static int b(int i, long j) {
        TLRPC.Chat M0;
        long j2;
        TLRPC.User user;
        TLRPC.ChatFull N0;
        ArrayList<TL_communities.CommunityPeer> arrayList;
        if (j > 0) {
            TLRPC.User X1 = fg7.s1(i).X1(Long.valueOf(j));
            if (X1 == null) {
                return 0;
            }
            j2 = X1.linked_community_id;
            user = X1;
            M0 = null;
        } else {
            M0 = fg7.s1(i).M0(Long.valueOf(-j));
            if (M0 == null) {
                return 0;
            }
            j2 = M0.linked_community_id;
            user = null;
        }
        if (j2 != 0 && (N0 = fg7.s1(i).N0(j2)) != null && (arrayList = N0.linked_peers) != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                TL_communities.CommunityPeer communityPeer = arrayList.get(i2);
                i2++;
                TL_communities.CommunityPeer communityPeer2 = communityPeer;
                if (bh3.n(communityPeer2.peer) == j) {
                    return c(M0, user != null ? fg7.s1(i).S0(user.id) : null, user, communityPeer2);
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
            if (!ae2.j0(chat)) {
                if (ae2.t0(chat) || communityPeer.can_view_history) {
                    return 2;
                }
                return (!azd.a(communityPeer.flags, 1) || communityPeer.visible) ? 3 : 4;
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
        xn5 xn5Var;
        ov1 ov1Var;
        int i2;
        List list = null;
        if (gl.P1()) {
            xn5Var = null;
            ov1Var = null;
        } else {
            xn5Var = eVar.getParentLayout();
            if (xn5Var != null) {
                List fragmentStack = xn5Var.getFragmentStack();
                i2 = fragmentStack.size() - 2;
                while (true) {
                    if (i2 < 0) {
                        ov1Var = null;
                        i2 = -1;
                        break;
                    }
                    e eVar2 = (e) fragmentStack.get(i2);
                    if (eVar2 instanceof ov1) {
                        ov1Var = (ov1) eVar2;
                        if (ov1Var.a() == j) {
                            break;
                        }
                    }
                    i2--;
                }
                list = fragmentStack;
                boolean U = ae2.U(eVar.getCurrentAccount(), j);
                if (i2 != -1) {
                    if (!(eVar instanceof yk3)) {
                        eVar.finishFragment();
                    }
                    f(p31.Y(), i, U);
                    return;
                }
                for (int size = list.size() - 2; size > i2; size--) {
                    ((ActionBarLayout) xn5Var).c0((e) list.get(size), false);
                }
                eVar.finishFragment();
                gl.e3(new op1(i, ov1Var, U), 250L);
                return;
            }
            ov1Var = null;
        }
        i2 = -1;
        boolean U2 = ae2.U(eVar.getCurrentAccount(), j);
        if (i2 != -1) {
        }
    }

    public static void e(hd[] hdVarArr, e eVar, int i, TLRPC.Chat chat) {
        byte b = 0;
        if (hdVarArr[0] != null) {
            return;
        }
        fg7 s1 = fg7.s1(i);
        f fVar = new f((Object) hdVarArr, (Object) eVar, i, (Object) chat, (byte) 5);
        TLRPC.TL_channels_getAdminedPublicChannels tL_channels_getAdminedPublicChannels = new TLRPC.TL_channels_getAdminedPublicChannels();
        tL_channels_getAdminedPublicChannels.for_community_peer = true;
        int sendRequestTyped = s1.getConnectionsManager().sendRequestTyped(tL_channels_getAdminedPublicChannels, new hc((byte) 0), new tf2(s1, fVar, (byte) 28));
        ConnectionsManager.getInstance(i).bindRequestToGuid(sendRequestTyped, eVar.getClassGuid());
        hd hdVar = new hd(3, null, eVar.getContext());
        hdVarArr[0] = hdVar;
        hdVar.q(500L);
        hdVarArr[0].setOnCancelListener(new bq2(i, sendRequestTyped, hdVarArr, b));
    }

    public static void f(p31 p31Var, int i, boolean z) {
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
            M0 = ve6.M0(2131751900, null);
        } else if (i == 1) {
            M0 = ve6.M0(z ? 2131751899 : 2131751898, null);
        } else {
            M0 = ve6.M0(2131751897, null);
        }
        p31Var.G(i2, i3, M0).j();
    }
}
