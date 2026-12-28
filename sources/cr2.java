// default package

import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class cr2 {
    public static SpannableStringBuilder a(xa7 xa7Var, String str, String str2, boolean z, boolean z2) {
        TLRPC.Message message = xa7Var.k;
        mbc mbcVar = (mbc) message.action;
        boolean z3 = fj3.n(message.peer_id) == fj3.n(message.from_id);
        boolean z4 = mbcVar.community_id == 0;
        if (z3) {
            if (z4) {
                return nm.X2(ki6.M0(z2 ? 2131751791 : z ? 2131751785 : 2131751779, null));
            }
            return nm.X2(ki6.a0(null, null, z2 ? 2131751793 : z ? 2131751787 : 2131751781, str));
        }
        if (xa7Var.a4()) {
            if (z4) {
                return nm.X2(ki6.M0(z2 ? 2131751789 : z ? 2131751783 : 2131751777, null));
            }
            return nm.X2(ki6.a0(null, null, z2 ? 2131751790 : z ? 2131751784 : 2131751778, str));
        }
        if (z4) {
            return nm.X2(ki6.a0(null, null, z2 ? 2131751792 : z ? 2131751786 : 2131751780, str2));
        }
        return nm.X2(ki6.a0(null, null, z2 ? 2131751794 : z ? 2131751788 : 2131751782, str2, str));
    }

    public static int b(int i, long j) {
        tub O0;
        long j2;
        qzc qzcVar;
        vub P0;
        ArrayList<mxb> arrayList;
        if (j > 0) {
            qzc b2 = gj7.w1(i).b2(Long.valueOf(j));
            if (b2 == null) {
                return 0;
            }
            j2 = b2.linked_community_id;
            qzcVar = b2;
            O0 = null;
        } else {
            O0 = gj7.w1(i).O0(Long.valueOf(-j));
            if (O0 == null) {
                return 0;
            }
            j2 = O0.linked_community_id;
            qzcVar = null;
        }
        if (j2 != 0 && (P0 = gj7.w1(i).P0(j2)) != null && (arrayList = P0.linked_peers) != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                mxb mxbVar = arrayList.get(i2);
                i2++;
                mxb mxbVar2 = mxbVar;
                if (fj3.n(mxbVar2.peer) == j) {
                    return c(O0, mxbVar2, qzcVar != null ? gj7.w1(i).U0(qzcVar.id) : null, qzcVar);
                }
            }
        }
        return 0;
    }

    public static int c(tub tubVar, mxb mxbVar, yxb yxbVar, qzc qzcVar) {
        if (qzcVar != null) {
            if (yxbVar == null) {
                return 2;
            }
        } else {
            if (tubVar == null) {
                return 0;
            }
            if (!pe2.j0(tubVar)) {
                if (pe2.t0(tubVar) || mxbVar.can_view_history) {
                    return 2;
                }
                return (!esg.a(mxbVar.flags, 1) || mxbVar.visible) ? 3 : 4;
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
        jr5 jr5Var;
        yv1 yv1Var;
        int i2;
        List list = null;
        if (nm.S1()) {
            jr5Var = null;
            yv1Var = null;
        } else {
            jr5Var = eVar.getParentLayout();
            if (jr5Var != null) {
                List fragmentStack = jr5Var.getFragmentStack();
                i2 = fragmentStack.size() - 2;
                while (true) {
                    if (i2 < 0) {
                        yv1Var = null;
                        i2 = -1;
                        break;
                    }
                    e eVar2 = (e) fragmentStack.get(i2);
                    if (eVar2 instanceof yv1) {
                        yv1Var = (yv1) eVar2;
                        if (yv1Var.a() == j) {
                            break;
                        }
                    }
                    i2--;
                }
                list = fragmentStack;
                boolean U = pe2.U(eVar.getCurrentAccount(), j);
                if (i2 != -1) {
                    if (!(eVar instanceof zm3)) {
                        eVar.finishFragment();
                    }
                    f(u41.Y(), i, U);
                    return;
                }
                for (int size = list.size() - 2; size > i2; size--) {
                    ((ActionBarLayout) jr5Var).c0((e) list.get(size), false);
                }
                eVar.finishFragment();
                nm.i3(new jq1(i, yv1Var, U), 250L);
                return;
            }
            yv1Var = null;
        }
        i2 = -1;
        boolean U2 = pe2.U(eVar.getCurrentAccount(), j);
        if (i2 != -1) {
        }
    }

    public static void e(ze[] zeVarArr, e eVar, int i, tub tubVar) {
        if (zeVarArr[0] != null) {
            return;
        }
        gj7 w1 = gj7.w1(i);
        e eVar2 = new e(zeVarArr, eVar, i, tubVar, (byte) 5);
        sqd sqdVar = new sqd();
        sqdVar.for_community_peer = true;
        int sendRequestTyped = w1.getConnectionsManager().sendRequestTyped(sqdVar, new lc((byte) 0), new jg2(w1, eVar2, (byte) 29));
        ConnectionsManager.getInstance(i).bindRequestToGuid(sendRequestTyped, eVar.getClassGuid());
        ze zeVar = new ze(3, null, eVar.getContext());
        zeVarArr[0] = zeVar;
        zeVar.r(500L);
        zeVarArr[0].setOnCancelListener(new uq2(i, sendRequestTyped, zeVarArr, (byte) 0));
    }

    public static void f(u41 u41Var, int i, boolean z) {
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
            M0 = ki6.M0(2131751866, null);
        } else if (i == 1) {
            M0 = ki6.M0(z ? 2131751865 : 2131751864, null);
        } else {
            M0 = ki6.M0(2131751863, null);
        }
        u41Var.G(i2, i3, M0).j();
    }
}
