// default package

import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class dr2 {
    public static SpannableStringBuilder a(dc7 dc7Var, String str, String str2, boolean z, boolean z2) {
        TLRPC.Message message = dc7Var.k;
        eec eecVar = (eec) message.action;
        boolean z3 = gj3.n(message.peer_id) == gj3.n(message.from_id);
        boolean z4 = eecVar.community_id == 0;
        if (z3) {
            if (z4) {
                return nm.X2(fj6.M0(z2 ? 2131751791 : z ? 2131751785 : 2131751779, null));
            }
            return nm.X2(fj6.a0(null, null, z2 ? 2131751793 : z ? 2131751787 : 2131751781, str));
        }
        if (dc7Var.b4()) {
            if (z4) {
                return nm.X2(fj6.M0(z2 ? 2131751789 : z ? 2131751783 : 2131751777, null));
            }
            return nm.X2(fj6.a0(null, null, z2 ? 2131751790 : z ? 2131751784 : 2131751778, str));
        }
        if (z4) {
            return nm.X2(fj6.a0(null, null, z2 ? 2131751792 : z ? 2131751786 : 2131751780, str2));
        }
        return nm.X2(fj6.a0(null, null, z2 ? 2131751794 : z ? 2131751788 : 2131751782, str2, str));
    }

    public static int b(int i, long j) {
        bxb O0;
        long j2;
        k2d k2dVar;
        dxb P0;
        ArrayList<uzb> arrayList;
        if (j > 0) {
            k2d b2 = mk7.w1(i).b2(Long.valueOf(j));
            if (b2 == null) {
                return 0;
            }
            j2 = b2.linked_community_id;
            k2dVar = b2;
            O0 = null;
        } else {
            O0 = mk7.w1(i).O0(Long.valueOf(-j));
            if (O0 == null) {
                return 0;
            }
            j2 = O0.linked_community_id;
            k2dVar = null;
        }
        if (j2 != 0 && (P0 = mk7.w1(i).P0(j2)) != null && (arrayList = P0.linked_peers) != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                uzb uzbVar = arrayList.get(i2);
                i2++;
                uzb uzbVar2 = uzbVar;
                if (gj3.n(uzbVar2.peer) == j) {
                    return c(O0, uzbVar2, k2dVar != null ? mk7.w1(i).U0(k2dVar.id) : null, k2dVar);
                }
            }
        }
        return 0;
    }

    public static int c(bxb bxbVar, uzb uzbVar, g0c g0cVar, k2d k2dVar) {
        if (k2dVar != null) {
            if (g0cVar == null) {
                return 2;
            }
        } else {
            if (bxbVar == null) {
                return 0;
            }
            if (!qe2.j0(bxbVar)) {
                if (qe2.t0(bxbVar) || uzbVar.can_view_history) {
                    return 2;
                }
                return (!uvg.a(uzbVar.flags, 1) || uzbVar.visible) ? 3 : 4;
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
        lr5 lr5Var;
        yv1 yv1Var;
        int i2;
        List list = null;
        if (nm.S1()) {
            lr5Var = null;
            yv1Var = null;
        } else {
            lr5Var = eVar.getParentLayout();
            if (lr5Var != null) {
                List fragmentStack = lr5Var.getFragmentStack();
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
                boolean U = qe2.U(eVar.getCurrentAccount(), j);
                if (i2 != -1) {
                    if (!(eVar instanceof an3)) {
                        eVar.finishFragment();
                    }
                    f(v41.Y(), i, U);
                    return;
                }
                for (int size = list.size() - 2; size > i2; size--) {
                    ((ActionBarLayout) lr5Var).c0((e) list.get(size), false);
                }
                eVar.finishFragment();
                nm.i3(new lq1(i, yv1Var, U), 250L);
                return;
            }
            yv1Var = null;
        }
        i2 = -1;
        boolean U2 = qe2.U(eVar.getCurrentAccount(), j);
        if (i2 != -1) {
        }
    }

    public static void e(ze[] zeVarArr, e eVar, int i, bxb bxbVar) {
        if (zeVarArr[0] != null) {
            return;
        }
        mk7 w1 = mk7.w1(i);
        e eVar2 = new e(zeVarArr, eVar, i, bxbVar, (byte) 5);
        ntd ntdVar = new ntd();
        ntdVar.for_community_peer = true;
        int sendRequestTyped = w1.getConnectionsManager().sendRequestTyped(ntdVar, new lc((byte) 0), new kg2(w1, eVar2, (byte) 29));
        ConnectionsManager.getInstance(i).bindRequestToGuid(sendRequestTyped, eVar.getClassGuid());
        ze zeVar = new ze(3, null, eVar.getContext());
        zeVarArr[0] = zeVar;
        zeVar.r(500L);
        zeVarArr[0].setOnCancelListener(new vq2(i, sendRequestTyped, zeVarArr, (byte) 0));
    }

    public static void f(v41 v41Var, int i, boolean z) {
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
            M0 = fj6.M0(2131751866, null);
        } else if (i == 1) {
            M0 = fj6.M0(z ? 2131751865 : 2131751864, null);
        } else {
            M0 = fj6.M0(2131751863, null);
        }
        v41Var.G(i2, i3, M0).j();
    }
}
