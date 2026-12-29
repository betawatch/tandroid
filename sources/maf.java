// default package

import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class maf implements rg9, tg9 {
    public final /* synthetic */ naf a;

    public /* synthetic */ maf(naf nafVar) {
        this.a = nafVar;
    }

    @Override // rg9
    public final void e(float f, float f2, int i, View view) {
        long j;
        naf nafVar = this.a;
        ys0 ys0Var = nafVar.X1;
        eq7 eq7Var = nafVar.T1;
        HashSet hashSet = nafVar.a2;
        if (view instanceof pie) {
            ce5 ce5Var = nafVar.q2;
            if (ce5Var != null) {
                ce5Var.run();
                nafVar.dismiss();
                return;
            }
            return;
        }
        if (view instanceof bda) {
            bda bdaVar = (bda) view;
            k2d user = bdaVar.getUser();
            bxb chat = bdaVar.getChat();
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
                nbf nbfVar = nafVar.s2;
                if (nbfVar != null) {
                    ki2 ki2Var = nafVar.W1;
                    if (ki2Var != null && ki2Var.a.q) {
                        z = true;
                    }
                    nbfVar.a(Boolean.valueOf(z), hashSet);
                    nafVar.s2 = null;
                }
                nafVar.dismiss();
                return;
            }
            boolean z2 = !hashSet.isEmpty();
            if (hashSet.contains(Long.valueOf(j))) {
                hashSet.remove(Long.valueOf(j));
            } else {
                hashSet.add(Long.valueOf(j));
                nafVar.g2.put(Long.valueOf(j), user);
            }
            if (hashSet.size() == nafVar.X0() + 1) {
                hashSet.remove(Long.valueOf(j));
                nafVar.Z0();
                return;
            }
            boolean isEmpty = hashSet.isEmpty();
            boolean z3 = !isEmpty;
            if (z2 != z3) {
                ys0Var.setVisibility(0);
                ys0Var.animate().alpha(!isEmpty ? 1.0f : 0.0f).translationY(isEmpty ? nm.M(12.0f) : 0.0f).setInterpolator(i63.h).setDuration(320L).withEndAction(isEmpty ? new gaf(nafVar, b) : null).start();
                jca jcaVar = nafVar.i2;
                boolean z4 = !z3;
                if (jcaVar.H != z4) {
                    jcaVar.H = z4;
                    nm.e0(jcaVar.f, new hca(z4));
                }
            }
            nafVar.U0();
            eq7Var.b(true, hashSet, new gaf(nafVar, (byte) 2), null);
            nafVar.c1(true, true);
            nafVar.V0();
        }
    }

    @Override // rg9
    public final boolean z(View view) {
        return false;
    }

    public /* synthetic */ maf(naf nafVar, x73 x73Var, int i) {
        this.a = nafVar;
    }

    @Override // tg9
    public final void j() {
    }

    @Override // tg9
    public final void p(float f) {
    }

    @Override // rg9
    public final void r(View view, float f, float f2) {
    }

    @Override // tg9
    public final boolean e(float f, float f2, int i, View view) {
        naf nafVar = this.a;
        ys0 ys0Var = nafVar.X1;
        HashSet hashSet = nafVar.a2;
        if (!(view instanceof bda)) {
            return false;
        }
        bda bdaVar = (bda) view;
        k2d user = bdaVar.getUser();
        long j = user != null ? user.id : -bdaVar.getChat().id;
        boolean z = !hashSet.isEmpty();
        if (hashSet.contains(Long.valueOf(j))) {
            hashSet.remove(Long.valueOf(j));
        } else {
            hashSet.add(Long.valueOf(j));
            nafVar.g2.put(Long.valueOf(j), user);
        }
        if (hashSet.size() == nafVar.X0() + 1) {
            hashSet.remove(Long.valueOf(j));
            nafVar.Z0();
            return true;
        }
        boolean isEmpty = hashSet.isEmpty();
        boolean z2 = !isEmpty;
        if (z != z2) {
            ys0Var.setVisibility(0);
            ys0Var.animate().alpha(!isEmpty ? 1.0f : 0.0f).translationY(isEmpty ? nm.M(12.0f) : 0.0f).setInterpolator(i63.h).setDuration(320L).withEndAction(isEmpty ? new gaf(nafVar, (byte) 6) : null).start();
            jca jcaVar = nafVar.i2;
            boolean z3 = !z2;
            if (jcaVar.H != z3) {
                jcaVar.H = z3;
                nm.e0(jcaVar.f, new hca(z3));
            }
        }
        nafVar.U0();
        nafVar.T1.b(true, hashSet, new gaf(nafVar, (byte) 8), null);
        nafVar.c1(true, true);
        nafVar.V0();
        return true;
    }
}
