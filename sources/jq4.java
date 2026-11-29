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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class jq4 implements ComponentCallbacks, View.OnCreateContextMenuListener, f56, vkc, ig5, ow9 {
    public static final Object k0 = new Object();
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;
    public int J;
    public mr4 K;
    public lq4 L;
    public jq4 N;
    public int O;
    public int P;
    public String Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean V;
    public ViewGroup W;
    public boolean X;
    public iq4 Z;
    public boolean a0;
    public Bundle b;
    public boolean b0;
    public SparseArray c;
    public String c0;
    public Bundle d;
    public w46 d0;
    public h56 e0;
    public Bundle f;
    public final vl7 f0;
    public pw9 g0;
    public jq4 h;
    public ry h0;
    public final ArrayList i0;
    public final gq4 j0;
    public int r;
    public boolean w;
    public boolean x;
    public boolean y;
    public int a = -1;
    public String e = UUID.randomUUID().toString();
    public String n = null;
    public Boolean s = null;
    public nr4 M = new nr4();
    public final boolean U = true;
    public boolean Y = true;

    public jq4() {
        new e14(this, (byte) 6);
        this.d0 = w46.e;
        this.f0 = new vl7();
        this.i0 = new ArrayList();
        this.j0 = new gq4(this);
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
        lq4 lq4Var = this.L;
        if (lq4Var == null) {
            okb.g("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
            return null;
        }
        mq4 mq4Var = lq4Var.e;
        LayoutInflater cloneInContext = mq4Var.getLayoutInflater().cloneInContext(mq4Var);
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
        qj4.h(this, " not attached to a context.", "Fragment ");
        return null;
    }

    public final void L() {
        Bundle bundle;
        Bundle bundle2 = this.b;
        if (bundle2 == null || (bundle = bundle2.getBundle("childFragmentManager")) == null) {
            return;
        }
        this.M.X(bundle);
        nr4 nr4Var = this.M;
        nr4Var.H = false;
        nr4Var.I = false;
        nr4Var.O.g = false;
        nr4Var.u(1);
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
        mr4 mr4Var = this.K;
        if (mr4Var != null) {
            if (mr4Var == null ? false : mr4Var.P()) {
                okb.g("Fragment already added and state has been saved");
                return;
            }
        }
        this.f = bundle;
    }

    @Override // ig5
    public final tkc c() {
        Application application = null;
        if (this.K == null) {
            okb.g("Can't access ViewModels from detached fragment");
            return null;
        }
        pw9 pw9Var = this.g0;
        if (pw9Var != null) {
            return pw9Var;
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
        if (application == null && mr4.K(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + K().getApplicationContext() + ", you will need CreationExtras to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        pw9 pw9Var2 = new pw9(application, this, this.f);
        this.g0 = pw9Var2;
        return pw9Var2;
    }

    @Override // ig5
    public final tl7 d() {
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
        if (application == null && mr4.K(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + K().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        tl7 tl7Var = new tl7();
        LinkedHashMap linkedHashMap = (LinkedHashMap) tl7Var.a;
        if (application != null) {
            linkedHashMap.put(skc.I, application);
        }
        linkedHashMap.put(tkd.a, this);
        linkedHashMap.put(tkd.b, this);
        Bundle bundle = this.f;
        if (bundle != null) {
            linkedHashMap.put(tkd.c, bundle);
        }
        return tl7Var;
    }

    public final Activity e() {
        return k();
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    @Override // vkc
    public final ukc f() {
        if (this.K == null) {
            okb.g("Can't access ViewModels from detached fragment");
            return null;
        }
        if (o() == 1) {
            okb.g("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
            return null;
        }
        HashMap hashMap = this.K.O.d;
        ukc ukcVar = (ukc) hashMap.get(this.e);
        if (ukcVar != null) {
            return ukcVar;
        }
        ukc ukcVar2 = new ukc();
        hashMap.put(this.e, ukcVar2);
        return ukcVar2;
    }

    @Override // ow9
    public final op g() {
        return (op) this.h0.d;
    }

    public oqe h() {
        return new bh3(this);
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
        jq4 jq4Var = this.h;
        if (jq4Var == null) {
            mr4 mr4Var = this.K;
            jq4Var = (mr4Var == null || (str2 = this.n) == null) ? null : mr4Var.c.n(str2);
        }
        if (jq4Var != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(jq4Var);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.r);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        iq4 iq4Var = this.Z;
        printWriter.println(iq4Var == null ? false : iq4Var.a);
        iq4 iq4Var2 = this.Z;
        if ((iq4Var2 == null ? 0 : iq4Var2.b) != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            iq4 iq4Var3 = this.Z;
            printWriter.println(iq4Var3 == null ? 0 : iq4Var3.b);
        }
        iq4 iq4Var4 = this.Z;
        if ((iq4Var4 == null ? 0 : iq4Var4.c) != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            iq4 iq4Var5 = this.Z;
            printWriter.println(iq4Var5 == null ? 0 : iq4Var5.c);
        }
        iq4 iq4Var6 = this.Z;
        if ((iq4Var6 == null ? 0 : iq4Var6.d) != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            iq4 iq4Var7 = this.Z;
            printWriter.println(iq4Var7 == null ? 0 : iq4Var7.d);
        }
        iq4 iq4Var8 = this.Z;
        if ((iq4Var8 == null ? 0 : iq4Var8.e) != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            iq4 iq4Var9 = this.Z;
            printWriter.println(iq4Var9 != null ? iq4Var9.e : 0);
        }
        if (this.W != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.W);
        }
        if (n() != null) {
            new pk4(this, f()).k(str, printWriter);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.M + ":");
        this.M.w(str.concat("  "), fileDescriptor, printWriter, strArr);
    }

    public final iq4 j() {
        iq4 iq4Var = this.Z;
        if (iq4Var != null) {
            return iq4Var;
        }
        iq4 iq4Var2 = new iq4();
        Object obj = k0;
        iq4Var2.f = obj;
        iq4Var2.g = obj;
        iq4Var2.h = obj;
        iq4Var2.i = null;
        this.Z = iq4Var2;
        return iq4Var2;
    }

    public final mq4 k() {
        lq4 lq4Var = this.L;
        if (lq4Var == null) {
            return null;
        }
        return (mq4) lq4Var.a;
    }

    public final mr4 l() {
        if (this.L != null) {
            return this.M;
        }
        qj4.h(this, " has not been attached yet.", "Fragment ");
        return null;
    }

    @Override // f56
    public final h56 m() {
        return this.e0;
    }

    public final Context n() {
        lq4 lq4Var = this.L;
        if (lq4Var == null) {
            return null;
        }
        return lq4Var.b;
    }

    public final int o() {
        w46 w46Var = this.d0;
        return (w46Var == w46.b || this.N == null) ? w46Var.ordinal() : Math.min(w46Var.ordinal(), this.N.o());
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.V = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        mq4 k = k();
        if (k != null) {
            k.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        } else {
            qj4.h(this, " not attached to an activity.", "Fragment ");
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.V = true;
    }

    public final mr4 p() {
        mr4 mr4Var = this.K;
        if (mr4Var != null) {
            return mr4Var;
        }
        qj4.h(this, " not associated with a fragment manager.", "Fragment ");
        return null;
    }

    public final String q(int i) {
        return K().getResources().getString(i);
    }

    public final void r() {
        this.e0 = new h56(this);
        this.h0 = new ry(this);
        this.g0 = null;
        ArrayList arrayList = this.i0;
        gq4 gq4Var = this.j0;
        if (arrayList.contains(gq4Var)) {
            return;
        }
        if (this.a >= 0) {
            gq4Var.a();
        } else {
            arrayList.add(gq4Var);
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
        this.M = new nr4();
        this.L = null;
        this.O = 0;
        this.P = 0;
        this.Q = null;
        this.R = false;
        this.S = false;
    }

    public final void startActivityForResult(Intent intent, int i) {
        if (this.L == null) {
            qj4.h(this, " not attached to Activity", "Fragment ");
            return;
        }
        mr4 p = p();
        if (p.C != null) {
            String str = this.e;
            ir4 ir4Var = new ir4();
            ir4Var.a = str;
            ir4Var.b = i;
            p.F.addLast(ir4Var);
            p.C.a(intent);
            return;
        }
        lq4 lq4Var = p.w;
        lq4Var.getClass();
        intent.getClass();
        if (i == -1) {
            lq4Var.b.startActivity(intent, null);
        } else {
            okb.g("Starting activity with a requestCode requires a FragmentActivity host");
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
            jq4 jq4Var = this.N;
            if (jq4Var == null ? false : jq4Var.u()) {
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
        if (mr4.K(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i + " resultCode: " + i2 + " data: " + intent);
        }
    }

    public void y(Context context) {
        this.V = true;
        lq4 lq4Var = this.L;
        if ((lq4Var == null ? null : lq4Var.a) != null) {
            this.V = true;
        }
    }

    public void z(Bundle bundle) {
        this.V = true;
        L();
        nr4 nr4Var = this.M;
        if (nr4Var.v >= 1) {
            return;
        }
        nr4Var.H = false;
        nr4Var.I = false;
        nr4Var.O.g = false;
        nr4Var.u(1);
    }

    public void G(Bundle bundle) {
    }
}
