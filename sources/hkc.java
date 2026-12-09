// default package

import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hkc implements we9, ye9 {
    public final /* synthetic */ ikc a;

    public /* synthetic */ hkc(ikc ikcVar) {
        this.a = ikcVar;
    }

    @Override // we9
    public final void c(float f, float f2, int i, View view) {
        long j;
        ikc ikcVar = this.a;
        ls0 ls0Var = ikcVar.U1;
        lo7 lo7Var = ikcVar.Q1;
        HashSet hashSet = ikcVar.X1;
        if (view instanceof gtb) {
            lb5 lb5Var = ikcVar.n2;
            if (lb5Var != null) {
                lb5Var.run();
                ikcVar.dismiss();
                return;
            }
            return;
        }
        if (view instanceof cba) {
            cba cbaVar = (cba) view;
            TLRPC.User user = cbaVar.getUser();
            TLRPC.Chat chat = cbaVar.getChat();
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
                zkc zkcVar = ikcVar.p2;
                if (zkcVar != null) {
                    mi2 mi2Var = ikcVar.T1;
                    if (mi2Var != null && mi2Var.a.q) {
                        z = true;
                    }
                    zkcVar.a(Boolean.valueOf(z), hashSet);
                    ikcVar.p2 = null;
                }
                ikcVar.dismiss();
                return;
            }
            boolean z2 = !hashSet.isEmpty();
            if (hashSet.contains(Long.valueOf(j))) {
                hashSet.remove(Long.valueOf(j));
            } else {
                hashSet.add(Long.valueOf(j));
                ikcVar.d2.put(Long.valueOf(j), user);
            }
            if (hashSet.size() == ikcVar.W0() + 1) {
                hashSet.remove(Long.valueOf(j));
                ikcVar.Y0();
                return;
            }
            boolean isEmpty = hashSet.isEmpty();
            boolean z3 = !isEmpty;
            if (z2 != z3) {
                ls0Var.setVisibility(0);
                ls0Var.animate().alpha(!isEmpty ? 1.0f : 0.0f).translationY(isEmpty ? bm.M(12.0f) : 0.0f).setInterpolator(t63.h).setDuration(320L).withEndAction(isEmpty ? new ckc(ikcVar, b) : null).start();
                laa laaVar = ikcVar.f2;
                boolean z4 = !z3;
                if (laaVar.E != z4) {
                    laaVar.E = z4;
                    bm.e0(laaVar.f, new jaa(z4));
                }
            }
            ikcVar.T0();
            lo7Var.b(true, hashSet, new ckc(ikcVar, (byte) 2), null);
            ikcVar.b1(true, true);
            ikcVar.U0();
        }
    }

    @Override // we9
    public final boolean p0(View view) {
        return false;
    }

    public /* synthetic */ hkc(ikc ikcVar, f83 f83Var, int i) {
        this.a = ikcVar;
    }

    @Override // ye9
    public final void j() {
    }

    @Override // ye9
    public final void o(float f) {
    }

    @Override // we9
    public final void Q(View view, float f, float f2) {
    }

    @Override // ye9
    public final boolean c(float f, float f2, int i, View view) {
        ikc ikcVar = this.a;
        ls0 ls0Var = ikcVar.U1;
        HashSet hashSet = ikcVar.X1;
        if (!(view instanceof cba)) {
            return false;
        }
        cba cbaVar = (cba) view;
        TLRPC.User user = cbaVar.getUser();
        long j = user != null ? user.id : -cbaVar.getChat().id;
        boolean z = !hashSet.isEmpty();
        if (hashSet.contains(Long.valueOf(j))) {
            hashSet.remove(Long.valueOf(j));
        } else {
            hashSet.add(Long.valueOf(j));
            ikcVar.d2.put(Long.valueOf(j), user);
        }
        if (hashSet.size() == ikcVar.W0() + 1) {
            hashSet.remove(Long.valueOf(j));
            ikcVar.Y0();
            return true;
        }
        boolean isEmpty = hashSet.isEmpty();
        boolean z2 = !isEmpty;
        if (z != z2) {
            ls0Var.setVisibility(0);
            ls0Var.animate().alpha(!isEmpty ? 1.0f : 0.0f).translationY(isEmpty ? bm.M(12.0f) : 0.0f).setInterpolator(t63.h).setDuration(320L).withEndAction(isEmpty ? new ckc(ikcVar, (byte) 6) : null).start();
            laa laaVar = ikcVar.f2;
            boolean z3 = !z2;
            if (laaVar.E != z3) {
                laaVar.E = z3;
                bm.e0(laaVar.f, new jaa(z3));
            }
        }
        ikcVar.T0();
        ikcVar.Q1.b(true, hashSet, new ckc(ikcVar, (byte) 8), null);
        ikcVar.b1(true, true);
        ikcVar.U0();
        return true;
    }
}
