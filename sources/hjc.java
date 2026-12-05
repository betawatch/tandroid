// default package

import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hjc implements id9, kd9 {
    public final /* synthetic */ ijc a;

    public /* synthetic */ hjc(ijc ijcVar) {
        this.a = ijcVar;
    }

    @Override // id9
    public final boolean e0(View view) {
        return false;
    }

    @Override // id9
    public final void f(float f, float f2, int i, View view) {
        long j;
        ijc ijcVar = this.a;
        bs0 bs0Var = ijcVar.U1;
        zm7 zm7Var = ijcVar.Q1;
        HashSet hashSet = ijcVar.X1;
        if (view instanceof dsb) {
            aa5 aa5Var = ijcVar.n2;
            if (aa5Var != null) {
                aa5Var.run();
                ijcVar.dismiss();
                return;
            }
            return;
        }
        if (view instanceof w9a) {
            w9a w9aVar = (w9a) view;
            TLRPC.User user = w9aVar.getUser();
            TLRPC.Chat chat = w9aVar.getChat();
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
                yjc yjcVar = ijcVar.p2;
                if (yjcVar != null) {
                    di2 di2Var = ijcVar.T1;
                    if (di2Var != null && di2Var.a.q) {
                        z = true;
                    }
                    yjcVar.a(Boolean.valueOf(z), hashSet);
                    ijcVar.p2 = null;
                }
                ijcVar.dismiss();
                return;
            }
            boolean z2 = !hashSet.isEmpty();
            if (hashSet.contains(Long.valueOf(j))) {
                hashSet.remove(Long.valueOf(j));
            } else {
                hashSet.add(Long.valueOf(j));
                ijcVar.d2.put(Long.valueOf(j), user);
            }
            if (hashSet.size() == ijcVar.W0() + 1) {
                hashSet.remove(Long.valueOf(j));
                ijcVar.Y0();
                return;
            }
            boolean isEmpty = hashSet.isEmpty();
            boolean z3 = !isEmpty;
            if (z2 != z3) {
                bs0Var.setVisibility(0);
                bs0Var.animate().alpha(!isEmpty ? 1.0f : 0.0f).translationY(isEmpty ? pl.M(12.0f) : 0.0f).setInterpolator(j63.h).setDuration(320L).withEndAction(isEmpty ? new cjc(ijcVar, b) : null).start();
                f9a f9aVar = ijcVar.f2;
                boolean z4 = !z3;
                if (f9aVar.E != z4) {
                    f9aVar.E = z4;
                    pl.e0(f9aVar.f, new d9a(z4));
                }
            }
            ijcVar.T0();
            zm7Var.b(true, hashSet, new cjc(ijcVar, (byte) 2), null);
            ijcVar.b1(true, true);
            ijcVar.U0();
        }
    }

    public /* synthetic */ hjc(ijc ijcVar, v73 v73Var, int i) {
        this.a = ijcVar;
    }

    @Override // kd9
    public final void k() {
    }

    @Override // kd9
    public final void l(float f) {
    }

    @Override // id9
    public final void H(View view, float f, float f2) {
    }

    @Override // kd9
    public final boolean f(float f, float f2, int i, View view) {
        ijc ijcVar = this.a;
        bs0 bs0Var = ijcVar.U1;
        HashSet hashSet = ijcVar.X1;
        if (!(view instanceof w9a)) {
            return false;
        }
        w9a w9aVar = (w9a) view;
        TLRPC.User user = w9aVar.getUser();
        long j = user != null ? user.id : -w9aVar.getChat().id;
        boolean z = !hashSet.isEmpty();
        if (hashSet.contains(Long.valueOf(j))) {
            hashSet.remove(Long.valueOf(j));
        } else {
            hashSet.add(Long.valueOf(j));
            ijcVar.d2.put(Long.valueOf(j), user);
        }
        if (hashSet.size() == ijcVar.W0() + 1) {
            hashSet.remove(Long.valueOf(j));
            ijcVar.Y0();
            return true;
        }
        boolean isEmpty = hashSet.isEmpty();
        boolean z2 = !isEmpty;
        if (z != z2) {
            bs0Var.setVisibility(0);
            bs0Var.animate().alpha(!isEmpty ? 1.0f : 0.0f).translationY(isEmpty ? pl.M(12.0f) : 0.0f).setInterpolator(j63.h).setDuration(320L).withEndAction(isEmpty ? new cjc(ijcVar, (byte) 6) : null).start();
            f9a f9aVar = ijcVar.f2;
            boolean z3 = !z2;
            if (f9aVar.E != z3) {
                f9aVar.E = z3;
                pl.e0(f9aVar.f, new d9a(z3));
            }
        }
        ijcVar.T0();
        ijcVar.Q1.b(true, hashSet, new cjc(ijcVar, (byte) 8), null);
        ijcVar.b1(true, true);
        ijcVar.U0();
        return true;
    }
}
