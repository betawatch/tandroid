// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class q32 extends pb9 {
    public final int r = dgc.t0;
    public final Context s;
    public final /* synthetic */ w32 w;

    public q32(w32 w32Var, Context context) {
        this.w = w32Var;
        this.s = context;
    }

    @Override // pb9
    public final int M(int i) {
        if (i == 0 || i == R() - 1) {
            return 1;
        }
        int i2 = i - 1;
        int i3 = this.r;
        HashMap hashMap = pw2.r(i3).c0;
        ArrayList arrayList = pw2.r(i3).d0;
        if (i2 < arrayList.size()) {
            return ((ArrayList) hashMap.get(arrayList.get(i2))).size();
        }
        return 0;
    }

    @Override // pb9
    public final Object O(int i, int i2) {
        if (i == 0) {
            return null;
        }
        int i3 = i - 1;
        int i4 = this.r;
        HashMap hashMap = pw2.r(i4).c0;
        ArrayList arrayList = pw2.r(i4).d0;
        if (i3 < arrayList.size()) {
            ArrayList arrayList2 = (ArrayList) hashMap.get(arrayList.get(i3));
            if (i2 < arrayList2.size()) {
                return arrayList2.get(i2);
            }
        }
        return null;
    }

    @Override // pb9
    public final int P(int i, int i2) {
        if (i == 0) {
            return 1;
        }
        return i == R() - 1 ? 2 : 0;
    }

    @Override // pb9
    public final int R() {
        return pw2.r(this.r).d0.size() + 2;
    }

    @Override // pb9
    public final boolean V(int i, int i2, zc9 zc9Var) {
        if (i == 0 || i == R() - 1) {
            return false;
        }
        int i3 = this.r;
        return i2 < ((ArrayList) pw2.r(i3).c0.get(pw2.r(i3).d0.get(i + (-1)))).size();
    }

    @Override // pb9
    public final void W(int i, int i2, zc9 zc9Var) {
        TLRPC.User user;
        if (zc9Var.f == 0) {
            v32 v32Var = (v32) zc9Var.a;
            Object O = O(i, i2);
            boolean z = true;
            if (i == R() - 2 && i2 == M(i) - 1) {
                z = false;
            }
            if (O instanceof mw2) {
                mw2 mw2Var = (mw2) O;
                user = mw2Var.m;
                if (user == null) {
                    v32Var.setCurrentId(mw2Var.a);
                    v32Var.a(null, pw2.m(0, mw2Var.i, mw2Var.j), new o32(mw2Var, (byte) 0), z);
                    user = null;
                }
            } else {
                user = (TLRPC.User) O;
            }
            if (user != null) {
                v32Var.a(user, null, new p32(user, (byte) 0), z);
            }
            boolean containsKey = this.w.N.containsKey(m32.a(O));
            qh2 qh2Var = v32Var.d;
            if (qh2Var.getVisibility() != 0) {
                qh2Var.setVisibility(0);
            }
            qh2Var.a(containsKey, false);
        }
    }

    @Override // pb9, cc9
    public final void f() {
        X(false);
        this.w.f0();
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        View v32Var;
        Context context = this.s;
        if (i == 0) {
            v32Var = new v32(context, this.w.c);
        } else if (i != 1) {
            v32Var = new View(context);
            v32Var.setTag(-33024);
        } else {
            v32Var = new View(context);
            v32Var.setLayoutParams(new lc9(-1, gl.M(56.0f)));
            v32Var.setTag(-33024);
        }
        return new eb9(v32Var);
    }
}
