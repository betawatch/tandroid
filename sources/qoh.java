// default package

import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class qoh {
    public static SpannableStringBuilder a(z77 z77Var, String str, String str2, boolean z, boolean z2) {
        fac facVar = z77Var.k;
        mac macVar = (mac) facVar.action;
        boolean z3 = nth.n(facVar.peer_id) == nth.n(facVar.from_id);
        boolean z4 = macVar.community_id == 0;
        if (z3) {
            if (z4) {
                return pm.X2(rf6.M0(z2 ? 2131751791 : z ? 2131751785 : 2131751779, null));
            }
            return pm.X2(rf6.a0(null, null, z2 ? 2131751793 : z ? 2131751787 : 2131751781, str));
        }
        if (z77Var.b4()) {
            if (z4) {
                return pm.X2(rf6.M0(z2 ? 2131751789 : z ? 2131751783 : 2131751777, null));
            }
            return pm.X2(rf6.a0(null, null, z2 ? 2131751790 : z ? 2131751784 : 2131751778, str));
        }
        if (z4) {
            return pm.X2(rf6.a0(null, null, z2 ? 2131751792 : z ? 2131751786 : 2131751780, str2));
        }
        return pm.X2(rf6.a0(null, null, z2 ? 2131751794 : z ? 2131751788 : 2131751782, str2, str));
    }

    public static int b(int i, long j) {
        iqb O0;
        long j2;
        s8d s8dVar;
        lqb P0;
        ArrayList<eub> arrayList;
        if (j > 0) {
            s8d b2 = gg7.w1(i).b2(Long.valueOf(j));
            if (b2 == null) {
                return 0;
            }
            j2 = b2.linked_community_id;
            s8dVar = b2;
            O0 = null;
        } else {
            O0 = gg7.w1(i).O0(Long.valueOf(-j));
            if (O0 == null) {
                return 0;
            }
            j2 = O0.linked_community_id;
            s8dVar = null;
        }
        if (j2 != 0 && (P0 = gg7.w1(i).P0(j2)) != null && (arrayList = P0.linked_peers) != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                eub eubVar = arrayList.get(i2);
                i2++;
                eub eubVar2 = eubVar;
                if (nth.n(eubVar2.peer) == j) {
                    return c(O0, eubVar2, s8dVar != null ? gg7.w1(i).U0(s8dVar.id) : null, s8dVar);
                }
            }
        }
        return 0;
    }

    public static int c(iqb iqbVar, eub eubVar, qub qubVar, s8d s8dVar) {
        if (s8dVar != null) {
            if (qubVar == null) {
                return 2;
            }
        } else {
            if (iqbVar == null) {
                return 0;
            }
            if (!gd2.j0(iqbVar)) {
                if (gd2.t0(iqbVar) || eubVar.can_view_history) {
                    return 2;
                }
                return (!o3h.a(eubVar.flags, 1) || eubVar.visible) ? 3 : 4;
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
        fo5 fo5Var;
        wu1 wu1Var;
        int i2;
        List list = null;
        if (pm.S1()) {
            fo5Var = null;
            wu1Var = null;
        } else {
            fo5Var = eVar.getParentLayout();
            if (fo5Var != null) {
                List fragmentStack = fo5Var.getFragmentStack();
                i2 = fragmentStack.size() - 2;
                while (true) {
                    if (i2 < 0) {
                        wu1Var = null;
                        i2 = -1;
                        break;
                    }
                    e eVar2 = (e) fragmentStack.get(i2);
                    if (eVar2 instanceof wu1) {
                        wu1Var = (wu1) eVar2;
                        if (wu1Var.a() == j) {
                            break;
                        }
                    }
                    i2--;
                }
                list = fragmentStack;
                boolean U = gd2.U(eVar.getCurrentAccount(), j);
                if (i2 != -1) {
                    if (!(eVar instanceof jl3)) {
                        eVar.finishFragment();
                    }
                    f(j41.Y(), i, U);
                    return;
                }
                for (int size = list.size() - 2; size > i2; size--) {
                    ((ActionBarLayout) fo5Var).c0((e) list.get(size), false);
                }
                eVar.finishFragment();
                pm.i3(new sp1(i, wu1Var, U), 250L);
                return;
            }
            wu1Var = null;
        }
        i2 = -1;
        boolean U2 = gd2.U(eVar.getCurrentAccount(), j);
        if (i2 != -1) {
        }
    }

    public static void e(bf[] bfVarArr, e eVar, int i, iqb iqbVar) {
        if (bfVarArr[0] != null) {
            return;
        }
        gg7 w1 = gg7.w1(i);
        e eVar2 = new e(bfVarArr, eVar, i, iqbVar, (byte) 5);
        p2e p2eVar = new p2e();
        p2eVar.for_community_peer = true;
        int sendRequestTyped = w1.getConnectionsManager().sendRequestTyped(p2eVar, new mc((byte) 0), new ye2(w1, eVar2, (byte) 29));
        ConnectionsManager.getInstance(i).bindRequestToGuid(sendRequestTyped, eVar.getClassGuid());
        bf bfVar = new bf(3, null, eVar.getContext());
        bfVarArr[0] = bfVar;
        bfVar.r(500L);
        bfVarArr[0].setOnCancelListener(new gp2(i, sendRequestTyped, bfVarArr, (byte) 0));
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
            M0 = rf6.M0(2131751866, null);
        } else if (i == 1) {
            M0 = rf6.M0(z ? 2131751865 : 2131751864, null);
        } else {
            M0 = rf6.M0(2131751863, null);
        }
        j41Var.G(i2, i3, M0).j();
    }
}
