// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class eq1 implements r79, yv2, n59, cj1 {
    public final /* synthetic */ ku1 a;

    public /* synthetic */ eq1(ku1 ku1Var) {
        this.a = ku1Var;
    }

    @Override // yv2
    public final boolean E1(dsb dsbVar) {
        return false;
    }

    @Override // yv2
    public final Boolean F(dsb dsbVar) {
        return null;
    }

    @Override // yv2
    public final boolean J1() {
        return false;
    }

    @Override // yv2
    public final boolean K() {
        return false;
    }

    @Override // yv2
    public final boolean M0(dsb dsbVar) {
        return false;
    }

    @Override // yv2
    public final boolean N0() {
        return true;
    }

    @Override // yv2
    public final uv5 N1(ViewGroup viewGroup) {
        return null;
    }

    @Override // yv2
    public final boolean Q(int i) {
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0088, code lost:
    
        if (r4 == null) goto L24;
     */
    @Override // n59
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void R(View view, a69 a69Var, boolean z, boolean z2) {
        dsb e;
        HashSet hashSet;
        int i;
        int i2;
        n57 n57Var;
        a9c a9cVar;
        ku1 ku1Var = this.a;
        es1 es1Var = ku1Var.fc;
        SparseArray[] sparseArrayArr = ku1Var.t6;
        if (es1Var != null) {
            if (ku1Var.a() == ku1Var.getUserConfig().e() && !ku1Var.getUserConfig().p()) {
                new gn8((e) ku1Var, 24, true).show();
                ku1Var.S5(false);
                return;
            }
            boolean contains = ku1Var.fc.getSelectedReactions().contains(a69Var);
            HashSet hashSet2 = new HashSet();
            int i3 = 0;
            boolean z3 = false;
            boolean z4 = false;
            int i4 = 0;
            while (i3 < sparseArrayArr.length) {
                boolean z5 = z3;
                boolean z6 = z4;
                int i5 = i4;
                int i6 = 0;
                while (i6 < sparseArrayArr[i3].size()) {
                    n57 n57Var2 = (n57) sparseArrayArr[i3].valueAt(i6);
                    if (n57Var2.L2()) {
                        i57 D7 = ku1Var.D7(n57Var2);
                        if (D7 != null && !hashSet2.contains(Long.valueOf(D7.a))) {
                            hashSet2.add(Long.valueOf(D7.a));
                            n57Var2 = D7.c();
                        }
                        hashSet = hashSet2;
                        i = i3;
                        i2 = i6;
                        i6 = i2 + 1;
                        i3 = i;
                        hashSet2 = hashSet;
                    }
                    if (n57Var2.G2(a69Var) == contains) {
                        int i7 = i3;
                        n57Var = n57Var2;
                        i2 = i6;
                        i = i7;
                        hashSet = hashSet2;
                        ku1Var.Hb(ku1Var.U6(n57Var2.j1(), false), n57Var, null, null, 0.0f, 0.0f, a69Var, false, false, false, true);
                        if (!contains) {
                            i5++;
                        }
                    } else {
                        hashSet = hashSet2;
                        i = i3;
                        i2 = i6;
                        n57Var = n57Var2;
                    }
                    if (n57Var.k != null) {
                        boolean z7 = ku1Var.H0.R;
                        if (z7) {
                            n57 n57Var3 = (n57) ku1Var.L6[0].get(n57Var.j1());
                            if (n57Var3 != null && (a9cVar = n57Var3.k) != null) {
                                a9cVar.reactions = n57Var.k.reactions;
                            }
                        } else if (!z7 && ku1Var.J3 != null) {
                            z5 = true;
                        }
                    }
                    if (ku1Var.H0.R && !n57Var.G2(ku1Var.J3)) {
                        i57 D72 = ku1Var.D7(n57Var);
                        if (D72 != null) {
                            ArrayList arrayList = D72.d;
                            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                ku1Var.getMediaDataController().R1(((n57) arrayList.get(i8)).j1());
                            }
                        } else {
                            ku1Var.getMediaDataController().R1(n57Var.j1());
                        }
                        vd7 vd7Var = ku1Var.f4;
                        if (vd7Var != null) {
                            vd7Var.f();
                        }
                        z5 = true;
                        z6 = true;
                    }
                    i6 = i2 + 1;
                    i3 = i;
                    hashSet2 = hashSet;
                }
                i3++;
                z3 = z5;
                z4 = z6;
                i4 = i5;
            }
            if (z3) {
                ku1Var.md(z4);
            }
            ku1Var.S5(true);
            if (i4 > 0) {
                long j = a69Var.g;
                int i9 = yhf.w0;
                if (j == 0) {
                    tfb tfbVar = (tfb) ut6.e0(i9).r.get(a69Var.f);
                    if (tfbVar == null) {
                        return;
                    } else {
                        e = tfbVar.activate_animation;
                    }
                } else {
                    e = en.e(i9, j);
                }
                if (e != null) {
                    d41.b0(ku1Var).y(i4, e, null).k(true);
                }
            }
        }
    }

    @Override // yv2
    public final void U(dsb dsbVar, String str, Object obj, boolean z, int i, int i2) {
        this.a.e0.r(dsbVar, str, obj, null, true, z, i, i2);
    }

    @Override // yv2
    public final void X(a5c a5cVar, boolean z) {
        if (a5cVar != null) {
            ku1 ku1Var = this.a;
            if (ku1Var.getParentActivity() != null) {
                k5c k5cVar = new k5c();
                k5cVar.access_hash = a5cVar.access_hash;
                k5cVar.id = a5cVar.id;
                i2b i2bVar = new i2b(ku1Var.getParentActivity(), ku1Var, k5cVar, null, ku1Var.e0, ku1Var.Na);
                boolean g8 = ku1Var.g8();
                i2bVar.j0 = g8;
                i2bVar.h = g8;
                i2bVar.b2 = z;
                ku1Var.showDialog(i2bVar);
            }
        }
    }

    @Override // yv2
    public final long a() {
        return this.a.q6;
    }

    @Override // n59
    public final boolean a0() {
        return true;
    }

    @Override // yv2
    public final boolean b() {
        return this.a.T4();
    }

    @Override // n59
    public final boolean b0() {
        return false;
    }

    @Override // yv2
    public final n57 b1() {
        return null;
    }

    @Override // yv2
    public final boolean b3() {
        return true;
    }

    @Override // yv2
    public final boolean c1() {
        return false;
    }

    @Override // n59
    public final boolean e1() {
        return false;
    }

    @Override // yv2
    public final boolean f() {
        return this.a.k4 == 1;
    }

    @Override // yv2
    public final boolean f0() {
        return false;
    }

    @Override // yv2
    public final boolean f2() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007b  */
    @Override // r79
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g(float f, float f2, int i, View view) {
        boolean z;
        boolean z2;
        a aVar;
        View view2;
        boolean z3;
        ku1 ku1Var = this.a;
        jt1 jt1Var = ku1Var.D9;
        if ((jt1Var == null || !jt1Var.z) && !ku1Var.J7()) {
            z = ((e) ku1Var).inPreviewMode;
            if (!z && !ku1Var.yb) {
                ku1Var.W4 = true;
                if (view instanceof pl1) {
                    pl1 pl1Var = (pl1) view;
                    n57 messageObject = pl1Var.getMessageObject();
                    if (messageObject != null) {
                        if (!(messageObject.k.action instanceof zbc) && pl1Var.getMessageObject().D != 21 && !pl1Var.getMessageObject().l5() && pl1Var.getMessageObject().D != 30) {
                            z2 = false;
                            aVar = ((e) ku1Var).actionBar;
                            if (!aVar.D() || (ku1Var.m8() && !z2)) {
                                view2 = view;
                                ku1Var.cb(view2, f, f2, view2 instanceof nb2 ? !((nb2) view2).Q2(f) : false);
                                z3 = true;
                            } else {
                                z3 = ku1Var.f6(view, false, true, f, f2, true, true, false);
                                view2 = view;
                            }
                            if (view2 instanceof nb2) {
                                nb2 nb2Var = (nb2) view2;
                                if (nb2Var.getMessageObject() != null && nb2Var.getMessageObject().D != 27) {
                                    ku1Var.Xc(i);
                                    return true;
                                }
                            }
                            return z3;
                        }
                    }
                }
                z2 = true;
                aVar = ((e) ku1Var).actionBar;
                if (aVar.D()) {
                }
                view2 = view;
                ku1Var.cb(view2, f, f2, view2 instanceof nb2 ? !((nb2) view2).Q2(f) : false);
                z3 = true;
                if (view2 instanceof nb2) {
                }
                return z3;
            }
        }
        return false;
    }

    @Override // yv2
    public final boolean g1() {
        return false;
    }

    @Override // cj1
    public final void p(boolean z) {
        r92 r92Var = this.a.Y;
        r92Var.e = !z;
        r92Var.invalidate();
    }

    @Override // yv2
    public final bfc r() {
        return null;
    }

    @Override // cj1
    public final void s(RectF rectF) {
        rectF.set(this.a.Y.r.V.m);
    }

    @Override // yv2
    public final boolean t() {
        return false;
    }

    @Override // yv2
    public final boolean t0(dsb dsbVar) {
        return false;
    }

    @Override // yv2
    public final boc u() {
        return null;
    }

    @Override // cj1
    public final View w() {
        return this.a.Y;
    }

    @Override // yv2
    public final String w1(boolean z) {
        return null;
    }

    @Override // yv2
    public final boolean y() {
        return true;
    }

    @Override // yv2
    public final void C2() {
    }

    @Override // n59
    public final void D0() {
    }

    @Override // r79
    public final void h() {
    }

    @Override // yv2
    public final void l0() {
    }

    @Override // yv2
    public final void m2() {
    }

    @Override // yv2
    public final void o0() {
    }

    @Override // yv2
    public final void C(dsb dsbVar) {
    }

    @Override // yv2
    public final void R2(String str) {
    }

    @Override // yv2
    public final void S1(o6a o6aVar) {
    }

    @Override // yv2
    public final void T(dsb dsbVar) {
    }

    @Override // yv2
    public final void V0(String str) {
    }

    @Override // yv2
    public final void W(dsb dsbVar) {
    }

    @Override // yv2
    public final void Y(String str) {
    }

    @Override // r79
    public final void m(float f) {
    }

    @Override // yv2
    public final void n2(dsb dsbVar) {
    }

    @Override // yv2
    public final void v(dsb dsbVar) {
    }

    @Override // yv2
    public final void y2(dsb dsbVar) {
    }

    @Override // yv2
    public final void Z1(Object obj, Object obj2) {
    }

    @Override // yv2
    public final void m1(uzc uzcVar, String str) {
    }

    @Override // yv2
    public final void l2(CharSequence charSequence, String str, aw1 aw1Var) {
    }

    @Override // yv2
    public final void Q0(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // n59
    public final void z0(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
