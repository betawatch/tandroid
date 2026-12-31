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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class mr4 implements ComponentCallbacks, View.OnCreateContextMenuListener, w66, sqf, di5, xx9 {
    public static final Object n0 = new Object();
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public int M;
    public os4 N;
    public or4 O;
    public mr4 Q;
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
    public lr4 c0;
    public Bundle d;
    public boolean d0;
    public boolean e0;
    public Bundle f;
    public String f0;
    public n66 g0;
    public mr4 h;
    public y66 h0;
    public final hn7 i0;
    public yx9 j0;
    public yy k0;
    public final ArrayList l0;
    public final jr4 m0;
    public int r;
    public boolean w;
    public boolean x;
    public boolean y;
    public int a = -1;
    public String e = UUID.randomUUID().toString();
    public String n = null;
    public Boolean s = null;
    public ps4 P = new ps4();
    public final boolean X = true;
    public boolean b0 = true;

    public mr4() {
        new bt3(this, (byte) 10);
        this.g0 = n66.e;
        this.i0 = new hn7();
        this.l0 = new ArrayList();
        this.m0 = new jr4(this);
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
        or4 or4Var = this.O;
        if (or4Var == null) {
            une.b("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
            return null;
        }
        pr4 pr4Var = or4Var.e;
        LayoutInflater cloneInContext = pr4Var.getLayoutInflater().cloneInContext(pr4Var);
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
        tk4.f(this, " not attached to a context.", "Fragment ");
        return null;
    }

    public final void L() {
        Bundle bundle;
        Bundle bundle2 = this.b;
        if (bundle2 == null || (bundle = bundle2.getBundle("childFragmentManager")) == null) {
            return;
        }
        this.P.X(bundle);
        ps4 ps4Var = this.P;
        ps4Var.H = false;
        ps4Var.I = false;
        ps4Var.O.g = false;
        ps4Var.u(1);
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
        os4 os4Var = this.N;
        if (os4Var != null) {
            if (os4Var == null ? false : os4Var.P()) {
                une.b("Fragment already added and state has been saved");
                return;
            }
        }
        this.f = bundle;
    }

    @Override // di5
    public final oqf c() {
        Application application = null;
        if (this.N == null) {
            une.b("Can't access ViewModels from detached fragment");
            return null;
        }
        yx9 yx9Var = this.j0;
        if (yx9Var != null) {
            return yx9Var;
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
        if (application == null && os4.K(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + K().getApplicationContext() + ", you will need CreationExtras to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        yx9 yx9Var2 = new yx9(application, this, this.f);
        this.j0 = yx9Var2;
        return yx9Var2;
    }

    @Override // di5
    public final fn7 d() {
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
        if (application == null && os4.K(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + K().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        fn7 fn7Var = new fn7();
        LinkedHashMap linkedHashMap = (LinkedHashMap) fn7Var.a;
        if (application != null) {
            linkedHashMap.put(nqf.e, application);
        }
        linkedHashMap.put(pqg.a, this);
        linkedHashMap.put(pqg.b, this);
        Bundle bundle = this.f;
        if (bundle != null) {
            linkedHashMap.put(pqg.c, bundle);
        }
        return fn7Var;
    }

    public final Activity e() {
        return k();
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    @Override // sqf
    public final rqf f() {
        if (this.N == null) {
            une.b("Can't access ViewModels from detached fragment");
            return null;
        }
        if (o() == 1) {
            une.b("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
            return null;
        }
        HashMap hashMap = this.N.O.d;
        rqf rqfVar = (rqf) hashMap.get(this.e);
        if (rqfVar != null) {
            return rqfVar;
        }
        rqf rqfVar2 = new rqf();
        hashMap.put(this.e, rqfVar2);
        return rqfVar2;
    }

    @Override // xx9
    public final cq g() {
        return (cq) this.k0.d;
    }

    public cyh h() {
        return new mh3(this);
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
        mr4 mr4Var = this.h;
        if (mr4Var == null) {
            os4 os4Var = this.N;
            mr4Var = (os4Var == null || (str2 = this.n) == null) ? null : os4Var.c.r(str2);
        }
        if (mr4Var != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(mr4Var);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.r);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        lr4 lr4Var = this.c0;
        printWriter.println(lr4Var == null ? false : lr4Var.a);
        lr4 lr4Var2 = this.c0;
        if ((lr4Var2 == null ? 0 : lr4Var2.b) != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            lr4 lr4Var3 = this.c0;
            printWriter.println(lr4Var3 == null ? 0 : lr4Var3.b);
        }
        lr4 lr4Var4 = this.c0;
        if ((lr4Var4 == null ? 0 : lr4Var4.c) != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            lr4 lr4Var5 = this.c0;
            printWriter.println(lr4Var5 == null ? 0 : lr4Var5.c);
        }
        lr4 lr4Var6 = this.c0;
        if ((lr4Var6 == null ? 0 : lr4Var6.d) != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            lr4 lr4Var7 = this.c0;
            printWriter.println(lr4Var7 == null ? 0 : lr4Var7.d);
        }
        lr4 lr4Var8 = this.c0;
        if ((lr4Var8 == null ? 0 : lr4Var8.e) != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            lr4 lr4Var9 = this.c0;
            printWriter.println(lr4Var9 != null ? lr4Var9.e : 0);
        }
        if (this.Z != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.Z);
        }
        if (n() != null) {
            new nw3(this, f()).K(str, printWriter);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.P + ":");
        this.P.w(str.concat("  "), fileDescriptor, printWriter, strArr);
    }

    public final lr4 j() {
        lr4 lr4Var = this.c0;
        if (lr4Var != null) {
            return lr4Var;
        }
        lr4 lr4Var2 = new lr4();
        Object obj = n0;
        lr4Var2.f = obj;
        lr4Var2.g = obj;
        lr4Var2.h = obj;
        lr4Var2.i = null;
        this.c0 = lr4Var2;
        return lr4Var2;
    }

    public final pr4 k() {
        or4 or4Var = this.O;
        if (or4Var == null) {
            return null;
        }
        return (pr4) or4Var.a;
    }

    public final os4 l() {
        if (this.O != null) {
            return this.P;
        }
        tk4.f(this, " has not been attached yet.", "Fragment ");
        return null;
    }

    @Override // w66
    public final y66 m() {
        return this.h0;
    }

    public final Context n() {
        or4 or4Var = this.O;
        if (or4Var == null) {
            return null;
        }
        return or4Var.b;
    }

    public final int o() {
        n66 n66Var = this.g0;
        return (n66Var == n66.b || this.Q == null) ? n66Var.ordinal() : Math.min(n66Var.ordinal(), this.Q.o());
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.Y = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        pr4 k = k();
        if (k != null) {
            k.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        } else {
            tk4.f(this, " not attached to an activity.", "Fragment ");
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.Y = true;
    }

    public final os4 p() {
        os4 os4Var = this.N;
        if (os4Var != null) {
            return os4Var;
        }
        tk4.f(this, " not associated with a fragment manager.", "Fragment ");
        return null;
    }

    public final String q(int i) {
        return K().getResources().getString(i);
    }

    public final void r() {
        this.h0 = new y66(this);
        this.k0 = new yy(this);
        this.j0 = null;
        ArrayList arrayList = this.l0;
        jr4 jr4Var = this.m0;
        if (arrayList.contains(jr4Var)) {
            return;
        }
        if (this.a >= 0) {
            jr4Var.a();
        } else {
            arrayList.add(jr4Var);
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
        this.P = new ps4();
        this.O = null;
        this.R = 0;
        this.S = 0;
        this.T = null;
        this.U = false;
        this.V = false;
    }

    public final void startActivityForResult(Intent intent, int i) {
        if (this.O == null) {
            tk4.f(this, " not attached to Activity", "Fragment ");
            return;
        }
        os4 p = p();
        if (p.C != null) {
            String str = this.e;
            ks4 ks4Var = new ks4();
            ks4Var.a = str;
            ks4Var.b = i;
            p.F.addLast(ks4Var);
            p.C.a(intent);
            return;
        }
        or4 or4Var = p.w;
        or4Var.getClass();
        intent.getClass();
        if (i == -1) {
            or4Var.b.startActivity(intent, null);
        } else {
            une.b("Starting activity with a requestCode requires a FragmentActivity host");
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
            mr4 mr4Var = this.Q;
            if (mr4Var == null ? false : mr4Var.u()) {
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
        if (os4.K(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i + " resultCode: " + i2 + " data: " + intent);
        }
    }

    public void y(Context context) {
        this.Y = true;
        or4 or4Var = this.O;
        if ((or4Var == null ? null : or4Var.a) != null) {
            this.Y = true;
        }
    }

    public void z(Bundle bundle) {
        this.Y = true;
        L();
        ps4 ps4Var = this.P;
        if (ps4Var.v >= 1) {
            return;
        }
        ps4Var.H = false;
        ps4Var.I = false;
        ps4Var.O.g = false;
        ps4Var.u(1);
    }

    public void G(Bundle bundle) {
    }
}
