// default package

import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class oif implements p79, r79 {
    public final /* synthetic */ pif a;

    public /* synthetic */ oif(pif pifVar) {
        this.a = pifVar;
    }

    @Override // p79
    public final boolean H(View view) {
        return false;
    }

    @Override // p79
    public final void g(float f, float f2, int i, View view) {
        long j;
        pif pifVar = this.a;
        ls0 ls0Var = pifVar.X1;
        jj7 jj7Var = pifVar.T1;
        HashSet hashSet = pifVar.a2;
        if (view instanceof wre) {
            m95 m95Var = pifVar.q2;
            if (m95Var != null) {
                m95Var.run();
                pifVar.dismiss();
                return;
            }
            return;
        }
        if (view instanceof p2a) {
            p2a p2aVar = (p2a) view;
            w8d user = p2aVar.getUser();
            jlb chat = p2aVar.getChat();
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
                qjf qjfVar = pifVar.s2;
                if (qjfVar != null) {
                    cg2 cg2Var = pifVar.W1;
                    if (cg2Var != null && cg2Var.a.q) {
                        z = true;
                    }
                    qjfVar.a(Boolean.valueOf(z), hashSet);
                    pifVar.s2 = null;
                }
                pifVar.dismiss();
                return;
            }
            boolean z2 = !hashSet.isEmpty();
            if (hashSet.contains(Long.valueOf(j))) {
                hashSet.remove(Long.valueOf(j));
            } else {
                hashSet.add(Long.valueOf(j));
                pifVar.g2.put(Long.valueOf(j), user);
            }
            if (hashSet.size() == pifVar.X0() + 1) {
                hashSet.remove(Long.valueOf(j));
                pifVar.Z0();
                return;
            }
            boolean isEmpty = hashSet.isEmpty();
            boolean z3 = !isEmpty;
            if (z2 != z3) {
                ls0Var.setVisibility(0);
                ls0Var.animate().alpha(!isEmpty ? 1.0f : 0.0f).translationY(isEmpty ? pm.M(12.0f) : 0.0f).setInterpolator(q33.h).setDuration(320L).withEndAction(isEmpty ? new iif(pifVar, b) : null).start();
                y1a y1aVar = pifVar.i2;
                boolean z4 = !z3;
                if (y1aVar.H != z4) {
                    y1aVar.H = z4;
                    pm.e0(y1aVar.f, new w1a(z4));
                }
            }
            pifVar.U0();
            jj7Var.b(true, hashSet, new iif(pifVar, (byte) 2), null);
            pifVar.c1(true, true);
            pifVar.V0();
        }
    }

    public /* synthetic */ oif(pif pifVar, d53 d53Var, int i) {
        this.a = pifVar;
    }

    @Override // r79
    public final void h() {
    }

    @Override // r79
    public final void m(float f) {
    }

    @Override // p79
    public final void q(View view, float f, float f2) {
    }

    @Override // r79
    public final boolean g(float f, float f2, int i, View view) {
        pif pifVar = this.a;
        ls0 ls0Var = pifVar.X1;
        HashSet hashSet = pifVar.a2;
        if (!(view instanceof p2a)) {
            return false;
        }
        p2a p2aVar = (p2a) view;
        w8d user = p2aVar.getUser();
        long j = user != null ? user.id : -p2aVar.getChat().id;
        boolean z = !hashSet.isEmpty();
        if (hashSet.contains(Long.valueOf(j))) {
            hashSet.remove(Long.valueOf(j));
        } else {
            hashSet.add(Long.valueOf(j));
            pifVar.g2.put(Long.valueOf(j), user);
        }
        if (hashSet.size() == pifVar.X0() + 1) {
            hashSet.remove(Long.valueOf(j));
            pifVar.Z0();
            return true;
        }
        boolean isEmpty = hashSet.isEmpty();
        boolean z2 = !isEmpty;
        if (z != z2) {
            ls0Var.setVisibility(0);
            ls0Var.animate().alpha(!isEmpty ? 1.0f : 0.0f).translationY(isEmpty ? pm.M(12.0f) : 0.0f).setInterpolator(q33.h).setDuration(320L).withEndAction(isEmpty ? new iif(pifVar, (byte) 6) : null).start();
            y1a y1aVar = pifVar.i2;
            boolean z3 = !z2;
            if (y1aVar.H != z3) {
                y1aVar.H = z3;
                pm.e0(y1aVar.f, new w1a(z3));
            }
        }
        pifVar.U0();
        pifVar.T1.b(true, hashSet, new iif(pifVar, (byte) 8), null);
        pifVar.c1(true, true);
        pifVar.V0();
        return true;
    }
}
