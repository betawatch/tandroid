// default package

import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cmc implements vf9, xf9 {
    public final /* synthetic */ dmc a;

    public /* synthetic */ cmc(dmc dmcVar) {
        this.a = dmcVar;
    }

    @Override // vf9
    public final void g(float f, float f2, int i, View view) {
        long j;
        dmc dmcVar = this.a;
        ms0 ms0Var = dmcVar.U1;
        ap7 ap7Var = dmcVar.Q1;
        HashSet hashSet = dmcVar.X1;
        if (view instanceof avb) {
            nc5 nc5Var = dmcVar.n2;
            if (nc5Var != null) {
                nc5Var.run();
                dmcVar.dismiss();
                return;
            }
            return;
        }
        if (view instanceof fca) {
            fca fcaVar = (fca) view;
            TLRPC.User user = fcaVar.getUser();
            TLRPC.Chat chat = fcaVar.getChat();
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
                vmc vmcVar = dmcVar.p2;
                if (vmcVar != null) {
                    yi2 yi2Var = dmcVar.T1;
                    if (yi2Var != null && yi2Var.a.q) {
                        z = true;
                    }
                    vmcVar.a(Boolean.valueOf(z), hashSet);
                    dmcVar.p2 = null;
                }
                dmcVar.dismiss();
                return;
            }
            boolean z2 = !hashSet.isEmpty();
            if (hashSet.contains(Long.valueOf(j))) {
                hashSet.remove(Long.valueOf(j));
            } else {
                hashSet.add(Long.valueOf(j));
                dmcVar.d2.put(Long.valueOf(j), user);
            }
            if (hashSet.size() == dmcVar.W0() + 1) {
                hashSet.remove(Long.valueOf(j));
                dmcVar.Y0();
                return;
            }
            boolean isEmpty = hashSet.isEmpty();
            boolean z3 = !isEmpty;
            if (z2 != z3) {
                ms0Var.setVisibility(0);
                ms0Var.animate().alpha(!isEmpty ? 1.0f : 0.0f).translationY(isEmpty ? bm.M(12.0f) : 0.0f).setInterpolator(f73.h).setDuration(320L).withEndAction(isEmpty ? new xlc(dmcVar, b) : null).start();
                oba obaVar = dmcVar.f2;
                boolean z4 = !z3;
                if (obaVar.E != z4) {
                    obaVar.E = z4;
                    bm.e0(obaVar.f, new mba(z4));
                }
            }
            dmcVar.T0();
            ap7Var.b(true, hashSet, new xlc(dmcVar, (byte) 2), null);
            dmcVar.b1(true, true);
            dmcVar.U0();
        }
    }

    @Override // vf9
    public final boolean z(View view) {
        return false;
    }

    public /* synthetic */ cmc(dmc dmcVar, r83 r83Var, int i) {
        this.a = dmcVar;
    }

    @Override // xf9
    public final void e() {
    }

    @Override // xf9
    public final void h(float f) {
    }

    @Override // vf9
    public final void l(View view, float f, float f2) {
    }

    @Override // xf9
    public final boolean g(float f, float f2, int i, View view) {
        dmc dmcVar = this.a;
        ms0 ms0Var = dmcVar.U1;
        HashSet hashSet = dmcVar.X1;
        if (!(view instanceof fca)) {
            return false;
        }
        fca fcaVar = (fca) view;
        TLRPC.User user = fcaVar.getUser();
        long j = user != null ? user.id : -fcaVar.getChat().id;
        boolean z = !hashSet.isEmpty();
        if (hashSet.contains(Long.valueOf(j))) {
            hashSet.remove(Long.valueOf(j));
        } else {
            hashSet.add(Long.valueOf(j));
            dmcVar.d2.put(Long.valueOf(j), user);
        }
        if (hashSet.size() == dmcVar.W0() + 1) {
            hashSet.remove(Long.valueOf(j));
            dmcVar.Y0();
            return true;
        }
        boolean isEmpty = hashSet.isEmpty();
        boolean z2 = !isEmpty;
        if (z != z2) {
            ms0Var.setVisibility(0);
            ms0Var.animate().alpha(!isEmpty ? 1.0f : 0.0f).translationY(isEmpty ? bm.M(12.0f) : 0.0f).setInterpolator(f73.h).setDuration(320L).withEndAction(isEmpty ? new xlc(dmcVar, (byte) 6) : null).start();
            oba obaVar = dmcVar.f2;
            boolean z3 = !z2;
            if (obaVar.E != z3) {
                obaVar.E = z3;
                bm.e0(obaVar.f, new mba(z3));
            }
        }
        dmcVar.T0();
        dmcVar.Q1.b(true, hashSet, new xlc(dmcVar, (byte) 8), null);
        dmcVar.b1(true, true);
        dmcVar.U0();
        return true;
    }
}
