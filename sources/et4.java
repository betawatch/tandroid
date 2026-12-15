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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class et4 implements ComponentCallbacks, View.OnCreateContextMenuListener, y96, dsc, zk5, t2a {
    public static final Object k0 = new Object();
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;
    public int J;
    public iu4 K;
    public gt4 L;
    public et4 N;
    public int O;
    public int P;
    public String Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean V;
    public ViewGroup W;
    public boolean X;
    public dt4 Z;
    public boolean a0;
    public Bundle b;
    public boolean b0;
    public SparseArray c;
    public String c0;
    public Bundle d;
    public p96 d0;
    public aa6 e0;
    public Bundle f;
    public final dq7 f0;
    public u2a g0;
    public et4 h;
    public oy h0;
    public final ArrayList i0;
    public final bt4 j0;
    public int r;
    public boolean w;
    public boolean x;
    public boolean y;
    public int a = -1;
    public String e = UUID.randomUUID().toString();
    public String n = null;
    public Boolean s = null;
    public ju4 M = new ju4();
    public final boolean U = true;
    public boolean Y = true;

    public et4() {
        new ex3(this, (byte) 8);
        this.d0 = p96.e;
        this.f0 = new dq7();
        this.i0 = new ArrayList();
        this.j0 = new bt4(this);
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
        gt4 gt4Var = this.L;
        if (gt4Var == null) {
            trb.b("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
            return null;
        }
        ht4 ht4Var = gt4Var.e;
        LayoutInflater cloneInContext = ht4Var.getLayoutInflater().cloneInContext(ht4Var);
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
        lm4.h(this, " not attached to a context.", "Fragment ");
        return null;
    }

    public final void L() {
        Bundle bundle;
        Bundle bundle2 = this.b;
        if (bundle2 == null || (bundle = bundle2.getBundle("childFragmentManager")) == null) {
            return;
        }
        this.M.X(bundle);
        ju4 ju4Var = this.M;
        ju4Var.H = false;
        ju4Var.I = false;
        ju4Var.O.g = false;
        ju4Var.u(1);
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
        iu4 iu4Var = this.K;
        if (iu4Var != null) {
            if (iu4Var == null ? false : iu4Var.P()) {
                trb.b("Fragment already added and state has been saved");
                return;
            }
        }
        this.f = bundle;
    }

    @Override // zk5
    public final bsc c() {
        Application application = null;
        if (this.K == null) {
            trb.b("Can't access ViewModels from detached fragment");
            return null;
        }
        u2a u2aVar = this.g0;
        if (u2aVar != null) {
            return u2aVar;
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
        if (application == null && iu4.K(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + K().getApplicationContext() + ", you will need CreationExtras to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        u2a u2aVar2 = new u2a(application, this, this.f);
        this.g0 = u2aVar2;
        return u2aVar2;
    }

    @Override // zk5
    public final bq7 d() {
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
        if (application == null && iu4.K(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + K().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        bq7 bq7Var = new bq7();
        LinkedHashMap linkedHashMap = (LinkedHashMap) bq7Var.a;
        if (application != null) {
            linkedHashMap.put(asc.I, application);
        }
        linkedHashMap.put(osd.a, this);
        linkedHashMap.put(osd.b, this);
        Bundle bundle = this.f;
        if (bundle != null) {
            linkedHashMap.put(osd.c, bundle);
        }
        return bq7Var;
    }

    public final Activity e() {
        return k();
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    @Override // dsc
    public final csc f() {
        if (this.K == null) {
            trb.b("Can't access ViewModels from detached fragment");
            return null;
        }
        if (o() == 1) {
            trb.b("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
            return null;
        }
        HashMap hashMap = this.K.O.d;
        csc cscVar = (csc) hashMap.get(this.e);
        if (cscVar != null) {
            return cscVar;
        }
        csc cscVar2 = new csc();
        hashMap.put(this.e, cscVar2);
        return cscVar2;
    }

    @Override // t2a
    public final op g() {
        return (op) this.h0.d;
    }

    public oye h() {
        return new oi3(this);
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
        et4 et4Var = this.h;
        if (et4Var == null) {
            iu4 iu4Var = this.K;
            et4Var = (iu4Var == null || (str2 = this.n) == null) ? null : iu4Var.c.w(str2);
        }
        if (et4Var != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(et4Var);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.r);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        dt4 dt4Var = this.Z;
        printWriter.println(dt4Var == null ? false : dt4Var.a);
        dt4 dt4Var2 = this.Z;
        if ((dt4Var2 == null ? 0 : dt4Var2.b) != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            dt4 dt4Var3 = this.Z;
            printWriter.println(dt4Var3 == null ? 0 : dt4Var3.b);
        }
        dt4 dt4Var4 = this.Z;
        if ((dt4Var4 == null ? 0 : dt4Var4.c) != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            dt4 dt4Var5 = this.Z;
            printWriter.println(dt4Var5 == null ? 0 : dt4Var5.c);
        }
        dt4 dt4Var6 = this.Z;
        if ((dt4Var6 == null ? 0 : dt4Var6.d) != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            dt4 dt4Var7 = this.Z;
            printWriter.println(dt4Var7 == null ? 0 : dt4Var7.d);
        }
        dt4 dt4Var8 = this.Z;
        if ((dt4Var8 == null ? 0 : dt4Var8.e) != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            dt4 dt4Var9 = this.Z;
            printWriter.println(dt4Var9 != null ? dt4Var9.e : 0);
        }
        if (this.W != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.W);
        }
        if (n() != null) {
            new rq4(this, f()).n(str, printWriter);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.M + ":");
        this.M.w(str.concat("  "), fileDescriptor, printWriter, strArr);
    }

    public final dt4 j() {
        dt4 dt4Var = this.Z;
        if (dt4Var != null) {
            return dt4Var;
        }
        dt4 dt4Var2 = new dt4();
        Object obj = k0;
        dt4Var2.f = obj;
        dt4Var2.g = obj;
        dt4Var2.h = obj;
        dt4Var2.i = null;
        this.Z = dt4Var2;
        return dt4Var2;
    }

    public final ht4 k() {
        gt4 gt4Var = this.L;
        if (gt4Var == null) {
            return null;
        }
        return (ht4) gt4Var.a;
    }

    public final iu4 l() {
        if (this.L != null) {
            return this.M;
        }
        lm4.h(this, " has not been attached yet.", "Fragment ");
        return null;
    }

    @Override // y96
    public final aa6 m() {
        return this.e0;
    }

    public final Context n() {
        gt4 gt4Var = this.L;
        if (gt4Var == null) {
            return null;
        }
        return gt4Var.b;
    }

    public final int o() {
        p96 p96Var = this.d0;
        return (p96Var == p96.b || this.N == null) ? p96Var.ordinal() : Math.min(p96Var.ordinal(), this.N.o());
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.V = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        ht4 k = k();
        if (k != null) {
            k.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        } else {
            lm4.h(this, " not attached to an activity.", "Fragment ");
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.V = true;
    }

    public final iu4 p() {
        iu4 iu4Var = this.K;
        if (iu4Var != null) {
            return iu4Var;
        }
        lm4.h(this, " not associated with a fragment manager.", "Fragment ");
        return null;
    }

    public final String q(int i) {
        return K().getResources().getString(i);
    }

    public final void r() {
        this.e0 = new aa6(this);
        this.h0 = new oy(this);
        this.g0 = null;
        ArrayList arrayList = this.i0;
        bt4 bt4Var = this.j0;
        if (arrayList.contains(bt4Var)) {
            return;
        }
        if (this.a >= 0) {
            bt4Var.a();
        } else {
            arrayList.add(bt4Var);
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
        this.M = new ju4();
        this.L = null;
        this.O = 0;
        this.P = 0;
        this.Q = null;
        this.R = false;
        this.S = false;
    }

    public final void startActivityForResult(Intent intent, int i) {
        if (this.L == null) {
            lm4.h(this, " not attached to Activity", "Fragment ");
            return;
        }
        iu4 p = p();
        if (p.C != null) {
            String str = this.e;
            eu4 eu4Var = new eu4();
            eu4Var.a = str;
            eu4Var.b = i;
            p.F.addLast(eu4Var);
            p.C.a(intent);
            return;
        }
        gt4 gt4Var = p.w;
        gt4Var.getClass();
        intent.getClass();
        if (i == -1) {
            gt4Var.b.startActivity(intent, null);
        } else {
            trb.b("Starting activity with a requestCode requires a FragmentActivity host");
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
            et4 et4Var = this.N;
            if (et4Var == null ? false : et4Var.u()) {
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
        if (iu4.K(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i + " resultCode: " + i2 + " data: " + intent);
        }
    }

    public void y(Context context) {
        this.V = true;
        gt4 gt4Var = this.L;
        if ((gt4Var == null ? null : gt4Var.a) != null) {
            this.V = true;
        }
    }

    public void z(Bundle bundle) {
        this.V = true;
        L();
        ju4 ju4Var = this.M;
        if (ju4Var.v >= 1) {
            return;
        }
        ju4Var.H = false;
        ju4Var.I = false;
        ju4Var.O.g = false;
        ju4Var.u(1);
    }

    public void G(Bundle bundle) {
    }
}
