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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class sad extends d25 implements ebd {
    public nkb E;
    public final ps F;
    public Set G;
    public final ie4 H;
    public final ps I;
    public final ut5 J;
    public final h44 K;
    public final ArrayList L;
    public Integer M;
    public final vz6 N;
    public final ReentrantLock b;
    public final jcd c;
    public fbd d;
    public final int e;
    public final Context f;
    public final Looper h;
    public final LinkedList n;
    public volatile boolean r;
    public final int s;
    public final short w;
    public final qad x;
    public final z15 y;

    public sad(Context context, ReentrantLock reentrantLock, Looper looper, ie4 ie4Var, ps psVar, ArrayList arrayList, ArrayList arrayList2, ps psVar2, int i, ArrayList arrayList3) {
        z15 z15Var = z15.e;
        ut5 ut5Var = tbd.a;
        this.d = null;
        this.n = new LinkedList();
        this.s = 120000;
        this.w = (short) 5000;
        this.G = new HashSet();
        this.K = new h44((byte) 14);
        this.M = null;
        du8 du8Var = new du8((Object) this, (byte) 25);
        this.f = context;
        this.b = reentrantLock;
        this.c = new jcd(looper, du8Var);
        this.h = looper;
        int i2 = 0;
        this.x = new qad(this, looper, (byte) 0);
        this.y = z15Var;
        this.e = -1;
        this.I = psVar;
        this.F = psVar2;
        this.L = arrayList3;
        this.N = new vz6((byte) 2);
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            b25 b25Var = (b25) obj;
            jcd jcdVar = this.c;
            jcdVar.getClass();
            r0f.h(b25Var);
            synchronized (jcdVar.r) {
                ArrayList arrayList4 = jcdVar.b;
                if (arrayList4.contains(b25Var)) {
                    String valueOf = String.valueOf(b25Var);
                    StringBuilder sb = new StringBuilder(valueOf.length() + 62);
                    sb.append("registerConnectionCallbacks(): listener ");
                    sb.append(valueOf);
                    sb.append(" is already registered");
                    Log.w("GmsClientEvents", sb.toString());
                } else {
                    arrayList4.add(b25Var);
                }
            }
            if (jcdVar.a.l()) {
                qc9 qc9Var = jcdVar.n;
                qc9Var.sendMessage(qc9Var.obtainMessage(1, b25Var));
            }
        }
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            this.c.a((c25) obj2);
        }
        this.H = ie4Var;
        this.J = ut5Var;
    }

    public static int f(Collection collection, boolean z) {
        Iterator it = collection.iterator();
        boolean z2 = false;
        boolean z3 = false;
        while (it.hasNext()) {
            v15 v15Var = (v15) it.next();
            z2 |= v15Var.w();
            z3 |= v15Var instanceof gdd;
        }
        if (z2) {
            return (z3 && z) ? 2 : 1;
        }
        return 3;
    }

    @Override // d25
    public final boolean a(cdd cddVar) {
        fbd fbdVar = this.d;
        return fbdVar != null && fbdVar.b(cddVar);
    }

    @Override // d25
    public final void b() {
        fbd fbdVar = this.d;
        if (fbdVar != null) {
            fbdVar.f();
        }
    }

    public final void c() {
        ReentrantLock reentrantLock = this.b;
        reentrantLock.lock();
        try {
            int i = this.e;
            Integer num = this.M;
            int i2 = 2;
            boolean z = false;
            if (i >= 0) {
                r0f.j("Sign-in mode should have been set explicitly by auto-manage.", num != null);
            } else if (num == null) {
                this.M = Integer.valueOf(f(this.F.values(), false));
            } else if (num.intValue() == 2) {
                throw new IllegalStateException("Cannot call connect() when SignInMode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
            Integer num2 = this.M;
            r0f.h(num2);
            int intValue = num2.intValue();
            reentrantLock.lock();
            if (intValue == 3 || intValue == 1) {
                i2 = intValue;
            } else if (intValue != 2) {
                i2 = intValue;
                StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 22);
                sb.append("Illegal sign-in mode: ");
                sb.append(i2);
                r0f.a(sb.toString(), z);
                h(i2);
                i();
                reentrantLock.unlock();
            }
            z = true;
            StringBuilder sb2 = new StringBuilder(String.valueOf(i2).length() + 22);
            sb2.append("Illegal sign-in mode: ");
            sb2.append(i2);
            r0f.a(sb2.toString(), z);
            h(i2);
            i();
            reentrantLock.unlock();
        } catch (Throwable th) {
            throw th;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void d() {
        ReentrantLock reentrantLock = this.b;
        reentrantLock.lock();
        try {
            this.N.R();
            fbd fbdVar = this.d;
            if (fbdVar != null) {
                fbdVar.d();
            }
            Set set = (Set) this.K.b;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((ga6) it.next()).b = null;
            }
            set.clear();
            LinkedList<jg0> linkedList = this.n;
            for (jg0 jg0Var : linkedList) {
                jg0Var.g.set(null);
                jg0Var.c();
            }
            linkedList.clear();
            if (this.d != null) {
                e();
                jcd jcdVar = this.c;
                jcdVar.e = false;
                jcdVar.f.incrementAndGet();
            }
            reentrantLock.unlock();
        } catch (Throwable th) {
            this.b.unlock();
            throw th;
        }
    }

    public final boolean e() {
        if (!this.r) {
            return false;
        }
        this.r = false;
        qad qadVar = this.x;
        qadVar.removeMessages(2);
        qadVar.removeMessages(1);
        nkb nkbVar = this.E;
        if (nkbVar != null) {
            nkbVar.b();
            this.E = null;
        }
        return true;
    }

    public final /* synthetic */ void g() {
        this.b.lock();
        try {
            if (this.r) {
                i();
            }
        } finally {
            this.b.unlock();
        }
    }

    @Override // ebd
    public final void g1(Bundle bundle) {
        while (true) {
            LinkedList linkedList = this.n;
            if (linkedList.isEmpty()) {
                jcd jcdVar = this.c;
                qc9 qc9Var = jcdVar.n;
                if (Looper.myLooper() != qc9Var.getLooper()) {
                    llb.g("onConnectionSuccess must only be called on the Handler thread");
                    return;
                }
                synchronized (jcdVar.r) {
                    r0f.k(!jcdVar.h);
                    qc9Var.removeMessages(1);
                    jcdVar.h = true;
                    ArrayList arrayList = jcdVar.c;
                    r0f.k(arrayList.isEmpty());
                    ArrayList arrayList2 = new ArrayList(jcdVar.b);
                    AtomicInteger atomicInteger = jcdVar.f;
                    int i = atomicInteger.get();
                    int size = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList2.get(i2);
                        i2++;
                        b25 b25Var = (b25) obj;
                        if (!jcdVar.e || !jcdVar.a.l() || atomicInteger.get() != i) {
                            break;
                        } else if (!arrayList.contains(b25Var)) {
                            b25Var.onConnected(bundle);
                        }
                    }
                    arrayList.clear();
                    jcdVar.h = false;
                }
                return;
            }
            jg0 jg0Var = (jg0) linkedList.remove();
            ps psVar = this.F;
            zn znVar = jg0Var.p;
            boolean containsKey = psVar.containsKey(jg0Var.o);
            String str = znVar != null ? znVar.c : "the API";
            StringBuilder sb = new StringBuilder(str.length() + 65);
            sb.append("GoogleApiClient is not configured to use ");
            sb.append(str);
            sb.append(" required for this call.");
            r0f.a(sb.toString(), containsKey);
            ReentrantLock reentrantLock = this.b;
            reentrantLock.lock();
            try {
                fbd fbdVar = this.d;
                if (fbdVar == null) {
                    throw new IllegalStateException("GoogleApiClient is not connected yet.");
                }
                if (this.r) {
                    LinkedList linkedList2 = this.n;
                    linkedList2.add(jg0Var);
                    while (!linkedList2.isEmpty()) {
                        jg0 jg0Var2 = (jg0) linkedList2.remove();
                        vz6 vz6Var = this.N;
                        ((Set) vz6Var.b).add(jg0Var2);
                        jg0Var2.g.set((qbd) vz6Var.c);
                        jg0Var2.o(Status.h);
                    }
                    reentrantLock.unlock();
                } else {
                    fbdVar.c(jg0Var);
                }
            } finally {
                this.b.unlock();
            }
        }
    }

    public final void h(int i) {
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
        ps psVar = this.F;
        Iterator it = ((js) psVar.values()).iterator();
        boolean z = false;
        boolean z2 = false;
        while (it.hasNext()) {
            v15 v15Var = (v15) it.next();
            z |= v15Var.w();
            z2 |= v15Var instanceof gdd;
        }
        int intValue2 = this.M.intValue();
        ArrayList arrayList = this.L;
        ReentrantLock reentrantLock2 = this.b;
        if (intValue2 == 1) {
            reentrantLock = reentrantLock2;
            if (!z) {
                llb.g("SIGN_IN_MODE_REQUIRED cannot be used on a GoogleApiClient that does not contain any authenticated APIs. Use connect() instead.");
                return;
            } else {
                if (z2) {
                    llb.g("Cannot use SIGN_IN_MODE_REQUIRED with GOOGLE_SIGN_IN_API. Use connect(SIGN_IN_MODE_OPTIONAL) instead.");
                    return;
                }
                psVar = psVar;
            }
        } else {
            if (intValue2 == 2 && z) {
                ps psVar2 = new ps(0);
                ps psVar3 = new ps(0);
                Iterator it2 = ((ls) psVar.entrySet()).iterator();
                v15 v15Var2 = null;
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    v15 v15Var3 = (v15) entry.getValue();
                    v15 v15Var4 = v15Var3;
                    v15Var4.getClass();
                    if (true == (v15Var4 instanceof gdd)) {
                        v15Var2 = v15Var3;
                    }
                    if (v15Var3.w()) {
                        psVar2.put((xn) entry.getKey(), v15Var3);
                    } else {
                        psVar3.put((xn) entry.getKey(), v15Var3);
                    }
                }
                r0f.j("CompositeGoogleApiClient should not be used without any APIs that require sign-in.", !psVar2.isEmpty());
                ps psVar4 = new ps(0);
                ps psVar5 = new ps(0);
                ps psVar6 = this.I;
                Iterator it3 = ((ns) psVar6.keySet()).iterator();
                while (it3.hasNext()) {
                    zn znVar = (zn) it3.next();
                    xn xnVar = znVar.b;
                    if (psVar2.containsKey(xnVar)) {
                        psVar4.put(znVar, (Boolean) psVar6.get(znVar));
                    } else {
                        if (!psVar3.containsKey(xnVar)) {
                            llb.g("Each API in the isOptionalMap must have a corresponding client in the clients map.");
                            return;
                        }
                        psVar5.put(znVar, (Boolean) psVar6.get(znVar));
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ncd ncdVar = (ncd) arrayList.get(i2);
                    zn znVar2 = ncdVar.a;
                    if (psVar4.containsKey(znVar2)) {
                        arrayList2.add(ncdVar);
                    } else {
                        if (!psVar5.containsKey(znVar2)) {
                            llb.g("Each ClientCallbacks must have a corresponding API in the isOptionalMap");
                            return;
                        }
                        arrayList3.add(ncdVar);
                    }
                }
                this.d = new qcd(this.f, this, reentrantLock2, this.h, this.y, psVar2, psVar3, this.H, this.J, v15Var2, arrayList2, arrayList3, psVar4, psVar5);
                return;
            }
            reentrantLock = reentrantLock2;
        }
        this.d = new xad(this.f, this, reentrantLock, this.h, this.y, psVar, this.H, this.I, this.J, arrayList, this);
    }

    public final void i() {
        this.c.e = true;
        fbd fbdVar = this.d;
        r0f.h(fbdVar);
        fbdVar.a();
    }

    @Override // ebd
    public final void v(gt2 gt2Var) {
        z15 z15Var = this.y;
        Context context = this.f;
        int i = gt2Var.b;
        z15Var.getClass();
        int i2 = u25.e;
        if (!(i == 18 ? true : i == 1 ? u25.d(context) : false)) {
            e();
        }
        if (this.r) {
            return;
        }
        jcd jcdVar = this.c;
        qc9 qc9Var = jcdVar.n;
        if (Looper.myLooper() != qc9Var.getLooper()) {
            llb.g("onConnectionFailure must only be called on the Handler thread");
            return;
        }
        qc9Var.removeMessages(1);
        synchronized (jcdVar.r) {
            ArrayList arrayList = jcdVar.d;
            ArrayList arrayList2 = new ArrayList(arrayList);
            AtomicInteger atomicInteger = jcdVar.f;
            int i3 = atomicInteger.get();
            int size = arrayList2.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                c25 c25Var = (c25) obj;
                if (!jcdVar.e || atomicInteger.get() != i3) {
                    break;
                } else if (arrayList.contains(c25Var)) {
                    c25Var.onConnectionFailed(gt2Var);
                }
            }
        }
        jcdVar.e = false;
        jcdVar.f.incrementAndGet();
    }

    @Override // ebd
    public final void z0(int i) {
        if (i == 1) {
            if (!this.r) {
                this.r = true;
                if (this.E == null) {
                    try {
                        z15 z15Var = this.y;
                        Context applicationContext = this.f.getApplicationContext();
                        rad radVar = new rad(this);
                        z15Var.getClass();
                        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
                        intentFilter.addDataScheme("package");
                        nkb nkbVar = new nkb(radVar);
                        rr.n(applicationContext, nkbVar, intentFilter);
                        nkbVar.b = applicationContext;
                        if (!u25.d(applicationContext)) {
                            radVar.a();
                            nkbVar.b();
                            nkbVar = null;
                        }
                        this.E = nkbVar;
                    } catch (SecurityException unused) {
                    }
                }
                qad qadVar = this.x;
                qadVar.sendMessageDelayed(qadVar.obtainMessage(1), this.s);
                qadVar.sendMessageDelayed(qadVar.obtainMessage(2), this.w);
            }
            i = 1;
        }
        for (BasePendingResult basePendingResult : (BasePendingResult[]) ((Set) this.N.b).toArray(new BasePendingResult[0])) {
            basePendingResult.e(vz6.f);
        }
        jcd jcdVar = this.c;
        qc9 qc9Var = jcdVar.n;
        if (Looper.myLooper() != qc9Var.getLooper()) {
            llb.g("onUnintentionalDisconnection must only be called on the Handler thread");
            return;
        }
        qc9Var.removeMessages(1);
        synchronized (jcdVar.r) {
            jcdVar.h = true;
            ArrayList arrayList = jcdVar.b;
            ArrayList arrayList2 = new ArrayList(arrayList);
            AtomicInteger atomicInteger = jcdVar.f;
            int i2 = atomicInteger.get();
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                b25 b25Var = (b25) obj;
                if (!jcdVar.e || atomicInteger.get() != i2) {
                    break;
                } else if (arrayList.contains(b25Var)) {
                    b25Var.onConnectionSuspended(i);
                }
            }
            jcdVar.c.clear();
            jcdVar.h = false;
        }
        jcdVar.e = false;
        jcdVar.f.incrementAndGet();
        if (i == 2) {
            i();
        }
    }
}
