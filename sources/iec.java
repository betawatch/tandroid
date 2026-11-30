// default package

import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iec implements a99, c99 {
    public final /* synthetic */ jec a;

    public /* synthetic */ iec(jec jecVar) {
        this.a = jecVar;
    }

    @Override // a99
    public final boolean C(View view) {
        return false;
    }

    @Override // a99
    public final void d(float f, float f2, int i, View view) {
        long j;
        jec jecVar = this.a;
        dr0 dr0Var = jecVar.Y1;
        wj7 wj7Var = jecVar.U1;
        HashSet hashSet = jecVar.b2;
        if (view instanceof hnb) {
            w65 w65Var = jecVar.r2;
            if (w65Var != null) {
                w65Var.run();
                jecVar.dismiss();
                return;
            }
            return;
        }
        if (view instanceof p5a) {
            p5a p5aVar = (p5a) view;
            TLRPC.User user = p5aVar.getUser();
            TLRPC.Chat chat = p5aVar.getChat();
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
                zec zecVar = jecVar.t2;
                if (zecVar != null) {
                    xg2 xg2Var = jecVar.X1;
                    if (xg2Var != null && xg2Var.a.q) {
                        z = true;
                    }
                    zecVar.a(Boolean.valueOf(z), hashSet);
                    jecVar.t2 = null;
                }
                jecVar.dismiss();
                return;
            }
            boolean z2 = !hashSet.isEmpty();
            if (hashSet.contains(Long.valueOf(j))) {
                hashSet.remove(Long.valueOf(j));
            } else {
                hashSet.add(Long.valueOf(j));
                jecVar.h2.put(Long.valueOf(j), user);
            }
            if (hashSet.size() == jecVar.c1() + 1) {
                hashSet.remove(Long.valueOf(j));
                jecVar.e1();
                return;
            }
            boolean isEmpty = hashSet.isEmpty();
            boolean z3 = !isEmpty;
            if (z2 != z3) {
                dr0Var.setVisibility(0);
                dr0Var.animate().alpha(!isEmpty ? 1.0f : 0.0f).translationY(isEmpty ? gl.M(12.0f) : 0.0f).setInterpolator(t43.h).setDuration(320L).withEndAction(isEmpty ? new dec(jecVar, b) : null).start();
                y4a y4aVar = jecVar.j2;
                boolean z4 = !z3;
                if (y4aVar.E != z4) {
                    y4aVar.E = z4;
                    gl.e0(y4aVar.f, new w4a(z4));
                }
            }
            jecVar.Z0();
            wj7Var.b(true, hashSet, new dec(jecVar, (byte) 2), null);
            jecVar.h1(true, true);
            jecVar.a1();
        }
    }

    public /* synthetic */ iec(jec jecVar, f63 f63Var, int i) {
        this.a = jecVar;
    }

    @Override // c99
    public final void f() {
    }

    @Override // c99
    public final void h(float f) {
    }

    @Override // a99
    public final void u(View view, float f, float f2) {
    }

    @Override // c99
    public final boolean d(float f, float f2, int i, View view) {
        jec jecVar = this.a;
        dr0 dr0Var = jecVar.Y1;
        HashSet hashSet = jecVar.b2;
        if (!(view instanceof p5a)) {
            return false;
        }
        p5a p5aVar = (p5a) view;
        TLRPC.User user = p5aVar.getUser();
        long j = user != null ? user.id : -p5aVar.getChat().id;
        boolean z = !hashSet.isEmpty();
        if (hashSet.contains(Long.valueOf(j))) {
            hashSet.remove(Long.valueOf(j));
        } else {
            hashSet.add(Long.valueOf(j));
            jecVar.h2.put(Long.valueOf(j), user);
        }
        if (hashSet.size() == jecVar.c1() + 1) {
            hashSet.remove(Long.valueOf(j));
            jecVar.e1();
            return true;
        }
        boolean isEmpty = hashSet.isEmpty();
        boolean z2 = !isEmpty;
        if (z != z2) {
            dr0Var.setVisibility(0);
            dr0Var.animate().alpha(!isEmpty ? 1.0f : 0.0f).translationY(isEmpty ? gl.M(12.0f) : 0.0f).setInterpolator(t43.h).setDuration(320L).withEndAction(isEmpty ? new dec(jecVar, (byte) 6) : null).start();
            y4a y4aVar = jecVar.j2;
            boolean z3 = !z2;
            if (y4aVar.E != z3) {
                y4aVar.E = z3;
                gl.e0(y4aVar.f, new w4a(z3));
            }
        }
        jecVar.Z0();
        jecVar.U1.b(true, hashSet, new dec(jecVar, (byte) 8), null);
        jecVar.h1(true, true);
        jecVar.a1();
        return true;
    }
}
