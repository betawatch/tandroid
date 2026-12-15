// default package

import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qlc implements pf9, rf9 {
    public final /* synthetic */ rlc a;

    public /* synthetic */ qlc(rlc rlcVar) {
        this.a = rlcVar;
    }

    @Override // pf9
    public final void g(float f, float f2, int i, View view) {
        long j;
        rlc rlcVar = this.a;
        ms0 ms0Var = rlcVar.U1;
        uo7 uo7Var = rlcVar.Q1;
        HashSet hashSet = rlcVar.X1;
        if (view instanceof pub) {
            ic5 ic5Var = rlcVar.n2;
            if (ic5Var != null) {
                ic5Var.run();
                rlcVar.dismiss();
                return;
            }
            return;
        }
        if (view instanceof zba) {
            zba zbaVar = (zba) view;
            TLRPC.User user = zbaVar.getUser();
            TLRPC.Chat chat = zbaVar.getChat();
            if (user != null) {
                j = user.id;
            } else if (chat == null) {
                return;
            } else {
                j = -chat.id;
            }
            boolean z = false;
            byte b = 1;
            if (hashSet.isEmpty()) {
                hashSet.add(Long.valueOf(j));
                jmc jmcVar = rlcVar.p2;
                if (jmcVar != null) {
                    yi2 yi2Var = rlcVar.T1;
                    if (yi2Var != null && yi2Var.a.q) {
                        z = true;
                    }
                    jmcVar.a(Boolean.valueOf(z), hashSet);
                    rlcVar.p2 = null;
                }
                rlcVar.dismiss();
                return;
            }
            boolean z2 = !hashSet.isEmpty();
            if (hashSet.contains(Long.valueOf(j))) {
                hashSet.remove(Long.valueOf(j));
            } else {
                hashSet.add(Long.valueOf(j));
                rlcVar.d2.put(Long.valueOf(j), user);
            }
            if (hashSet.size() == rlcVar.W0() + 1) {
                hashSet.remove(Long.valueOf(j));
                rlcVar.Y0();
                return;
            }
            boolean isEmpty = hashSet.isEmpty();
            boolean z3 = !isEmpty;
            if (z2 != z3) {
                ms0Var.setVisibility(0);
                ms0Var.animate().alpha(!isEmpty ? 1.0f : 0.0f).translationY(isEmpty ? bm.M(12.0f) : 0.0f).setInterpolator(f73.h).setDuration(320L).withEndAction(isEmpty ? new llc(rlcVar, b) : null).start();
                iba ibaVar = rlcVar.f2;
                boolean z4 = !z3;
                if (ibaVar.E != z4) {
                    ibaVar.E = z4;
                    bm.e0(ibaVar.f, new gba(z4));
                }
            }
            rlcVar.T0();
            uo7Var.b(true, hashSet, new llc(rlcVar, (byte) 2), null);
            rlcVar.b1(true, true);
            rlcVar.U0();
        }
    }

    @Override // pf9
    public final boolean z(View view) {
        return false;
    }

    public /* synthetic */ qlc(rlc rlcVar, r83 r83Var, int i) {
        this.a = rlcVar;
    }

    @Override // rf9
    public final void e() {
    }

    @Override // rf9
    public final void h(float f) {
    }

    @Override // pf9
    public final void l(View view, float f, float f2) {
    }

    @Override // rf9
    public final boolean g(float f, float f2, int i, View view) {
        rlc rlcVar = this.a;
        ms0 ms0Var = rlcVar.U1;
        HashSet hashSet = rlcVar.X1;
        if (!(view instanceof zba)) {
            return false;
        }
        zba zbaVar = (zba) view;
        TLRPC.User user = zbaVar.getUser();
        long j = user != null ? user.id : -zbaVar.getChat().id;
        boolean z = !hashSet.isEmpty();
        if (hashSet.contains(Long.valueOf(j))) {
            hashSet.remove(Long.valueOf(j));
        } else {
            hashSet.add(Long.valueOf(j));
            rlcVar.d2.put(Long.valueOf(j), user);
        }
        if (hashSet.size() == rlcVar.W0() + 1) {
            hashSet.remove(Long.valueOf(j));
            rlcVar.Y0();
            return true;
        }
        boolean isEmpty = hashSet.isEmpty();
        boolean z2 = !isEmpty;
        if (z != z2) {
            ms0Var.setVisibility(0);
            ms0Var.animate().alpha(!isEmpty ? 1.0f : 0.0f).translationY(isEmpty ? bm.M(12.0f) : 0.0f).setInterpolator(f73.h).setDuration(320L).withEndAction(isEmpty ? new llc(rlcVar, (byte) 6) : null).start();
            iba ibaVar = rlcVar.f2;
            boolean z3 = !z2;
            if (ibaVar.E != z3) {
                ibaVar.E = z3;
                bm.e0(ibaVar.f, new gba(z3));
            }
        }
        rlcVar.T0();
        rlcVar.Q1.b(true, hashSet, new llc(rlcVar, (byte) 8), null);
        rlcVar.b1(true, true);
        rlcVar.U0();
        return true;
    }
}
