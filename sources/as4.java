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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class as4 implements ComponentCallbacks, View.OnCreateContextMenuListener, g76, unc, ki5, fz9 {
    public static final Object k0 = new Object();
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;
    public int J;
    public dt4 K;
    public cs4 L;
    public as4 N;
    public int O;
    public int P;
    public String Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean V;
    public ViewGroup W;
    public boolean X;
    public zr4 Z;
    public boolean a0;
    public Bundle b;
    public boolean b0;
    public SparseArray c;
    public String c0;
    public Bundle d;
    public x66 d0;
    public i76 e0;
    public Bundle f;
    public final sn7 f0;
    public gz9 g0;
    public as4 h;
    public ey h0;
    public final ArrayList i0;
    public final xr4 j0;
    public int r;
    public boolean w;
    public boolean x;
    public boolean y;
    public int a = -1;
    public String e = UUID.randomUUID().toString();
    public String n = null;
    public Boolean s = null;
    public et4 M = new et4();
    public final boolean U = true;
    public boolean Y = true;

    public as4() {
        new gw3(this, (byte) 8);
        this.d0 = x66.e;
        this.f0 = new sn7();
        this.i0 = new ArrayList();
        this.j0 = new xr4(this);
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
        cs4 cs4Var = this.L;
        if (cs4Var == null) {
            knb.g("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
            return null;
        }
        ds4 ds4Var = cs4Var.e;
        LayoutInflater cloneInContext = ds4Var.getLayoutInflater().cloneInContext(ds4Var);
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
        el4.g(this, " not attached to a context.", "Fragment ");
        return null;
    }

    public final void L() {
        Bundle bundle;
        Bundle bundle2 = this.b;
        if (bundle2 == null || (bundle = bundle2.getBundle("childFragmentManager")) == null) {
            return;
        }
        this.M.X(bundle);
        et4 et4Var = this.M;
        et4Var.H = false;
        et4Var.I = false;
        et4Var.O.g = false;
        et4Var.u(1);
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
        dt4 dt4Var = this.K;
        if (dt4Var != null) {
            if (dt4Var == null ? false : dt4Var.P()) {
                knb.g("Fragment already added and state has been saved");
                return;
            }
        }
        this.f = bundle;
    }

    @Override // ki5
    public final snc c() {
        Application application = null;
        if (this.K == null) {
            knb.g("Can't access ViewModels from detached fragment");
            return null;
        }
        gz9 gz9Var = this.g0;
        if (gz9Var != null) {
            return gz9Var;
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
        if (application == null && dt4.K(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + K().getApplicationContext() + ", you will need CreationExtras to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        gz9 gz9Var2 = new gz9(application, this, this.f);
        this.g0 = gz9Var2;
        return gz9Var2;
    }

    @Override // ki5
    public final qn7 d() {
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
        if (application == null && dt4.K(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + K().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        qn7 qn7Var = new qn7();
        LinkedHashMap linkedHashMap = (LinkedHashMap) qn7Var.a;
        if (application != null) {
            linkedHashMap.put(rnc.I, application);
        }
        linkedHashMap.put(eod.a, this);
        linkedHashMap.put(eod.b, this);
        Bundle bundle = this.f;
        if (bundle != null) {
            linkedHashMap.put(eod.c, bundle);
        }
        return qn7Var;
    }

    public final Activity e() {
        return k();
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    @Override // unc
    public final tnc f() {
        if (this.K == null) {
            knb.g("Can't access ViewModels from detached fragment");
            return null;
        }
        if (o() == 1) {
            knb.g("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
            return null;
        }
        HashMap hashMap = this.K.O.d;
        tnc tncVar = (tnc) hashMap.get(this.e);
        if (tncVar != null) {
            return tncVar;
        }
        tnc tncVar2 = new tnc();
        hashMap.put(this.e, tncVar2);
        return tncVar2;
    }

    @Override // fz9
    public final bp g() {
        return (bp) this.h0.d;
    }

    public aue h() {
        return new rh3(this);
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
        as4 as4Var = this.h;
        if (as4Var == null) {
            dt4 dt4Var = this.K;
            as4Var = (dt4Var == null || (str2 = this.n) == null) ? null : dt4Var.c.m(str2);
        }
        if (as4Var != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(as4Var);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.r);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        zr4 zr4Var = this.Z;
        printWriter.println(zr4Var == null ? false : zr4Var.a);
        zr4 zr4Var2 = this.Z;
        if ((zr4Var2 == null ? 0 : zr4Var2.b) != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            zr4 zr4Var3 = this.Z;
            printWriter.println(zr4Var3 == null ? 0 : zr4Var3.b);
        }
        zr4 zr4Var4 = this.Z;
        if ((zr4Var4 == null ? 0 : zr4Var4.c) != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            zr4 zr4Var5 = this.Z;
            printWriter.println(zr4Var5 == null ? 0 : zr4Var5.c);
        }
        zr4 zr4Var6 = this.Z;
        if ((zr4Var6 == null ? 0 : zr4Var6.d) != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            zr4 zr4Var7 = this.Z;
            printWriter.println(zr4Var7 == null ? 0 : zr4Var7.d);
        }
        zr4 zr4Var8 = this.Z;
        if ((zr4Var8 == null ? 0 : zr4Var8.e) != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            zr4 zr4Var9 = this.Z;
            printWriter.println(zr4Var9 != null ? zr4Var9.e : 0);
        }
        if (this.W != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.W);
        }
        if (n() != null) {
            new em4(this, f()).j(str, printWriter);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.M + ":");
        this.M.w(str.concat("  "), fileDescriptor, printWriter, strArr);
    }

    public final zr4 j() {
        zr4 zr4Var = this.Z;
        if (zr4Var != null) {
            return zr4Var;
        }
        zr4 zr4Var2 = new zr4();
        Object obj = k0;
        zr4Var2.f = obj;
        zr4Var2.g = obj;
        zr4Var2.h = obj;
        zr4Var2.i = null;
        this.Z = zr4Var2;
        return zr4Var2;
    }

    public final ds4 k() {
        cs4 cs4Var = this.L;
        if (cs4Var == null) {
            return null;
        }
        return (ds4) cs4Var.a;
    }

    public final dt4 l() {
        if (this.L != null) {
            return this.M;
        }
        el4.g(this, " has not been attached yet.", "Fragment ");
        return null;
    }

    @Override // g76
    public final i76 m() {
        return this.e0;
    }

    public final Context n() {
        cs4 cs4Var = this.L;
        if (cs4Var == null) {
            return null;
        }
        return cs4Var.b;
    }

    public final int o() {
        x66 x66Var = this.d0;
        return (x66Var == x66.b || this.N == null) ? x66Var.ordinal() : Math.min(x66Var.ordinal(), this.N.o());
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.V = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        ds4 k = k();
        if (k != null) {
            k.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        } else {
            el4.g(this, " not attached to an activity.", "Fragment ");
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.V = true;
    }

    public final dt4 p() {
        dt4 dt4Var = this.K;
        if (dt4Var != null) {
            return dt4Var;
        }
        el4.g(this, " not associated with a fragment manager.", "Fragment ");
        return null;
    }

    public final String q(int i) {
        return K().getResources().getString(i);
    }

    public final void r() {
        this.e0 = new i76(this);
        this.h0 = new ey(this);
        this.g0 = null;
        ArrayList arrayList = this.i0;
        xr4 xr4Var = this.j0;
        if (arrayList.contains(xr4Var)) {
            return;
        }
        if (this.a >= 0) {
            xr4Var.a();
        } else {
            arrayList.add(xr4Var);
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
        this.M = new et4();
        this.L = null;
        this.O = 0;
        this.P = 0;
        this.Q = null;
        this.R = false;
        this.S = false;
    }

    public final void startActivityForResult(Intent intent, int i) {
        if (this.L == null) {
            el4.g(this, " not attached to Activity", "Fragment ");
            return;
        }
        dt4 p = p();
        if (p.C != null) {
            String str = this.e;
            zs4 zs4Var = new zs4();
            zs4Var.a = str;
            zs4Var.b = i;
            p.F.addLast(zs4Var);
            p.C.a(intent);
            return;
        }
        cs4 cs4Var = p.w;
        cs4Var.getClass();
        intent.getClass();
        if (i == -1) {
            cs4Var.b.startActivity(intent, null);
        } else {
            knb.g("Starting activity with a requestCode requires a FragmentActivity host");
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
            as4 as4Var = this.N;
            if (as4Var == null ? false : as4Var.u()) {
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
        if (dt4.K(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i + " resultCode: " + i2 + " data: " + intent);
        }
    }

    public void y(Context context) {
        this.V = true;
        cs4 cs4Var = this.L;
        if ((cs4Var == null ? null : cs4Var.a) != null) {
            this.V = true;
        }
    }

    public void z(Bundle bundle) {
        this.V = true;
        L();
        et4 et4Var = this.M;
        if (et4Var.v >= 1) {
            return;
        }
        et4Var.H = false;
        et4Var.I = false;
        et4Var.O.g = false;
        et4Var.u(1);
    }

    public void G(Bundle bundle) {
    }
}
