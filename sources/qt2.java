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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class qt2 {
    public static SpannableStringBuilder a(hh7 hh7Var, String str, String str2, boolean z, boolean z2) {
        TLRPC.Message message = hh7Var.k;
        TLRPC.TL_messageActionChangeCommunity tL_messageActionChangeCommunity = (TLRPC.TL_messageActionChangeCommunity) message.action;
        boolean z3 = cm3.n(message.peer_id) == cm3.n(message.from_id);
        boolean z4 = tL_messageActionChangeCommunity.community_id == 0;
        if (z3) {
            if (z4) {
                return an.X2(oo6.M0(z2 ? 2131751791 : z ? 2131751785 : 2131751779, null));
            }
            return an.X2(oo6.a0(null, null, z2 ? 2131751793 : z ? 2131751787 : 2131751781, str));
        }
        if (hh7Var.Z3()) {
            if (z4) {
                return an.X2(oo6.M0(z2 ? 2131751789 : z ? 2131751783 : 2131751777, null));
            }
            return an.X2(oo6.a0(null, null, z2 ? 2131751790 : z ? 2131751784 : 2131751778, str));
        }
        if (z4) {
            return an.X2(oo6.a0(null, null, z2 ? 2131751792 : z ? 2131751786 : 2131751780, str2));
        }
        return an.X2(oo6.a0(null, null, z2 ? 2131751794 : z ? 2131751788 : 2131751782, str2, str));
    }

    public static int b(int i, long j) {
        TLRPC.Chat O0;
        long j2;
        TLRPC.User user;
        TLRPC.ChatFull P0;
        ArrayList<TL_communities.CommunityPeer> arrayList;
        if (j > 0) {
            TLRPC.User b2 = wp7.w1(i).b2(Long.valueOf(j));
            if (b2 == null) {
                return 0;
            }
            j2 = b2.linked_community_id;
            user = b2;
            O0 = null;
        } else {
            O0 = wp7.w1(i).O0(Long.valueOf(-j));
            if (O0 == null) {
                return 0;
            }
            j2 = O0.linked_community_id;
            user = null;
        }
        if (j2 != 0 && (P0 = wp7.w1(i).P0(j2)) != null && (arrayList = P0.linked_peers) != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                TL_communities.CommunityPeer communityPeer = arrayList.get(i2);
                i2++;
                TL_communities.CommunityPeer communityPeer2 = communityPeer;
                if (cm3.n(communityPeer2.peer) == j) {
                    return c(O0, user != null ? wp7.w1(i).U0(user.id) : null, user, communityPeer2);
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
            if (!xg2.j0(chat)) {
                if (xg2.t0(chat) || communityPeer.can_view_history) {
                    return 2;
                }
                return (!wzf.a(communityPeer.flags, 1) || communityPeer.visible) ? 3 : 4;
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
        ww5 ww5Var;
        qx1 qx1Var;
        int i2;
        List list = null;
        if (an.S1()) {
            ww5Var = null;
            qx1Var = null;
        } else {
            ww5Var = eVar.getParentLayout();
            if (ww5Var != null) {
                List fragmentStack = ww5Var.getFragmentStack();
                i2 = fragmentStack.size() - 2;
                while (true) {
                    if (i2 < 0) {
                        qx1Var = null;
                        i2 = -1;
                        break;
                    }
                    e eVar2 = (e) fragmentStack.get(i2);
                    if (eVar2 instanceof qx1) {
                        qx1Var = (qx1) eVar2;
                        if (qx1Var.a() == j) {
                            break;
                        }
                    }
                    i2--;
                }
                list = fragmentStack;
                boolean U = xg2.U(eVar.getCurrentAccount(), j);
                if (i2 != -1) {
                    if (!(eVar instanceof yp3)) {
                        eVar.finishFragment();
                    }
                    f(w51.Y(), i, U);
                    return;
                }
                for (int size = list.size() - 2; size > i2; size--) {
                    ((ActionBarLayout) ww5Var).c0((e) list.get(size), false);
                }
                eVar.finishFragment();
                an.i3(new tr1(i, qx1Var, U), 250L);
                return;
            }
            qx1Var = null;
        }
        i2 = -1;
        boolean U2 = xg2.U(eVar.getCurrentAccount(), j);
        if (i2 != -1) {
        }
    }

    public static void e(df[] dfVarArr, e eVar, int i, TLRPC.Chat chat) {
        byte b = 0;
        if (dfVarArr[0] != null) {
            return;
        }
        wp7 w1 = wp7.w1(i);
        e eVar2 = new e((Object) dfVarArr, (Object) eVar, i, (Object) chat, (byte) 5);
        hxc hxcVar = new hxc();
        hxcVar.for_community_peer = true;
        int sendRequestTyped = w1.getConnectionsManager().sendRequestTyped(hxcVar, new oc((byte) 0), new ui2(w1, eVar2, (byte) 29));
        ConnectionsManager.getInstance(i).bindRequestToGuid(sendRequestTyped, eVar.getClassGuid());
        df dfVar = new df(3, null, eVar.getContext());
        dfVarArr[0] = dfVar;
        dfVar.r(500L);
        dfVarArr[0].setOnCancelListener(new it2(i, sendRequestTyped, dfVarArr, b));
    }

    public static void f(w51 w51Var, int i, boolean z) {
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
            M0 = oo6.M0(2131751866, null);
        } else if (i == 1) {
            M0 = oo6.M0(z ? 2131751865 : 2131751864, null);
        } else {
            M0 = oo6.M0(2131751863, null);
        }
        w51Var.G(i2, i3, M0).j();
    }
}
