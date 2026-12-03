// default package

import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class shc implements bc9, dc9 {
    public final /* synthetic */ thc a;

    public /* synthetic */ shc(thc thcVar) {
        this.a = thcVar;
    }

    @Override // bc9
    public final boolean f0(View view) {
        return false;
    }

    @Override // bc9
    public final void h(float f, float f2, int i, View view) {
        long j;
        thc thcVar = this.a;
        bs0 bs0Var = thcVar.U1;
        om7 om7Var = thcVar.Q1;
        HashSet hashSet = thcVar.X1;
        if (view instanceof qqb) {
            s95 s95Var = thcVar.n2;
            if (s95Var != null) {
                s95Var.run();
                thcVar.dismiss();
                return;
            }
            return;
        }
        if (view instanceof p8a) {
            p8a p8aVar = (p8a) view;
            TLRPC.User user = p8aVar.getUser();
            TLRPC.Chat chat = p8aVar.getChat();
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
                jic jicVar = thcVar.p2;
                if (jicVar != null) {
                    ei2 ei2Var = thcVar.T1;
                    if (ei2Var != null && ei2Var.a.q) {
                        z = true;
                    }
                    jicVar.a(Boolean.valueOf(z), hashSet);
                    thcVar.p2 = null;
                }
                thcVar.dismiss();
                return;
            }
            boolean z2 = !hashSet.isEmpty();
            if (hashSet.contains(Long.valueOf(j))) {
                hashSet.remove(Long.valueOf(j));
            } else {
                hashSet.add(Long.valueOf(j));
                thcVar.d2.put(Long.valueOf(j), user);
            }
            if (hashSet.size() == thcVar.W0() + 1) {
                hashSet.remove(Long.valueOf(j));
                thcVar.Y0();
                return;
            }
            boolean isEmpty = hashSet.isEmpty();
            boolean z3 = !isEmpty;
            if (z2 != z3) {
                bs0Var.setVisibility(0);
                bs0Var.animate().alpha(!isEmpty ? 1.0f : 0.0f).translationY(isEmpty ? pl.M(12.0f) : 0.0f).setInterpolator(k63.h).setDuration(320L).withEndAction(isEmpty ? new nhc(thcVar, b) : null).start();
                y7a y7aVar = thcVar.f2;
                boolean z4 = !z3;
                if (y7aVar.E != z4) {
                    y7aVar.E = z4;
                    pl.e0(y7aVar.f, new w7a(z4));
                }
            }
            thcVar.T0();
            om7Var.b(true, hashSet, new nhc(thcVar, (byte) 2), null);
            thcVar.b1(true, true);
            thcVar.U0();
        }
    }

    public /* synthetic */ shc(thc thcVar, w73 w73Var, int i) {
        this.a = thcVar;
    }

    @Override // dc9
    public final void g() {
    }

    @Override // dc9
    public final void l(float f) {
    }

    @Override // bc9
    public final void J(View view, float f, float f2) {
    }

    @Override // dc9
    public final boolean h(float f, float f2, int i, View view) {
        thc thcVar = this.a;
        bs0 bs0Var = thcVar.U1;
        HashSet hashSet = thcVar.X1;
        if (!(view instanceof p8a)) {
            return false;
        }
        p8a p8aVar = (p8a) view;
        TLRPC.User user = p8aVar.getUser();
        long j = user != null ? user.id : -p8aVar.getChat().id;
        boolean z = !hashSet.isEmpty();
        if (hashSet.contains(Long.valueOf(j))) {
            hashSet.remove(Long.valueOf(j));
        } else {
            hashSet.add(Long.valueOf(j));
            thcVar.d2.put(Long.valueOf(j), user);
        }
        if (hashSet.size() == thcVar.W0() + 1) {
            hashSet.remove(Long.valueOf(j));
            thcVar.Y0();
            return true;
        }
        boolean isEmpty = hashSet.isEmpty();
        boolean z2 = !isEmpty;
        if (z != z2) {
            bs0Var.setVisibility(0);
            bs0Var.animate().alpha(!isEmpty ? 1.0f : 0.0f).translationY(isEmpty ? pl.M(12.0f) : 0.0f).setInterpolator(k63.h).setDuration(320L).withEndAction(isEmpty ? new nhc(thcVar, (byte) 6) : null).start();
            y7a y7aVar = thcVar.f2;
            boolean z3 = !z2;
            if (y7aVar.E != z3) {
                y7aVar.E = z3;
                pl.e0(y7aVar.f, new w7a(z3));
            }
        }
        thcVar.T0();
        thcVar.Q1.b(true, hashSet, new nhc(thcVar, (byte) 8), null);
        thcVar.b1(true, true);
        thcVar.U0();
        return true;
    }
}
