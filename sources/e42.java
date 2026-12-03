// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class e42 extends hc9 {
    public final int r = ygc.t0;
    public final Context s;
    public final /* synthetic */ k42 w;

    public e42(k42 k42Var, Context context) {
        this.w = k42Var;
        this.s = context;
    }

    @Override // hc9
    public final int M(int i) {
        if (i == 0 || i == R() - 1) {
            return 1;
        }
        int i2 = i - 1;
        int i3 = this.r;
        HashMap hashMap = jx2.r(i3).c0;
        ArrayList arrayList = jx2.r(i3).d0;
        if (i2 < arrayList.size()) {
            return ((ArrayList) hashMap.get(arrayList.get(i2))).size();
        }
        return 0;
    }

    @Override // hc9
    public final Object O(int i, int i2) {
        if (i == 0) {
            return null;
        }
        int i3 = i - 1;
        int i4 = this.r;
        HashMap hashMap = jx2.r(i4).c0;
        ArrayList arrayList = jx2.r(i4).d0;
        if (i3 < arrayList.size()) {
            ArrayList arrayList2 = (ArrayList) hashMap.get(arrayList.get(i3));
            if (i2 < arrayList2.size()) {
                return arrayList2.get(i2);
            }
        }
        return null;
    }

    @Override // hc9
    public final int P(int i, int i2) {
        if (i == 0) {
            return 1;
        }
        return i == R() - 1 ? 2 : 0;
    }

    @Override // hc9
    public final int R() {
        return jx2.r(this.r).d0.size() + 2;
    }

    @Override // hc9
    public final boolean V(int i, int i2, pd9 pd9Var) {
        if (i == 0 || i == R() - 1) {
            return false;
        }
        int i3 = this.r;
        return i2 < ((ArrayList) jx2.r(i3).c0.get(jx2.r(i3).d0.get(i + (-1)))).size();
    }

    @Override // hc9
    public final void W(int i, int i2, pd9 pd9Var) {
        TLRPC.User user;
        if (pd9Var.f == 0) {
            j42 j42Var = (j42) pd9Var.a;
            Object O = O(i, i2);
            boolean z = true;
            if (i == R() - 2 && i2 == M(i) - 1) {
                z = false;
            }
            if (O instanceof gx2) {
                gx2 gx2Var = (gx2) O;
                user = gx2Var.m;
                if (user == null) {
                    j42Var.setCurrentId(gx2Var.a);
                    j42Var.a(null, jx2.m(0, gx2Var.i, gx2Var.j), new c42(gx2Var, (byte) 0), z);
                    user = null;
                }
            } else {
                user = (TLRPC.User) O;
            }
            if (user != null) {
                j42Var.a(user, null, new d42(user, (byte) 0), z);
            }
            boolean containsKey = this.w.N.containsKey(a42.a(O));
            ei2 ei2Var = j42Var.d;
            if (ei2Var.getVisibility() != 0) {
                ei2Var.setVisibility(0);
            }
            ei2Var.a(containsKey, false);
        }
    }

    @Override // hc9, sc9
    public final void f() {
        X(false);
        this.w.f0();
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View j42Var;
        Context context = this.s;
        if (i == 0) {
            j42Var = new j42(context, this.w.c);
        } else if (i != 1) {
            j42Var = new View(context);
            j42Var.setTag(-33024);
        } else {
            j42Var = new View(context);
            j42Var.setLayoutParams(new bd9(-1, pl.M(56.0f)));
            j42Var.setTag(-33024);
        }
        return new wb9(j42Var);
    }
}
