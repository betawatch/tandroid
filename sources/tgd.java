// default package

import android.content.Context;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class tgd extends f65 implements fhd {
    public kqb E;
    public final pt F;
    public Set G;
    public final eh4 H;
    public final pt I;
    public final yx5 J;
    public final t64 K;
    public final ArrayList L;
    public Integer M;
    public final r37 N;
    public final ReentrantLock b;
    public final kid c;
    public ghd d;
    public final int e;
    public final Context f;
    public final Looper h;
    public final LinkedList n;
    public volatile boolean r;
    public final int s;
    public final short w;
    public final rgd x;
    public final b65 y;

    public tgd(Context context, ReentrantLock reentrantLock, Looper looper, eh4 eh4Var, pt ptVar, ArrayList arrayList, ArrayList arrayList2, pt ptVar2, int i, ArrayList arrayList3) {
        b65 b65Var = b65.e;
        yx5 yx5Var = uhd.a;
        this.d = null;
        this.n = new LinkedList();
        this.s = 120000;
        this.w = (short) 5000;
        this.G = new HashSet();
        this.K = new t64((byte) 13);
        this.M = null;
        hx8 hx8Var = new hx8((Object) this, (byte) 29);
        this.f = context;
        this.b = reentrantLock;
        this.c = new kid(looper, hx8Var);
        this.h = looper;
        int i2 = 0;
        this.x = new rgd(this, looper, (byte) 0);
        this.y = b65Var;
        this.e = -1;
        this.I = ptVar;
        this.F = ptVar2;
        this.L = arrayList3;
        this.N = new r37((byte) 2);
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            d65 d65Var = (d65) obj;
            kid kidVar = this.c;
            kidVar.getClass();
            z6f.h(d65Var);
            synchronized (kidVar.r) {
                ArrayList arrayList4 = kidVar.b;
                if (arrayList4.contains(d65Var)) {
                    String valueOf = String.valueOf(d65Var);
                    StringBuilder sb = new StringBuilder(valueOf.length() + 62);
                    sb.append("registerConnectionCallbacks(): listener ");
                    sb.append(valueOf);
                    sb.append(" is already registered");
                    Log.w("GmsClientEvents", sb.toString());
                } else {
                    arrayList4.add(d65Var);
                }
            }
            if (kidVar.a.P()) {
                xh9 xh9Var = kidVar.n;
                xh9Var.sendMessage(xh9Var.obtainMessage(1, d65Var));
            }
        }
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            this.c.a((e65) obj2);
        }
        this.H = eh4Var;
        this.J = yx5Var;
    }

    public static int i(Collection collection, boolean z) {
        Iterator it = collection.iterator();
        boolean z2 = false;
        boolean z3 = false;
        while (it.hasNext()) {
            w55 w55Var = (w55) it.next();
            z2 |= w55Var.w();
            z3 |= w55Var instanceof ijd;
        }
        if (z2) {
            return (z3 && z) ? 2 : 1;
        }
        return 3;
    }

    @Override // fhd
    public final void a(mv2 mv2Var) {
        b65 b65Var = this.y;
        Context context = this.f;
        int i = mv2Var.b;
        b65Var.getClass();
        int i2 = v65.e;
        if (!(i == 18 ? true : i == 1 ? v65.d(context) : false)) {
            h();
        }
        if (this.r) {
            return;
        }
        kid kidVar = this.c;
        xh9 xh9Var = kidVar.n;
        if (Looper.myLooper() != xh9Var.getLooper()) {
            irb.b("onConnectionFailure must only be called on the Handler thread");
            return;
        }
        xh9Var.removeMessages(1);
        synchronized (kidVar.r) {
            ArrayList arrayList = kidVar.d;
            ArrayList arrayList2 = new ArrayList(arrayList);
            AtomicInteger atomicInteger = kidVar.f;
            int i3 = atomicInteger.get();
            int size = arrayList2.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                e65 e65Var = (e65) obj;
                if (!kidVar.e || atomicInteger.get() != i3) {
                    break;
                } else if (arrayList.contains(e65Var)) {
                    e65Var.onConnectionFailed(mv2Var);
                }
            }
        }
        kidVar.e = false;
        kidVar.f.incrementAndGet();
    }

    @Override // f65
    public final boolean b(ejd ejdVar) {
        ghd ghdVar = this.d;
        return ghdVar != null && ghdVar.b(ejdVar);
    }

    @Override // fhd
    public final void c(int i) {
        if (i == 1) {
            if (!this.r) {
                this.r = true;
                if (this.E == null) {
                    try {
                        b65 b65Var = this.y;
                        Context applicationContext = this.f.getApplicationContext();
                        sgd sgdVar = new sgd(this);
                        b65Var.getClass();
                        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
                        intentFilter.addDataScheme("package");
                        kqb kqbVar = new kqb(sgdVar);
                        td.o(applicationContext, kqbVar, intentFilter, 2);
                        kqbVar.b = applicationContext;
                        if (!v65.d(applicationContext)) {
                            sgdVar.a();
                            kqbVar.b();
                            kqbVar = null;
                        }
                        this.E = kqbVar;
                    } catch (SecurityException unused) {
                    }
                }
                rgd rgdVar = this.x;
                rgdVar.sendMessageDelayed(rgdVar.obtainMessage(1), this.s);
                rgdVar.sendMessageDelayed(rgdVar.obtainMessage(2), this.w);
            }
            i = 1;
        }
        for (BasePendingResult basePendingResult : (BasePendingResult[]) ((Set) this.N.b).toArray(new BasePendingResult[0])) {
            basePendingResult.e(r37.f);
        }
        kid kidVar = this.c;
        xh9 xh9Var = kidVar.n;
        if (Looper.myLooper() != xh9Var.getLooper()) {
            irb.b("onUnintentionalDisconnection must only be called on the Handler thread");
            return;
        }
        xh9Var.removeMessages(1);
        synchronized (kidVar.r) {
            kidVar.h = true;
            ArrayList arrayList = kidVar.b;
            ArrayList arrayList2 = new ArrayList(arrayList);
            AtomicInteger atomicInteger = kidVar.f;
            int i2 = atomicInteger.get();
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                d65 d65Var = (d65) obj;
                if (!kidVar.e || atomicInteger.get() != i2) {
                    break;
                } else if (arrayList.contains(d65Var)) {
                    d65Var.onConnectionSuspended(i);
                }
            }
            kidVar.c.clear();
            kidVar.h = false;
        }
        kidVar.e = false;
        kidVar.f.incrementAndGet();
        if (i == 2) {
            l();
        }
    }

    @Override // fhd
    public final void d(Bundle bundle) {
        while (true) {
            LinkedList linkedList = this.n;
            if (linkedList.isEmpty()) {
                kid kidVar = this.c;
                xh9 xh9Var = kidVar.n;
                if (Looper.myLooper() != xh9Var.getLooper()) {
                    irb.b("onConnectionSuccess must only be called on the Handler thread");
                    return;
                }
                synchronized (kidVar.r) {
                    z6f.k(!kidVar.h);
                    xh9Var.removeMessages(1);
                    kidVar.h = true;
                    ArrayList arrayList = kidVar.c;
                    z6f.k(arrayList.isEmpty());
                    ArrayList arrayList2 = new ArrayList(kidVar.b);
                    AtomicInteger atomicInteger = kidVar.f;
                    int i = atomicInteger.get();
                    int size = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList2.get(i2);
                        i2++;
                        d65 d65Var = (d65) obj;
                        if (!kidVar.e || !kidVar.a.P() || atomicInteger.get() != i) {
                            break;
                        } else if (!arrayList.contains(d65Var)) {
                            d65Var.onConnected(bundle);
                        }
                    }
                    arrayList.clear();
                    kidVar.h = false;
                }
                return;
            }
            th0 th0Var = (th0) linkedList.remove();
            pt ptVar = this.F;
            ap apVar = th0Var.p;
            boolean containsKey = ptVar.containsKey(th0Var.o);
            String str = apVar != null ? apVar.c : "the API";
            StringBuilder sb = new StringBuilder(str.length() + 65);
            sb.append("GoogleApiClient is not configured to use ");
            sb.append(str);
            sb.append(" required for this call.");
            z6f.a(sb.toString(), containsKey);
            ReentrantLock reentrantLock = this.b;
            reentrantLock.lock();
            try {
                ghd ghdVar = this.d;
                if (ghdVar == null) {
                    throw new IllegalStateException("GoogleApiClient is not connected yet.");
                }
                if (this.r) {
                    LinkedList linkedList2 = this.n;
                    linkedList2.add(th0Var);
                    while (!linkedList2.isEmpty()) {
                        th0 th0Var2 = (th0) linkedList2.remove();
                        r37 r37Var = this.N;
                        ((Set) r37Var.b).add(th0Var2);
                        th0Var2.g.set((rhd) r37Var.c);
                        th0Var2.o(Status.h);
                    }
                    reentrantLock.unlock();
                } else {
                    ghdVar.g(th0Var);
                }
            } finally {
                this.b.unlock();
            }
        }
    }

    @Override // f65
    public final void e() {
        ghd ghdVar = this.d;
        if (ghdVar != null) {
            ghdVar.e();
        }
    }

    public final void f() {
        ReentrantLock reentrantLock = this.b;
        reentrantLock.lock();
        try {
            int i = this.e;
            Integer num = this.M;
            int i2 = 2;
            boolean z = false;
            if (i >= 0) {
                z6f.j("Sign-in mode should have been set explicitly by auto-manage.", num != null);
            } else if (num == null) {
                this.M = Integer.valueOf(i(this.F.values(), false));
            } else if (num.intValue() == 2) {
                throw new IllegalStateException("Cannot call connect() when SignInMode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
            Integer num2 = this.M;
            z6f.h(num2);
            int intValue = num2.intValue();
            reentrantLock.lock();
            if (intValue == 3 || intValue == 1) {
                i2 = intValue;
            } else if (intValue != 2) {
                i2 = intValue;
                StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 22);
                sb.append("Illegal sign-in mode: ");
                sb.append(i2);
                z6f.a(sb.toString(), z);
                k(i2);
                l();
                reentrantLock.unlock();
            }
            z = true;
            StringBuilder sb2 = new StringBuilder(String.valueOf(i2).length() + 22);
            sb2.append("Illegal sign-in mode: ");
            sb2.append(i2);
            z6f.a(sb2.toString(), z);
            k(i2);
            l();
            reentrantLock.unlock();
        } catch (Throwable th) {
            throw th;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void g() {
        ReentrantLock reentrantLock = this.b;
        reentrantLock.lock();
        try {
            this.N.W();
            ghd ghdVar = this.d;
            if (ghdVar != null) {
                ghdVar.c();
            }
            Set set = (Set) this.K.a;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((oe6) it.next()).b = null;
            }
            set.clear();
            LinkedList<th0> linkedList = this.n;
            for (th0 th0Var : linkedList) {
                th0Var.g.set(null);
                th0Var.c();
            }
            linkedList.clear();
            if (this.d != null) {
                h();
                kid kidVar = this.c;
                kidVar.e = false;
                kidVar.f.incrementAndGet();
            }
            reentrantLock.unlock();
        } catch (Throwable th) {
            this.b.unlock();
            throw th;
        }
    }

    public final boolean h() {
        if (!this.r) {
            return false;
        }
        this.r = false;
        rgd rgdVar = this.x;
        rgdVar.removeMessages(2);
        rgdVar.removeMessages(1);
        kqb kqbVar = this.E;
        if (kqbVar != null) {
            kqbVar.b();
            this.E = null;
        }
        return true;
    }

    public final /* synthetic */ void j() {
        this.b.lock();
        try {
            if (this.r) {
                l();
            }
        } finally {
            this.b.unlock();
        }
    }

    public final void k(int i) {
        ReentrantLock reentrantLock;
        Integer num = this.M;
        if (num == null) {
            this.M = Integer.valueOf(i);
        } else if (num.intValue() != i) {
            int intValue = this.M.intValue();
            String str = intValue != 1 ? intValue != 2 ? intValue != 3 ? "UNKNOWN" : "SIGN_IN_MODE_NONE" : "SIGN_IN_MODE_OPTIONAL" : "SIGN_IN_MODE_REQUIRED";
            String str2 = i != 1 ? i != 2 ? i != 3 ? "UNKNOWN" : "SIGN_IN_MODE_NONE" : "SIGN_IN_MODE_OPTIONAL" : "SIGN_IN_MODE_REQUIRED";
            StringBuilder sb = new StringBuilder(str.length() + str2.length() + 51);
            sb.append("Cannot use sign-in mode: ");
            sb.append(str2);
            sb.append(". Mode was already set to ");
            sb.append(str);
            throw new IllegalStateException(sb.toString());
        }
        if (this.d != null) {
            return;
        }
        pt ptVar = this.F;
        Iterator it = ((jt) ptVar.values()).iterator();
        boolean z = false;
        boolean z2 = false;
        while (it.hasNext()) {
            w55 w55Var = (w55) it.next();
            z |= w55Var.w();
            z2 |= w55Var instanceof ijd;
        }
        int intValue2 = this.M.intValue();
        ArrayList arrayList = this.L;
        ReentrantLock reentrantLock2 = this.b;
        if (intValue2 == 1) {
            reentrantLock = reentrantLock2;
            if (!z) {
                irb.b("SIGN_IN_MODE_REQUIRED cannot be used on a GoogleApiClient that does not contain any authenticated APIs. Use connect() instead.");
                return;
            } else {
                if (z2) {
                    irb.b("Cannot use SIGN_IN_MODE_REQUIRED with GOOGLE_SIGN_IN_API. Use connect(SIGN_IN_MODE_OPTIONAL) instead.");
                    return;
                }
                ptVar = ptVar;
            }
        } else {
            if (intValue2 == 2 && z) {
                pt ptVar2 = new pt(0);
                pt ptVar3 = new pt(0);
                Iterator it2 = ((lt) ptVar.entrySet()).iterator();
                w55 w55Var2 = null;
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    w55 w55Var3 = (w55) entry.getValue();
                    w55 w55Var4 = w55Var3;
                    w55Var4.getClass();
                    if (true == (w55Var4 instanceof ijd)) {
                        w55Var2 = w55Var3;
                    }
                    if (w55Var3.w()) {
                        ptVar2.put((yo) entry.getKey(), w55Var3);
                    } else {
                        ptVar3.put((yo) entry.getKey(), w55Var3);
                    }
                }
                z6f.j("CompositeGoogleApiClient should not be used without any APIs that require sign-in.", !ptVar2.isEmpty());
                pt ptVar4 = new pt(0);
                pt ptVar5 = new pt(0);
                pt ptVar6 = this.I;
                Iterator it3 = ((nt) ptVar6.keySet()).iterator();
                while (it3.hasNext()) {
                    ap apVar = (ap) it3.next();
                    yo yoVar = apVar.b;
                    if (ptVar2.containsKey(yoVar)) {
                        ptVar4.put(apVar, (Boolean) ptVar6.get(apVar));
                    } else {
                        if (!ptVar3.containsKey(yoVar)) {
                            irb.b("Each API in the isOptionalMap must have a corresponding client in the clients map.");
                            return;
                        }
                        ptVar5.put(apVar, (Boolean) ptVar6.get(apVar));
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    pid pidVar = (pid) arrayList.get(i2);
                    ap apVar2 = pidVar.a;
                    if (ptVar4.containsKey(apVar2)) {
                        arrayList2.add(pidVar);
                    } else {
                        if (!ptVar5.containsKey(apVar2)) {
                            irb.b("Each ClientCallbacks must have a corresponding API in the isOptionalMap");
                            return;
                        }
                        arrayList3.add(pidVar);
                    }
                }
                this.d = new tid(this.f, this, reentrantLock2, this.h, this.y, ptVar2, ptVar3, this.H, this.J, w55Var2, arrayList2, arrayList3, ptVar4, ptVar5);
                return;
            }
            reentrantLock = reentrantLock2;
        }
        this.d = new ygd(this.f, this, reentrantLock, this.h, this.y, ptVar, this.H, this.I, this.J, arrayList, this);
    }

    public final void l() {
        this.c.e = true;
        ghd ghdVar = this.d;
        z6f.h(ghdVar);
        ghdVar.a();
    }
}
