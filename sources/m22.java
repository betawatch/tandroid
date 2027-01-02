// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class m22 extends v79 {
    public final int r = yhf.w0;
    public final Context s;
    public final /* synthetic */ s22 w;

    public m22(s22 s22Var, Context context) {
        this.w = s22Var;
        this.s = context;
    }

    @Override // v79
    public final int M(int i) {
        if (i == 0 || i == R() - 1) {
            return 1;
        }
        int i2 = i - 1;
        int i3 = this.r;
        HashMap hashMap = wu2.r(i3).f0;
        ArrayList arrayList = wu2.r(i3).g0;
        if (i2 < arrayList.size()) {
            return ((ArrayList) hashMap.get(arrayList.get(i2))).size();
        }
        return 0;
    }

    @Override // v79
    public final Object O(int i, int i2) {
        if (i == 0) {
            return null;
        }
        int i3 = i - 1;
        int i4 = this.r;
        HashMap hashMap = wu2.r(i4).f0;
        ArrayList arrayList = wu2.r(i4).g0;
        if (i3 < arrayList.size()) {
            ArrayList arrayList2 = (ArrayList) hashMap.get(arrayList.get(i3));
            if (i2 < arrayList2.size()) {
                return arrayList2.get(i2);
            }
        }
        return null;
    }

    @Override // v79
    public final int P(int i, int i2) {
        if (i == 0) {
            return 1;
        }
        return i == R() - 1 ? 2 : 0;
    }

    @Override // v79
    public final int R() {
        return wu2.r(this.r).g0.size() + 2;
    }

    @Override // v79
    public final boolean V(int i, int i2, z89 z89Var) {
        if (i == 0 || i == R() - 1) {
            return false;
        }
        int i3 = this.r;
        return i2 < ((ArrayList) wu2.r(i3).f0.get(wu2.r(i3).g0.get(i + (-1)))).size();
    }

    @Override // v79
    public final void W(int i, int i2, z89 z89Var) {
        w8d w8dVar;
        if (z89Var.f == 0) {
            r22 r22Var = (r22) z89Var.a;
            Object O = O(i, i2);
            boolean z = true;
            if (i == R() - 2 && i2 == M(i) - 1) {
                z = false;
            }
            if (O instanceof tu2) {
                tu2 tu2Var = (tu2) O;
                w8dVar = tu2Var.m;
                if (w8dVar == null) {
                    r22Var.setCurrentId(tu2Var.a);
                    r22Var.a(null, wu2.m(0, tu2Var.i, tu2Var.j), new k22(tu2Var, (byte) 0), z);
                    w8dVar = null;
                }
            } else {
                w8dVar = (w8d) O;
            }
            if (w8dVar != null) {
                r22Var.a(w8dVar, null, new l22(w8dVar, (byte) 0), z);
            }
            boolean containsKey = this.w.Q.containsKey(i22.a(O));
            cg2 cg2Var = r22Var.d;
            if (cg2Var.getVisibility() != 0) {
                cg2Var.setVisibility(0);
            }
            cg2Var.a(containsKey, false);
        }
    }

    @Override // v79, d89
    public final void f() {
        X(false);
        this.w.g0();
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        View r22Var;
        Context context = this.s;
        if (i == 0) {
            r22Var = new r22(context, this.w.c);
        } else if (i != 1) {
            r22Var = new View(context);
            r22Var.setTag(-33024);
        } else {
            r22Var = new View(context);
            r22Var.setLayoutParams(new l89(-1, pm.M(56.0f)));
            r22Var.setTag(-33024);
        }
        return new k79(r22Var);
    }
}
