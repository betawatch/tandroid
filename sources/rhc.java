// default package

import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rhc implements ac9, cc9 {
    public final /* synthetic */ shc a;

    public /* synthetic */ rhc(shc shcVar) {
        this.a = shcVar;
    }

    @Override // ac9
    public final boolean f0(View view) {
        return false;
    }

    @Override // ac9
    public final void h(float f, float f2, int i, View view) {
        long j;
        shc shcVar = this.a;
        as0 as0Var = shcVar.U1;
        nm7 nm7Var = shcVar.Q1;
        HashSet hashSet = shcVar.X1;
        if (view instanceof pqb) {
            q95 q95Var = shcVar.n2;
            if (q95Var != null) {
                q95Var.run();
                shcVar.dismiss();
                return;
            }
            return;
        }
        if (view instanceof o8a) {
            o8a o8aVar = (o8a) view;
            TLRPC.User user = o8aVar.getUser();
            TLRPC.Chat chat = o8aVar.getChat();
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
                iic iicVar = shcVar.p2;
                if (iicVar != null) {
                    di2 di2Var = shcVar.T1;
                    if (di2Var != null && di2Var.a.q) {
                        z = true;
                    }
                    iicVar.a(Boolean.valueOf(z), hashSet);
                    shcVar.p2 = null;
                }
                shcVar.dismiss();
                return;
            }
            boolean z2 = !hashSet.isEmpty();
            if (hashSet.contains(Long.valueOf(j))) {
                hashSet.remove(Long.valueOf(j));
            } else {
                hashSet.add(Long.valueOf(j));
                shcVar.d2.put(Long.valueOf(j), user);
            }
            if (hashSet.size() == shcVar.W0() + 1) {
                hashSet.remove(Long.valueOf(j));
                shcVar.Y0();
                return;
            }
            boolean isEmpty = hashSet.isEmpty();
            boolean z3 = !isEmpty;
            if (z2 != z3) {
                as0Var.setVisibility(0);
                as0Var.animate().alpha(!isEmpty ? 1.0f : 0.0f).translationY(isEmpty ? ol.M(12.0f) : 0.0f).setInterpolator(j63.h).setDuration(320L).withEndAction(isEmpty ? new mhc(shcVar, b) : null).start();
                x7a x7aVar = shcVar.f2;
                boolean z4 = !z3;
                if (x7aVar.E != z4) {
                    x7aVar.E = z4;
                    ol.e0(x7aVar.f, new v7a(z4));
                }
            }
            shcVar.T0();
            nm7Var.b(true, hashSet, new mhc(shcVar, (byte) 2), null);
            shcVar.b1(true, true);
            shcVar.U0();
        }
    }

    public /* synthetic */ rhc(shc shcVar, v73 v73Var, int i) {
        this.a = shcVar;
    }

    @Override // cc9
    public final void g() {
    }

    @Override // cc9
    public final void l(float f) {
    }

    @Override // ac9
    public final void J(View view, float f, float f2) {
    }

    @Override // cc9
    public final boolean h(float f, float f2, int i, View view) {
        shc shcVar = this.a;
        as0 as0Var = shcVar.U1;
        HashSet hashSet = shcVar.X1;
        if (!(view instanceof o8a)) {
            return false;
        }
        o8a o8aVar = (o8a) view;
        TLRPC.User user = o8aVar.getUser();
        long j = user != null ? user.id : -o8aVar.getChat().id;
        boolean z = !hashSet.isEmpty();
        if (hashSet.contains(Long.valueOf(j))) {
            hashSet.remove(Long.valueOf(j));
        } else {
            hashSet.add(Long.valueOf(j));
            shcVar.d2.put(Long.valueOf(j), user);
        }
        if (hashSet.size() == shcVar.W0() + 1) {
            hashSet.remove(Long.valueOf(j));
            shcVar.Y0();
            return true;
        }
        boolean isEmpty = hashSet.isEmpty();
        boolean z2 = !isEmpty;
        if (z != z2) {
            as0Var.setVisibility(0);
            as0Var.animate().alpha(!isEmpty ? 1.0f : 0.0f).translationY(isEmpty ? ol.M(12.0f) : 0.0f).setInterpolator(j63.h).setDuration(320L).withEndAction(isEmpty ? new mhc(shcVar, (byte) 6) : null).start();
            x7a x7aVar = shcVar.f2;
            boolean z3 = !z2;
            if (x7aVar.E != z3) {
                x7aVar.E = z3;
                ol.e0(x7aVar.f, new v7a(z3));
            }
        }
        shcVar.T0();
        shcVar.Q1.b(true, hashSet, new mhc(shcVar, (byte) 8), null);
        shcVar.b1(true, true);
        shcVar.U0();
        return true;
    }
}
