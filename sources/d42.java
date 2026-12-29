// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class d42 extends xg9 {
    public final int r = t9f.w0;
    public final Context s;
    public final /* synthetic */ j42 w;

    public d42(j42 j42Var, Context context) {
        this.w = j42Var;
        this.s = context;
    }

    @Override // xg9
    public final int M(int i) {
        if (i == 0 || i == R() - 1) {
            return 1;
        }
        int i2 = i - 1;
        int i3 = this.r;
        HashMap hashMap = jx2.r(i3).f0;
        ArrayList arrayList = jx2.r(i3).g0;
        if (i2 < arrayList.size()) {
            return ((ArrayList) hashMap.get(arrayList.get(i2))).size();
        }
        return 0;
    }

    @Override // xg9
    public final Object O(int i, int i2) {
        if (i == 0) {
            return null;
        }
        int i3 = i - 1;
        int i4 = this.r;
        HashMap hashMap = jx2.r(i4).f0;
        ArrayList arrayList = jx2.r(i4).g0;
        if (i3 < arrayList.size()) {
            ArrayList arrayList2 = (ArrayList) hashMap.get(arrayList.get(i3));
            if (i2 < arrayList2.size()) {
                return arrayList2.get(i2);
            }
        }
        return null;
    }

    @Override // xg9
    public final int P(int i, int i2) {
        if (i == 0) {
            return 1;
        }
        return i == R() - 1 ? 2 : 0;
    }

    @Override // xg9
    public final int R() {
        return jx2.r(this.r).g0.size() + 2;
    }

    @Override // xg9
    public final boolean V(int i, int i2, ci9 ci9Var) {
        if (i == 0 || i == R() - 1) {
            return false;
        }
        int i3 = this.r;
        return i2 < ((ArrayList) jx2.r(i3).f0.get(jx2.r(i3).g0.get(i + (-1)))).size();
    }

    @Override // xg9
    public final void W(int i, int i2, ci9 ci9Var) {
        k2d k2dVar;
        if (ci9Var.f == 0) {
            i42 i42Var = (i42) ci9Var.a;
            Object O = O(i, i2);
            boolean z = true;
            if (i == R() - 2 && i2 == M(i) - 1) {
                z = false;
            }
            if (O instanceof gx2) {
                gx2 gx2Var = (gx2) O;
                k2dVar = gx2Var.m;
                if (k2dVar == null) {
                    i42Var.setCurrentId(gx2Var.a);
                    i42Var.a(null, jx2.m(0, gx2Var.i, gx2Var.j), new b42(gx2Var, (byte) 0), z);
                    k2dVar = null;
                }
            } else {
                k2dVar = (k2d) O;
            }
            if (k2dVar != null) {
                i42Var.a(k2dVar, null, new c42(k2dVar, (byte) 0), z);
            }
            boolean containsKey = this.w.Q.containsKey(z32.a(O));
            ki2 ki2Var = i42Var.d;
            if (ki2Var.getVisibility() != 0) {
                ki2Var.setVisibility(0);
            }
            ki2Var.a(containsKey, false);
        }
    }

    @Override // xg9, gh9
    public final void f() {
        X(false);
        this.w.g0();
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        View i42Var;
        Context context = this.s;
        if (i == 0) {
            i42Var = new i42(context, this.w.c);
        } else if (i != 1) {
            i42Var = new View(context);
            i42Var.setTag(-33024);
        } else {
            i42Var = new View(context);
            i42Var.setLayoutParams(new oh9(-1, nm.M(56.0f)));
            i42Var.setTag(-33024);
        }
        return new mg9(i42Var);
    }
}
