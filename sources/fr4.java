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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class fr4 implements ComponentCallbacks, View.OnCreateContextMenuListener, k66, zmc, oh5, py9 {
    public static final Object k0 = new Object();
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;
    public int J;
    public is4 K;
    public hr4 L;
    public fr4 N;
    public int O;
    public int P;
    public String Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean V;
    public ViewGroup W;
    public boolean X;
    public er4 Z;
    public boolean a0;
    public Bundle b;
    public boolean b0;
    public SparseArray c;
    public String c0;
    public Bundle d;
    public b66 d0;
    public m66 e0;
    public Bundle f;
    public final cn7 f0;
    public qy9 g0;
    public fr4 h;
    public px h0;
    public final ArrayList i0;
    public final cr4 j0;
    public int r;
    public boolean w;
    public boolean x;
    public boolean y;
    public int a = -1;
    public String e = UUID.randomUUID().toString();
    public String n = null;
    public Boolean s = null;
    public js4 M = new js4();
    public final boolean U = true;
    public boolean Y = true;

    public fr4() {
        new lv3(this, (byte) 8);
        this.d0 = b66.e;
        this.f0 = new cn7();
        this.i0 = new ArrayList();
        this.j0 = new cr4(this);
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
        hr4 hr4Var = this.L;
        if (hr4Var == null) {
            rmb.g("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
            return null;
        }
        ir4 ir4Var = hr4Var.e;
        LayoutInflater cloneInContext = ir4Var.getLayoutInflater().cloneInContext(ir4Var);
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
        kk4.g(this, " not attached to a context.", "Fragment ");
        return null;
    }

    public final void L() {
        Bundle bundle;
        Bundle bundle2 = this.b;
        if (bundle2 == null || (bundle = bundle2.getBundle("childFragmentManager")) == null) {
            return;
        }
        this.M.X(bundle);
        js4 js4Var = this.M;
        js4Var.H = false;
        js4Var.I = false;
        js4Var.O.g = false;
        js4Var.u(1);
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
        is4 is4Var = this.K;
        if (is4Var != null) {
            if (is4Var == null ? false : is4Var.P()) {
                rmb.g("Fragment already added and state has been saved");
                return;
            }
        }
        this.f = bundle;
    }

    @Override // oh5
    public final xmc c() {
        Application application = null;
        if (this.K == null) {
            rmb.g("Can't access ViewModels from detached fragment");
            return null;
        }
        qy9 qy9Var = this.g0;
        if (qy9Var != null) {
            return qy9Var;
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
        if (application == null && is4.K(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + K().getApplicationContext() + ", you will need CreationExtras to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        qy9 qy9Var2 = new qy9(application, this, this.f);
        this.g0 = qy9Var2;
        return qy9Var2;
    }

    @Override // oh5
    public final an7 d() {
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
        if (application == null && is4.K(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + K().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        an7 an7Var = new an7();
        LinkedHashMap linkedHashMap = (LinkedHashMap) an7Var.a;
        if (application != null) {
            linkedHashMap.put(wmc.I, application);
        }
        linkedHashMap.put(fnd.a, this);
        linkedHashMap.put(fnd.b, this);
        Bundle bundle = this.f;
        if (bundle != null) {
            linkedHashMap.put(fnd.c, bundle);
        }
        return an7Var;
    }

    public final Activity e() {
        return k();
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    @Override // zmc
    public final ymc f() {
        if (this.K == null) {
            rmb.g("Can't access ViewModels from detached fragment");
            return null;
        }
        if (o() == 1) {
            rmb.g("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
            return null;
        }
        HashMap hashMap = this.K.O.d;
        ymc ymcVar = (ymc) hashMap.get(this.e);
        if (ymcVar != null) {
            return ymcVar;
        }
        ymc ymcVar2 = new ymc();
        hashMap.put(this.e, ymcVar2);
        return ymcVar2;
    }

    @Override // py9
    public final no g() {
        return (no) this.h0.d;
    }

    public cte h() {
        return new xg3(this);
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
        fr4 fr4Var = this.h;
        if (fr4Var == null) {
            is4 is4Var = this.K;
            fr4Var = (is4Var == null || (str2 = this.n) == null) ? null : is4Var.c.l(str2);
        }
        if (fr4Var != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(fr4Var);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.r);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        er4 er4Var = this.Z;
        printWriter.println(er4Var == null ? false : er4Var.a);
        er4 er4Var2 = this.Z;
        if ((er4Var2 == null ? 0 : er4Var2.b) != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            er4 er4Var3 = this.Z;
            printWriter.println(er4Var3 == null ? 0 : er4Var3.b);
        }
        er4 er4Var4 = this.Z;
        if ((er4Var4 == null ? 0 : er4Var4.c) != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            er4 er4Var5 = this.Z;
            printWriter.println(er4Var5 == null ? 0 : er4Var5.c);
        }
        er4 er4Var6 = this.Z;
        if ((er4Var6 == null ? 0 : er4Var6.d) != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            er4 er4Var7 = this.Z;
            printWriter.println(er4Var7 == null ? 0 : er4Var7.d);
        }
        er4 er4Var8 = this.Z;
        if ((er4Var8 == null ? 0 : er4Var8.e) != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            er4 er4Var9 = this.Z;
            printWriter.println(er4Var9 != null ? er4Var9.e : 0);
        }
        if (this.W != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.W);
        }
        if (n() != null) {
            new jl4(this, f()).h(str, printWriter);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.M + ":");
        this.M.w(str.concat("  "), fileDescriptor, printWriter, strArr);
    }

    public final er4 j() {
        er4 er4Var = this.Z;
        if (er4Var != null) {
            return er4Var;
        }
        er4 er4Var2 = new er4();
        Object obj = k0;
        er4Var2.f = obj;
        er4Var2.g = obj;
        er4Var2.h = obj;
        er4Var2.i = null;
        this.Z = er4Var2;
        return er4Var2;
    }

    public final ir4 k() {
        hr4 hr4Var = this.L;
        if (hr4Var == null) {
            return null;
        }
        return (ir4) hr4Var.a;
    }

    public final is4 l() {
        if (this.L != null) {
            return this.M;
        }
        kk4.g(this, " has not been attached yet.", "Fragment ");
        return null;
    }

    @Override // k66
    public final m66 m() {
        return this.e0;
    }

    public final Context n() {
        hr4 hr4Var = this.L;
        if (hr4Var == null) {
            return null;
        }
        return hr4Var.b;
    }

    public final int o() {
        b66 b66Var = this.d0;
        return (b66Var == b66.b || this.N == null) ? b66Var.ordinal() : Math.min(b66Var.ordinal(), this.N.o());
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.V = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        ir4 k = k();
        if (k != null) {
            k.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        } else {
            kk4.g(this, " not attached to an activity.", "Fragment ");
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.V = true;
    }

    public final is4 p() {
        is4 is4Var = this.K;
        if (is4Var != null) {
            return is4Var;
        }
        kk4.g(this, " not associated with a fragment manager.", "Fragment ");
        return null;
    }

    public final String q(int i) {
        return K().getResources().getString(i);
    }

    public final void r() {
        this.e0 = new m66(this);
        this.h0 = new px(this);
        this.g0 = null;
        ArrayList arrayList = this.i0;
        cr4 cr4Var = this.j0;
        if (arrayList.contains(cr4Var)) {
            return;
        }
        if (this.a >= 0) {
            cr4Var.a();
        } else {
            arrayList.add(cr4Var);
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
        this.M = new js4();
        this.L = null;
        this.O = 0;
        this.P = 0;
        this.Q = null;
        this.R = false;
        this.S = false;
    }

    public final void startActivityForResult(Intent intent, int i) {
        if (this.L == null) {
            kk4.g(this, " not attached to Activity", "Fragment ");
            return;
        }
        is4 p = p();
        if (p.C != null) {
            String str = this.e;
            es4 es4Var = new es4();
            es4Var.a = str;
            es4Var.b = i;
            p.F.addLast(es4Var);
            p.C.a(intent);
            return;
        }
        hr4 hr4Var = p.w;
        hr4Var.getClass();
        intent.getClass();
        if (i == -1) {
            hr4Var.b.startActivity(intent, null);
        } else {
            rmb.g("Starting activity with a requestCode requires a FragmentActivity host");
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
            fr4 fr4Var = this.N;
            if (fr4Var == null ? false : fr4Var.u()) {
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
        if (is4.K(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i + " resultCode: " + i2 + " data: " + intent);
        }
    }

    public void y(Context context) {
        this.V = true;
        hr4 hr4Var = this.L;
        if ((hr4Var == null ? null : hr4Var.a) != null) {
            this.V = true;
        }
    }

    public void z(Bundle bundle) {
        this.V = true;
        L();
        js4 js4Var = this.M;
        if (js4Var.v >= 1) {
            return;
        }
        js4Var.H = false;
        js4Var.I = false;
        js4Var.O.g = false;
        js4Var.u(1);
    }

    public void G(Bundle bundle) {
    }
}
