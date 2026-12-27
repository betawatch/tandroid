// default package

import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tee implements en9, gn9 {
    public final /* synthetic */ uee a;

    public /* synthetic */ tee(uee ueeVar) {
        this.a = ueeVar;
    }

    @Override // en9
    public final void d(float f, float f2, int i, View view) {
        long j;
        uee ueeVar = this.a;
        vt0 vt0Var = ueeVar.X1;
        pv7 pv7Var = ueeVar.T1;
        HashSet hashSet = ueeVar.a2;
        if (view instanceof ymd) {
            ci5 ci5Var = ueeVar.q2;
            if (ci5Var != null) {
                ci5Var.run();
                ueeVar.dismiss();
                return;
            }
            return;
        }
        if (view instanceof jka) {
            jka jkaVar = (jka) view;
            TLRPC.User user = jkaVar.getUser();
            TLRPC.Chat chat = jkaVar.getChat();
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
                xfe xfeVar = ueeVar.s2;
                if (xfeVar != null) {
                    vk2 vk2Var = ueeVar.W1;
                    if (vk2Var != null && vk2Var.a.q) {
                        z = true;
                    }
                    xfeVar.a(Boolean.valueOf(z), hashSet);
                    ueeVar.s2 = null;
                }
                ueeVar.dismiss();
                return;
            }
            boolean z2 = !hashSet.isEmpty();
            if (hashSet.contains(Long.valueOf(j))) {
                hashSet.remove(Long.valueOf(j));
            } else {
                hashSet.add(Long.valueOf(j));
                ueeVar.g2.put(Long.valueOf(j), user);
            }
            if (hashSet.size() == ueeVar.X0() + 1) {
                hashSet.remove(Long.valueOf(j));
                ueeVar.Z0();
                return;
            }
            boolean isEmpty = hashSet.isEmpty();
            boolean z3 = !isEmpty;
            if (z2 != z3) {
                vt0Var.setVisibility(0);
                vt0Var.animate().alpha(!isEmpty ? 1.0f : 0.0f).translationY(isEmpty ? an.M(12.0f) : 0.0f).setInterpolator(c93.h).setDuration(320L).withEndAction(isEmpty ? new oee(ueeVar, b) : null).start();
                rja rjaVar = ueeVar.i2;
                boolean z4 = !z3;
                if (rjaVar.H != z4) {
                    rjaVar.H = z4;
                    an.e0(rjaVar.f, new pja(z4));
                }
            }
            ueeVar.U0();
            pv7Var.b(true, hashSet, new oee(ueeVar, (byte) 2), null);
            ueeVar.c1(true, true);
            ueeVar.V0();
        }
    }

    @Override // en9
    public final boolean u(View view) {
        return false;
    }

    public /* synthetic */ tee(uee ueeVar, sa3 sa3Var, int i) {
        this.a = ueeVar;
    }

    @Override // gn9
    public final void g() {
    }

    @Override // gn9
    public final void j(float f) {
    }

    @Override // en9
    public final void q(View view, float f, float f2) {
    }

    @Override // gn9
    public final boolean d(float f, float f2, int i, View view) {
        uee ueeVar = this.a;
        vt0 vt0Var = ueeVar.X1;
        HashSet hashSet = ueeVar.a2;
        if (!(view instanceof jka)) {
            return false;
        }
        jka jkaVar = (jka) view;
        TLRPC.User user = jkaVar.getUser();
        long j = user != null ? user.id : -jkaVar.getChat().id;
        boolean z = !hashSet.isEmpty();
        if (hashSet.contains(Long.valueOf(j))) {
            hashSet.remove(Long.valueOf(j));
        } else {
            hashSet.add(Long.valueOf(j));
            ueeVar.g2.put(Long.valueOf(j), user);
        }
        if (hashSet.size() == ueeVar.X0() + 1) {
            hashSet.remove(Long.valueOf(j));
            ueeVar.Z0();
            return true;
        }
        boolean isEmpty = hashSet.isEmpty();
        boolean z2 = !isEmpty;
        if (z != z2) {
            vt0Var.setVisibility(0);
            vt0Var.animate().alpha(!isEmpty ? 1.0f : 0.0f).translationY(isEmpty ? an.M(12.0f) : 0.0f).setInterpolator(c93.h).setDuration(320L).withEndAction(isEmpty ? new oee(ueeVar, (byte) 6) : null).start();
            rja rjaVar = ueeVar.i2;
            boolean z3 = !z2;
            if (rjaVar.H != z3) {
                rjaVar.H = z3;
                an.e0(rjaVar.f, new pja(z3));
            }
        }
        ueeVar.U0();
        ueeVar.T1.b(true, hashSet, new oee(ueeVar, (byte) 8), null);
        ueeVar.c1(true, true);
        ueeVar.V0();
        return true;
    }
}
