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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class qt4 {
    public final up4 a;
    public final hea b;
    public final as4 c;
    public boolean d = false;
    public int e = -1;

    public qt4(up4 up4Var, hea heaVar, ClassLoader classLoader, xs4 xs4Var, Bundle bundle) {
        this.a = up4Var;
        this.b = heaVar;
        pt4 pt4Var = (pt4) bundle.getParcelable("state");
        as4 a = xs4Var.a(pt4Var.a);
        a.e = pt4Var.b;
        a.E = pt4Var.c;
        a.G = pt4Var.d;
        a.H = true;
        a.O = pt4Var.e;
        a.P = pt4Var.f;
        a.Q = pt4Var.h;
        a.T = pt4Var.n;
        a.x = pt4Var.r;
        a.S = pt4Var.s;
        a.R = pt4Var.w;
        a.d0 = x66.values()[pt4Var.x];
        a.n = pt4Var.y;
        a.r = pt4Var.E;
        a.Y = pt4Var.F;
        this.c = a;
        a.b = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        a.N(bundle2);
        if (dt4.K(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + a);
        }
    }

    public final void a() {
        boolean K = dt4.K(3);
        as4 as4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + as4Var);
        }
        Bundle bundle = as4Var.b;
        if (bundle != null) {
            bundle.getBundle("savedInstanceState");
        }
        as4Var.M.R();
        as4Var.a = 3;
        as4Var.V = false;
        as4Var.w();
        if (!as4Var.V) {
            el4.f(as4Var, " did not call through to super.onActivityCreated()");
            return;
        }
        if (dt4.K(3)) {
            Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + as4Var);
        }
        as4Var.b = null;
        et4 et4Var = as4Var.M;
        et4Var.H = false;
        et4Var.I = false;
        et4Var.O.g = false;
        et4Var.u(4);
        this.a.b(as4Var, false);
    }

    public final void b() {
        boolean K = dt4.K(3);
        as4 as4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto ATTACHED: " + as4Var);
        }
        as4 as4Var2 = as4Var.h;
        qt4 qt4Var = null;
        hea heaVar = this.b;
        if (as4Var2 != null) {
            qt4 qt4Var2 = (qt4) ((HashMap) heaVar.b).get(as4Var2.e);
            if (qt4Var2 == null) {
                StringBuilder sb = new StringBuilder("Fragment ");
                sb.append(as4Var);
                as4 as4Var3 = as4Var.h;
                sb.append(" declared target fragment ");
                sb.append(as4Var3);
                sb.append(" that does not belong to this FragmentManager!");
                throw new IllegalStateException(sb.toString());
            }
            as4Var.n = as4Var.h.e;
            as4Var.h = null;
            qt4Var = qt4Var2;
        } else {
            String str = as4Var.n;
            if (str != null && (qt4Var = (qt4) ((HashMap) heaVar.b).get(str)) == null) {
                StringBuilder sb2 = new StringBuilder("Fragment ");
                sb2.append(as4Var);
                sb2.append(" declared target fragment ");
                knb.g(a10.k(sb2, as4Var.n, " that does not belong to this FragmentManager!"));
                return;
            }
        }
        if (qt4Var != null) {
            qt4Var.j();
        }
        dt4 dt4Var = as4Var.K;
        as4Var.L = dt4Var.w;
        as4Var.N = dt4Var.y;
        up4 up4Var = this.a;
        up4Var.J(as4Var, false);
        ArrayList arrayList = as4Var.i0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((xr4) obj).a();
        }
        arrayList.clear();
        as4Var.M.b(as4Var.L, as4Var.h(), as4Var);
        as4Var.a = 0;
        as4Var.V = false;
        as4Var.y(as4Var.L.b);
        if (!as4Var.V) {
            el4.f(as4Var, " did not call through to super.onAttach()");
            return;
        }
        Iterator it = as4Var.K.p.iterator();
        while (it.hasNext()) {
            ((ht4) it.next()).a();
        }
        et4 et4Var = as4Var.M;
        et4Var.H = false;
        et4Var.I = false;
        et4Var.O.g = false;
        et4Var.u(0);
        up4Var.i(as4Var, false);
    }

    public final int c() {
        te3 te3Var;
        as4 as4Var = this.c;
        if (as4Var.K == null) {
            return as4Var.a;
        }
        int i = this.e;
        int ordinal = as4Var.d0.ordinal();
        if (ordinal == 1) {
            i = Math.min(i, 0);
        } else if (ordinal == 2) {
            i = Math.min(i, 1);
        } else if (ordinal == 3) {
            i = Math.min(i, 5);
        } else if (ordinal != 4) {
            i = Math.min(i, -1);
        }
        if (as4Var.E) {
            boolean z = as4Var.F;
            int i2 = this.e;
            i = z ? Math.max(i2, 2) : i2 < 4 ? Math.min(i, as4Var.a) : Math.min(i, 1);
        }
        if (as4Var.G && as4Var.W == null) {
            i = Math.min(i, 4);
        }
        if (!as4Var.w) {
            i = Math.min(i, 1);
        }
        ViewGroup viewGroup = as4Var.W;
        if (viewGroup != null) {
            as4Var.p().I().getClass();
            Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
            if (tag instanceof te3) {
                te3Var = (te3) tag;
            } else {
                te3Var = new te3(viewGroup);
                viewGroup.setTag(R.id.special_effects_controller_view_tag, te3Var);
            }
            Iterator it = te3Var.b.iterator();
            if (it.hasNext()) {
                throw null;
            }
            Iterator it2 = te3Var.c.iterator();
            if (it2.hasNext()) {
                throw null;
            }
        }
        if (as4Var.x) {
            i = as4Var.v() ? Math.min(i, 1) : Math.min(i, -1);
        }
        if (as4Var.X && as4Var.a < 5) {
            i = Math.min(i, 4);
        }
        if (as4Var.y) {
            i = Math.max(i, 3);
        }
        if (dt4.K(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + i + " for " + as4Var);
        }
        return i;
    }

    public final void d() {
        boolean K = dt4.K(3);
        as4 as4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto CREATED: " + as4Var);
        }
        Bundle bundle = as4Var.b;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        if (as4Var.b0) {
            as4Var.a = 1;
            as4Var.L();
            return;
        }
        up4 up4Var = this.a;
        up4Var.L(as4Var, false);
        as4Var.M.R();
        as4Var.a = 1;
        as4Var.V = false;
        as4Var.e0.a(new yr4());
        as4Var.z(bundle2);
        as4Var.b0 = true;
        if (!as4Var.V) {
            el4.f(as4Var, " did not call through to super.onCreate()");
        } else {
            as4Var.e0.e(w66.ON_CREATE);
            up4Var.m(as4Var, false);
        }
    }

    public final void e() {
        String str;
        as4 as4Var = this.c;
        if (as4Var.E) {
            return;
        }
        if (dt4.K(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + as4Var);
        }
        Bundle bundle = as4Var.b;
        ViewGroup viewGroup = null;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        LayoutInflater D = as4Var.D(bundle2);
        ViewGroup viewGroup2 = as4Var.W;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i = as4Var.P;
            if (i != 0) {
                if (i == -1) {
                    throw new IllegalArgumentException("Cannot create fragment " + as4Var + " for a container view with no id");
                }
                viewGroup = (ViewGroup) as4Var.K.x.b(i);
                if (viewGroup == null) {
                    if (!as4Var.H && !as4Var.G) {
                        try {
                            str = as4Var.K().getResources().getResourceName(as4Var.P);
                        } catch (Resources.NotFoundException unused) {
                            str = "unknown";
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(as4Var.P) + " (" + str + ") for fragment " + as4Var);
                    }
                } else if (!(viewGroup instanceof es4)) {
                    rt4 rt4Var = st4.a;
                    st4.b(new it4(as4Var, "Attempting to add fragment " + as4Var + " to container " + viewGroup + " which is not a FragmentContainerView"));
                    st4.a(as4Var).getClass();
                }
            }
        }
        as4Var.W = viewGroup;
        as4Var.J(D, viewGroup, bundle2);
        as4Var.a = 2;
    }

    public final void f() {
        as4 m;
        boolean K = dt4.K(3);
        as4 as4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom CREATED: " + as4Var);
        }
        boolean z = true;
        int i = 0;
        boolean z2 = as4Var.x && !as4Var.v();
        hea heaVar = this.b;
        if (z2) {
            heaVar.H(as4Var.e, null);
        } else {
            gt4 gt4Var = (gt4) heaVar.d;
            if (!((gt4Var.b.containsKey(as4Var.e) && gt4Var.e) ? gt4Var.f : true)) {
                String str = as4Var.n;
                if (str != null && (m = heaVar.m(str)) != null && m.T) {
                    as4Var.h = m;
                }
                as4Var.a = 0;
                return;
            }
        }
        cs4 cs4Var = as4Var.L;
        if (cs4Var != null) {
            z = ((gt4) heaVar.d).f;
        } else {
            Context context = cs4Var.b;
            if (context instanceof Activity) {
                z = true ^ ((Activity) context).isChangingConfigurations();
            }
        }
        if (z2 || z) {
            ((gt4) heaVar.d).c(as4Var, false);
        }
        as4Var.M.l();
        as4Var.e0.e(w66.ON_DESTROY);
        as4Var.a = 0;
        as4Var.V = false;
        as4Var.b0 = false;
        as4Var.A();
        if (!as4Var.V) {
            el4.f(as4Var, " did not call through to super.onDestroy()");
            return;
        }
        this.a.o(as4Var, false);
        ArrayList p = heaVar.p();
        int size = p.size();
        while (i < size) {
            Object obj = p.get(i);
            i++;
            qt4 qt4Var = (qt4) obj;
            if (qt4Var != null) {
                as4 as4Var2 = qt4Var.c;
                if (as4Var.e.equals(as4Var2.n)) {
                    as4Var2.h = as4Var;
                    as4Var2.n = null;
                }
            }
        }
        String str2 = as4Var.n;
        if (str2 != null) {
            as4Var.h = heaVar.m(str2);
        }
        heaVar.x(this);
    }

    public final void g() {
        boolean K = dt4.K(3);
        as4 as4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + as4Var);
        }
        as4Var.M.u(1);
        as4Var.a = 1;
        as4Var.V = false;
        as4Var.B();
        if (!as4Var.V) {
            el4.f(as4Var, " did not call through to super.onDestroyView()");
            return;
        }
        dua duaVar = ((ue6) new yc9(as4Var.f(), ue6.d).m(ue6.class)).b;
        int i = duaVar.c;
        for (int i2 = 0; i2 < i; i2++) {
            ((te6) duaVar.b[i2]).j();
        }
        as4Var.I = false;
        this.a.U(as4Var, false);
        as4Var.W = null;
        as4Var.f0.i(null);
        as4Var.F = false;
    }

    public final void h() {
        boolean K = dt4.K(3);
        as4 as4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + as4Var);
        }
        as4Var.a = -1;
        as4Var.V = false;
        as4Var.C();
        if (!as4Var.V) {
            el4.f(as4Var, " did not call through to super.onDetach()");
            return;
        }
        et4 et4Var = as4Var.M;
        if (!et4Var.J) {
            et4Var.l();
            as4Var.M = new et4();
        }
        this.a.H(as4Var, false);
        as4Var.a = -1;
        as4Var.L = null;
        as4Var.N = null;
        as4Var.K = null;
        if (!as4Var.x || as4Var.v()) {
            gt4 gt4Var = (gt4) this.b.d;
            if (!((gt4Var.b.containsKey(as4Var.e) && gt4Var.e) ? gt4Var.f : true)) {
                return;
            }
        }
        if (dt4.K(3)) {
            Log.d("FragmentManager", "initState called for fragment: " + as4Var);
        }
        as4Var.s();
    }

    public final void i() {
        as4 as4Var = this.c;
        if (as4Var.E && as4Var.F && !as4Var.I) {
            if (dt4.K(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + as4Var);
            }
            Bundle bundle = as4Var.b;
            Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
            as4Var.J(as4Var.D(bundle2), null, bundle2);
        }
    }

    public final void j() {
        hea heaVar = this.b;
        boolean z = this.d;
        as4 as4Var = this.c;
        if (z) {
            if (dt4.K(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + as4Var);
                return;
            }
            return;
        }
        try {
            this.d = true;
            boolean z2 = false;
            while (true) {
                int c = c();
                int i = as4Var.a;
                if (c == i) {
                    if (!z2 && i == -1 && as4Var.x && !as4Var.v()) {
                        if (dt4.K(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + as4Var);
                        }
                        ((gt4) heaVar.d).c(as4Var, true);
                        heaVar.x(this);
                        if (dt4.K(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + as4Var);
                        }
                        as4Var.s();
                    }
                    if (as4Var.a0) {
                        dt4 dt4Var = as4Var.K;
                        if (dt4Var != null && as4Var.w && dt4.L(as4Var)) {
                            dt4Var.G = true;
                        }
                        as4Var.a0 = false;
                        as4Var.M.o();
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
                            as4Var.a = 1;
                            break;
                        case 2:
                            as4Var.F = false;
                            as4Var.a = 2;
                            break;
                        case 3:
                            if (dt4.K(3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + as4Var);
                            }
                            as4Var.a = 3;
                            break;
                        case 4:
                            o();
                            break;
                        case 5:
                            as4Var.a = 5;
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
                            as4Var.a = 4;
                            break;
                        case 5:
                            n();
                            break;
                        case 6:
                            as4Var.a = 6;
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
        boolean K = dt4.K(3);
        as4 as4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom RESUMED: " + as4Var);
        }
        as4Var.M.u(5);
        as4Var.e0.e(w66.ON_PAUSE);
        as4Var.a = 6;
        as4Var.V = false;
        as4Var.E();
        if (as4Var.V) {
            this.a.I(as4Var, false);
        } else {
            el4.f(as4Var, " did not call through to super.onPause()");
        }
    }

    public final void l(ClassLoader classLoader) {
        as4 as4Var = this.c;
        Bundle bundle = as4Var.b;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
            if (as4Var.b.getBundle("savedInstanceState") == null) {
                as4Var.b.putBundle("savedInstanceState", new Bundle());
            }
            try {
                as4Var.c = as4Var.b.getSparseParcelableArray("viewState");
                as4Var.d = as4Var.b.getBundle("viewRegistryState");
                pt4 pt4Var = (pt4) as4Var.b.getParcelable("state");
                if (pt4Var != null) {
                    as4Var.n = pt4Var.y;
                    as4Var.r = pt4Var.E;
                    as4Var.Y = pt4Var.F;
                }
                if (as4Var.Y) {
                    return;
                }
                as4Var.X = true;
            } catch (BadParcelableException e) {
                throw new IllegalStateException("Failed to restore view hierarchy state for fragment " + as4Var, e);
            }
        }
    }

    public final void m() {
        boolean K = dt4.K(3);
        as4 as4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto RESUMED: " + as4Var);
        }
        zr4 zr4Var = as4Var.Z;
        View view = zr4Var == null ? null : zr4Var.i;
        if (view != null) {
            for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            }
        }
        as4Var.j().i = null;
        as4Var.M.R();
        as4Var.M.A(true);
        as4Var.a = 7;
        as4Var.V = false;
        as4Var.F();
        if (!as4Var.V) {
            el4.f(as4Var, " did not call through to super.onResume()");
            return;
        }
        as4Var.e0.e(w66.ON_RESUME);
        et4 et4Var = as4Var.M;
        et4Var.H = false;
        et4Var.I = false;
        et4Var.O.g = false;
        et4Var.u(7);
        this.a.N(as4Var, false);
        this.b.H(as4Var.e, null);
        as4Var.b = null;
        as4Var.c = null;
        as4Var.d = null;
    }

    public final void n() {
        boolean K = dt4.K(3);
        as4 as4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto STARTED: " + as4Var);
        }
        as4Var.M.R();
        as4Var.M.A(true);
        as4Var.a = 5;
        as4Var.V = false;
        as4Var.H();
        if (!as4Var.V) {
            el4.f(as4Var, " did not call through to super.onStart()");
            return;
        }
        as4Var.e0.e(w66.ON_START);
        et4 et4Var = as4Var.M;
        et4Var.H = false;
        et4Var.I = false;
        et4Var.O.g = false;
        et4Var.u(5);
        this.a.R(as4Var, false);
    }

    public final void o() {
        boolean K = dt4.K(3);
        as4 as4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom STARTED: " + as4Var);
        }
        et4 et4Var = as4Var.M;
        et4Var.I = true;
        et4Var.O.g = true;
        et4Var.u(4);
        as4Var.e0.e(w66.ON_STOP);
        as4Var.a = 4;
        as4Var.V = false;
        as4Var.I();
        if (as4Var.V) {
            this.a.T(as4Var, false);
        } else {
            el4.f(as4Var, " did not call through to super.onStop()");
        }
    }

    public qt4(up4 up4Var, hea heaVar, as4 as4Var) {
        this.a = up4Var;
        this.b = heaVar;
        this.c = as4Var;
    }

    public qt4(up4 up4Var, hea heaVar, as4 as4Var, Bundle bundle) {
        this.a = up4Var;
        this.b = heaVar;
        this.c = as4Var;
        as4Var.c = null;
        as4Var.d = null;
        as4Var.J = 0;
        as4Var.F = false;
        as4Var.w = false;
        as4 as4Var2 = as4Var.h;
        as4Var.n = as4Var2 != null ? as4Var2.e : null;
        as4Var.h = null;
        as4Var.b = bundle;
        as4Var.f = bundle.getBundle("arguments");
    }
}
