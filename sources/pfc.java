// default package

import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pfc implements ga9, ia9 {
    public final /* synthetic */ qfc a;

    public /* synthetic */ pfc(qfc qfcVar) {
        this.a = qfcVar;
    }

    @Override // ga9
    public final void h(float f, float f2, int i, View view) {
        long j;
        qfc qfcVar = this.a;
        dr0 dr0Var = qfcVar.Y1;
        yk7 yk7Var = qfcVar.U1;
        HashSet hashSet = qfcVar.b2;
        if (view instanceof pob) {
            z75 z75Var = qfcVar.r2;
            if (z75Var != null) {
                z75Var.run();
                qfcVar.dismiss();
                return;
            }
            return;
        }
        if (view instanceof w6a) {
            w6a w6aVar = (w6a) view;
            TLRPC.User user = w6aVar.getUser();
            TLRPC.Chat chat = w6aVar.getChat();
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
                ggc ggcVar = qfcVar.t2;
                if (ggcVar != null) {
                    yg2 yg2Var = qfcVar.X1;
                    if (yg2Var != null && yg2Var.a.q) {
                        z = true;
                    }
                    ggcVar.a(Boolean.valueOf(z), hashSet);
                    qfcVar.t2 = null;
                }
                qfcVar.dismiss();
                return;
            }
            boolean z2 = !hashSet.isEmpty();
            if (hashSet.contains(Long.valueOf(j))) {
                hashSet.remove(Long.valueOf(j));
            } else {
                hashSet.add(Long.valueOf(j));
                qfcVar.h2.put(Long.valueOf(j), user);
            }
            if (hashSet.size() == qfcVar.c1() + 1) {
                hashSet.remove(Long.valueOf(j));
                qfcVar.e1();
                return;
            }
            boolean isEmpty = hashSet.isEmpty();
            boolean z3 = !isEmpty;
            if (z2 != z3) {
                dr0Var.setVisibility(0);
                dr0Var.animate().alpha(!isEmpty ? 1.0f : 0.0f).translationY(isEmpty ? hl.M(12.0f) : 0.0f).setInterpolator(v43.h).setDuration(320L).withEndAction(isEmpty ? new kfc(qfcVar, b) : null).start();
                f6a f6aVar = qfcVar.j2;
                boolean z4 = !z3;
                if (f6aVar.E != z4) {
                    f6aVar.E = z4;
                    hl.e0(f6aVar.f, new d6a(z4));
                }
            }
            qfcVar.Z0();
            yk7Var.b(true, hashSet, new kfc(qfcVar, (byte) 2), null);
            qfcVar.h1(true, true);
            qfcVar.a1();
        }
    }

    @Override // ga9
    public final boolean r(View view) {
        return false;
    }

    public /* synthetic */ pfc(qfc qfcVar, i63 i63Var, int i) {
        this.a = qfcVar;
    }

    @Override // ia9
    public final void g() {
    }

    @Override // ia9
    public final void i(float f) {
    }

    @Override // ga9
    public final void m(View view, float f, float f2) {
    }

    @Override // ia9
    public final boolean h(float f, float f2, int i, View view) {
        qfc qfcVar = this.a;
        dr0 dr0Var = qfcVar.Y1;
        HashSet hashSet = qfcVar.b2;
        if (!(view instanceof w6a)) {
            return false;
        }
        w6a w6aVar = (w6a) view;
        TLRPC.User user = w6aVar.getUser();
        long j = user != null ? user.id : -w6aVar.getChat().id;
        boolean z = !hashSet.isEmpty();
        if (hashSet.contains(Long.valueOf(j))) {
            hashSet.remove(Long.valueOf(j));
        } else {
            hashSet.add(Long.valueOf(j));
            qfcVar.h2.put(Long.valueOf(j), user);
        }
        if (hashSet.size() == qfcVar.c1() + 1) {
            hashSet.remove(Long.valueOf(j));
            qfcVar.e1();
            return true;
        }
        boolean isEmpty = hashSet.isEmpty();
        boolean z2 = !isEmpty;
        if (z != z2) {
            dr0Var.setVisibility(0);
            dr0Var.animate().alpha(!isEmpty ? 1.0f : 0.0f).translationY(isEmpty ? hl.M(12.0f) : 0.0f).setInterpolator(v43.h).setDuration(320L).withEndAction(isEmpty ? new kfc(qfcVar, (byte) 6) : null).start();
            f6a f6aVar = qfcVar.j2;
            boolean z3 = !z2;
            if (f6aVar.E != z3) {
                f6aVar.E = z3;
                hl.e0(f6aVar.f, new d6a(z3));
            }
        }
        qfcVar.Z0();
        qfcVar.U1.b(true, hashSet, new kfc(qfcVar, (byte) 8), null);
        qfcVar.h1(true, true);
        qfcVar.a1();
        return true;
    }
}
