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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class nz4 {
    public final ts4 a;
    public final jqa b;
    public final xx4 c;
    public boolean d = false;
    public int e = -1;

    public nz4(ts4 ts4Var, jqa jqaVar, ClassLoader classLoader, uy4 uy4Var, Bundle bundle) {
        this.a = ts4Var;
        this.b = jqaVar;
        mz4 mz4Var = (mz4) bundle.getParcelable("state");
        xx4 a = uy4Var.a(mz4Var.a);
        a.e = mz4Var.b;
        a.H = mz4Var.c;
        a.J = mz4Var.d;
        a.K = true;
        a.R = mz4Var.e;
        a.S = mz4Var.f;
        a.T = mz4Var.h;
        a.W = mz4Var.n;
        a.x = mz4Var.r;
        a.V = mz4Var.s;
        a.U = mz4Var.w;
        a.g0 = uf6.values()[mz4Var.x];
        a.n = mz4Var.y;
        a.r = mz4Var.H;
        a.b0 = mz4Var.I;
        this.c = a;
        a.b = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        a.N(bundle2);
        if (az4.K(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + a);
        }
    }

    public final void a() {
        boolean K = az4.K(3);
        xx4 xx4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + xx4Var);
        }
        Bundle bundle = xx4Var.b;
        if (bundle != null) {
            bundle.getBundle("savedInstanceState");
        }
        xx4Var.P.R();
        xx4Var.a = 3;
        xx4Var.Y = false;
        xx4Var.w();
        if (!xx4Var.Y) {
            zq4.d(xx4Var, " did not call through to super.onActivityCreated()");
            return;
        }
        if (az4.K(3)) {
            Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + xx4Var);
        }
        xx4Var.b = null;
        bz4 bz4Var = xx4Var.P;
        bz4Var.H = false;
        bz4Var.I = false;
        bz4Var.O.g = false;
        bz4Var.u(4);
        this.a.q(xx4Var, false);
    }

    public final void b() {
        boolean K = az4.K(3);
        xx4 xx4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto ATTACHED: " + xx4Var);
        }
        xx4 xx4Var2 = xx4Var.h;
        nz4 nz4Var = null;
        jqa jqaVar = this.b;
        if (xx4Var2 != null) {
            nz4 nz4Var2 = (nz4) ((HashMap) jqaVar.c).get(xx4Var2.e);
            if (nz4Var2 == null) {
                StringBuilder sb = new StringBuilder("Fragment ");
                sb.append(xx4Var);
                xx4 xx4Var3 = xx4Var.h;
                sb.append(" declared target fragment ");
                sb.append(xx4Var3);
                sb.append(" that does not belong to this FragmentManager!");
                throw new IllegalStateException(sb.toString());
            }
            xx4Var.n = xx4Var.h.e;
            xx4Var.h = null;
            nz4Var = nz4Var2;
        } else {
            String str = xx4Var.n;
            if (str != null && (nz4Var = (nz4) ((HashMap) jqaVar.c).get(str)) == null) {
                StringBuilder sb2 = new StringBuilder("Fragment ");
                sb2.append(xx4Var);
                sb2.append(" declared target fragment ");
                ujd.b(w50.k(sb2, xx4Var.n, " that does not belong to this FragmentManager!"));
                return;
            }
        }
        if (nz4Var != null) {
            nz4Var.j();
        }
        az4 az4Var = xx4Var.N;
        xx4Var.O = az4Var.w;
        xx4Var.Q = az4Var.y;
        ts4 ts4Var = this.a;
        ts4Var.E(xx4Var, false);
        ArrayList arrayList = xx4Var.l0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ux4) obj).a();
        }
        arrayList.clear();
        xx4Var.P.b(xx4Var.O, xx4Var.h(), xx4Var);
        xx4Var.a = 0;
        xx4Var.Y = false;
        xx4Var.y(xx4Var.O.b);
        if (!xx4Var.Y) {
            zq4.d(xx4Var, " did not call through to super.onAttach()");
            return;
        }
        Iterator it = xx4Var.N.p.iterator();
        while (it.hasNext()) {
            ((ez4) it.next()).a();
        }
        bz4 bz4Var = xx4Var.P;
        bz4Var.H = false;
        bz4Var.I = false;
        bz4Var.O.g = false;
        bz4Var.u(0);
        ts4Var.r(xx4Var, false);
    }

    public final int c() {
        hi3 hi3Var;
        xx4 xx4Var = this.c;
        if (xx4Var.N == null) {
            return xx4Var.a;
        }
        int i = this.e;
        int ordinal = xx4Var.g0.ordinal();
        if (ordinal == 1) {
            i = Math.min(i, 0);
        } else if (ordinal == 2) {
            i = Math.min(i, 1);
        } else if (ordinal == 3) {
            i = Math.min(i, 5);
        } else if (ordinal != 4) {
            i = Math.min(i, -1);
        }
        if (xx4Var.H) {
            boolean z = xx4Var.I;
            int i2 = this.e;
            i = z ? Math.max(i2, 2) : i2 < 4 ? Math.min(i, xx4Var.a) : Math.min(i, 1);
        }
        if (xx4Var.J && xx4Var.Z == null) {
            i = Math.min(i, 4);
        }
        if (!xx4Var.w) {
            i = Math.min(i, 1);
        }
        ViewGroup viewGroup = xx4Var.Z;
        if (viewGroup != null) {
            xx4Var.p().I().getClass();
            Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
            if (tag instanceof hi3) {
                hi3Var = (hi3) tag;
            } else {
                hi3Var = new hi3(viewGroup);
                viewGroup.setTag(R.id.special_effects_controller_view_tag, hi3Var);
            }
            Iterator it = hi3Var.b.iterator();
            if (it.hasNext()) {
                throw null;
            }
            Iterator it2 = hi3Var.c.iterator();
            if (it2.hasNext()) {
                throw null;
            }
        }
        if (xx4Var.x) {
            i = xx4Var.v() ? Math.min(i, 1) : Math.min(i, -1);
        }
        if (xx4Var.a0 && xx4Var.a < 5) {
            i = Math.min(i, 4);
        }
        if (xx4Var.y) {
            i = Math.max(i, 3);
        }
        if (az4.K(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + i + " for " + xx4Var);
        }
        return i;
    }

    public final void d() {
        boolean K = az4.K(3);
        xx4 xx4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto CREATED: " + xx4Var);
        }
        Bundle bundle = xx4Var.b;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        if (xx4Var.e0) {
            xx4Var.a = 1;
            xx4Var.L();
            return;
        }
        ts4 ts4Var = this.a;
        ts4Var.J(xx4Var, false);
        xx4Var.P.R();
        xx4Var.a = 1;
        xx4Var.Y = false;
        xx4Var.h0.a(new vx4());
        xx4Var.z(bundle2);
        xx4Var.e0 = true;
        if (!xx4Var.Y) {
            zq4.d(xx4Var, " did not call through to super.onCreate()");
        } else {
            xx4Var.h0.e(tf6.ON_CREATE);
            ts4Var.w(xx4Var, false);
        }
    }

    public final void e() {
        String str;
        xx4 xx4Var = this.c;
        if (xx4Var.H) {
            return;
        }
        if (az4.K(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + xx4Var);
        }
        Bundle bundle = xx4Var.b;
        ViewGroup viewGroup = null;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        LayoutInflater D = xx4Var.D(bundle2);
        ViewGroup viewGroup2 = xx4Var.Z;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i = xx4Var.S;
            if (i != 0) {
                if (i == -1) {
                    throw new IllegalArgumentException("Cannot create fragment " + xx4Var + " for a container view with no id");
                }
                viewGroup = (ViewGroup) xx4Var.N.x.b(i);
                if (viewGroup == null) {
                    if (!xx4Var.K && !xx4Var.J) {
                        try {
                            str = xx4Var.K().getResources().getResourceName(xx4Var.S);
                        } catch (Resources.NotFoundException unused) {
                            str = "unknown";
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(xx4Var.S) + " (" + str + ") for fragment " + xx4Var);
                    }
                } else if (!(viewGroup instanceof by4)) {
                    oz4 oz4Var = pz4.a;
                    pz4.b(new fz4(xx4Var, "Attempting to add fragment " + xx4Var + " to container " + viewGroup + " which is not a FragmentContainerView"));
                    pz4.a(xx4Var).getClass();
                }
            }
        }
        xx4Var.Z = viewGroup;
        xx4Var.J(D, viewGroup, bundle2);
        xx4Var.a = 2;
    }

    public final void f() {
        xx4 p;
        boolean K = az4.K(3);
        xx4 xx4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom CREATED: " + xx4Var);
        }
        boolean z = true;
        int i = 0;
        boolean z2 = xx4Var.x && !xx4Var.v();
        jqa jqaVar = this.b;
        if (z2) {
            jqaVar.G(xx4Var.e, null);
        } else {
            dz4 dz4Var = (dz4) jqaVar.e;
            if (!((dz4Var.b.containsKey(xx4Var.e) && dz4Var.e) ? dz4Var.f : true)) {
                String str = xx4Var.n;
                if (str != null && (p = jqaVar.p(str)) != null && p.W) {
                    xx4Var.h = p;
                }
                xx4Var.a = 0;
                return;
            }
        }
        zx4 zx4Var = xx4Var.O;
        if (zx4Var != null) {
            z = ((dz4) jqaVar.e).f;
        } else {
            Context context = zx4Var.b;
            if (context instanceof Activity) {
                z = true ^ ((Activity) context).isChangingConfigurations();
            }
        }
        if (z2 || z) {
            ((dz4) jqaVar.e).c(xx4Var, false);
        }
        xx4Var.P.l();
        xx4Var.h0.e(tf6.ON_DESTROY);
        xx4Var.a = 0;
        xx4Var.Y = false;
        xx4Var.e0 = false;
        xx4Var.A();
        if (!xx4Var.Y) {
            zq4.d(xx4Var, " did not call through to super.onDestroy()");
            return;
        }
        this.a.x(xx4Var, false);
        ArrayList r = jqaVar.r();
        int size = r.size();
        while (i < size) {
            Object obj = r.get(i);
            i++;
            nz4 nz4Var = (nz4) obj;
            if (nz4Var != null) {
                xx4 xx4Var2 = nz4Var.c;
                if (xx4Var.e.equals(xx4Var2.n)) {
                    xx4Var2.h = xx4Var;
                    xx4Var2.n = null;
                }
            }
        }
        String str2 = xx4Var.n;
        if (str2 != null) {
            xx4Var.h = jqaVar.p(str2);
        }
        jqaVar.z(this);
    }

    public final void g() {
        boolean K = az4.K(3);
        xx4 xx4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + xx4Var);
        }
        xx4Var.P.u(1);
        xx4Var.a = 1;
        xx4Var.Y = false;
        xx4Var.B();
        if (!xx4Var.Y) {
            zq4.d(xx4Var, " did not call through to super.onDestroyView()");
            return;
        }
        p6b p6bVar = ((sn6) new qr8(xx4Var.f(), sn6.d).U0(sn6.class)).b;
        int i = p6bVar.c;
        for (int i2 = 0; i2 < i; i2++) {
            ((rn6) p6bVar.b[i2]).j();
        }
        xx4Var.L = false;
        this.a.Q(xx4Var, false);
        xx4Var.Z = null;
        xx4Var.i0.i(null);
        xx4Var.I = false;
    }

    public final void h() {
        boolean K = az4.K(3);
        xx4 xx4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + xx4Var);
        }
        xx4Var.a = -1;
        xx4Var.Y = false;
        xx4Var.C();
        if (!xx4Var.Y) {
            zq4.d(xx4Var, " did not call through to super.onDetach()");
            return;
        }
        bz4 bz4Var = xx4Var.P;
        if (!bz4Var.J) {
            bz4Var.l();
            xx4Var.P = new bz4();
        }
        this.a.B(xx4Var, false);
        xx4Var.a = -1;
        xx4Var.O = null;
        xx4Var.Q = null;
        xx4Var.N = null;
        if (!xx4Var.x || xx4Var.v()) {
            dz4 dz4Var = (dz4) this.b.e;
            if (!((dz4Var.b.containsKey(xx4Var.e) && dz4Var.e) ? dz4Var.f : true)) {
                return;
            }
        }
        if (az4.K(3)) {
            Log.d("FragmentManager", "initState called for fragment: " + xx4Var);
        }
        xx4Var.s();
    }

    public final void i() {
        xx4 xx4Var = this.c;
        if (xx4Var.H && xx4Var.I && !xx4Var.L) {
            if (az4.K(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + xx4Var);
            }
            Bundle bundle = xx4Var.b;
            Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
            xx4Var.J(xx4Var.D(bundle2), null, bundle2);
        }
    }

    public final void j() {
        jqa jqaVar = this.b;
        boolean z = this.d;
        xx4 xx4Var = this.c;
        if (z) {
            if (az4.K(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + xx4Var);
                return;
            }
            return;
        }
        try {
            this.d = true;
            boolean z2 = false;
            while (true) {
                int c = c();
                int i = xx4Var.a;
                if (c == i) {
                    if (!z2 && i == -1 && xx4Var.x && !xx4Var.v()) {
                        if (az4.K(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + xx4Var);
                        }
                        ((dz4) jqaVar.e).c(xx4Var, true);
                        jqaVar.z(this);
                        if (az4.K(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + xx4Var);
                        }
                        xx4Var.s();
                    }
                    if (xx4Var.d0) {
                        az4 az4Var = xx4Var.N;
                        if (az4Var != null && xx4Var.w && az4.L(xx4Var)) {
                            az4Var.G = true;
                        }
                        xx4Var.d0 = false;
                        xx4Var.P.o();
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
                            xx4Var.a = 1;
                            break;
                        case 2:
                            xx4Var.I = false;
                            xx4Var.a = 2;
                            break;
                        case 3:
                            if (az4.K(3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + xx4Var);
                            }
                            xx4Var.a = 3;
                            break;
                        case 4:
                            o();
                            break;
                        case 5:
                            xx4Var.a = 5;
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
                            xx4Var.a = 4;
                            break;
                        case 5:
                            n();
                            break;
                        case 6:
                            xx4Var.a = 6;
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
        boolean K = az4.K(3);
        xx4 xx4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom RESUMED: " + xx4Var);
        }
        xx4Var.P.u(5);
        xx4Var.h0.e(tf6.ON_PAUSE);
        xx4Var.a = 6;
        xx4Var.Y = false;
        xx4Var.E();
        if (xx4Var.Y) {
            this.a.D(xx4Var, false);
        } else {
            zq4.d(xx4Var, " did not call through to super.onPause()");
        }
    }

    public final void l(ClassLoader classLoader) {
        xx4 xx4Var = this.c;
        Bundle bundle = xx4Var.b;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
            if (xx4Var.b.getBundle("savedInstanceState") == null) {
                xx4Var.b.putBundle("savedInstanceState", new Bundle());
            }
            try {
                xx4Var.c = xx4Var.b.getSparseParcelableArray("viewState");
                xx4Var.d = xx4Var.b.getBundle("viewRegistryState");
                mz4 mz4Var = (mz4) xx4Var.b.getParcelable("state");
                if (mz4Var != null) {
                    xx4Var.n = mz4Var.y;
                    xx4Var.r = mz4Var.H;
                    xx4Var.b0 = mz4Var.I;
                }
                if (xx4Var.b0) {
                    return;
                }
                xx4Var.a0 = true;
            } catch (BadParcelableException e) {
                throw new IllegalStateException("Failed to restore view hierarchy state for fragment " + xx4Var, e);
            }
        }
    }

    public final void m() {
        boolean K = az4.K(3);
        xx4 xx4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto RESUMED: " + xx4Var);
        }
        wx4 wx4Var = xx4Var.c0;
        View view = wx4Var == null ? null : wx4Var.i;
        if (view != null) {
            for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            }
        }
        xx4Var.j().i = null;
        xx4Var.P.R();
        xx4Var.P.A(true);
        xx4Var.a = 7;
        xx4Var.Y = false;
        xx4Var.F();
        if (!xx4Var.Y) {
            zq4.d(xx4Var, " did not call through to super.onResume()");
            return;
        }
        xx4Var.h0.e(tf6.ON_RESUME);
        bz4 bz4Var = xx4Var.P;
        bz4Var.H = false;
        bz4Var.I = false;
        bz4Var.O.g = false;
        bz4Var.u(7);
        this.a.K(xx4Var, false);
        this.b.G(xx4Var.e, null);
        xx4Var.b = null;
        xx4Var.c = null;
        xx4Var.d = null;
    }

    public final void n() {
        boolean K = az4.K(3);
        xx4 xx4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "moveto STARTED: " + xx4Var);
        }
        xx4Var.P.R();
        xx4Var.P.A(true);
        xx4Var.a = 5;
        xx4Var.Y = false;
        xx4Var.H();
        if (!xx4Var.Y) {
            zq4.d(xx4Var, " did not call through to super.onStart()");
            return;
        }
        xx4Var.h0.e(tf6.ON_START);
        bz4 bz4Var = xx4Var.P;
        bz4Var.H = false;
        bz4Var.I = false;
        bz4Var.O.g = false;
        bz4Var.u(5);
        this.a.O(xx4Var, false);
    }

    public final void o() {
        boolean K = az4.K(3);
        xx4 xx4Var = this.c;
        if (K) {
            Log.d("FragmentManager", "movefrom STARTED: " + xx4Var);
        }
        bz4 bz4Var = xx4Var.P;
        bz4Var.I = true;
        bz4Var.O.g = true;
        bz4Var.u(4);
        xx4Var.h0.e(tf6.ON_STOP);
        xx4Var.a = 4;
        xx4Var.Y = false;
        xx4Var.I();
        if (xx4Var.Y) {
            this.a.P(xx4Var, false);
        } else {
            zq4.d(xx4Var, " did not call through to super.onStop()");
        }
    }

    public nz4(ts4 ts4Var, jqa jqaVar, xx4 xx4Var) {
        this.a = ts4Var;
        this.b = jqaVar;
        this.c = xx4Var;
    }

    public nz4(ts4 ts4Var, jqa jqaVar, xx4 xx4Var, Bundle bundle) {
        this.a = ts4Var;
        this.b = jqaVar;
        this.c = xx4Var;
        xx4Var.c = null;
        xx4Var.d = null;
        xx4Var.M = 0;
        xx4Var.I = false;
        xx4Var.w = false;
        xx4 xx4Var2 = xx4Var.h;
        xx4Var.n = xx4Var2 != null ? xx4Var2.e : null;
        xx4Var.h = null;
        xx4Var.b = bundle;
        xx4Var.f = bundle.getBundle("arguments");
    }
}
