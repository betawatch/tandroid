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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class chd extends h65 implements ohd {
    public rqb E;
    public final pt F;
    public Set G;
    public final gh4 H;
    public final pt I;
    public final ay5 J;
    public final v64 K;
    public final ArrayList L;
    public Integer M;
    public final u37 N;
    public final ReentrantLock b;
    public final tid c;
    public phd d;
    public final int e;
    public final Context f;
    public final Looper h;
    public final LinkedList n;
    public volatile boolean r;
    public final int s;
    public final short w;
    public final ahd x;
    public final d65 y;

    public chd(Context context, ReentrantLock reentrantLock, Looper looper, gh4 gh4Var, pt ptVar, ArrayList arrayList, ArrayList arrayList2, pt ptVar2, int i, ArrayList arrayList3) {
        d65 d65Var = d65.e;
        ay5 ay5Var = did.a;
        this.d = null;
        this.n = new LinkedList();
        this.s = 120000;
        this.w = (short) 5000;
        this.G = new HashSet();
        this.K = new v64((byte) 13);
        this.M = null;
        kx8 kx8Var = new kx8((Object) this, (byte) 29);
        this.f = context;
        this.b = reentrantLock;
        this.c = new tid(looper, kx8Var);
        this.h = looper;
        int i2 = 0;
        this.x = new ahd(this, looper, (byte) 0);
        this.y = d65Var;
        this.e = -1;
        this.I = ptVar;
        this.F = ptVar2;
        this.L = arrayList3;
        this.N = new u37((byte) 2);
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            f65 f65Var = (f65) obj;
            tid tidVar = this.c;
            tidVar.getClass();
            j7f.h(f65Var);
            synchronized (tidVar.r) {
                ArrayList arrayList4 = tidVar.b;
                if (arrayList4.contains(f65Var)) {
                    String valueOf = String.valueOf(f65Var);
                    StringBuilder sb = new StringBuilder(valueOf.length() + 62);
                    sb.append("registerConnectionCallbacks(): listener ");
                    sb.append(valueOf);
                    sb.append(" is already registered");
                    Log.w("GmsClientEvents", sb.toString());
                } else {
                    arrayList4.add(f65Var);
                }
            }
            if (tidVar.a.P()) {
                ai9 ai9Var = tidVar.n;
                ai9Var.sendMessage(ai9Var.obtainMessage(1, f65Var));
            }
        }
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            this.c.a((g65) obj2);
        }
        this.H = gh4Var;
        this.J = ay5Var;
    }

    public static int i(Collection collection, boolean z) {
        Iterator it = collection.iterator();
        boolean z2 = false;
        boolean z3 = false;
        while (it.hasNext()) {
            y55 y55Var = (y55) it.next();
            z2 |= y55Var.w();
            z3 |= y55Var instanceof rjd;
        }
        if (z2) {
            return (z3 && z) ? 2 : 1;
        }
        return 3;
    }

    @Override // ohd
    public final void a(mv2 mv2Var) {
        d65 d65Var = this.y;
        Context context = this.f;
        int i = mv2Var.b;
        d65Var.getClass();
        int i2 = x65.e;
        if (!(i == 18 ? true : i == 1 ? x65.d(context) : false)) {
            h();
        }
        if (this.r) {
            return;
        }
        tid tidVar = this.c;
        ai9 ai9Var = tidVar.n;
        if (Looper.myLooper() != ai9Var.getLooper()) {
            prb.b("onConnectionFailure must only be called on the Handler thread");
            return;
        }
        ai9Var.removeMessages(1);
        synchronized (tidVar.r) {
            ArrayList arrayList = tidVar.d;
            ArrayList arrayList2 = new ArrayList(arrayList);
            AtomicInteger atomicInteger = tidVar.f;
            int i3 = atomicInteger.get();
            int size = arrayList2.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                g65 g65Var = (g65) obj;
                if (!tidVar.e || atomicInteger.get() != i3) {
                    break;
                } else if (arrayList.contains(g65Var)) {
                    g65Var.onConnectionFailed(mv2Var);
                }
            }
        }
        tidVar.e = false;
        tidVar.f.incrementAndGet();
    }

    @Override // h65
    public final boolean b(njd njdVar) {
        phd phdVar = this.d;
        return phdVar != null && phdVar.b(njdVar);
    }

    @Override // ohd
    public final void c(int i) {
        if (i == 1) {
            if (!this.r) {
                this.r = true;
                if (this.E == null) {
                    try {
                        d65 d65Var = this.y;
                        Context applicationContext = this.f.getApplicationContext();
                        bhd bhdVar = new bhd(this);
                        d65Var.getClass();
                        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
                        intentFilter.addDataScheme("package");
                        rqb rqbVar = new rqb(bhdVar);
                        td.o(applicationContext, rqbVar, intentFilter, 2);
                        rqbVar.b = applicationContext;
                        if (!x65.d(applicationContext)) {
                            bhdVar.a();
                            rqbVar.b();
                            rqbVar = null;
                        }
                        this.E = rqbVar;
                    } catch (SecurityException unused) {
                    }
                }
                ahd ahdVar = this.x;
                ahdVar.sendMessageDelayed(ahdVar.obtainMessage(1), this.s);
                ahdVar.sendMessageDelayed(ahdVar.obtainMessage(2), this.w);
            }
            i = 1;
        }
        for (BasePendingResult basePendingResult : (BasePendingResult[]) ((Set) this.N.b).toArray(new BasePendingResult[0])) {
            basePendingResult.e(u37.f);
        }
        tid tidVar = this.c;
        ai9 ai9Var = tidVar.n;
        if (Looper.myLooper() != ai9Var.getLooper()) {
            prb.b("onUnintentionalDisconnection must only be called on the Handler thread");
            return;
        }
        ai9Var.removeMessages(1);
        synchronized (tidVar.r) {
            tidVar.h = true;
            ArrayList arrayList = tidVar.b;
            ArrayList arrayList2 = new ArrayList(arrayList);
            AtomicInteger atomicInteger = tidVar.f;
            int i2 = atomicInteger.get();
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                f65 f65Var = (f65) obj;
                if (!tidVar.e || atomicInteger.get() != i2) {
                    break;
                } else if (arrayList.contains(f65Var)) {
                    f65Var.onConnectionSuspended(i);
                }
            }
            tidVar.c.clear();
            tidVar.h = false;
        }
        tidVar.e = false;
        tidVar.f.incrementAndGet();
        if (i == 2) {
            l();
        }
    }

    @Override // ohd
    public final void d(Bundle bundle) {
        while (true) {
            LinkedList linkedList = this.n;
            if (linkedList.isEmpty()) {
                tid tidVar = this.c;
                ai9 ai9Var = tidVar.n;
                if (Looper.myLooper() != ai9Var.getLooper()) {
                    prb.b("onConnectionSuccess must only be called on the Handler thread");
                    return;
                }
                synchronized (tidVar.r) {
                    j7f.k(!tidVar.h);
                    ai9Var.removeMessages(1);
                    tidVar.h = true;
                    ArrayList arrayList = tidVar.c;
                    j7f.k(arrayList.isEmpty());
                    ArrayList arrayList2 = new ArrayList(tidVar.b);
                    AtomicInteger atomicInteger = tidVar.f;
                    int i = atomicInteger.get();
                    int size = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList2.get(i2);
                        i2++;
                        f65 f65Var = (f65) obj;
                        if (!tidVar.e || !tidVar.a.P() || atomicInteger.get() != i) {
                            break;
                        } else if (!arrayList.contains(f65Var)) {
                            f65Var.onConnected(bundle);
                        }
                    }
                    arrayList.clear();
                    tidVar.h = false;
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
            j7f.a(sb.toString(), containsKey);
            ReentrantLock reentrantLock = this.b;
            reentrantLock.lock();
            try {
                phd phdVar = this.d;
                if (phdVar == null) {
                    throw new IllegalStateException("GoogleApiClient is not connected yet.");
                }
                if (this.r) {
                    LinkedList linkedList2 = this.n;
                    linkedList2.add(th0Var);
                    while (!linkedList2.isEmpty()) {
                        th0 th0Var2 = (th0) linkedList2.remove();
                        u37 u37Var = this.N;
                        ((Set) u37Var.b).add(th0Var2);
                        th0Var2.g.set((aid) u37Var.c);
                        th0Var2.o(Status.h);
                    }
                    reentrantLock.unlock();
                } else {
                    phdVar.g(th0Var);
                }
            } finally {
                this.b.unlock();
            }
        }
    }

    @Override // h65
    public final void e() {
        phd phdVar = this.d;
        if (phdVar != null) {
            phdVar.e();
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
                j7f.j("Sign-in mode should have been set explicitly by auto-manage.", num != null);
            } else if (num == null) {
                this.M = Integer.valueOf(i(this.F.values(), false));
            } else if (num.intValue() == 2) {
                throw new IllegalStateException("Cannot call connect() when SignInMode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
            Integer num2 = this.M;
            j7f.h(num2);
            int intValue = num2.intValue();
            reentrantLock.lock();
            if (intValue == 3 || intValue == 1) {
                i2 = intValue;
            } else if (intValue != 2) {
                i2 = intValue;
                StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 22);
                sb.append("Illegal sign-in mode: ");
                sb.append(i2);
                j7f.a(sb.toString(), z);
                k(i2);
                l();
                reentrantLock.unlock();
            }
            z = true;
            StringBuilder sb2 = new StringBuilder(String.valueOf(i2).length() + 22);
            sb2.append("Illegal sign-in mode: ");
            sb2.append(i2);
            j7f.a(sb2.toString(), z);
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
            phd phdVar = this.d;
            if (phdVar != null) {
                phdVar.c();
            }
            Set set = (Set) this.K.a;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((qe6) it.next()).b = null;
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
                tid tidVar = this.c;
                tidVar.e = false;
                tidVar.f.incrementAndGet();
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
        ahd ahdVar = this.x;
        ahdVar.removeMessages(2);
        ahdVar.removeMessages(1);
        rqb rqbVar = this.E;
        if (rqbVar != null) {
            rqbVar.b();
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
            y55 y55Var = (y55) it.next();
            z |= y55Var.w();
            z2 |= y55Var instanceof rjd;
        }
        int intValue2 = this.M.intValue();
        ArrayList arrayList = this.L;
        ReentrantLock reentrantLock2 = this.b;
        if (intValue2 == 1) {
            reentrantLock = reentrantLock2;
            if (!z) {
                prb.b("SIGN_IN_MODE_REQUIRED cannot be used on a GoogleApiClient that does not contain any authenticated APIs. Use connect() instead.");
                return;
            } else {
                if (z2) {
                    prb.b("Cannot use SIGN_IN_MODE_REQUIRED with GOOGLE_SIGN_IN_API. Use connect(SIGN_IN_MODE_OPTIONAL) instead.");
                    return;
                }
                ptVar = ptVar;
            }
        } else {
            if (intValue2 == 2 && z) {
                pt ptVar2 = new pt(0);
                pt ptVar3 = new pt(0);
                Iterator it2 = ((lt) ptVar.entrySet()).iterator();
                y55 y55Var2 = null;
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    y55 y55Var3 = (y55) entry.getValue();
                    y55 y55Var4 = y55Var3;
                    y55Var4.getClass();
                    if (true == (y55Var4 instanceof rjd)) {
                        y55Var2 = y55Var3;
                    }
                    if (y55Var3.w()) {
                        ptVar2.put((yo) entry.getKey(), y55Var3);
                    } else {
                        ptVar3.put((yo) entry.getKey(), y55Var3);
                    }
                }
                j7f.j("CompositeGoogleApiClient should not be used without any APIs that require sign-in.", !ptVar2.isEmpty());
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
                            prb.b("Each API in the isOptionalMap must have a corresponding client in the clients map.");
                            return;
                        }
                        ptVar5.put(apVar, (Boolean) ptVar6.get(apVar));
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    yid yidVar = (yid) arrayList.get(i2);
                    ap apVar2 = yidVar.a;
                    if (ptVar4.containsKey(apVar2)) {
                        arrayList2.add(yidVar);
                    } else {
                        if (!ptVar5.containsKey(apVar2)) {
                            prb.b("Each ClientCallbacks must have a corresponding API in the isOptionalMap");
                            return;
                        }
                        arrayList3.add(yidVar);
                    }
                }
                this.d = new cjd(this.f, this, reentrantLock2, this.h, this.y, ptVar2, ptVar3, this.H, this.J, y55Var2, arrayList2, arrayList3, ptVar4, ptVar5);
                return;
            }
            reentrantLock = reentrantLock2;
        }
        this.d = new hhd(this.f, this, reentrantLock, this.h, this.y, ptVar, this.H, this.I, this.J, arrayList, this);
    }

    public final void l() {
        this.c.e = true;
        phd phdVar = this.d;
        j7f.h(phdVar);
        phdVar.a();
    }
}
