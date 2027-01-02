// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class is0 extends i79 {
    public final Context c;
    public a3b e;
    public iq2 f;
    public boolean n;
    public final /* synthetic */ ns0 r;
    public final /* synthetic */ ns0 s;
    public final ArrayList d = new ArrayList();
    public final ArrayList h = new ArrayList();

    public is0(ns0 ns0Var, Context context) {
        this.s = ns0Var;
        this.r = ns0Var;
        this.c = context;
        M();
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        return false;
    }

    @Override // i79
    public final String F(int i) {
        n57 n57Var;
        i0d i0dVar;
        a3b a3bVar = this.e;
        if (a3bVar == null || i < 0 || i >= a3bVar.i.size() || (n57Var = (n57) this.e.i.get(i)) == null || (i0dVar = n57Var.l) == null) {
            return null;
        }
        return md6.e0(i0dVar.date, true);
    }

    @Override // i79
    public final void G(a89 a89Var, float f, int[] iArr) {
        int measuredHeight = a89Var.getChildAt(0).getMeasuredHeight();
        ns0 ns0Var = this.r;
        int i = measuredHeight + ns0Var.f.b;
        int i2 = ns0Var.b;
        int ceil = (int) (Math.ceil(b() / i2) * i);
        int measuredHeight2 = a89Var.getMeasuredHeight() - a89Var.getPaddingTop();
        if (i == 0) {
            iArr[1] = 0;
            iArr[0] = 0;
        } else {
            float f2 = f * (ceil - measuredHeight2);
            iArr[0] = ((int) (f2 / i)) * i2;
            iArr[1] = ((int) f2) % i;
        }
    }

    public final boolean L(int i) {
        w8d b2;
        bfa bfaVar = this.r.J;
        return this.e != null && (b2 = rd7.w1(bfaVar.b).b2(Long.valueOf(bfaVar.d))) != null && b2.bot && b2.bot_has_main_app && b2.bot_can_edit;
    }

    public final void M() {
        if (this.e != null) {
            ns0 ns0Var = this.r;
            if ((!ns0Var.H || (ns0Var.y && b() > 1)) && b() > 0) {
                if (b() < 5) {
                    int max = Math.max(1, b());
                    ns0Var.b = max;
                    ns0Var.y = max == 1;
                } else if (ns0Var.y || ns0Var.b == 1) {
                    ns0Var.y = false;
                    ns0Var.b = Utilities.j(yda.q1, 6, 2);
                }
                f95 f95Var = ns0Var.h;
                if (f95Var != null) {
                    f95Var.c();
                }
                ns0Var.d.x1(ns0Var.b);
                ns0Var.H = true;
            }
        }
    }

    @Override // d89
    public final int b() {
        if (this.e == null) {
            return 0;
        }
        return this.e.i.size() + this.d.size();
    }

    @Override // d89
    public final int d(int i) {
        return 19;
    }

    @Override // d89
    public final int e() {
        return b();
    }

    @Override // d89
    public final void f() {
        a3b a3bVar = this.e;
        boolean B = qm8.B(a3bVar);
        boolean z = false;
        ns0 ns0Var = this.r;
        if (B) {
            ArrayList arrayList = this.d;
            arrayList.clear();
            ArrayList E = rd7.w1(this.e.c).S1().E(ns0Var.J.d);
            if (E != null) {
                for (int i = 0; i < E.size(); i++) {
                    n3b n3bVar = (n3b) E.get(i);
                    s5b s5bVar = n3bVar.c;
                    if (s5bVar != null && !s5bVar.g && TextUtils.equals(s5bVar.K0, a3bVar.E)) {
                        arrayList.add(n3bVar);
                    }
                }
            }
        }
        super.f();
        M();
        int i2 = ns0.K;
        ns0Var.c();
        r0b r0bVar = this.s.s;
        if (r0bVar != null) {
            a3b a3bVar2 = this.e;
            if (a3bVar2 != null && a3bVar2.C) {
                z = true;
            }
            r0bVar.e(z, true);
        }
    }

    @Override // d89
    public final void t(z89 z89Var, int i) {
        if (this.e != null) {
            View view = z89Var.a;
            if (view instanceof bha) {
                bha bhaVar = (bha) view;
                bhaVar.h0 = true;
                ArrayList arrayList = this.d;
                ns0 ns0Var = this.r;
                byte b = 0;
                if (i < 0 || i >= arrayList.size()) {
                    int size = i - arrayList.size();
                    if (size < 0 || size >= this.e.i.size()) {
                        bhaVar.j0 = false;
                        bhaVar.k(ns0Var.b, null, false);
                        bhaVar.h0 = true;
                        return;
                    }
                    n57 n57Var = (n57) this.e.i.get(size);
                    bhaVar.j0 = n57Var != null && this.e.m(n57Var.j1());
                    bhaVar.setReorder(true);
                    bhaVar.k(ns0Var.b, n57Var, false);
                    bfa bfaVar = ns0Var.J;
                    if (!bfaVar.L.r1 || n57Var == null) {
                        bhaVar.j(false, false);
                        return;
                    } else {
                        bhaVar.j(bfaVar.c(n57Var), true);
                        return;
                    }
                }
                n3b n3bVar = (n3b) arrayList.get(i);
                bhaVar.j0 = false;
                n57 n57Var2 = n3bVar.O;
                if (n57Var2 == null) {
                    k0d k0dVar = new k0d();
                    long j = n3bVar.a;
                    int i2 = (int) (j ^ (j >>> 32));
                    k0dVar.messageId = i2;
                    k0dVar.id = i2;
                    k0dVar.attachPath = n3bVar.f;
                    ms0 ms0Var = new ms0(this.e.c, k0dVar, b);
                    n3bVar.O = ms0Var;
                    ms0Var.m = n3bVar;
                    n57Var2 = ms0Var;
                }
                bhaVar.k(ns0Var.b, n57Var2, false);
                bhaVar.h0 = true;
                bhaVar.setReorder(false);
                bhaVar.j(false, false);
            }
        }
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        bfa bfaVar = this.r.J;
        if (this.f == null) {
            this.f = new iq2(viewGroup.getContext(), bfaVar.c);
        }
        bha bhaVar = new bha(this.c, this.f, bfaVar.b);
        bhaVar.setSpaced(true);
        bhaVar.A0 = true;
        bhaVar.setGradientView(null);
        bhaVar.h0 = true;
        return new k79(bhaVar);
    }

    @Override // i79
    public final void I() {
    }
}
