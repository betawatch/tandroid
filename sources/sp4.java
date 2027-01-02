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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class sp4 implements ComponentCallbacks, View.OnCreateContextMenuListener, r46, rqf, hg5, pt9 {
    public static final Object n0 = new Object();
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public int M;
    public uq4 N;
    public up4 O;
    public sp4 Q;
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
    public rp4 c0;
    public Bundle d;
    public boolean d0;
    public boolean e0;
    public Bundle f;
    public String f0;
    public i46 g0;
    public sp4 h;
    public t46 h0;
    public final sk7 i0;
    public qt9 j0;
    public xy k0;
    public final ArrayList l0;
    public final pp4 m0;
    public int r;
    public boolean w;
    public boolean x;
    public boolean y;
    public int a = -1;
    public String e = UUID.randomUUID().toString();
    public String n = null;
    public Boolean s = null;
    public vq4 P = new vq4();
    public final boolean X = true;
    public boolean b0 = true;

    public sp4() {
        new zq3(this, (byte) 12);
        this.g0 = i46.e;
        this.i0 = new sk7();
        this.l0 = new ArrayList();
        this.m0 = new pp4(this);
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
        up4 up4Var = this.O;
        if (up4Var == null) {
            fce.b("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
            return null;
        }
        vp4 vp4Var = up4Var.e;
        LayoutInflater cloneInContext = vp4Var.getLayoutInflater().cloneInContext(vp4Var);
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
        zi4.f(this, " not attached to a context.", "Fragment ");
        return null;
    }

    public final void L() {
        Bundle bundle;
        Bundle bundle2 = this.b;
        if (bundle2 == null || (bundle = bundle2.getBundle("childFragmentManager")) == null) {
            return;
        }
        this.P.X(bundle);
        vq4 vq4Var = this.P;
        vq4Var.H = false;
        vq4Var.I = false;
        vq4Var.O.g = false;
        vq4Var.u(1);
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
        uq4 uq4Var = this.N;
        if (uq4Var != null) {
            if (uq4Var == null ? false : uq4Var.P()) {
                fce.b("Fragment already added and state has been saved");
                return;
            }
        }
        this.f = bundle;
    }

    @Override // hg5
    public final nqf c() {
        Application application = null;
        if (this.N == null) {
            fce.b("Can't access ViewModels from detached fragment");
            return null;
        }
        qt9 qt9Var = this.j0;
        if (qt9Var != null) {
            return qt9Var;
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
        if (application == null && uq4.K(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + K().getApplicationContext() + ", you will need CreationExtras to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        qt9 qt9Var2 = new qt9(application, this, this.f);
        this.j0 = qt9Var2;
        return qt9Var2;
    }

    @Override // hg5
    public final qk7 d() {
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
        if (application == null && uq4.K(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + K().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        qk7 qk7Var = new qk7();
        LinkedHashMap linkedHashMap = (LinkedHashMap) qk7Var.a;
        if (application != null) {
            linkedHashMap.put(mqf.e, application);
        }
        linkedHashMap.put(iqg.a, this);
        linkedHashMap.put(iqg.b, this);
        Bundle bundle = this.f;
        if (bundle != null) {
            linkedHashMap.put(iqg.c, bundle);
        }
        return qk7Var;
    }

    public final Activity e() {
        return k();
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    @Override // rqf
    public final qqf f() {
        if (this.N == null) {
            fce.b("Can't access ViewModels from detached fragment");
            return null;
        }
        if (o() == 1) {
            fce.b("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
            return null;
        }
        HashMap hashMap = this.N.O.d;
        qqf qqfVar = (qqf) hashMap.get(this.e);
        if (qqfVar != null) {
            return qqfVar;
        }
        qqf qqfVar2 = new qqf();
        hashMap.put(this.e, qqfVar2);
        return qqfVar2;
    }

    @Override // pt9
    public final cq g() {
        return (cq) this.k0.d;
    }

    public eyh h() {
        return new jg3(this);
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
        sp4 sp4Var = this.h;
        if (sp4Var == null) {
            uq4 uq4Var = this.N;
            sp4Var = (uq4Var == null || (str2 = this.n) == null) ? null : uq4Var.c.s(str2);
        }
        if (sp4Var != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(sp4Var);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.r);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        rp4 rp4Var = this.c0;
        printWriter.println(rp4Var == null ? false : rp4Var.a);
        rp4 rp4Var2 = this.c0;
        if ((rp4Var2 == null ? 0 : rp4Var2.b) != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            rp4 rp4Var3 = this.c0;
            printWriter.println(rp4Var3 == null ? 0 : rp4Var3.b);
        }
        rp4 rp4Var4 = this.c0;
        if ((rp4Var4 == null ? 0 : rp4Var4.c) != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            rp4 rp4Var5 = this.c0;
            printWriter.println(rp4Var5 == null ? 0 : rp4Var5.c);
        }
        rp4 rp4Var6 = this.c0;
        if ((rp4Var6 == null ? 0 : rp4Var6.d) != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            rp4 rp4Var7 = this.c0;
            printWriter.println(rp4Var7 == null ? 0 : rp4Var7.d);
        }
        rp4 rp4Var8 = this.c0;
        if ((rp4Var8 == null ? 0 : rp4Var8.e) != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            rp4 rp4Var9 = this.c0;
            printWriter.println(rp4Var9 != null ? rp4Var9.e : 0);
        }
        if (this.Z != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.Z);
        }
        if (n() != null) {
            new nf3(this, f()).L(str, printWriter);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.P + ":");
        this.P.w(str.concat("  "), fileDescriptor, printWriter, strArr);
    }

    public final rp4 j() {
        rp4 rp4Var = this.c0;
        if (rp4Var != null) {
            return rp4Var;
        }
        rp4 rp4Var2 = new rp4();
        Object obj = n0;
        rp4Var2.f = obj;
        rp4Var2.g = obj;
        rp4Var2.h = obj;
        rp4Var2.i = null;
        this.c0 = rp4Var2;
        return rp4Var2;
    }

    public final vp4 k() {
        up4 up4Var = this.O;
        if (up4Var == null) {
            return null;
        }
        return (vp4) up4Var.a;
    }

    public final uq4 l() {
        if (this.O != null) {
            return this.P;
        }
        zi4.f(this, " has not been attached yet.", "Fragment ");
        return null;
    }

    @Override // r46
    public final t46 m() {
        return this.h0;
    }

    public final Context n() {
        up4 up4Var = this.O;
        if (up4Var == null) {
            return null;
        }
        return up4Var.b;
    }

    public final int o() {
        i46 i46Var = this.g0;
        return (i46Var == i46.b || this.Q == null) ? i46Var.ordinal() : Math.min(i46Var.ordinal(), this.Q.o());
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.Y = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        vp4 k = k();
        if (k != null) {
            k.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        } else {
            zi4.f(this, " not attached to an activity.", "Fragment ");
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.Y = true;
    }

    public final uq4 p() {
        uq4 uq4Var = this.N;
        if (uq4Var != null) {
            return uq4Var;
        }
        zi4.f(this, " not associated with a fragment manager.", "Fragment ");
        return null;
    }

    public final String q(int i) {
        return K().getResources().getString(i);
    }

    public final void r() {
        this.h0 = new t46(this);
        this.k0 = new xy(this);
        this.j0 = null;
        ArrayList arrayList = this.l0;
        pp4 pp4Var = this.m0;
        if (arrayList.contains(pp4Var)) {
            return;
        }
        if (this.a >= 0) {
            pp4Var.a();
        } else {
            arrayList.add(pp4Var);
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
        this.P = new vq4();
        this.O = null;
        this.R = 0;
        this.S = 0;
        this.T = null;
        this.U = false;
        this.V = false;
    }

    public final void startActivityForResult(Intent intent, int i) {
        if (this.O == null) {
            zi4.f(this, " not attached to Activity", "Fragment ");
            return;
        }
        uq4 p = p();
        if (p.C != null) {
            String str = this.e;
            qq4 qq4Var = new qq4();
            qq4Var.a = str;
            qq4Var.b = i;
            p.F.addLast(qq4Var);
            p.C.a(intent);
            return;
        }
        up4 up4Var = p.w;
        up4Var.getClass();
        intent.getClass();
        if (i == -1) {
            up4Var.b.startActivity(intent, null);
        } else {
            fce.b("Starting activity with a requestCode requires a FragmentActivity host");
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
            sp4 sp4Var = this.Q;
            if (sp4Var == null ? false : sp4Var.u()) {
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
        if (uq4.K(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i + " resultCode: " + i2 + " data: " + intent);
        }
    }

    public void y(Context context) {
        this.Y = true;
        up4 up4Var = this.O;
        if ((up4Var == null ? null : up4Var.a) != null) {
            this.Y = true;
        }
    }

    public void z(Bundle bundle) {
        this.Y = true;
        L();
        vq4 vq4Var = this.P;
        if (vq4Var.v >= 1) {
            return;
        }
        vq4Var.H = false;
        vq4Var.I = false;
        vq4Var.O.g = false;
        vq4Var.u(1);
    }

    public void G(Bundle bundle) {
    }
}
