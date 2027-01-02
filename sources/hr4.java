// default package

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class hr4 {
    public final cu3 a;
    public final f8a b;
    public final sp4 c;
    public boolean d = false;
    public int e = -1;

    public hr4(cu3 cu3Var, f8a f8aVar, ClassLoader classLoader, oq4 oq4Var, Bundle bundle) {
        this.a = cu3Var;
        this.b = f8aVar;
        gr4 gr4Var = (gr4) bundle.getParcelable("state");
        sp4 a = oq4Var.a(gr4Var.a);
        a.e = gr4Var.b;
        a.H = gr4Var.c;
        a.J = gr4Var.d;
        a.K = true;
        a.R = gr4Var.e;
        a.S = gr4Var.f;
        a.T = gr4Var.h;
        a.W = gr4Var.n;
        a.x = gr4Var.r;
        a.V = gr4Var.s;
        a.U = gr4Var.w;
        a.g0 = i46.values()[gr4Var.x];
        a.n = gr4Var.y;
        a.r = gr4Var.H;
        a.b0 = gr4Var.I;
        this.c = a;
        a.b = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        a.N(bundle2);
        if (uq4.K(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + a);
        }
    }

    public final void a() {
        boolean K = uq4.K(3);
        sp4 sp4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + sp4Var);
        }
        Bundle bundle = sp4Var.b;
        if (bundle != null) {
            bundle.getBundle("savedInstanceState");
        }
        sp4Var.P.R();
        sp4Var.a = 3;
        sp4Var.Y = false;
        sp4Var.w();
        if (!sp4Var.Y) {
            zi4.e(sp4Var, " did not call through to super.onActivityCreated()");
            return;
        }
        if (uq4.K(3)) {
            Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + sp4Var);
        }
        sp4Var.b = null;
        vq4 vq4Var = sp4Var.P;
        vq4Var.H = false;
        vq4Var.I = false;
        vq4Var.O.g = false;
        vq4Var.u(4);
        this.a.e(sp4Var, false);
    }

    public final void b() {
        boolean K = uq4.K(3);
        sp4 sp4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto ATTACHED: " + sp4Var);
        }
        sp4 sp4Var2 = sp4Var.h;
        hr4 hr4Var = null;
        f8a f8aVar = this.b;
        if (sp4Var2 != null) {
            hr4 hr4Var2 = (hr4) ((HashMap) f8aVar.b).get(sp4Var2.e);
            if (hr4Var2 == null) {
                StringBuilder sb = new StringBuilder("Fragment ");
                sb.append(sp4Var);
                sp4 sp4Var3 = sp4Var.h;
                sb.append(" declared target fragment ");
                sb.append(sp4Var3);
                sb.append(" that does not belong to this FragmentManager!");
                throw new IllegalStateException(sb.toString());
            }
            sp4Var.n = sp4Var.h.e;
            sp4Var.h = null;
            hr4Var = hr4Var2;
        } else {
            String str = sp4Var.n;
            if (str != null && (hr4Var = (hr4) ((HashMap) f8aVar.b).get(str)) == null) {
                StringBuilder sb2 = new StringBuilder("Fragment ");
                sb2.append(sp4Var);
                sb2.append(" declared target fragment ");
                fce.b(b50.k(sb2, sp4Var.n, " that does not belong to this FragmentManager!"));
                return;
            }
        }
        if (hr4Var != null) {
            hr4Var.j();
        }
        uq4 uq4Var = sp4Var.N;
        sp4Var.O = uq4Var.w;
        sp4Var.Q = uq4Var.y;
        cu3 cu3Var = this.a;
        cu3Var.n(sp4Var, false);
        ArrayList arrayList = sp4Var.l0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((pp4) obj).a();
        }
        arrayList.clear();
        sp4Var.P.b(sp4Var.O, sp4Var.h(), sp4Var);
        sp4Var.a = 0;
        sp4Var.Y = false;
        sp4Var.y(sp4Var.O.b);
        if (!sp4Var.Y) {
            zi4.e(sp4Var, " did not call through to super.onAttach()");
            return;
        }
        Iterator it = sp4Var.N.p.iterator();
        while (it.hasNext()) {
            ((yq4) it.next()).a();
        }
        vq4 vq4Var = sp4Var.P;
        vq4Var.H = false;
        vq4Var.I = false;
        vq4Var.O.g = false;
        vq4Var.u(0);
        cu3Var.g(sp4Var, false);
    }

    public final int c() {
        tc3 tc3Var;
        sp4 sp4Var = this.c;
        if (sp4Var.N == null) {
            return sp4Var.a;
        }
        int i = this.e;
        int ordinal = sp4Var.g0.ordinal();
        if (ordinal == 1) {
            i = Math.min(i, 0);
        } else if (ordinal == 2) {
            i = Math.min(i, 1);
        } else if (ordinal == 3) {
            i = Math.min(i, 5);
        } else if (ordinal != 4) {
            i = Math.min(i, -1);
        }
        if (sp4Var.H) {
            boolean z = sp4Var.I;
            int i2 = this.e;
            i = z ? Math.max(i2, 2) : i2 < 4 ? Math.min(i, sp4Var.a) : Math.min(i, 1);
        }
        if (sp4Var.J && sp4Var.Z == null) {
            i = Math.min(i, 4);
        }
        if (!sp4Var.w) {
            i = Math.min(i, 1);
        }
        ViewGroup viewGroup = sp4Var.Z;
        if (viewGroup != null) {
            sp4Var.p().I().getClass();
            Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
            if (tag instanceof tc3) {
                tc3Var = (tc3) tag;
            } else {
                tc3Var = new tc3(viewGroup);
                viewGroup.setTag(R.id.special_effects_controller_view_tag, tc3Var);
            }
            Iterator it = tc3Var.b.iterator();
            if (it.hasNext()) {
                throw null;
            }
            Iterator it2 = tc3Var.c.iterator();
            if (it2.hasNext()) {
                throw null;
            }
        }
        if (sp4Var.x) {
            i = sp4Var.v() ? Math.min(i, 1) : Math.min(i, -1);
        }
        if (sp4Var.a0 && sp4Var.a < 5) {
            i = Math.min(i, 4);
        }
        if (sp4Var.y) {
            i = Math.max(i, 3);
        }
        if (uq4.K(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + i + " for " + sp4Var);
        }
        return i;
    }

    public final void d() {
        boolean K = uq4.K(3);
        sp4 sp4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto CREATED: " + sp4Var);
        }
        Bundle bundle = sp4Var.b;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        if (sp4Var.e0) {
            sp4Var.a = 1;
            sp4Var.L();
            return;
        }
        cu3 cu3Var = this.a;
        cu3Var.o(sp4Var, false);
        sp4Var.P.R();
        sp4Var.a = 1;
        sp4Var.Y = false;
        sp4Var.h0.a(new qp4());
        sp4Var.z(bundle2);
        sp4Var.e0 = true;
        if (!sp4Var.Y) {
            zi4.e(sp4Var, " did not call through to super.onCreate()");
        } else {
            sp4Var.h0.e(h46.ON_CREATE);
            cu3Var.h(sp4Var, false);
        }
    }

    public final void e() {
        String str;
        sp4 sp4Var = this.c;
        if (sp4Var.H) {
            return;
        }
        if (uq4.K(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + sp4Var);
        }
        Bundle bundle = sp4Var.b;
        ViewGroup viewGroup = null;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        LayoutInflater D = sp4Var.D(bundle2);
        ViewGroup viewGroup2 = sp4Var.Z;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i = sp4Var.S;
            if (i != 0) {
                if (i == -1) {
                    throw new IllegalArgumentException("Cannot create fragment " + sp4Var + " for a container view with no id");
                }
                viewGroup = (ViewGroup) sp4Var.N.x.b(i);
                if (viewGroup == null) {
                    if (!sp4Var.K && !sp4Var.J) {
                        try {
                            str = sp4Var.K().getResources().getResourceName(sp4Var.S);
                        } catch (Resources.NotFoundException unused) {
                            str = "unknown";
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(sp4Var.S) + " (" + str + ") for fragment " + sp4Var);
                    }
                } else if (!(viewGroup instanceof wp4)) {
                    ir4 ir4Var = jr4.a;
                    jr4.b(new zq4(sp4Var, "Attempting to add fragment " + sp4Var + " to container " + viewGroup + " which is not a FragmentContainerView"));
                    jr4.a(sp4Var).getClass();
                }
            }
        }
        sp4Var.Z = viewGroup;
        sp4Var.J(D, viewGroup, bundle2);
        sp4Var.a = 2;
    }

    public final void f() {
        sp4 s;
        boolean K = uq4.K(3);
        sp4 sp4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom CREATED: " + sp4Var);
        }
        boolean z = true;
        int i = 0;
        boolean z2 = sp4Var.x && !sp4Var.v();
        f8a f8aVar = this.b;
        if (z2) {
            f8aVar.v0(sp4Var.e, null);
        } else {
            xq4 xq4Var = (xq4) f8aVar.d;
            if (!((xq4Var.b.containsKey(sp4Var.e) && xq4Var.e) ? xq4Var.f : true)) {
                String str = sp4Var.n;
                if (str != null && (s = f8aVar.s(str)) != null && s.W) {
                    sp4Var.h = s;
                }
                sp4Var.a = 0;
                return;
            }
        }
        up4 up4Var = sp4Var.O;
        if (up4Var != null) {
            z = ((xq4) f8aVar.d).f;
        } else {
            Context context = up4Var.b;
            if (context instanceof Activity) {
                z = true ^ ((Activity) context).isChangingConfigurations();
            }
        }
        if (z2 || z) {
            ((xq4) f8aVar.d).c(sp4Var, false);
        }
        sp4Var.P.l();
        sp4Var.h0.e(h46.ON_DESTROY);
        sp4Var.a = 0;
        sp4Var.Y = false;
        sp4Var.e0 = false;
        sp4Var.A();
        if (!sp4Var.Y) {
            zi4.e(sp4Var, " did not call through to super.onDestroy()");
            return;
        }
        this.a.k(sp4Var, false);
        ArrayList A = f8aVar.A();
        int size = A.size();
        while (i < size) {
            Object obj = A.get(i);
            i++;
            hr4 hr4Var = (hr4) obj;
            if (hr4Var != null) {
                sp4 sp4Var2 = hr4Var.c;
                if (sp4Var.e.equals(sp4Var2.n)) {
                    sp4Var2.h = sp4Var;
                    sp4Var2.n = null;
                }
            }
        }
        String str2 = sp4Var.n;
        if (str2 != null) {
            sp4Var.h = f8aVar.s(str2);
        }
        f8aVar.g0(this);
    }

    public final void g() {
        boolean K = uq4.K(3);
        sp4 sp4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + sp4Var);
        }
        sp4Var.P.u(1);
        sp4Var.a = 1;
        sp4Var.Y = false;
        sp4Var.B();
        if (!sp4Var.Y) {
            zi4.e(sp4Var, " did not call through to super.onDestroyView()");
            return;
        }
        tma tmaVar = ((cc6) new pqf(sp4Var.f(), cc6.d).a(cc6.class)).b;
        int i = tmaVar.c;
        for (int i2 = 0; i2 < i; i2++) {
            ((bc6) tmaVar.b[i2]).j();
        }
        sp4Var.L = false;
        this.a.w(sp4Var, false);
        sp4Var.Z = null;
        sp4Var.i0.i(null);
        sp4Var.I = false;
    }

    public final void h() {
        boolean K = uq4.K(3);
        sp4 sp4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + sp4Var);
        }
        sp4Var.a = -1;
        sp4Var.Y = false;
        sp4Var.C();
        if (!sp4Var.Y) {
            zi4.e(sp4Var, " did not call through to super.onDetach()");
            return;
        }
        vq4 vq4Var = sp4Var.P;
        if (!vq4Var.J) {
            vq4Var.l();
            sp4Var.P = new vq4();
        }
        this.a.l(sp4Var, false);
        sp4Var.a = -1;
        sp4Var.O = null;
        sp4Var.Q = null;
        sp4Var.N = null;
        if (!sp4Var.x || sp4Var.v()) {
            xq4 xq4Var = (xq4) this.b.d;
            if (!((xq4Var.b.containsKey(sp4Var.e) && xq4Var.e) ? xq4Var.f : true)) {
                return;
            }
        }
        if (uq4.K(3)) {
            Log.d("FragmentManager", "initState called for fragment: " + sp4Var);
        }
        sp4Var.s();
    }

    public final void i() {
        sp4 sp4Var = this.c;
        if (sp4Var.H && sp4Var.I && !sp4Var.L) {
            if (uq4.K(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + sp4Var);
            }
            Bundle bundle = sp4Var.b;
            Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
            sp4Var.J(sp4Var.D(bundle2), null, bundle2);
        }
    }

    public final void j() {
        f8a f8aVar = this.b;
        boolean z = this.d;
        sp4 sp4Var = this.c;
        if (z) {
            if (uq4.K(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + sp4Var);
                return;
            }
            return;
        }
        try {
            this.d = true;
            boolean z2 = false;
            while (true) {
                int c = c();
                int i = sp4Var.a;
                if (c == i) {
                    if (!z2 && i == -1 && sp4Var.x && !sp4Var.v()) {
                        if (uq4.K(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + sp4Var);
                        }
                        ((xq4) f8aVar.d).c(sp4Var, true);
                        f8aVar.g0(this);
                        if (uq4.K(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + sp4Var);
                        }
                        sp4Var.s();
                    }
                    if (sp4Var.d0) {
                        uq4 uq4Var = sp4Var.N;
                        if (uq4Var != null && sp4Var.w && uq4.L(sp4Var)) {
                            uq4Var.G = true;
                        }
                        sp4Var.d0 = false;
                        sp4Var.P.o();
                    }
                    return;
                }
                if (c <= i) {
                    switch (i - 1) {
                        case -1:
                            h();
                            break;
                        case 0:
                            f();
                            break;
                        case 1:
                            g();
                            sp4Var.a = 1;
                            break;
                        case 2:
                            sp4Var.I = false;
                            sp4Var.a = 2;
                            break;
                        case 3:
                            if (uq4.K(3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + sp4Var);
                            }
                            sp4Var.a = 3;
                            break;
                        case 4:
                            o();
                            break;
                        case 5:
                            sp4Var.a = 5;
                            break;
                        case 6:
                            k();
                            break;
                    }
                } else {
                    switch (i + 1) {
                        case 0:
                            b();
                            break;
                        case 1:
                            d();
                            break;
                        case 2:
                            i();
                            e();
                            break;
                        case 3:
                            a();
                            break;
                        case 4:
                            sp4Var.a = 4;
                            break;
                        case 5:
                            n();
                            break;
                        case 6:
                            sp4Var.a = 6;
                            break;
                        case 7:
                            m();
                            break;
                    }
                }
                z2 = true;
            }
        } finally {
            this.d = false;
        }
    }

    public final void k() {
        boolean K = uq4.K(3);
        sp4 sp4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom RESUMED: " + sp4Var);
        }
        sp4Var.P.u(5);
        sp4Var.h0.e(h46.ON_PAUSE);
        sp4Var.a = 6;
        sp4Var.Y = false;
        sp4Var.E();
        if (sp4Var.Y) {
            this.a.m(sp4Var, false);
        } else {
            zi4.e(sp4Var, " did not call through to super.onPause()");
        }
    }

    public final void l(ClassLoader classLoader) {
        sp4 sp4Var = this.c;
        Bundle bundle = sp4Var.b;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
            if (sp4Var.b.getBundle("savedInstanceState") == null) {
                sp4Var.b.putBundle("savedInstanceState", new Bundle());
            }
            try {
                sp4Var.c = sp4Var.b.getSparseParcelableArray("viewState");
                sp4Var.d = sp4Var.b.getBundle("viewRegistryState");
                gr4 gr4Var = (gr4) sp4Var.b.getParcelable("state");
                if (gr4Var != null) {
                    sp4Var.n = gr4Var.y;
                    sp4Var.r = gr4Var.H;
                    sp4Var.b0 = gr4Var.I;
                }
                if (sp4Var.b0) {
                    return;
                }
                sp4Var.a0 = true;
            } catch (BadParcelableException e) {
                throw new IllegalStateException("Failed to restore view hierarchy state for fragment " + sp4Var, e);
            }
        }
    }

    public final void m() {
        boolean K = uq4.K(3);
        sp4 sp4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto RESUMED: " + sp4Var);
        }
        rp4 rp4Var = sp4Var.c0;
        View view = rp4Var == null ? null : rp4Var.i;
        if (view != null) {
            for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            }
        }
        sp4Var.j().i = null;
        sp4Var.P.R();
        sp4Var.P.A(true);
        sp4Var.a = 7;
        sp4Var.Y = false;
        sp4Var.F();
        if (!sp4Var.Y) {
            zi4.e(sp4Var, " did not call through to super.onResume()");
            return;
        }
        sp4Var.h0.e(h46.ON_RESUME);
        vq4 vq4Var = sp4Var.P;
        vq4Var.H = false;
        vq4Var.I = false;
        vq4Var.O.g = false;
        vq4Var.u(7);
        this.a.r(sp4Var, false);
        this.b.v0(sp4Var.e, null);
        sp4Var.b = null;
        sp4Var.c = null;
        sp4Var.d = null;
    }

    public final void n() {
        boolean K = uq4.K(3);
        sp4 sp4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto STARTED: " + sp4Var);
        }
        sp4Var.P.R();
        sp4Var.P.A(true);
        sp4Var.a = 5;
        sp4Var.Y = false;
        sp4Var.H();
        if (!sp4Var.Y) {
            zi4.e(sp4Var, " did not call through to super.onStart()");
            return;
        }
        sp4Var.h0.e(h46.ON_START);
        vq4 vq4Var = sp4Var.P;
        vq4Var.H = false;
        vq4Var.I = false;
        vq4Var.O.g = false;
        vq4Var.u(5);
        this.a.u(sp4Var, false);
    }

    public final void o() {
        boolean K = uq4.K(3);
        sp4 sp4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom STARTED: " + sp4Var);
        }
        vq4 vq4Var = sp4Var.P;
        vq4Var.I = true;
        vq4Var.O.g = true;
        vq4Var.u(4);
        sp4Var.h0.e(h46.ON_STOP);
        sp4Var.a = 4;
        sp4Var.Y = false;
        sp4Var.I();
        if (sp4Var.Y) {
            this.a.v(sp4Var, false);
        } else {
            zi4.e(sp4Var, " did not call through to super.onStop()");
        }
    }

    public hr4(cu3 cu3Var, f8a f8aVar, sp4 sp4Var) {
        this.a = cu3Var;
        this.b = f8aVar;
        this.c = sp4Var;
    }

    public hr4(cu3 cu3Var, f8a f8aVar, sp4 sp4Var, Bundle bundle) {
        this.a = cu3Var;
        this.b = f8aVar;
        this.c = sp4Var;
        sp4Var.c = null;
        sp4Var.d = null;
        sp4Var.M = 0;
        sp4Var.I = false;
        sp4Var.w = false;
        sp4 sp4Var2 = sp4Var.h;
        sp4Var.n = sp4Var2 != null ? sp4Var2.e : null;
        sp4Var.h = null;
        sp4Var.b = bundle;
        sp4Var.f = bundle.getBundle("arguments");
    }
}
