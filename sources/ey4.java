// default package

import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.UUID;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class ey4 implements ComponentCallbacks, View.OnCreateContextMenuListener, ng6, x4d, ar5, yba {
    public static final Object n0 = new Object();
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public int M;
    public hz4 N;
    public gy4 O;
    public ey4 Q;
    public int R;
    public int S;
    public String T;
    public boolean U;
    public boolean V;
    public boolean W;
    public boolean Y;
    public ViewGroup Z;
    public boolean a0;
    public Bundle b;
    public SparseArray c;
    public dy4 c0;
    public Bundle d;
    public boolean d0;
    public boolean e0;
    public Bundle f;
    public String f0;
    public eg6 g0;
    public ey4 h;
    public pg6 h0;
    public final px7 i0;
    public zba j0;
    public tz k0;
    public final ArrayList l0;
    public final by4 m0;
    public int r;
    public boolean w;
    public boolean x;
    public boolean y;
    public int a = -1;
    public String e = UUID.randomUUID().toString();
    public String n = null;
    public Boolean s = null;
    public iz4 P = new iz4();
    public final boolean X = true;
    public boolean b0 = true;

    public ey4() {
        new z04(this, (byte) 8);
        this.g0 = eg6.e;
        this.i0 = new px7();
        this.l0 = new ArrayList();
        this.m0 = new by4(this);
        r();
    }

    public void A() {
        this.Y = true;
    }

    public void B() {
        this.Y = true;
    }

    public void C() {
        this.Y = true;
    }

    public LayoutInflater D(Bundle bundle) {
        gy4 gy4Var = this.O;
        if (gy4Var == null) {
            w5c.h("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
            return null;
        }
        hy4 hy4Var = gy4Var.e;
        LayoutInflater cloneInContext = hy4Var.getLayoutInflater().cloneInContext(hy4Var);
        cloneInContext.setFactory2(this.P.f);
        return cloneInContext;
    }

    public void E() {
        this.Y = true;
    }

    public void F() {
        this.Y = true;
    }

    public abstract void H();

    public abstract void I();

    public void J(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.P.R();
        this.L = true;
        f();
    }

    public final Context K() {
        Context n = n();
        if (n != null) {
            return n;
        }
        jr4.f(this, " not attached to a context.", "Fragment ");
        return null;
    }

    public final void L() {
        Bundle bundle;
        Bundle bundle2 = this.b;
        if (bundle2 == null || (bundle = bundle2.getBundle("childFragmentManager")) == null) {
            return;
        }
        this.P.X(bundle);
        iz4 iz4Var = this.P;
        iz4Var.H = false;
        iz4Var.I = false;
        iz4Var.O.g = false;
        iz4Var.u(1);
    }

    public final void M(int i, int i2, int i3, int i4) {
        if (this.c0 == null && i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            return;
        }
        j().b = i;
        j().c = i2;
        j().d = i3;
        j().e = i4;
    }

    public final void N(Bundle bundle) {
        hz4 hz4Var = this.N;
        if (hz4Var != null) {
            if (hz4Var == null ? false : hz4Var.P()) {
                w5c.h("Fragment already added and state has been saved");
                return;
            }
        }
        this.f = bundle;
    }

    @Override // ar5
    public final u4d c() {
        Application application = null;
        if (this.N == null) {
            w5c.h("Can't access ViewModels from detached fragment");
            return null;
        }
        zba zbaVar = this.j0;
        if (zbaVar != null) {
            return zbaVar;
        }
        Context applicationContext = K().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        if (application == null && hz4.K(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + K().getApplicationContext() + ", you will need CreationExtras to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        zba zbaVar2 = new zba(application, this, this.f);
        this.j0 = zbaVar2;
        return zbaVar2;
    }

    @Override // ar5
    public final nx7 d() {
        Application application;
        Context applicationContext = K().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        if (application == null && hz4.K(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + K().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        nx7 nx7Var = new nx7();
        LinkedHashMap linkedHashMap = (LinkedHashMap) nx7Var.a;
        if (application != null) {
            linkedHashMap.put(t4d.e, application);
        }
        linkedHashMap.put(p5e.a, this);
        linkedHashMap.put(p5e.b, this);
        Bundle bundle = this.f;
        if (bundle != null) {
            linkedHashMap.put(p5e.c, bundle);
        }
        return nx7Var;
    }

    public final Activity e() {
        return k();
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    @Override // x4d
    public final w4d f() {
        if (this.N == null) {
            w5c.h("Can't access ViewModels from detached fragment");
            return null;
        }
        if (o() == 1) {
            w5c.h("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
            return null;
        }
        HashMap hashMap = this.N.O.d;
        w4d w4dVar = (w4d) hashMap.get(this.e);
        if (w4dVar != null) {
            return w4dVar;
        }
        w4d w4dVar2 = new w4d();
        hashMap.put(this.e, w4dVar2);
        return w4dVar2;
    }

    @Override // yba
    public final pq g() {
        return (pq) this.k0.d;
    }

    public vbf h() {
        return new gm3(this);
    }

    public void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String str2;
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.R));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.S));
        printWriter.print(" mTag=");
        printWriter.println(this.T);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.a);
        printWriter.print(" mWho=");
        printWriter.print(this.e);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.M);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.w);
        printWriter.print(" mRemoving=");
        printWriter.print(this.x);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.H);
        printWriter.print(" mInLayout=");
        printWriter.println(this.I);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.U);
        printWriter.print(" mDetached=");
        printWriter.print(this.V);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.X);
        printWriter.print(" mHasMenu=");
        printWriter.println(false);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.W);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.b0);
        if (this.N != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.N);
        }
        if (this.O != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.O);
        }
        if (this.Q != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.Q);
        }
        if (this.f != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.f);
        }
        if (this.b != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.b);
        }
        if (this.c != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.c);
        }
        if (this.d != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewRegistryState=");
            printWriter.println(this.d);
        }
        ey4 ey4Var = this.h;
        if (ey4Var == null) {
            hz4 hz4Var = this.N;
            ey4Var = (hz4Var == null || (str2 = this.n) == null) ? null : hz4Var.c.r(str2);
        }
        if (ey4Var != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(ey4Var);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.r);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        dy4 dy4Var = this.c0;
        printWriter.println(dy4Var == null ? false : dy4Var.a);
        dy4 dy4Var2 = this.c0;
        if ((dy4Var2 == null ? 0 : dy4Var2.b) != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            dy4 dy4Var3 = this.c0;
            printWriter.println(dy4Var3 == null ? 0 : dy4Var3.b);
        }
        dy4 dy4Var4 = this.c0;
        if ((dy4Var4 == null ? 0 : dy4Var4.c) != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            dy4 dy4Var5 = this.c0;
            printWriter.println(dy4Var5 == null ? 0 : dy4Var5.c);
        }
        dy4 dy4Var6 = this.c0;
        if ((dy4Var6 == null ? 0 : dy4Var6.d) != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            dy4 dy4Var7 = this.c0;
            printWriter.println(dy4Var7 == null ? 0 : dy4Var7.d);
        }
        dy4 dy4Var8 = this.c0;
        if ((dy4Var8 == null ? 0 : dy4Var8.e) != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            dy4 dy4Var9 = this.c0;
            printWriter.println(dy4Var9 != null ? dy4Var9.e : 0);
        }
        if (this.Z != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.Z);
        }
        if (n() != null) {
            new ct4(this, f()).X(str, printWriter);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.P + ":");
        this.P.w(str.concat("  "), fileDescriptor, printWriter, strArr);
    }

    public final dy4 j() {
        dy4 dy4Var = this.c0;
        if (dy4Var != null) {
            return dy4Var;
        }
        dy4 dy4Var2 = new dy4();
        Object obj = n0;
        dy4Var2.f = obj;
        dy4Var2.g = obj;
        dy4Var2.h = obj;
        dy4Var2.i = null;
        this.c0 = dy4Var2;
        return dy4Var2;
    }

    public final hy4 k() {
        gy4 gy4Var = this.O;
        if (gy4Var == null) {
            return null;
        }
        return (hy4) gy4Var.a;
    }

    public final hz4 l() {
        if (this.O != null) {
            return this.P;
        }
        jr4.f(this, " has not been attached yet.", "Fragment ");
        return null;
    }

    @Override // ng6
    public final pg6 m() {
        return this.h0;
    }

    public final Context n() {
        gy4 gy4Var = this.O;
        if (gy4Var == null) {
            return null;
        }
        return gy4Var.b;
    }

    public final int o() {
        eg6 eg6Var = this.g0;
        return (eg6Var == eg6.b || this.Q == null) ? eg6Var.ordinal() : Math.min(eg6Var.ordinal(), this.Q.o());
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.Y = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        hy4 k = k();
        if (k != null) {
            k.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        } else {
            jr4.f(this, " not attached to an activity.", "Fragment ");
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.Y = true;
    }

    public final hz4 p() {
        hz4 hz4Var = this.N;
        if (hz4Var != null) {
            return hz4Var;
        }
        jr4.f(this, " not associated with a fragment manager.", "Fragment ");
        return null;
    }

    public final String q(int i) {
        return K().getResources().getString(i);
    }

    public final void r() {
        this.h0 = new pg6(this);
        this.k0 = new tz(this);
        this.j0 = null;
        ArrayList arrayList = this.l0;
        by4 by4Var = this.m0;
        if (arrayList.contains(by4Var)) {
            return;
        }
        if (this.a >= 0) {
            by4Var.a();
        } else {
            arrayList.add(by4Var);
        }
    }

    public final void s() {
        r();
        this.f0 = this.e;
        this.e = UUID.randomUUID().toString();
        this.w = false;
        this.x = false;
        this.H = false;
        this.I = false;
        this.K = false;
        this.M = 0;
        this.N = null;
        this.P = new iz4();
        this.O = null;
        this.R = 0;
        this.S = 0;
        this.T = null;
        this.U = false;
        this.V = false;
    }

    public final void startActivityForResult(Intent intent, int i) {
        if (this.O == null) {
            jr4.f(this, " not attached to Activity", "Fragment ");
            return;
        }
        hz4 p = p();
        if (p.C != null) {
            String str = this.e;
            dz4 dz4Var = new dz4();
            dz4Var.a = str;
            dz4Var.b = i;
            p.F.addLast(dz4Var);
            p.C.a(intent);
            return;
        }
        gy4 gy4Var = p.w;
        gy4Var.getClass();
        intent.getClass();
        if (i == -1) {
            gy4Var.b.startActivity(intent, null);
        } else {
            w5c.h("Starting activity with a requestCode requires a FragmentActivity host");
        }
    }

    public final boolean t() {
        return this.O != null && this.w;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} (");
        sb.append(this.e);
        if (this.R != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.R));
        }
        if (this.T != null) {
            sb.append(" tag=");
            sb.append(this.T);
        }
        sb.append(")");
        return sb.toString();
    }

    public final boolean u() {
        if (this.U) {
            return true;
        }
        if (this.N != null) {
            ey4 ey4Var = this.Q;
            if (ey4Var == null ? false : ey4Var.u()) {
                return true;
            }
        }
        return false;
    }

    public final boolean v() {
        return this.M > 0;
    }

    public void w() {
        this.Y = true;
    }

    public void x(int i, int i2, Intent intent) {
        if (hz4.K(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i + " resultCode: " + i2 + " data: " + intent);
        }
    }

    public void y(Context context) {
        this.Y = true;
        gy4 gy4Var = this.O;
        if ((gy4Var == null ? null : gy4Var.a) != null) {
            this.Y = true;
        }
    }

    public void z(Bundle bundle) {
        this.Y = true;
        L();
        iz4 iz4Var = this.P;
        if (iz4Var.v >= 1) {
            return;
        }
        iz4Var.H = false;
        iz4Var.I = false;
        iz4Var.O.g = false;
        iz4Var.u(1);
    }

    public void G(Bundle bundle) {
    }
}
