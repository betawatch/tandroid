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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class ks4 implements ComponentCallbacks, View.OnCreateContextMenuListener, u76, qpc, yi5, x0a {
    public static final Object k0 = new Object();
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;
    public int J;
    public pt4 K;
    public ms4 L;
    public ks4 N;
    public int O;
    public int P;
    public String Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean V;
    public ViewGroup W;
    public boolean X;
    public js4 Z;
    public boolean a0;
    public Bundle b;
    public boolean b0;
    public SparseArray c;
    public String c0;
    public Bundle d;
    public l76 d0;
    public w76 e0;
    public Bundle f;
    public final jo7 f0;
    public y0a g0;
    public ks4 h;
    public jy h0;
    public final ArrayList i0;
    public final hs4 j0;
    public int r;
    public boolean w;
    public boolean x;
    public boolean y;
    public int a = -1;
    public String e = UUID.randomUUID().toString();
    public String n = null;
    public Boolean s = null;
    public qt4 M = new qt4();
    public final boolean U = true;
    public boolean Y = true;

    public ks4() {
        new lw3(this, (byte) 8);
        this.d0 = l76.e;
        this.f0 = new jo7();
        this.i0 = new ArrayList();
        this.j0 = new hs4(this);
        r();
    }

    public void A() {
        this.V = true;
    }

    public void B() {
        this.V = true;
    }

    public void C() {
        this.V = true;
    }

    public LayoutInflater D(Bundle bundle) {
        ms4 ms4Var = this.L;
        if (ms4Var == null) {
            fpb.c("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
            return null;
        }
        ns4 ns4Var = ms4Var.e;
        LayoutInflater cloneInContext = ns4Var.getLayoutInflater().cloneInContext(ns4Var);
        cloneInContext.setFactory2(this.M.f);
        return cloneInContext;
    }

    public void E() {
        this.V = true;
    }

    public void F() {
        this.V = true;
    }

    public abstract void H();

    public abstract void I();

    public void J(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.M.R();
        this.I = true;
        f();
    }

    public final Context K() {
        Context n = n();
        if (n != null) {
            return n;
        }
        ql4.g(this, " not attached to a context.", "Fragment ");
        return null;
    }

    public final void L() {
        Bundle bundle;
        Bundle bundle2 = this.b;
        if (bundle2 == null || (bundle = bundle2.getBundle("childFragmentManager")) == null) {
            return;
        }
        this.M.X(bundle);
        qt4 qt4Var = this.M;
        qt4Var.H = false;
        qt4Var.I = false;
        qt4Var.O.g = false;
        qt4Var.u(1);
    }

    public final void M(int i, int i2, int i3, int i4) {
        if (this.Z == null && i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            return;
        }
        j().b = i;
        j().c = i2;
        j().d = i3;
        j().e = i4;
    }

    public final void N(Bundle bundle) {
        pt4 pt4Var = this.K;
        if (pt4Var != null) {
            if (pt4Var == null ? false : pt4Var.P()) {
                fpb.c("Fragment already added and state has been saved");
                return;
            }
        }
        this.f = bundle;
    }

    @Override // yi5
    public final opc c() {
        Application application = null;
        if (this.K == null) {
            fpb.c("Can't access ViewModels from detached fragment");
            return null;
        }
        y0a y0aVar = this.g0;
        if (y0aVar != null) {
            return y0aVar;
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
        if (application == null && pt4.K(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + K().getApplicationContext() + ", you will need CreationExtras to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        y0a y0aVar2 = new y0a(application, this, this.f);
        this.g0 = y0aVar2;
        return y0aVar2;
    }

    @Override // yi5
    public final ho7 d() {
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
        if (application == null && pt4.K(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + K().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        ho7 ho7Var = new ho7();
        LinkedHashMap linkedHashMap = (LinkedHashMap) ho7Var.a;
        if (application != null) {
            linkedHashMap.put(npc.I, application);
        }
        linkedHashMap.put(ypd.a, this);
        linkedHashMap.put(ypd.b, this);
        Bundle bundle = this.f;
        if (bundle != null) {
            linkedHashMap.put(ypd.c, bundle);
        }
        return ho7Var;
    }

    public final Activity e() {
        return k();
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    @Override // qpc
    public final ppc f() {
        if (this.K == null) {
            fpb.c("Can't access ViewModels from detached fragment");
            return null;
        }
        if (o() == 1) {
            fpb.c("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
            return null;
        }
        HashMap hashMap = this.K.O.d;
        ppc ppcVar = (ppc) hashMap.get(this.e);
        if (ppcVar != null) {
            return ppcVar;
        }
        ppc ppcVar2 = new ppc();
        hashMap.put(this.e, ppcVar2);
        return ppcVar2;
    }

    @Override // x0a
    public final gp g() {
        return (gp) this.h0.d;
    }

    public vve h() {
        return new wh3(this);
    }

    public void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String str2;
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.O));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.P));
        printWriter.print(" mTag=");
        printWriter.println(this.Q);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.a);
        printWriter.print(" mWho=");
        printWriter.print(this.e);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.J);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.w);
        printWriter.print(" mRemoving=");
        printWriter.print(this.x);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.E);
        printWriter.print(" mInLayout=");
        printWriter.println(this.F);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.R);
        printWriter.print(" mDetached=");
        printWriter.print(this.S);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.U);
        printWriter.print(" mHasMenu=");
        printWriter.println(false);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.T);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.Y);
        if (this.K != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.K);
        }
        if (this.L != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.L);
        }
        if (this.N != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.N);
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
        ks4 ks4Var = this.h;
        if (ks4Var == null) {
            pt4 pt4Var = this.K;
            ks4Var = (pt4Var == null || (str2 = this.n) == null) ? null : pt4Var.c.m(str2);
        }
        if (ks4Var != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(ks4Var);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.r);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        js4 js4Var = this.Z;
        printWriter.println(js4Var == null ? false : js4Var.a);
        js4 js4Var2 = this.Z;
        if ((js4Var2 == null ? 0 : js4Var2.b) != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            js4 js4Var3 = this.Z;
            printWriter.println(js4Var3 == null ? 0 : js4Var3.b);
        }
        js4 js4Var4 = this.Z;
        if ((js4Var4 == null ? 0 : js4Var4.c) != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            js4 js4Var5 = this.Z;
            printWriter.println(js4Var5 == null ? 0 : js4Var5.c);
        }
        js4 js4Var6 = this.Z;
        if ((js4Var6 == null ? 0 : js4Var6.d) != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            js4 js4Var7 = this.Z;
            printWriter.println(js4Var7 == null ? 0 : js4Var7.d);
        }
        js4 js4Var8 = this.Z;
        if ((js4Var8 == null ? 0 : js4Var8.e) != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            js4 js4Var9 = this.Z;
            printWriter.println(js4Var9 != null ? js4Var9.e : 0);
        }
        if (this.W != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.W);
        }
        if (n() != null) {
            new xp4(this, f()).f(str, printWriter);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.M + ":");
        this.M.w(str.concat("  "), fileDescriptor, printWriter, strArr);
    }

    public final js4 j() {
        js4 js4Var = this.Z;
        if (js4Var != null) {
            return js4Var;
        }
        js4 js4Var2 = new js4();
        Object obj = k0;
        js4Var2.f = obj;
        js4Var2.g = obj;
        js4Var2.h = obj;
        js4Var2.i = null;
        this.Z = js4Var2;
        return js4Var2;
    }

    public final ns4 k() {
        ms4 ms4Var = this.L;
        if (ms4Var == null) {
            return null;
        }
        return (ns4) ms4Var.a;
    }

    public final pt4 l() {
        if (this.L != null) {
            return this.M;
        }
        ql4.g(this, " has not been attached yet.", "Fragment ");
        return null;
    }

    @Override // u76
    public final w76 m() {
        return this.e0;
    }

    public final Context n() {
        ms4 ms4Var = this.L;
        if (ms4Var == null) {
            return null;
        }
        return ms4Var.b;
    }

    public final int o() {
        l76 l76Var = this.d0;
        return (l76Var == l76.b || this.N == null) ? l76Var.ordinal() : Math.min(l76Var.ordinal(), this.N.o());
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.V = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        ns4 k = k();
        if (k != null) {
            k.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        } else {
            ql4.g(this, " not attached to an activity.", "Fragment ");
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.V = true;
    }

    public final pt4 p() {
        pt4 pt4Var = this.K;
        if (pt4Var != null) {
            return pt4Var;
        }
        ql4.g(this, " not associated with a fragment manager.", "Fragment ");
        return null;
    }

    public final String q(int i) {
        return K().getResources().getString(i);
    }

    public final void r() {
        this.e0 = new w76(this);
        this.h0 = new jy(this);
        this.g0 = null;
        ArrayList arrayList = this.i0;
        hs4 hs4Var = this.j0;
        if (arrayList.contains(hs4Var)) {
            return;
        }
        if (this.a >= 0) {
            hs4Var.a();
        } else {
            arrayList.add(hs4Var);
        }
    }

    public final void s() {
        r();
        this.c0 = this.e;
        this.e = UUID.randomUUID().toString();
        this.w = false;
        this.x = false;
        this.E = false;
        this.F = false;
        this.H = false;
        this.J = 0;
        this.K = null;
        this.M = new qt4();
        this.L = null;
        this.O = 0;
        this.P = 0;
        this.Q = null;
        this.R = false;
        this.S = false;
    }

    public final void startActivityForResult(Intent intent, int i) {
        if (this.L == null) {
            ql4.g(this, " not attached to Activity", "Fragment ");
            return;
        }
        pt4 p = p();
        if (p.C != null) {
            String str = this.e;
            lt4 lt4Var = new lt4();
            lt4Var.a = str;
            lt4Var.b = i;
            p.F.addLast(lt4Var);
            p.C.a(intent);
            return;
        }
        ms4 ms4Var = p.w;
        ms4Var.getClass();
        intent.getClass();
        if (i == -1) {
            ms4Var.b.startActivity(intent, null);
        } else {
            fpb.c("Starting activity with a requestCode requires a FragmentActivity host");
        }
    }

    public final boolean t() {
        return this.L != null && this.w;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} (");
        sb.append(this.e);
        if (this.O != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.O));
        }
        if (this.Q != null) {
            sb.append(" tag=");
            sb.append(this.Q);
        }
        sb.append(")");
        return sb.toString();
    }

    public final boolean u() {
        if (this.R) {
            return true;
        }
        if (this.K != null) {
            ks4 ks4Var = this.N;
            if (ks4Var == null ? false : ks4Var.u()) {
                return true;
            }
        }
        return false;
    }

    public final boolean v() {
        return this.J > 0;
    }

    public void w() {
        this.V = true;
    }

    public void x(int i, int i2, Intent intent) {
        if (pt4.K(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i + " resultCode: " + i2 + " data: " + intent);
        }
    }

    public void y(Context context) {
        this.V = true;
        ms4 ms4Var = this.L;
        if ((ms4Var == null ? null : ms4Var.a) != null) {
            this.V = true;
        }
    }

    public void z(Bundle bundle) {
        this.V = true;
        L();
        qt4 qt4Var = this.M;
        if (qt4Var.v >= 1) {
            return;
        }
        qt4Var.H = false;
        qt4Var.I = false;
        qt4Var.O.g = false;
        qt4Var.u(1);
    }

    public void G(Bundle bundle) {
    }
}
