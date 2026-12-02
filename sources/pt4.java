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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class pt4 {
    public final tp4 a;
    public final hea b;
    public final zr4 c;
    public boolean d = false;
    public int e = -1;

    public pt4(tp4 tp4Var, hea heaVar, ClassLoader classLoader, ws4 ws4Var, Bundle bundle) {
        this.a = tp4Var;
        this.b = heaVar;
        ot4 ot4Var = (ot4) bundle.getParcelable("state");
        zr4 a = ws4Var.a(ot4Var.a);
        a.e = ot4Var.b;
        a.E = ot4Var.c;
        a.G = ot4Var.d;
        a.H = true;
        a.O = ot4Var.e;
        a.P = ot4Var.f;
        a.Q = ot4Var.h;
        a.T = ot4Var.n;
        a.x = ot4Var.r;
        a.S = ot4Var.s;
        a.R = ot4Var.w;
        a.d0 = w66.values()[ot4Var.x];
        a.n = ot4Var.y;
        a.r = ot4Var.E;
        a.Y = ot4Var.F;
        this.c = a;
        a.b = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        a.N(bundle2);
        if (ct4.K(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + a);
        }
    }

    public final void a() {
        boolean K = ct4.K(3);
        zr4 zr4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + zr4Var);
        }
        Bundle bundle = zr4Var.b;
        if (bundle != null) {
            bundle.getBundle("savedInstanceState");
        }
        zr4Var.M.R();
        zr4Var.a = 3;
        zr4Var.V = false;
        zr4Var.w();
        if (!zr4Var.V) {
            el4.f(zr4Var, " did not call through to super.onActivityCreated()");
            return;
        }
        if (ct4.K(3)) {
            Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + zr4Var);
        }
        zr4Var.b = null;
        dt4 dt4Var = zr4Var.M;
        dt4Var.H = false;
        dt4Var.I = false;
        dt4Var.O.g = false;
        dt4Var.u(4);
        this.a.b(zr4Var, false);
    }

    public final void b() {
        boolean K = ct4.K(3);
        zr4 zr4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto ATTACHED: " + zr4Var);
        }
        zr4 zr4Var2 = zr4Var.h;
        pt4 pt4Var = null;
        hea heaVar = this.b;
        if (zr4Var2 != null) {
            pt4 pt4Var2 = (pt4) ((HashMap) heaVar.b).get(zr4Var2.e);
            if (pt4Var2 == null) {
                StringBuilder sb = new StringBuilder("Fragment ");
                sb.append(zr4Var);
                zr4 zr4Var3 = zr4Var.h;
                sb.append(" declared target fragment ");
                sb.append(zr4Var3);
                sb.append(" that does not belong to this FragmentManager!");
                throw new IllegalStateException(sb.toString());
            }
            zr4Var.n = zr4Var.h.e;
            zr4Var.h = null;
            pt4Var = pt4Var2;
        } else {
            String str = zr4Var.n;
            if (str != null && (pt4Var = (pt4) ((HashMap) heaVar.b).get(str)) == null) {
                StringBuilder sb2 = new StringBuilder("Fragment ");
                sb2.append(zr4Var);
                sb2.append(" declared target fragment ");
                knb.g(z00.k(sb2, zr4Var.n, " that does not belong to this FragmentManager!"));
                return;
            }
        }
        if (pt4Var != null) {
            pt4Var.j();
        }
        ct4 ct4Var = zr4Var.K;
        zr4Var.L = ct4Var.w;
        zr4Var.N = ct4Var.y;
        tp4 tp4Var = this.a;
        tp4Var.J(zr4Var, false);
        ArrayList arrayList = zr4Var.i0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((wr4) obj).a();
        }
        arrayList.clear();
        zr4Var.M.b(zr4Var.L, zr4Var.h(), zr4Var);
        zr4Var.a = 0;
        zr4Var.V = false;
        zr4Var.y(zr4Var.L.b);
        if (!zr4Var.V) {
            el4.f(zr4Var, " did not call through to super.onAttach()");
            return;
        }
        Iterator it = zr4Var.K.p.iterator();
        while (it.hasNext()) {
            ((gt4) it.next()).a();
        }
        dt4 dt4Var = zr4Var.M;
        dt4Var.H = false;
        dt4Var.I = false;
        dt4Var.O.g = false;
        dt4Var.u(0);
        tp4Var.i(zr4Var, false);
    }

    public final int c() {
        se3 se3Var;
        zr4 zr4Var = this.c;
        if (zr4Var.K == null) {
            return zr4Var.a;
        }
        int i = this.e;
        int ordinal = zr4Var.d0.ordinal();
        if (ordinal == 1) {
            i = Math.min(i, 0);
        } else if (ordinal == 2) {
            i = Math.min(i, 1);
        } else if (ordinal == 3) {
            i = Math.min(i, 5);
        } else if (ordinal != 4) {
            i = Math.min(i, -1);
        }
        if (zr4Var.E) {
            boolean z = zr4Var.F;
            int i2 = this.e;
            i = z ? Math.max(i2, 2) : i2 < 4 ? Math.min(i, zr4Var.a) : Math.min(i, 1);
        }
        if (zr4Var.G && zr4Var.W == null) {
            i = Math.min(i, 4);
        }
        if (!zr4Var.w) {
            i = Math.min(i, 1);
        }
        ViewGroup viewGroup = zr4Var.W;
        if (viewGroup != null) {
            zr4Var.p().I().getClass();
            Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
            if (tag instanceof se3) {
                se3Var = (se3) tag;
            } else {
                se3Var = new se3(viewGroup);
                viewGroup.setTag(R.id.special_effects_controller_view_tag, se3Var);
            }
            Iterator it = se3Var.b.iterator();
            if (it.hasNext()) {
                throw null;
            }
            Iterator it2 = se3Var.c.iterator();
            if (it2.hasNext()) {
                throw null;
            }
        }
        if (zr4Var.x) {
            i = zr4Var.v() ? Math.min(i, 1) : Math.min(i, -1);
        }
        if (zr4Var.X && zr4Var.a < 5) {
            i = Math.min(i, 4);
        }
        if (zr4Var.y) {
            i = Math.max(i, 3);
        }
        if (ct4.K(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + i + " for " + zr4Var);
        }
        return i;
    }

    public final void d() {
        boolean K = ct4.K(3);
        zr4 zr4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto CREATED: " + zr4Var);
        }
        Bundle bundle = zr4Var.b;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        if (zr4Var.b0) {
            zr4Var.a = 1;
            zr4Var.L();
            return;
        }
        tp4 tp4Var = this.a;
        tp4Var.L(zr4Var, false);
        zr4Var.M.R();
        zr4Var.a = 1;
        zr4Var.V = false;
        zr4Var.e0.a(new xr4());
        zr4Var.z(bundle2);
        zr4Var.b0 = true;
        if (!zr4Var.V) {
            el4.f(zr4Var, " did not call through to super.onCreate()");
        } else {
            zr4Var.e0.e(v66.ON_CREATE);
            tp4Var.m(zr4Var, false);
        }
    }

    public final void e() {
        String str;
        zr4 zr4Var = this.c;
        if (zr4Var.E) {
            return;
        }
        if (ct4.K(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + zr4Var);
        }
        Bundle bundle = zr4Var.b;
        ViewGroup viewGroup = null;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        LayoutInflater D = zr4Var.D(bundle2);
        ViewGroup viewGroup2 = zr4Var.W;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i = zr4Var.P;
            if (i != 0) {
                if (i == -1) {
                    throw new IllegalArgumentException("Cannot create fragment " + zr4Var + " for a container view with no id");
                }
                viewGroup = (ViewGroup) zr4Var.K.x.b(i);
                if (viewGroup == null) {
                    if (!zr4Var.H && !zr4Var.G) {
                        try {
                            str = zr4Var.K().getResources().getResourceName(zr4Var.P);
                        } catch (Resources.NotFoundException unused) {
                            str = "unknown";
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(zr4Var.P) + " (" + str + ") for fragment " + zr4Var);
                    }
                } else if (!(viewGroup instanceof ds4)) {
                    qt4 qt4Var = rt4.a;
                    rt4.b(new ht4(zr4Var, "Attempting to add fragment " + zr4Var + " to container " + viewGroup + " which is not a FragmentContainerView"));
                    rt4.a(zr4Var).getClass();
                }
            }
        }
        zr4Var.W = viewGroup;
        zr4Var.J(D, viewGroup, bundle2);
        zr4Var.a = 2;
    }

    public final void f() {
        zr4 m;
        boolean K = ct4.K(3);
        zr4 zr4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom CREATED: " + zr4Var);
        }
        boolean z = true;
        int i = 0;
        boolean z2 = zr4Var.x && !zr4Var.v();
        hea heaVar = this.b;
        if (z2) {
            heaVar.H(zr4Var.e, null);
        } else {
            ft4 ft4Var = (ft4) heaVar.d;
            if (!((ft4Var.b.containsKey(zr4Var.e) && ft4Var.e) ? ft4Var.f : true)) {
                String str = zr4Var.n;
                if (str != null && (m = heaVar.m(str)) != null && m.T) {
                    zr4Var.h = m;
                }
                zr4Var.a = 0;
                return;
            }
        }
        bs4 bs4Var = zr4Var.L;
        if (bs4Var != null) {
            z = ((ft4) heaVar.d).f;
        } else {
            Context context = bs4Var.b;
            if (context instanceof Activity) {
                z = true ^ ((Activity) context).isChangingConfigurations();
            }
        }
        if (z2 || z) {
            ((ft4) heaVar.d).c(zr4Var, false);
        }
        zr4Var.M.l();
        zr4Var.e0.e(v66.ON_DESTROY);
        zr4Var.a = 0;
        zr4Var.V = false;
        zr4Var.b0 = false;
        zr4Var.A();
        if (!zr4Var.V) {
            el4.f(zr4Var, " did not call through to super.onDestroy()");
            return;
        }
        this.a.o(zr4Var, false);
        ArrayList p = heaVar.p();
        int size = p.size();
        while (i < size) {
            Object obj = p.get(i);
            i++;
            pt4 pt4Var = (pt4) obj;
            if (pt4Var != null) {
                zr4 zr4Var2 = pt4Var.c;
                if (zr4Var.e.equals(zr4Var2.n)) {
                    zr4Var2.h = zr4Var;
                    zr4Var2.n = null;
                }
            }
        }
        String str2 = zr4Var.n;
        if (str2 != null) {
            zr4Var.h = heaVar.m(str2);
        }
        heaVar.x(this);
    }

    public final void g() {
        boolean K = ct4.K(3);
        zr4 zr4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + zr4Var);
        }
        zr4Var.M.u(1);
        zr4Var.a = 1;
        zr4Var.V = false;
        zr4Var.B();
        if (!zr4Var.V) {
            el4.f(zr4Var, " did not call through to super.onDestroyView()");
            return;
        }
        dua duaVar = ((te6) new yc9(zr4Var.f(), te6.d).m(te6.class)).b;
        int i = duaVar.c;
        for (int i2 = 0; i2 < i; i2++) {
            ((se6) duaVar.b[i2]).j();
        }
        zr4Var.I = false;
        this.a.U(zr4Var, false);
        zr4Var.W = null;
        zr4Var.f0.i(null);
        zr4Var.F = false;
    }

    public final void h() {
        boolean K = ct4.K(3);
        zr4 zr4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + zr4Var);
        }
        zr4Var.a = -1;
        zr4Var.V = false;
        zr4Var.C();
        if (!zr4Var.V) {
            el4.f(zr4Var, " did not call through to super.onDetach()");
            return;
        }
        dt4 dt4Var = zr4Var.M;
        if (!dt4Var.J) {
            dt4Var.l();
            zr4Var.M = new dt4();
        }
        this.a.H(zr4Var, false);
        zr4Var.a = -1;
        zr4Var.L = null;
        zr4Var.N = null;
        zr4Var.K = null;
        if (!zr4Var.x || zr4Var.v()) {
            ft4 ft4Var = (ft4) this.b.d;
            if (!((ft4Var.b.containsKey(zr4Var.e) && ft4Var.e) ? ft4Var.f : true)) {
                return;
            }
        }
        if (ct4.K(3)) {
            Log.d("FragmentManager", "initState called for fragment: " + zr4Var);
        }
        zr4Var.s();
    }

    public final void i() {
        zr4 zr4Var = this.c;
        if (zr4Var.E && zr4Var.F && !zr4Var.I) {
            if (ct4.K(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + zr4Var);
            }
            Bundle bundle = zr4Var.b;
            Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
            zr4Var.J(zr4Var.D(bundle2), null, bundle2);
        }
    }

    public final void j() {
        hea heaVar = this.b;
        boolean z = this.d;
        zr4 zr4Var = this.c;
        if (z) {
            if (ct4.K(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + zr4Var);
                return;
            }
            return;
        }
        try {
            this.d = true;
            boolean z2 = false;
            while (true) {
                int c = c();
                int i = zr4Var.a;
                if (c == i) {
                    if (!z2 && i == -1 && zr4Var.x && !zr4Var.v()) {
                        if (ct4.K(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + zr4Var);
                        }
                        ((ft4) heaVar.d).c(zr4Var, true);
                        heaVar.x(this);
                        if (ct4.K(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + zr4Var);
                        }
                        zr4Var.s();
                    }
                    if (zr4Var.a0) {
                        ct4 ct4Var = zr4Var.K;
                        if (ct4Var != null && zr4Var.w && ct4.L(zr4Var)) {
                            ct4Var.G = true;
                        }
                        zr4Var.a0 = false;
                        zr4Var.M.o();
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
                            zr4Var.a = 1;
                            break;
                        case 2:
                            zr4Var.F = false;
                            zr4Var.a = 2;
                            break;
                        case 3:
                            if (ct4.K(3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + zr4Var);
                            }
                            zr4Var.a = 3;
                            break;
                        case 4:
                            o();
                            break;
                        case 5:
                            zr4Var.a = 5;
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
                            zr4Var.a = 4;
                            break;
                        case 5:
                            n();
                            break;
                        case 6:
                            zr4Var.a = 6;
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
        boolean K = ct4.K(3);
        zr4 zr4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom RESUMED: " + zr4Var);
        }
        zr4Var.M.u(5);
        zr4Var.e0.e(v66.ON_PAUSE);
        zr4Var.a = 6;
        zr4Var.V = false;
        zr4Var.E();
        if (zr4Var.V) {
            this.a.I(zr4Var, false);
        } else {
            el4.f(zr4Var, " did not call through to super.onPause()");
        }
    }

    public final void l(ClassLoader classLoader) {
        zr4 zr4Var = this.c;
        Bundle bundle = zr4Var.b;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
            if (zr4Var.b.getBundle("savedInstanceState") == null) {
                zr4Var.b.putBundle("savedInstanceState", new Bundle());
            }
            try {
                zr4Var.c = zr4Var.b.getSparseParcelableArray("viewState");
                zr4Var.d = zr4Var.b.getBundle("viewRegistryState");
                ot4 ot4Var = (ot4) zr4Var.b.getParcelable("state");
                if (ot4Var != null) {
                    zr4Var.n = ot4Var.y;
                    zr4Var.r = ot4Var.E;
                    zr4Var.Y = ot4Var.F;
                }
                if (zr4Var.Y) {
                    return;
                }
                zr4Var.X = true;
            } catch (BadParcelableException e) {
                throw new IllegalStateException("Failed to restore view hierarchy state for fragment " + zr4Var, e);
            }
        }
    }

    public final void m() {
        boolean K = ct4.K(3);
        zr4 zr4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto RESUMED: " + zr4Var);
        }
        yr4 yr4Var = zr4Var.Z;
        View view = yr4Var == null ? null : yr4Var.i;
        if (view != null) {
            for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            }
        }
        zr4Var.j().i = null;
        zr4Var.M.R();
        zr4Var.M.A(true);
        zr4Var.a = 7;
        zr4Var.V = false;
        zr4Var.F();
        if (!zr4Var.V) {
            el4.f(zr4Var, " did not call through to super.onResume()");
            return;
        }
        zr4Var.e0.e(v66.ON_RESUME);
        dt4 dt4Var = zr4Var.M;
        dt4Var.H = false;
        dt4Var.I = false;
        dt4Var.O.g = false;
        dt4Var.u(7);
        this.a.N(zr4Var, false);
        this.b.H(zr4Var.e, null);
        zr4Var.b = null;
        zr4Var.c = null;
        zr4Var.d = null;
    }

    public final void n() {
        boolean K = ct4.K(3);
        zr4 zr4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto STARTED: " + zr4Var);
        }
        zr4Var.M.R();
        zr4Var.M.A(true);
        zr4Var.a = 5;
        zr4Var.V = false;
        zr4Var.H();
        if (!zr4Var.V) {
            el4.f(zr4Var, " did not call through to super.onStart()");
            return;
        }
        zr4Var.e0.e(v66.ON_START);
        dt4 dt4Var = zr4Var.M;
        dt4Var.H = false;
        dt4Var.I = false;
        dt4Var.O.g = false;
        dt4Var.u(5);
        this.a.R(zr4Var, false);
    }

    public final void o() {
        boolean K = ct4.K(3);
        zr4 zr4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom STARTED: " + zr4Var);
        }
        dt4 dt4Var = zr4Var.M;
        dt4Var.I = true;
        dt4Var.O.g = true;
        dt4Var.u(4);
        zr4Var.e0.e(v66.ON_STOP);
        zr4Var.a = 4;
        zr4Var.V = false;
        zr4Var.I();
        if (zr4Var.V) {
            this.a.T(zr4Var, false);
        } else {
            el4.f(zr4Var, " did not call through to super.onStop()");
        }
    }

    public pt4(tp4 tp4Var, hea heaVar, zr4 zr4Var) {
        this.a = tp4Var;
        this.b = heaVar;
        this.c = zr4Var;
    }

    public pt4(tp4 tp4Var, hea heaVar, zr4 zr4Var, Bundle bundle) {
        this.a = tp4Var;
        this.b = heaVar;
        this.c = zr4Var;
        zr4Var.c = null;
        zr4Var.d = null;
        zr4Var.J = 0;
        zr4Var.F = false;
        zr4Var.w = false;
        zr4 zr4Var2 = zr4Var.h;
        zr4Var.n = zr4Var2 != null ? zr4Var2.e : null;
        zr4Var.h = null;
        zr4Var.b = bundle;
        zr4Var.f = bundle.getBundle("arguments");
    }
}
