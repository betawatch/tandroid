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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class au4 implements ComponentCallbacks, View.OnCreateContextMenuListener, ha6, oif, fl5, v3a {
    public static final Object n0 = new Object();
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public int M;
    public cv4 N;
    public cu4 O;
    public au4 Q;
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
    public zt4 c0;
    public Bundle d;
    public boolean d0;
    public boolean e0;
    public Bundle f;
    public String f0;
    public y96 g0;
    public au4 h;
    public ja6 h0;
    public final mr7 i0;
    public w3a j0;
    public cz k0;
    public final ArrayList l0;
    public final xt4 m0;
    public int r;
    public boolean w;
    public boolean x;
    public boolean y;
    public int a = -1;
    public String e = UUID.randomUUID().toString();
    public String n = null;
    public Boolean s = null;
    public dv4 P = new dv4();
    public final boolean X = true;
    public boolean b0 = true;

    public au4() {
        new ru3(this, (byte) 10);
        this.g0 = y96.e;
        this.i0 = new mr7();
        this.l0 = new ArrayList();
        this.m0 = new xt4(this);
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
        cu4 cu4Var = this.O;
        if (cu4Var == null) {
            rfe.b("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
            return null;
        }
        du4 du4Var = cu4Var.e;
        LayoutInflater cloneInContext = du4Var.getLayoutInflater().cloneInContext(du4Var);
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
        gn4.f(this, " not attached to a context.", "Fragment ");
        return null;
    }

    public final void L() {
        Bundle bundle;
        Bundle bundle2 = this.b;
        if (bundle2 == null || (bundle = bundle2.getBundle("childFragmentManager")) == null) {
            return;
        }
        this.P.X(bundle);
        dv4 dv4Var = this.P;
        dv4Var.H = false;
        dv4Var.I = false;
        dv4Var.O.g = false;
        dv4Var.u(1);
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
        cv4 cv4Var = this.N;
        if (cv4Var != null) {
            if (cv4Var == null ? false : cv4Var.P()) {
                rfe.b("Fragment already added and state has been saved");
                return;
            }
        }
        this.f = bundle;
    }

    @Override // fl5
    public final lif c() {
        Application application = null;
        if (this.N == null) {
            rfe.b("Can't access ViewModels from detached fragment");
            return null;
        }
        w3a w3aVar = this.j0;
        if (w3aVar != null) {
            return w3aVar;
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
        if (application == null && cv4.K(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + K().getApplicationContext() + ", you will need CreationExtras to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        w3a w3aVar2 = new w3a(application, this, this.f);
        this.j0 = w3aVar2;
        return w3aVar2;
    }

    @Override // fl5
    public final kr7 d() {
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
        if (application == null && cv4.K(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + K().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        kr7 kr7Var = new kr7();
        LinkedHashMap linkedHashMap = (LinkedHashMap) kr7Var.a;
        if (application != null) {
            linkedHashMap.put(kif.e, application);
        }
        linkedHashMap.put(xig.a, this);
        linkedHashMap.put(xig.b, this);
        Bundle bundle = this.f;
        if (bundle != null) {
            linkedHashMap.put(xig.c, bundle);
        }
        return kr7Var;
    }

    public final Activity e() {
        return k();
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    @Override // oif
    public final nif f() {
        if (this.N == null) {
            rfe.b("Can't access ViewModels from detached fragment");
            return null;
        }
        if (o() == 1) {
            rfe.b("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
            return null;
        }
        HashMap hashMap = this.N.O.d;
        nif nifVar = (nif) hashMap.get(this.e);
        if (nifVar != null) {
            return nifVar;
        }
        nif nifVar2 = new nif();
        hashMap.put(this.e, nifVar2);
        return nifVar2;
    }

    @Override // v3a
    public final aq g() {
        return (aq) this.k0.d;
    }

    public rph h() {
        return new cj3(this);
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
        au4 au4Var = this.h;
        if (au4Var == null) {
            cv4 cv4Var = this.N;
            au4Var = (cv4Var == null || (str2 = this.n) == null) ? null : cv4Var.c.m(str2);
        }
        if (au4Var != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(au4Var);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.r);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        zt4 zt4Var = this.c0;
        printWriter.println(zt4Var == null ? false : zt4Var.a);
        zt4 zt4Var2 = this.c0;
        if ((zt4Var2 == null ? 0 : zt4Var2.b) != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            zt4 zt4Var3 = this.c0;
            printWriter.println(zt4Var3 == null ? 0 : zt4Var3.b);
        }
        zt4 zt4Var4 = this.c0;
        if ((zt4Var4 == null ? 0 : zt4Var4.c) != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            zt4 zt4Var5 = this.c0;
            printWriter.println(zt4Var5 == null ? 0 : zt4Var5.c);
        }
        zt4 zt4Var6 = this.c0;
        if ((zt4Var6 == null ? 0 : zt4Var6.d) != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            zt4 zt4Var7 = this.c0;
            printWriter.println(zt4Var7 == null ? 0 : zt4Var7.d);
        }
        zt4 zt4Var8 = this.c0;
        if ((zt4Var8 == null ? 0 : zt4Var8.e) != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            zt4 zt4Var9 = this.c0;
            printWriter.println(zt4Var9 != null ? zt4Var9.e : 0);
        }
        if (this.Z != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.Z);
        }
        if (n() != null) {
            new kf4(this, f()).H(str, printWriter);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.P + ":");
        this.P.w(str.concat("  "), fileDescriptor, printWriter, strArr);
    }

    public final zt4 j() {
        zt4 zt4Var = this.c0;
        if (zt4Var != null) {
            return zt4Var;
        }
        zt4 zt4Var2 = new zt4();
        Object obj = n0;
        zt4Var2.f = obj;
        zt4Var2.g = obj;
        zt4Var2.h = obj;
        zt4Var2.i = null;
        this.c0 = zt4Var2;
        return zt4Var2;
    }

    public final du4 k() {
        cu4 cu4Var = this.O;
        if (cu4Var == null) {
            return null;
        }
        return (du4) cu4Var.a;
    }

    public final cv4 l() {
        if (this.O != null) {
            return this.P;
        }
        gn4.f(this, " has not been attached yet.", "Fragment ");
        return null;
    }

    @Override // ha6
    public final ja6 m() {
        return this.h0;
    }

    public final Context n() {
        cu4 cu4Var = this.O;
        if (cu4Var == null) {
            return null;
        }
        return cu4Var.b;
    }

    public final int o() {
        y96 y96Var = this.g0;
        return (y96Var == y96.b || this.Q == null) ? y96Var.ordinal() : Math.min(y96Var.ordinal(), this.Q.o());
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.Y = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        du4 k = k();
        if (k != null) {
            k.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        } else {
            gn4.f(this, " not attached to an activity.", "Fragment ");
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.Y = true;
    }

    public final cv4 p() {
        cv4 cv4Var = this.N;
        if (cv4Var != null) {
            return cv4Var;
        }
        gn4.f(this, " not associated with a fragment manager.", "Fragment ");
        return null;
    }

    public final String q(int i) {
        return K().getResources().getString(i);
    }

    public final void r() {
        this.h0 = new ja6(this);
        this.k0 = new cz(this);
        this.j0 = null;
        ArrayList arrayList = this.l0;
        xt4 xt4Var = this.m0;
        if (arrayList.contains(xt4Var)) {
            return;
        }
        if (this.a >= 0) {
            xt4Var.a();
        } else {
            arrayList.add(xt4Var);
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
        this.P = new dv4();
        this.O = null;
        this.R = 0;
        this.S = 0;
        this.T = null;
        this.U = false;
        this.V = false;
    }

    public final void startActivityForResult(Intent intent, int i) {
        if (this.O == null) {
            gn4.f(this, " not attached to Activity", "Fragment ");
            return;
        }
        cv4 p = p();
        if (p.C != null) {
            String str = this.e;
            yu4 yu4Var = new yu4();
            yu4Var.a = str;
            yu4Var.b = i;
            p.F.addLast(yu4Var);
            p.C.a(intent);
            return;
        }
        cu4 cu4Var = p.w;
        cu4Var.getClass();
        intent.getClass();
        if (i == -1) {
            cu4Var.b.startActivity(intent, null);
        } else {
            rfe.b("Starting activity with a requestCode requires a FragmentActivity host");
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
            au4 au4Var = this.Q;
            if (au4Var == null ? false : au4Var.u()) {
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
        if (cv4.K(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i + " resultCode: " + i2 + " data: " + intent);
        }
    }

    public void y(Context context) {
        this.Y = true;
        cu4 cu4Var = this.O;
        if ((cu4Var == null ? null : cu4Var.a) != null) {
            this.Y = true;
        }
    }

    public void z(Bundle bundle) {
        this.Y = true;
        L();
        dv4 dv4Var = this.P;
        if (dv4Var.v >= 1) {
            return;
        }
        dv4Var.H = false;
        dv4Var.I = false;
        dv4Var.O.g = false;
        dv4Var.u(1);
    }

    public void G(Bundle bundle) {
    }
}
