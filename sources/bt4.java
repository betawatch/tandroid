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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class bt4 implements ComponentCallbacks, View.OnCreateContextMenuListener, v96, trc, wk5, p2a {
    public static final Object k0 = new Object();
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;
    public int J;
    public fu4 K;
    public dt4 L;
    public bt4 N;
    public int O;
    public int P;
    public String Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean V;
    public ViewGroup W;
    public boolean X;
    public at4 Z;
    public boolean a0;
    public Bundle b;
    public boolean b0;
    public SparseArray c;
    public String c0;
    public Bundle d;
    public m96 d0;
    public x96 e0;
    public Bundle f;
    public final zp7 f0;
    public q2a g0;
    public bt4 h;
    public oy h0;
    public final ArrayList i0;
    public final ys4 j0;
    public int r;
    public boolean w;
    public boolean x;
    public boolean y;
    public int a = -1;
    public String e = UUID.randomUUID().toString();
    public String n = null;
    public Boolean s = null;
    public gu4 M = new gu4();
    public final boolean U = true;
    public boolean Y = true;

    public bt4() {
        new bx3(this, (byte) 8);
        this.d0 = m96.e;
        this.f0 = new zp7();
        this.i0 = new ArrayList();
        this.j0 = new ys4(this);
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
        dt4 dt4Var = this.L;
        if (dt4Var == null) {
            irb.b("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
            return null;
        }
        et4 et4Var = dt4Var.e;
        LayoutInflater cloneInContext = et4Var.getLayoutInflater().cloneInContext(et4Var);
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
        im4.h(this, " not attached to a context.", "Fragment ");
        return null;
    }

    public final void L() {
        Bundle bundle;
        Bundle bundle2 = this.b;
        if (bundle2 == null || (bundle = bundle2.getBundle("childFragmentManager")) == null) {
            return;
        }
        this.M.X(bundle);
        gu4 gu4Var = this.M;
        gu4Var.H = false;
        gu4Var.I = false;
        gu4Var.O.g = false;
        gu4Var.u(1);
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
        fu4 fu4Var = this.K;
        if (fu4Var != null) {
            if (fu4Var == null ? false : fu4Var.P()) {
                irb.b("Fragment already added and state has been saved");
                return;
            }
        }
        this.f = bundle;
    }

    @Override // wk5
    public final rrc c() {
        Application application = null;
        if (this.K == null) {
            irb.b("Can't access ViewModels from detached fragment");
            return null;
        }
        q2a q2aVar = this.g0;
        if (q2aVar != null) {
            return q2aVar;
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
        if (application == null && fu4.K(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + K().getApplicationContext() + ", you will need CreationExtras to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        q2a q2aVar2 = new q2a(application, this, this.f);
        this.g0 = q2aVar2;
        return q2aVar2;
    }

    @Override // wk5
    public final xp7 d() {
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
        if (application == null && fu4.K(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + K().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        xp7 xp7Var = new xp7();
        LinkedHashMap linkedHashMap = (LinkedHashMap) xp7Var.a;
        if (application != null) {
            linkedHashMap.put(qrc.I, application);
        }
        linkedHashMap.put(csd.a, this);
        linkedHashMap.put(csd.b, this);
        Bundle bundle = this.f;
        if (bundle != null) {
            linkedHashMap.put(csd.c, bundle);
        }
        return xp7Var;
    }

    public final Activity e() {
        return k();
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    @Override // trc
    public final src f() {
        if (this.K == null) {
            irb.b("Can't access ViewModels from detached fragment");
            return null;
        }
        if (o() == 1) {
            irb.b("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
            return null;
        }
        HashMap hashMap = this.K.O.d;
        src srcVar = (src) hashMap.get(this.e);
        if (srcVar != null) {
            return srcVar;
        }
        src srcVar2 = new src();
        hashMap.put(this.e, srcVar2);
        return srcVar2;
    }

    @Override // p2a
    public final op g() {
        return (op) this.h0.d;
    }

    public cye h() {
        return new ni3(this);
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
        bt4 bt4Var = this.h;
        if (bt4Var == null) {
            fu4 fu4Var = this.K;
            bt4Var = (fu4Var == null || (str2 = this.n) == null) ? null : fu4Var.c.w(str2);
        }
        if (bt4Var != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(bt4Var);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.r);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        at4 at4Var = this.Z;
        printWriter.println(at4Var == null ? false : at4Var.a);
        at4 at4Var2 = this.Z;
        if ((at4Var2 == null ? 0 : at4Var2.b) != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            at4 at4Var3 = this.Z;
            printWriter.println(at4Var3 == null ? 0 : at4Var3.b);
        }
        at4 at4Var4 = this.Z;
        if ((at4Var4 == null ? 0 : at4Var4.c) != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            at4 at4Var5 = this.Z;
            printWriter.println(at4Var5 == null ? 0 : at4Var5.c);
        }
        at4 at4Var6 = this.Z;
        if ((at4Var6 == null ? 0 : at4Var6.d) != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            at4 at4Var7 = this.Z;
            printWriter.println(at4Var7 == null ? 0 : at4Var7.d);
        }
        at4 at4Var8 = this.Z;
        if ((at4Var8 == null ? 0 : at4Var8.e) != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            at4 at4Var9 = this.Z;
            printWriter.println(at4Var9 != null ? at4Var9.e : 0);
        }
        if (this.W != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.W);
        }
        if (n() != null) {
            new oq4(this, f()).h(str, printWriter);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.M + ":");
        this.M.w(str.concat("  "), fileDescriptor, printWriter, strArr);
    }

    public final at4 j() {
        at4 at4Var = this.Z;
        if (at4Var != null) {
            return at4Var;
        }
        at4 at4Var2 = new at4();
        Object obj = k0;
        at4Var2.f = obj;
        at4Var2.g = obj;
        at4Var2.h = obj;
        at4Var2.i = null;
        this.Z = at4Var2;
        return at4Var2;
    }

    public final et4 k() {
        dt4 dt4Var = this.L;
        if (dt4Var == null) {
            return null;
        }
        return (et4) dt4Var.a;
    }

    public final fu4 l() {
        if (this.L != null) {
            return this.M;
        }
        im4.h(this, " has not been attached yet.", "Fragment ");
        return null;
    }

    @Override // v96
    public final x96 m() {
        return this.e0;
    }

    public final Context n() {
        dt4 dt4Var = this.L;
        if (dt4Var == null) {
            return null;
        }
        return dt4Var.b;
    }

    public final int o() {
        m96 m96Var = this.d0;
        return (m96Var == m96.b || this.N == null) ? m96Var.ordinal() : Math.min(m96Var.ordinal(), this.N.o());
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.V = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        et4 k = k();
        if (k != null) {
            k.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        } else {
            im4.h(this, " not attached to an activity.", "Fragment ");
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.V = true;
    }

    public final fu4 p() {
        fu4 fu4Var = this.K;
        if (fu4Var != null) {
            return fu4Var;
        }
        im4.h(this, " not associated with a fragment manager.", "Fragment ");
        return null;
    }

    public final String q(int i) {
        return K().getResources().getString(i);
    }

    public final void r() {
        this.e0 = new x96(this);
        this.h0 = new oy(this);
        this.g0 = null;
        ArrayList arrayList = this.i0;
        ys4 ys4Var = this.j0;
        if (arrayList.contains(ys4Var)) {
            return;
        }
        if (this.a >= 0) {
            ys4Var.a();
        } else {
            arrayList.add(ys4Var);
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
        this.M = new gu4();
        this.L = null;
        this.O = 0;
        this.P = 0;
        this.Q = null;
        this.R = false;
        this.S = false;
    }

    public final void startActivityForResult(Intent intent, int i) {
        if (this.L == null) {
            im4.h(this, " not attached to Activity", "Fragment ");
            return;
        }
        fu4 p = p();
        if (p.C != null) {
            String str = this.e;
            bu4 bu4Var = new bu4();
            bu4Var.a = str;
            bu4Var.b = i;
            p.F.addLast(bu4Var);
            p.C.a(intent);
            return;
        }
        dt4 dt4Var = p.w;
        dt4Var.getClass();
        intent.getClass();
        if (i == -1) {
            dt4Var.b.startActivity(intent, null);
        } else {
            irb.b("Starting activity with a requestCode requires a FragmentActivity host");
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
            bt4 bt4Var = this.N;
            if (bt4Var == null ? false : bt4Var.u()) {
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
        if (fu4.K(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i + " resultCode: " + i2 + " data: " + intent);
        }
    }

    public void y(Context context) {
        this.V = true;
        dt4 dt4Var = this.L;
        if ((dt4Var == null ? null : dt4Var.a) != null) {
            this.V = true;
        }
    }

    public void z(Bundle bundle) {
        this.V = true;
        L();
        gu4 gu4Var = this.M;
        if (gu4Var.v >= 1) {
            return;
        }
        gu4Var.H = false;
        gu4Var.I = false;
        gu4Var.O.g = false;
        gu4Var.u(1);
    }

    public void G(Bundle bundle) {
    }
}
