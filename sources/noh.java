// default package

import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class noh {
    public static SpannableStringBuilder a(n57 n57Var, String str, String str2, boolean z, boolean z2) {
        a9c a9cVar = n57Var.k;
        h9c h9cVar = (h9c) a9cVar.action;
        boolean z3 = pth.n(a9cVar.peer_id) == pth.n(a9cVar.from_id);
        boolean z4 = h9cVar.community_id == 0;
        if (z3) {
            if (z4) {
                return pm.X2(md6.M0(z2 ? 2131751791 : z ? 2131751785 : 2131751779, null));
            }
            return pm.X2(md6.a0(null, null, z2 ? 2131751793 : z ? 2131751787 : 2131751781, str));
        }
        if (n57Var.b4()) {
            if (z4) {
                return pm.X2(md6.M0(z2 ? 2131751789 : z ? 2131751783 : 2131751777, null));
            }
            return pm.X2(md6.a0(null, null, z2 ? 2131751790 : z ? 2131751784 : 2131751778, str));
        }
        if (z4) {
            return pm.X2(md6.a0(null, null, z2 ? 2131751792 : z ? 2131751786 : 2131751780, str2));
        }
        return pm.X2(md6.a0(null, null, z2 ? 2131751794 : z ? 2131751788 : 2131751782, str2, str));
    }

    public static int b(int i, long j) {
        jlb O0;
        long j2;
        w8d w8dVar;
        nlb P0;
        ArrayList<kpb> arrayList;
        if (j > 0) {
            w8d b2 = rd7.w1(i).b2(Long.valueOf(j));
            if (b2 == null) {
                return 0;
            }
            j2 = b2.linked_community_id;
            w8dVar = b2;
            O0 = null;
        } else {
            O0 = rd7.w1(i).O0(Long.valueOf(-j));
            if (O0 == null) {
                return 0;
            }
            j2 = O0.linked_community_id;
            w8dVar = null;
        }
        if (j2 != 0 && (P0 = rd7.w1(i).P0(j2)) != null && (arrayList = P0.linked_peers) != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                kpb kpbVar = arrayList.get(i2);
                i2++;
                kpb kpbVar2 = kpbVar;
                if (pth.n(kpbVar2.peer) == j) {
                    return c(O0, kpbVar2, w8dVar != null ? rd7.w1(i).U0(w8dVar.id) : null, w8dVar);
                }
            }
        }
        return 0;
    }

    public static int c(jlb jlbVar, kpb kpbVar, krb krbVar, w8d w8dVar) {
        if (w8dVar != null) {
            if (krbVar == null) {
                return 2;
            }
        } else {
            if (jlbVar == null) {
                return 0;
            }
            if (!lc2.j0(jlbVar)) {
                if (lc2.t0(jlbVar) || kpbVar.can_view_history) {
                    return 2;
                }
                return (!h3h.a(kpbVar.flags, 1) || kpbVar.visible) ? 3 : 4;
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
        hm5 hm5Var;
        ku1 ku1Var;
        int i2;
        List list = null;
        if (pm.S1()) {
            hm5Var = null;
            ku1Var = null;
        } else {
            hm5Var = eVar.getParentLayout();
            if (hm5Var != null) {
                List fragmentStack = hm5Var.getFragmentStack();
                i2 = fragmentStack.size() - 2;
                while (true) {
                    if (i2 < 0) {
                        ku1Var = null;
                        i2 = -1;
                        break;
                    }
                    e eVar2 = (e) fragmentStack.get(i2);
                    if (eVar2 instanceof ku1) {
                        ku1Var = (ku1) eVar2;
                        if (ku1Var.a() == j) {
                            break;
                        }
                    }
                    i2--;
                }
                list = fragmentStack;
                boolean U = lc2.U(eVar.getCurrentAccount(), j);
                if (i2 != -1) {
                    if (!(eVar instanceof dk3)) {
                        eVar.finishFragment();
                    }
                    f(d41.Y(), i, U);
                    return;
                }
                for (int size = list.size() - 2; size > i2; size--) {
                    ((ActionBarLayout) hm5Var).c0((e) list.get(size), false);
                }
                eVar.finishFragment();
                pm.i3(new lp1(i, ku1Var, U), 250L);
                return;
            }
            ku1Var = null;
        }
        i2 = -1;
        boolean U2 = lc2.U(eVar.getCurrentAccount(), j);
        if (i2 != -1) {
        }
    }

    public static void e(bf[] bfVarArr, e eVar, int i, jlb jlbVar) {
        if (bfVarArr[0] != null) {
            return;
        }
        rd7 w1 = rd7.w1(i);
        e eVar2 = new e(bfVarArr, eVar, i, jlbVar, (byte) 5);
        u2e u2eVar = new u2e();
        u2eVar.for_community_peer = true;
        int sendRequestTyped = w1.getConnectionsManager().sendRequestTyped(u2eVar, new mc((byte) 0), new de2(w1, eVar2, (byte) 29));
        ConnectionsManager.getInstance(i).bindRequestToGuid(sendRequestTyped, eVar.getClassGuid());
        bf bfVar = new bf(3, null, eVar.getContext());
        bfVarArr[0] = bfVar;
        bfVar.r(500L);
        bfVarArr[0].setOnCancelListener(new ko2(i, sendRequestTyped, bfVarArr, (byte) 0));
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
            M0 = md6.M0(2131751866, null);
        } else if (i == 1) {
            M0 = md6.M0(z ? 2131751865 : 2131751864, null);
        } else {
            M0 = md6.M0(2131751863, null);
        }
        d41Var.G(i2, i3, M0).j();
    }
}
