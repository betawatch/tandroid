// default package

import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class suc implements qm9, sm9 {
    public final /* synthetic */ tuc a;

    public /* synthetic */ suc(tuc tucVar) {
        this.a = tucVar;
    }

    @Override // qm9
    public final boolean J(View view) {
        return false;
    }

    @Override // qm9
    public final void f(float f, float f2, int i, View view) {
        long j;
        tuc tucVar = this.a;
        at0 at0Var = tucVar.X1;
        vu7 vu7Var = tucVar.T1;
        HashSet hashSet = tucVar.a2;
        if (view instanceof b3c) {
            gh5 gh5Var = tucVar.q2;
            if (gh5Var != null) {
                gh5Var.run();
                tucVar.dismiss();
                return;
            }
            return;
        }
        if (view instanceof yja) {
            yja yjaVar = (yja) view;
            TLRPC.User user = yjaVar.getUser();
            TLRPC.Chat chat = yjaVar.getChat();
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
                rvc rvcVar = tucVar.s2;
                if (rvcVar != null) {
                    ck2 ck2Var = tucVar.W1;
                    if (ck2Var != null && ck2Var.a.q) {
                        z = true;
                    }
                    rvcVar.a(Boolean.valueOf(z), hashSet);
                    tucVar.s2 = null;
                }
                tucVar.dismiss();
                return;
            }
            boolean z2 = !hashSet.isEmpty();
            if (hashSet.contains(Long.valueOf(j))) {
                hashSet.remove(Long.valueOf(j));
            } else {
                hashSet.add(Long.valueOf(j));
                tucVar.g2.put(Long.valueOf(j), user);
            }
            if (hashSet.size() == tucVar.W0() + 1) {
                hashSet.remove(Long.valueOf(j));
                tucVar.Y0();
                return;
            }
            boolean isEmpty = hashSet.isEmpty();
            boolean z3 = !isEmpty;
            if (z2 != z3) {
                at0Var.setVisibility(0);
                at0Var.animate().alpha(!isEmpty ? 1.0f : 0.0f).translationY(isEmpty ? cm.M(12.0f) : 0.0f).setInterpolator(i83.h).setDuration(320L).withEndAction(isEmpty ? new nuc(tucVar, b) : null).start();
                hja hjaVar = tucVar.i2;
                boolean z4 = !z3;
                if (hjaVar.H != z4) {
                    hjaVar.H = z4;
                    cm.e0(hjaVar.f, new fja(z4));
                }
            }
            tucVar.T0();
            vu7Var.b(true, hashSet, new nuc(tucVar, (byte) 2), null);
            tucVar.b1(true, true);
            tucVar.U0();
        }
    }

    public /* synthetic */ suc(tuc tucVar, x93 x93Var, int i) {
        this.a = tucVar;
    }

    @Override // sm9
    public final void e() {
    }

    @Override // sm9
    public final void j(float f) {
    }

    @Override // qm9
    public final void y(View view, float f, float f2) {
    }

    @Override // sm9
    public final boolean f(float f, float f2, int i, View view) {
        tuc tucVar = this.a;
        at0 at0Var = tucVar.X1;
        HashSet hashSet = tucVar.a2;
        if (!(view instanceof yja)) {
            return false;
        }
        yja yjaVar = (yja) view;
        TLRPC.User user = yjaVar.getUser();
        long j = user != null ? user.id : -yjaVar.getChat().id;
        boolean z = !hashSet.isEmpty();
        if (hashSet.contains(Long.valueOf(j))) {
            hashSet.remove(Long.valueOf(j));
        } else {
            hashSet.add(Long.valueOf(j));
            tucVar.g2.put(Long.valueOf(j), user);
        }
        if (hashSet.size() == tucVar.W0() + 1) {
            hashSet.remove(Long.valueOf(j));
            tucVar.Y0();
            return true;
        }
        boolean isEmpty = hashSet.isEmpty();
        boolean z2 = !isEmpty;
        if (z != z2) {
            at0Var.setVisibility(0);
            at0Var.animate().alpha(!isEmpty ? 1.0f : 0.0f).translationY(isEmpty ? cm.M(12.0f) : 0.0f).setInterpolator(i83.h).setDuration(320L).withEndAction(isEmpty ? new nuc(tucVar, (byte) 6) : null).start();
            hja hjaVar = tucVar.i2;
            boolean z3 = !z2;
            if (hjaVar.H != z3) {
                hjaVar.H = z3;
                cm.e0(hjaVar.f, new fja(z3));
            }
        }
        tucVar.T0();
        tucVar.T1.b(true, hashSet, new nuc(tucVar, (byte) 8), null);
        tucVar.b1(true, true);
        tucVar.U0();
        return true;
    }
}
