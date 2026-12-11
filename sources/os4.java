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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class os4 implements ComponentCallbacks, View.OnCreateContextMenuListener, z86, aqc, bk5, j1a {
    public static final Object k0 = new Object();
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;
    public int J;
    public st4 K;
    public qs4 L;
    public os4 N;
    public int O;
    public int P;
    public String Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean V;
    public ViewGroup W;
    public boolean X;
    public ns4 Z;
    public boolean a0;
    public Bundle b;
    public boolean b0;
    public SparseArray c;
    public String c0;
    public Bundle d;
    public q86 d0;
    public b96 e0;
    public Bundle f;
    public final dp7 f0;
    public k1a g0;
    public os4 h;
    public ny h0;
    public final ArrayList i0;
    public final ls4 j0;
    public int r;
    public boolean w;
    public boolean x;
    public boolean y;
    public int a = -1;
    public String e = UUID.randomUUID().toString();
    public String n = null;
    public Boolean s = null;
    public tt4 M = new tt4();
    public final boolean U = true;
    public boolean Y = true;

    public os4() {
        new ow3(this, (byte) 8);
        this.d0 = q86.e;
        this.f0 = new dp7();
        this.i0 = new ArrayList();
        this.j0 = new ls4(this);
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
        qs4 qs4Var = this.L;
        if (qs4Var == null) {
            xpb.d("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
            return null;
        }
        rs4 rs4Var = qs4Var.e;
        LayoutInflater cloneInContext = rs4Var.getLayoutInflater().cloneInContext(rs4Var);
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
        ul4.g(this, " not attached to a context.", "Fragment ");
        return null;
    }

    public final void L() {
        Bundle bundle;
        Bundle bundle2 = this.b;
        if (bundle2 == null || (bundle = bundle2.getBundle("childFragmentManager")) == null) {
            return;
        }
        this.M.X(bundle);
        tt4 tt4Var = this.M;
        tt4Var.H = false;
        tt4Var.I = false;
        tt4Var.O.g = false;
        tt4Var.u(1);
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
        st4 st4Var = this.K;
        if (st4Var != null) {
            if (st4Var == null ? false : st4Var.P()) {
                xpb.d("Fragment already added and state has been saved");
                return;
            }
        }
        this.f = bundle;
    }

    @Override // bk5
    public final ypc c() {
        Application application = null;
        if (this.K == null) {
            xpb.d("Can't access ViewModels from detached fragment");
            return null;
        }
        k1a k1aVar = this.g0;
        if (k1aVar != null) {
            return k1aVar;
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
        if (application == null && st4.K(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + K().getApplicationContext() + ", you will need CreationExtras to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        k1a k1aVar2 = new k1a(application, this, this.f);
        this.g0 = k1aVar2;
        return k1aVar2;
    }

    @Override // bk5
    public final bp7 d() {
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
        if (application == null && st4.K(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + K().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        bp7 bp7Var = new bp7();
        LinkedHashMap linkedHashMap = (LinkedHashMap) bp7Var.a;
        if (application != null) {
            linkedHashMap.put(xpc.I, application);
        }
        linkedHashMap.put(kqd.a, this);
        linkedHashMap.put(kqd.b, this);
        Bundle bundle = this.f;
        if (bundle != null) {
            linkedHashMap.put(kqd.c, bundle);
        }
        return bp7Var;
    }

    public final Activity e() {
        return k();
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    @Override // aqc
    public final zpc f() {
        if (this.K == null) {
            xpb.d("Can't access ViewModels from detached fragment");
            return null;
        }
        if (o() == 1) {
            xpb.d("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
            return null;
        }
        HashMap hashMap = this.K.O.d;
        zpc zpcVar = (zpc) hashMap.get(this.e);
        if (zpcVar != null) {
            return zpcVar;
        }
        zpc zpcVar2 = new zpc();
        hashMap.put(this.e, zpcVar2);
        return zpcVar2;
    }

    @Override // j1a
    public final np g() {
        return (np) this.h0.d;
    }

    public gwe h() {
        return new bi3(this);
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
        os4 os4Var = this.h;
        if (os4Var == null) {
            st4 st4Var = this.K;
            os4Var = (st4Var == null || (str2 = this.n) == null) ? null : st4Var.c.v(str2);
        }
        if (os4Var != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(os4Var);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.r);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        ns4 ns4Var = this.Z;
        printWriter.println(ns4Var == null ? false : ns4Var.a);
        ns4 ns4Var2 = this.Z;
        if ((ns4Var2 == null ? 0 : ns4Var2.b) != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            ns4 ns4Var3 = this.Z;
            printWriter.println(ns4Var3 == null ? 0 : ns4Var3.b);
        }
        ns4 ns4Var4 = this.Z;
        if ((ns4Var4 == null ? 0 : ns4Var4.c) != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            ns4 ns4Var5 = this.Z;
            printWriter.println(ns4Var5 == null ? 0 : ns4Var5.c);
        }
        ns4 ns4Var6 = this.Z;
        if ((ns4Var6 == null ? 0 : ns4Var6.d) != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            ns4 ns4Var7 = this.Z;
            printWriter.println(ns4Var7 == null ? 0 : ns4Var7.d);
        }
        ns4 ns4Var8 = this.Z;
        if ((ns4Var8 == null ? 0 : ns4Var8.e) != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            ns4 ns4Var9 = this.Z;
            printWriter.println(ns4Var9 != null ? ns4Var9.e : 0);
        }
        if (this.W != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.W);
        }
        if (n() != null) {
            new bq4(this, f()).f(str, printWriter);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.M + ":");
        this.M.w(str.concat("  "), fileDescriptor, printWriter, strArr);
    }

    public final ns4 j() {
        ns4 ns4Var = this.Z;
        if (ns4Var != null) {
            return ns4Var;
        }
        ns4 ns4Var2 = new ns4();
        Object obj = k0;
        ns4Var2.f = obj;
        ns4Var2.g = obj;
        ns4Var2.h = obj;
        ns4Var2.i = null;
        this.Z = ns4Var2;
        return ns4Var2;
    }

    public final rs4 k() {
        qs4 qs4Var = this.L;
        if (qs4Var == null) {
            return null;
        }
        return (rs4) qs4Var.a;
    }

    public final st4 l() {
        if (this.L != null) {
            return this.M;
        }
        ul4.g(this, " has not been attached yet.", "Fragment ");
        return null;
    }

    @Override // z86
    public final b96 m() {
        return this.e0;
    }

    public final Context n() {
        qs4 qs4Var = this.L;
        if (qs4Var == null) {
            return null;
        }
        return qs4Var.b;
    }

    public final int o() {
        q86 q86Var = this.d0;
        return (q86Var == q86.b || this.N == null) ? q86Var.ordinal() : Math.min(q86Var.ordinal(), this.N.o());
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.V = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        rs4 k = k();
        if (k != null) {
            k.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        } else {
            ul4.g(this, " not attached to an activity.", "Fragment ");
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.V = true;
    }

    public final st4 p() {
        st4 st4Var = this.K;
        if (st4Var != null) {
            return st4Var;
        }
        ul4.g(this, " not associated with a fragment manager.", "Fragment ");
        return null;
    }

    public final String q(int i) {
        return K().getResources().getString(i);
    }

    public final void r() {
        this.e0 = new b96(this);
        this.h0 = new ny(this);
        this.g0 = null;
        ArrayList arrayList = this.i0;
        ls4 ls4Var = this.j0;
        if (arrayList.contains(ls4Var)) {
            return;
        }
        if (this.a >= 0) {
            ls4Var.a();
        } else {
            arrayList.add(ls4Var);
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
        this.M = new tt4();
        this.L = null;
        this.O = 0;
        this.P = 0;
        this.Q = null;
        this.R = false;
        this.S = false;
    }

    public final void startActivityForResult(Intent intent, int i) {
        if (this.L == null) {
            ul4.g(this, " not attached to Activity", "Fragment ");
            return;
        }
        st4 p = p();
        if (p.C != null) {
            String str = this.e;
            ot4 ot4Var = new ot4();
            ot4Var.a = str;
            ot4Var.b = i;
            p.F.addLast(ot4Var);
            p.C.a(intent);
            return;
        }
        qs4 qs4Var = p.w;
        qs4Var.getClass();
        intent.getClass();
        if (i == -1) {
            qs4Var.b.startActivity(intent, null);
        } else {
            xpb.d("Starting activity with a requestCode requires a FragmentActivity host");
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
            os4 os4Var = this.N;
            if (os4Var == null ? false : os4Var.u()) {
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
        if (st4.K(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i + " resultCode: " + i2 + " data: " + intent);
        }
    }

    public void y(Context context) {
        this.V = true;
        qs4 qs4Var = this.L;
        if ((qs4Var == null ? null : qs4Var.a) != null) {
            this.V = true;
        }
    }

    public void z(Bundle bundle) {
        this.V = true;
        L();
        tt4 tt4Var = this.M;
        if (tt4Var.v >= 1) {
            return;
        }
        tt4Var.H = false;
        tt4Var.I = false;
        tt4Var.O.g = false;
        tt4Var.u(1);
    }

    public void G(Bundle bundle) {
    }
}
