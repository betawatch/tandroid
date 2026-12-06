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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ped extends l45 implements bfd {
    public hob E;
    public final ht F;
    public Set G;
    public final ng4 H;
    public final ht I;
    public final aw5 J;
    public final pm4 K;
    public final ArrayList L;
    public Integer M;
    public final e27 N;
    public final ReentrantLock b;
    public final ggd c;
    public cfd d;
    public final int e;
    public final Context f;
    public final Looper h;
    public final LinkedList n;
    public volatile boolean r;
    public final int s;
    public final short w;
    public final ned x;
    public final h45 y;

    public ped(Context context, ReentrantLock reentrantLock, Looper looper, ng4 ng4Var, ht htVar, ArrayList arrayList, ArrayList arrayList2, ht htVar2, int i, ArrayList arrayList3) {
        h45 h45Var = h45.e;
        aw5 aw5Var = qfd.a;
        this.d = null;
        this.n = new LinkedList();
        this.s = 120000;
        this.w = (short) 5000;
        this.G = new HashSet();
        this.K = new pm4((byte) 10);
        this.M = null;
        sg9 sg9Var = new sg9((Object) this, (byte) 20);
        this.f = context;
        this.b = reentrantLock;
        this.c = new ggd(looper, sg9Var);
        this.h = looper;
        int i2 = 0;
        this.x = new ned(this, looper, (byte) 0);
        this.y = h45Var;
        this.e = -1;
        this.I = htVar;
        this.F = htVar2;
        this.L = arrayList3;
        this.N = new e27((byte) 2);
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            j45 j45Var = (j45) obj;
            ggd ggdVar = this.c;
            ggdVar.getClass();
            r4f.h(j45Var);
            synchronized (ggdVar.r) {
                ArrayList arrayList4 = ggdVar.b;
                if (arrayList4.contains(j45Var)) {
                    String valueOf = String.valueOf(j45Var);
                    StringBuilder sb = new StringBuilder(valueOf.length() + 62);
                    sb.append("registerConnectionCallbacks(): listener ");
                    sb.append(valueOf);
                    sb.append(" is already registered");
                    Log.w("GmsClientEvents", sb.toString());
                } else {
                    arrayList4.add(j45Var);
                }
            }
            if (ggdVar.a.l()) {
                ag9 ag9Var = ggdVar.n;
                ag9Var.sendMessage(ag9Var.obtainMessage(1, j45Var));
            }
        }
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            this.c.a((k45) obj2);
        }
        this.H = ng4Var;
        this.J = aw5Var;
    }

    public static int f(Collection collection, boolean z) {
        Iterator it = collection.iterator();
        boolean z2 = false;
        boolean z3 = false;
        while (it.hasNext()) {
            c45 c45Var = (c45) it.next();
            z2 |= c45Var.w();
            z3 |= c45Var instanceof dhd;
        }
        if (z2) {
            return (z3 && z) ? 2 : 1;
        }
        return 3;
    }

    @Override // l45
    public final boolean a(zgd zgdVar) {
        cfd cfdVar = this.d;
        return cfdVar != null && cfdVar.b(zgdVar);
    }

    @Override // l45
    public final void b() {
        cfd cfdVar = this.d;
        if (cfdVar != null) {
            cfdVar.f();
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
                r4f.j("Sign-in mode should have been set explicitly by auto-manage.", num != null);
            } else if (num == null) {
                this.M = Integer.valueOf(f(this.F.values(), false));
            } else if (num.intValue() == 2) {
                throw new IllegalStateException("Cannot call connect() when SignInMode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
            Integer num2 = this.M;
            r4f.h(num2);
            int intValue = num2.intValue();
            reentrantLock.lock();
            if (intValue == 3 || intValue == 1) {
                i2 = intValue;
            } else if (intValue != 2) {
                i2 = intValue;
                StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 22);
                sb.append("Illegal sign-in mode: ");
                sb.append(i2);
                r4f.a(sb.toString(), z);
                h(i2);
                i();
                reentrantLock.unlock();
            }
            z = true;
            StringBuilder sb2 = new StringBuilder(String.valueOf(i2).length() + 22);
            sb2.append("Illegal sign-in mode: ");
            sb2.append(i2);
            r4f.a(sb2.toString(), z);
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
            this.N.W();
            cfd cfdVar = this.d;
            if (cfdVar != null) {
                cfdVar.d();
            }
            Set set = (Set) this.K.a;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((oc6) it.next()).b = null;
            }
            set.clear();
            LinkedList<mh0> linkedList = this.n;
            for (mh0 mh0Var : linkedList) {
                mh0Var.g.set(null);
                mh0Var.c();
            }
            linkedList.clear();
            if (this.d != null) {
                e();
                ggd ggdVar = this.c;
                ggdVar.e = false;
                ggdVar.f.incrementAndGet();
            }
            reentrantLock.unlock();
        } catch (Throwable th) {
            this.b.unlock();
            throw th;
        }
    }

    @Override // bfd
    public final void d1(Bundle bundle) {
        while (true) {
            LinkedList linkedList = this.n;
            if (linkedList.isEmpty()) {
                ggd ggdVar = this.c;
                ag9 ag9Var = ggdVar.n;
                if (Looper.myLooper() != ag9Var.getLooper()) {
                    fpb.c("onConnectionSuccess must only be called on the Handler thread");
                    return;
                }
                synchronized (ggdVar.r) {
                    r4f.k(!ggdVar.h);
                    ag9Var.removeMessages(1);
                    ggdVar.h = true;
                    ArrayList arrayList = ggdVar.c;
                    r4f.k(arrayList.isEmpty());
                    ArrayList arrayList2 = new ArrayList(ggdVar.b);
                    AtomicInteger atomicInteger = ggdVar.f;
                    int i = atomicInteger.get();
                    int size = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList2.get(i2);
                        i2++;
                        j45 j45Var = (j45) obj;
                        if (!ggdVar.e || !ggdVar.a.l() || atomicInteger.get() != i) {
                            break;
                        } else if (!arrayList.contains(j45Var)) {
                            j45Var.onConnected(bundle);
                        }
                    }
                    arrayList.clear();
                    ggdVar.h = false;
                }
                return;
            }
            mh0 mh0Var = (mh0) linkedList.remove();
            ht htVar = this.F;
            so soVar = mh0Var.p;
            boolean containsKey = htVar.containsKey(mh0Var.o);
            String str = soVar != null ? soVar.c : "the API";
            StringBuilder sb = new StringBuilder(str.length() + 65);
            sb.append("GoogleApiClient is not configured to use ");
            sb.append(str);
            sb.append(" required for this call.");
            r4f.a(sb.toString(), containsKey);
            ReentrantLock reentrantLock = this.b;
            reentrantLock.lock();
            try {
                cfd cfdVar = this.d;
                if (cfdVar == null) {
                    throw new IllegalStateException("GoogleApiClient is not connected yet.");
                }
                if (this.r) {
                    LinkedList linkedList2 = this.n;
                    linkedList2.add(mh0Var);
                    while (!linkedList2.isEmpty()) {
                        mh0 mh0Var2 = (mh0) linkedList2.remove();
                        e27 e27Var = this.N;
                        ((Set) e27Var.b).add(mh0Var2);
                        mh0Var2.g.set((nfd) e27Var.c);
                        mh0Var2.o(Status.h);
                    }
                    reentrantLock.unlock();
                } else {
                    cfdVar.c(mh0Var);
                }
            } finally {
                this.b.unlock();
            }
        }
    }

    public final boolean e() {
        if (!this.r) {
            return false;
        }
        this.r = false;
        ned nedVar = this.x;
        nedVar.removeMessages(2);
        nedVar.removeMessages(1);
        hob hobVar = this.E;
        if (hobVar != null) {
            hobVar.b();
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
        ht htVar = this.F;
        Iterator it = ((bt) htVar.values()).iterator();
        boolean z = false;
        boolean z2 = false;
        while (it.hasNext()) {
            c45 c45Var = (c45) it.next();
            z |= c45Var.w();
            z2 |= c45Var instanceof dhd;
        }
        int intValue2 = this.M.intValue();
        ArrayList arrayList = this.L;
        ReentrantLock reentrantLock2 = this.b;
        if (intValue2 == 1) {
            reentrantLock = reentrantLock2;
            if (!z) {
                fpb.c("SIGN_IN_MODE_REQUIRED cannot be used on a GoogleApiClient that does not contain any authenticated APIs. Use connect() instead.");
                return;
            } else {
                if (z2) {
                    fpb.c("Cannot use SIGN_IN_MODE_REQUIRED with GOOGLE_SIGN_IN_API. Use connect(SIGN_IN_MODE_OPTIONAL) instead.");
                    return;
                }
                htVar = htVar;
            }
        } else {
            if (intValue2 == 2 && z) {
                ht htVar2 = new ht(0);
                ht htVar3 = new ht(0);
                Iterator it2 = ((dt) htVar.entrySet()).iterator();
                c45 c45Var2 = null;
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    c45 c45Var3 = (c45) entry.getValue();
                    c45 c45Var4 = c45Var3;
                    c45Var4.getClass();
                    if (true == (c45Var4 instanceof dhd)) {
                        c45Var2 = c45Var3;
                    }
                    if (c45Var3.w()) {
                        htVar2.put((qo) entry.getKey(), c45Var3);
                    } else {
                        htVar3.put((qo) entry.getKey(), c45Var3);
                    }
                }
                r4f.j("CompositeGoogleApiClient should not be used without any APIs that require sign-in.", !htVar2.isEmpty());
                ht htVar4 = new ht(0);
                ht htVar5 = new ht(0);
                ht htVar6 = this.I;
                Iterator it3 = ((ft) htVar6.keySet()).iterator();
                while (it3.hasNext()) {
                    so soVar = (so) it3.next();
                    qo qoVar = soVar.b;
                    if (htVar2.containsKey(qoVar)) {
                        htVar4.put(soVar, (Boolean) htVar6.get(soVar));
                    } else {
                        if (!htVar3.containsKey(qoVar)) {
                            fpb.c("Each API in the isOptionalMap must have a corresponding client in the clients map.");
                            return;
                        }
                        htVar5.put(soVar, (Boolean) htVar6.get(soVar));
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    kgd kgdVar = (kgd) arrayList.get(i2);
                    so soVar2 = kgdVar.a;
                    if (htVar4.containsKey(soVar2)) {
                        arrayList2.add(kgdVar);
                    } else {
                        if (!htVar5.containsKey(soVar2)) {
                            fpb.c("Each ClientCallbacks must have a corresponding API in the isOptionalMap");
                            return;
                        }
                        arrayList3.add(kgdVar);
                    }
                }
                this.d = new ngd(this.f, this, reentrantLock2, this.h, this.y, htVar2, htVar3, this.H, this.J, c45Var2, arrayList2, arrayList3, htVar4, htVar5);
                return;
            }
            reentrantLock = reentrantLock2;
        }
        this.d = new ued(this.f, this, reentrantLock, this.h, this.y, htVar, this.H, this.I, this.J, arrayList, this);
    }

    public final void i() {
        this.c.e = true;
        cfd cfdVar = this.d;
        r4f.h(cfdVar);
        cfdVar.a();
    }

    @Override // bfd
    public final void v(wu2 wu2Var) {
        h45 h45Var = this.y;
        Context context = this.f;
        int i = wu2Var.b;
        h45Var.getClass();
        int i2 = b55.e;
        if (!(i == 18 ? true : i == 1 ? b55.d(context) : false)) {
            e();
        }
        if (this.r) {
            return;
        }
        ggd ggdVar = this.c;
        ag9 ag9Var = ggdVar.n;
        if (Looper.myLooper() != ag9Var.getLooper()) {
            fpb.c("onConnectionFailure must only be called on the Handler thread");
            return;
        }
        ag9Var.removeMessages(1);
        synchronized (ggdVar.r) {
            ArrayList arrayList = ggdVar.d;
            ArrayList arrayList2 = new ArrayList(arrayList);
            AtomicInteger atomicInteger = ggdVar.f;
            int i3 = atomicInteger.get();
            int size = arrayList2.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                k45 k45Var = (k45) obj;
                if (!ggdVar.e || atomicInteger.get() != i3) {
                    break;
                } else if (arrayList.contains(k45Var)) {
                    k45Var.onConnectionFailed(wu2Var);
                }
            }
        }
        ggdVar.e = false;
        ggdVar.f.incrementAndGet();
    }

    @Override // bfd
    public final void y0(int i) {
        if (i == 1) {
            if (!this.r) {
                this.r = true;
                if (this.E == null) {
                    try {
                        h45 h45Var = this.y;
                        Context applicationContext = this.f.getApplicationContext();
                        oed oedVar = new oed(this);
                        h45Var.getClass();
                        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
                        intentFilter.addDataScheme("package");
                        hob hobVar = new hob(oedVar);
                        js.n(applicationContext, hobVar, intentFilter, 2);
                        hobVar.b = applicationContext;
                        if (!b55.d(applicationContext)) {
                            oedVar.a();
                            hobVar.b();
                            hobVar = null;
                        }
                        this.E = hobVar;
                    } catch (SecurityException unused) {
                    }
                }
                ned nedVar = this.x;
                nedVar.sendMessageDelayed(nedVar.obtainMessage(1), this.s);
                nedVar.sendMessageDelayed(nedVar.obtainMessage(2), this.w);
            }
            i = 1;
        }
        for (BasePendingResult basePendingResult : (BasePendingResult[]) ((Set) this.N.b).toArray(new BasePendingResult[0])) {
            basePendingResult.e(e27.f);
        }
        ggd ggdVar = this.c;
        ag9 ag9Var = ggdVar.n;
        if (Looper.myLooper() != ag9Var.getLooper()) {
            fpb.c("onUnintentionalDisconnection must only be called on the Handler thread");
            return;
        }
        ag9Var.removeMessages(1);
        synchronized (ggdVar.r) {
            ggdVar.h = true;
            ArrayList arrayList = ggdVar.b;
            ArrayList arrayList2 = new ArrayList(arrayList);
            AtomicInteger atomicInteger = ggdVar.f;
            int i2 = atomicInteger.get();
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                j45 j45Var = (j45) obj;
                if (!ggdVar.e || atomicInteger.get() != i2) {
                    break;
                } else if (arrayList.contains(j45Var)) {
                    j45Var.onConnectionSuspended(i);
                }
            }
            ggdVar.c.clear();
            ggdVar.h = false;
        }
        ggdVar.e = false;
        ggdVar.f.incrementAndGet();
        if (i == 2) {
            i();
        }
    }
}
