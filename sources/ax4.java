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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class ax4 implements ComponentCallbacks, View.OnCreateContextMenuListener, ef6, n2d, tp5, kaa {
    public static final Object n0 = new Object();
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public int M;
    public dy4 N;
    public cx4 O;
    public ax4 Q;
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
    public zw4 c0;
    public Bundle d;
    public boolean d0;
    public boolean e0;
    public Bundle f;
    public String f0;
    public ve6 g0;
    public ax4 h;
    public gf6 h0;
    public final ew7 i0;
    public laa j0;
    public ty k0;
    public final ArrayList l0;
    public final xw4 m0;
    public int r;
    public boolean w;
    public boolean x;
    public boolean y;
    public int a = -1;
    public String e = UUID.randomUUID().toString();
    public String n = null;
    public Boolean s = null;
    public ey4 P = new ey4();
    public final boolean X = true;
    public boolean b0 = true;

    public ax4() {
        new rz3(this, (byte) 8);
        this.g0 = ve6.e;
        this.i0 = new ew7();
        this.l0 = new ArrayList();
        this.m0 = new xw4(this);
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
        cx4 cx4Var = this.O;
        if (cx4Var == null) {
            wzb.b("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
            return null;
        }
        dx4 dx4Var = cx4Var.e;
        LayoutInflater cloneInContext = dx4Var.getLayoutInflater().cloneInContext(dx4Var);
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
        cq4.f(this, " not attached to a context.", "Fragment ");
        return null;
    }

    public final void L() {
        Bundle bundle;
        Bundle bundle2 = this.b;
        if (bundle2 == null || (bundle = bundle2.getBundle("childFragmentManager")) == null) {
            return;
        }
        this.P.X(bundle);
        ey4 ey4Var = this.P;
        ey4Var.H = false;
        ey4Var.I = false;
        ey4Var.O.g = false;
        ey4Var.u(1);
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
        dy4 dy4Var = this.N;
        if (dy4Var != null) {
            if (dy4Var == null ? false : dy4Var.P()) {
                wzb.b("Fragment already added and state has been saved");
                return;
            }
        }
        this.f = bundle;
    }

    @Override // tp5
    public final k2d c() {
        Application application = null;
        if (this.N == null) {
            wzb.b("Can't access ViewModels from detached fragment");
            return null;
        }
        laa laaVar = this.j0;
        if (laaVar != null) {
            return laaVar;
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
        if (application == null && dy4.K(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + K().getApplicationContext() + ", you will need CreationExtras to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        laa laaVar2 = new laa(application, this, this.f);
        this.j0 = laaVar2;
        return laaVar2;
    }

    @Override // tp5
    public final cw7 d() {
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
        if (application == null && dy4.K(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + K().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        cw7 cw7Var = new cw7();
        LinkedHashMap linkedHashMap = (LinkedHashMap) cw7Var.a;
        if (application != null) {
            linkedHashMap.put(j2d.e, application);
        }
        linkedHashMap.put(a3e.a, this);
        linkedHashMap.put(a3e.b, this);
        Bundle bundle = this.f;
        if (bundle != null) {
            linkedHashMap.put(a3e.c, bundle);
        }
        return cw7Var;
    }

    public final Activity e() {
        return k();
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    @Override // n2d
    public final m2d f() {
        if (this.N == null) {
            wzb.b("Can't access ViewModels from detached fragment");
            return null;
        }
        if (o() == 1) {
            wzb.b("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
            return null;
        }
        HashMap hashMap = this.N.O.d;
        m2d m2dVar = (m2d) hashMap.get(this.e);
        if (m2dVar != null) {
            return m2dVar;
        }
        m2d m2dVar2 = new m2d();
        hashMap.put(this.e, m2dVar2);
        return m2dVar2;
    }

    @Override // kaa
    public final pp g() {
        return (pp) this.k0.d;
    }

    public i9f h() {
        return new cl3(this);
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
        ax4 ax4Var = this.h;
        if (ax4Var == null) {
            dy4 dy4Var = this.N;
            ax4Var = (dy4Var == null || (str2 = this.n) == null) ? null : dy4Var.c.t(str2);
        }
        if (ax4Var != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(ax4Var);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.r);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        zw4 zw4Var = this.c0;
        printWriter.println(zw4Var == null ? false : zw4Var.a);
        zw4 zw4Var2 = this.c0;
        if ((zw4Var2 == null ? 0 : zw4Var2.b) != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            zw4 zw4Var3 = this.c0;
            printWriter.println(zw4Var3 == null ? 0 : zw4Var3.b);
        }
        zw4 zw4Var4 = this.c0;
        if ((zw4Var4 == null ? 0 : zw4Var4.c) != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            zw4 zw4Var5 = this.c0;
            printWriter.println(zw4Var5 == null ? 0 : zw4Var5.c);
        }
        zw4 zw4Var6 = this.c0;
        if ((zw4Var6 == null ? 0 : zw4Var6.d) != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            zw4 zw4Var7 = this.c0;
            printWriter.println(zw4Var7 == null ? 0 : zw4Var7.d);
        }
        zw4 zw4Var8 = this.c0;
        if ((zw4Var8 == null ? 0 : zw4Var8.e) != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            zw4 zw4Var9 = this.c0;
            printWriter.println(zw4Var9 != null ? zw4Var9.e : 0);
        }
        if (this.Z != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.Z);
        }
        if (n() != null) {
            new lu4(this, f()).K(str, printWriter);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.P + ":");
        this.P.w(str.concat("  "), fileDescriptor, printWriter, strArr);
    }

    public final zw4 j() {
        zw4 zw4Var = this.c0;
        if (zw4Var != null) {
            return zw4Var;
        }
        zw4 zw4Var2 = new zw4();
        Object obj = n0;
        zw4Var2.f = obj;
        zw4Var2.g = obj;
        zw4Var2.h = obj;
        zw4Var2.i = null;
        this.c0 = zw4Var2;
        return zw4Var2;
    }

    public final dx4 k() {
        cx4 cx4Var = this.O;
        if (cx4Var == null) {
            return null;
        }
        return (dx4) cx4Var.a;
    }

    public final dy4 l() {
        if (this.O != null) {
            return this.P;
        }
        cq4.f(this, " has not been attached yet.", "Fragment ");
        return null;
    }

    @Override // ef6
    public final gf6 m() {
        return this.h0;
    }

    public final Context n() {
        cx4 cx4Var = this.O;
        if (cx4Var == null) {
            return null;
        }
        return cx4Var.b;
    }

    public final int o() {
        ve6 ve6Var = this.g0;
        return (ve6Var == ve6.b || this.Q == null) ? ve6Var.ordinal() : Math.min(ve6Var.ordinal(), this.Q.o());
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.Y = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        dx4 k = k();
        if (k != null) {
            k.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        } else {
            cq4.f(this, " not attached to an activity.", "Fragment ");
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.Y = true;
    }

    public final dy4 p() {
        dy4 dy4Var = this.N;
        if (dy4Var != null) {
            return dy4Var;
        }
        cq4.f(this, " not associated with a fragment manager.", "Fragment ");
        return null;
    }

    public final String q(int i) {
        return K().getResources().getString(i);
    }

    public final void r() {
        this.h0 = new gf6(this);
        this.k0 = new ty(this);
        this.j0 = null;
        ArrayList arrayList = this.l0;
        xw4 xw4Var = this.m0;
        if (arrayList.contains(xw4Var)) {
            return;
        }
        if (this.a >= 0) {
            xw4Var.a();
        } else {
            arrayList.add(xw4Var);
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
        this.P = new ey4();
        this.O = null;
        this.R = 0;
        this.S = 0;
        this.T = null;
        this.U = false;
        this.V = false;
    }

    public final void startActivityForResult(Intent intent, int i) {
        if (this.O == null) {
            cq4.f(this, " not attached to Activity", "Fragment ");
            return;
        }
        dy4 p = p();
        if (p.C != null) {
            String str = this.e;
            zx4 zx4Var = new zx4();
            zx4Var.a = str;
            zx4Var.b = i;
            p.F.addLast(zx4Var);
            p.C.a(intent);
            return;
        }
        cx4 cx4Var = p.w;
        cx4Var.getClass();
        intent.getClass();
        if (i == -1) {
            cx4Var.b.startActivity(intent, null);
        } else {
            wzb.b("Starting activity with a requestCode requires a FragmentActivity host");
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
            ax4 ax4Var = this.Q;
            if (ax4Var == null ? false : ax4Var.u()) {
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
        if (dy4.K(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i + " resultCode: " + i2 + " data: " + intent);
        }
    }

    public void y(Context context) {
        this.Y = true;
        cx4 cx4Var = this.O;
        if ((cx4Var == null ? null : cx4Var.a) != null) {
            this.Y = true;
        }
    }

    public void z(Bundle bundle) {
        this.Y = true;
        L();
        ey4 ey4Var = this.P;
        if (ey4Var.v >= 1) {
            return;
        }
        ey4Var.H = false;
        ey4Var.I = false;
        ey4Var.O.g = false;
        ey4Var.u(1);
    }

    public void G(Bundle bundle) {
    }
}
