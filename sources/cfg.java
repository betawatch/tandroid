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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class cfg extends i35 implements ofg {
    public keb H;
    public final cu I;
    public Set J;
    public final ee4 K;
    public final cu L;
    public final jt5 M;
    public final ya3 N;
    public final ArrayList O;
    public Integer P;
    public final xy6 Q;
    public final ReentrantLock b;
    public final tgg c;
    public pfg d;
    public final int e;
    public final Context f;
    public final Looper h;
    public final LinkedList n;
    public volatile boolean r;
    public final int s;
    public final short w;
    public final afg x;
    public final e35 y;

    public cfg(Context context, ReentrantLock reentrantLock, Looper looper, ee4 ee4Var, cu cuVar, ArrayList arrayList, ArrayList arrayList2, cu cuVar2, int i, ArrayList arrayList3) {
        e35 e35Var = e35.e;
        jt5 jt5Var = dgg.a;
        this.d = null;
        this.n = new LinkedList();
        this.s = 120000;
        this.w = (short) 5000;
        this.J = new HashSet();
        this.N = new ya3((byte) 21);
        this.P = null;
        cla claVar = new cla(this, (byte) 14);
        this.f = context;
        this.b = reentrantLock;
        this.c = new tgg(looper, claVar);
        this.h = looper;
        int i2 = 0;
        this.x = new afg(this, looper, (byte) 0);
        this.y = e35Var;
        this.e = -1;
        this.L = cuVar;
        this.I = cuVar2;
        this.O = arrayList3;
        this.Q = new xy6((byte) 2);
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            g35 g35Var = (g35) obj;
            tgg tggVar = this.c;
            tggVar.getClass();
            c7i.h(g35Var);
            synchronized (tggVar.r) {
                ArrayList arrayList4 = tggVar.b;
                if (arrayList4.contains(g35Var)) {
                    String valueOf = String.valueOf(g35Var);
                    StringBuilder sb = new StringBuilder(valueOf.length() + 62);
                    sb.append("registerConnectionCallbacks(): listener ");
                    sb.append(valueOf);
                    sb.append(" is already registered");
                    Log.w("GmsClientEvents", sb.toString());
                } else {
                    arrayList4.add(g35Var);
                }
            }
            if (tggVar.a.q()) {
                v99 v99Var = tggVar.n;
                v99Var.sendMessage(v99Var.obtainMessage(1, g35Var));
            }
        }
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            this.c.a((h35) obj2);
        }
        this.K = ee4Var;
        this.M = jt5Var;
    }

    public static int f(Collection collection, boolean z) {
        Iterator it = collection.iterator();
        boolean z2 = false;
        boolean z3 = false;
        while (it.hasNext()) {
            a35 a35Var = (a35) it.next();
            z2 |= a35Var.w();
            z3 |= a35Var instanceof phg;
        }
        if (z2) {
            return (z3 && z) ? 2 : 1;
        }
        return 3;
    }

    @Override // i35
    public final boolean a(lhg lhgVar) {
        pfg pfgVar = this.d;
        return pfgVar != null && pfgVar.c(lhgVar);
    }

    @Override // i35
    public final void b() {
        pfg pfgVar = this.d;
        if (pfgVar != null) {
            pfgVar.f();
        }
    }

    public final void c() {
        ReentrantLock reentrantLock = this.b;
        reentrantLock.lock();
        try {
            int i = this.e;
            Integer num = this.P;
            int i2 = 2;
            boolean z = false;
            if (i >= 0) {
                c7i.j("Sign-in mode should have been set explicitly by auto-manage.", num != null);
            } else if (num == null) {
                this.P = Integer.valueOf(f(this.I.values(), false));
            } else if (num.intValue() == 2) {
                throw new IllegalStateException("Cannot call connect() when SignInMode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
            Integer num2 = this.P;
            c7i.h(num2);
            int intValue = num2.intValue();
            reentrantLock.lock();
            if (intValue == 3 || intValue == 1) {
                i2 = intValue;
            } else if (intValue != 2) {
                i2 = intValue;
                StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 22);
                sb.append("Illegal sign-in mode: ");
                sb.append(i2);
                c7i.a(sb.toString(), z);
                h(i2);
                i();
                reentrantLock.unlock();
            }
            z = true;
            StringBuilder sb2 = new StringBuilder(String.valueOf(i2).length() + 22);
            sb2.append("Illegal sign-in mode: ");
            sb2.append(i2);
            c7i.a(sb2.toString(), z);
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
            this.Q.Y();
            pfg pfgVar = this.d;
            if (pfgVar != null) {
                pfgVar.d();
            }
            Set set = (Set) this.N.b;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((i96) it.next()).b = null;
            }
            set.clear();
            LinkedList<ci0> linkedList = this.n;
            for (ci0 ci0Var : linkedList) {
                ci0Var.g.set(null);
                ci0Var.c();
            }
            linkedList.clear();
            if (this.d != null) {
                e();
                tgg tggVar = this.c;
                tggVar.e = false;
                tggVar.f.incrementAndGet();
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
        afg afgVar = this.x;
        afgVar.removeMessages(2);
        afgVar.removeMessages(1);
        keb kebVar = this.H;
        if (kebVar != null) {
            kebVar.b();
            this.H = null;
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
        Integer num = this.P;
        if (num == null) {
            this.P = Integer.valueOf(i);
        } else if (num.intValue() != i) {
            int intValue = this.P.intValue();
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
        cu cuVar = this.I;
        Iterator it = ((vt) cuVar.values()).iterator();
        boolean z = false;
        boolean z2 = false;
        while (it.hasNext()) {
            a35 a35Var = (a35) it.next();
            z |= a35Var.w();
            z2 |= a35Var instanceof phg;
        }
        int intValue2 = this.P.intValue();
        ArrayList arrayList = this.O;
        ReentrantLock reentrantLock2 = this.b;
        if (intValue2 == 1) {
            reentrantLock = reentrantLock2;
            if (!z) {
                fce.b("SIGN_IN_MODE_REQUIRED cannot be used on a GoogleApiClient that does not contain any authenticated APIs. Use connect() instead.");
                return;
            } else {
                if (z2) {
                    fce.b("Cannot use SIGN_IN_MODE_REQUIRED with GOOGLE_SIGN_IN_API. Use connect(SIGN_IN_MODE_OPTIONAL) instead.");
                    return;
                }
                cuVar = cuVar;
            }
        } else {
            if (intValue2 == 2 && z) {
                cu cuVar2 = new cu(0);
                cu cuVar3 = new cu(0);
                Iterator it2 = ((yt) cuVar.entrySet()).iterator();
                a35 a35Var2 = null;
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    a35 a35Var3 = (a35) entry.getValue();
                    a35 a35Var4 = a35Var3;
                    a35Var4.getClass();
                    if (true == (a35Var4 instanceof phg)) {
                        a35Var2 = a35Var3;
                    }
                    if (a35Var3.w()) {
                        cuVar2.put((mp) entry.getKey(), a35Var3);
                    } else {
                        cuVar3.put((mp) entry.getKey(), a35Var3);
                    }
                }
                c7i.j("CompositeGoogleApiClient should not be used without any APIs that require sign-in.", !cuVar2.isEmpty());
                cu cuVar4 = new cu(0);
                cu cuVar5 = new cu(0);
                cu cuVar6 = this.L;
                Iterator it3 = ((au) cuVar6.keySet()).iterator();
                while (it3.hasNext()) {
                    op opVar = (op) it3.next();
                    mp mpVar = opVar.b;
                    if (cuVar2.containsKey(mpVar)) {
                        cuVar4.put(opVar, (Boolean) cuVar6.get(opVar));
                    } else {
                        if (!cuVar3.containsKey(mpVar)) {
                            fce.b("Each API in the isOptionalMap must have a corresponding client in the clients map.");
                            return;
                        }
                        cuVar5.put(opVar, (Boolean) cuVar6.get(opVar));
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    xgg xggVar = (xgg) arrayList.get(i2);
                    op opVar2 = xggVar.a;
                    if (cuVar4.containsKey(opVar2)) {
                        arrayList2.add(xggVar);
                    } else {
                        if (!cuVar5.containsKey(opVar2)) {
                            fce.b("Each ClientCallbacks must have a corresponding API in the isOptionalMap");
                            return;
                        }
                        arrayList3.add(xggVar);
                    }
                }
                this.d = new ahg(this.f, this, reentrantLock2, this.h, this.y, cuVar2, cuVar3, this.K, this.M, a35Var2, arrayList2, arrayList3, cuVar4, cuVar5);
                return;
            }
            reentrantLock = reentrantLock2;
        }
        this.d = new hfg(this.f, this, reentrantLock, this.h, this.y, cuVar, this.K, this.L, this.M, arrayList, this);
    }

    public final void i() {
        this.c.e = true;
        pfg pfgVar = this.d;
        c7i.h(pfgVar);
        pfgVar.a();
    }

    @Override // ofg
    public final void k(ks2 ks2Var) {
        e35 e35Var = this.y;
        Context context = this.f;
        int i = ks2Var.b;
        e35Var.getClass();
        int i2 = y35.e;
        if (!(i == 18 ? true : i == 1 ? y35.d(context) : false)) {
            e();
        }
        if (this.r) {
            return;
        }
        tgg tggVar = this.c;
        v99 v99Var = tggVar.n;
        if (Looper.myLooper() != v99Var.getLooper()) {
            fce.b("onConnectionFailure must only be called on the Handler thread");
            return;
        }
        v99Var.removeMessages(1);
        synchronized (tggVar.r) {
            ArrayList arrayList = tggVar.d;
            ArrayList arrayList2 = new ArrayList(arrayList);
            AtomicInteger atomicInteger = tggVar.f;
            int i3 = atomicInteger.get();
            int size = arrayList2.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                h35 h35Var = (h35) obj;
                if (!tggVar.e || atomicInteger.get() != i3) {
                    break;
                } else if (arrayList.contains(h35Var)) {
                    h35Var.onConnectionFailed(ks2Var);
                }
            }
        }
        tggVar.e = false;
        tggVar.f.incrementAndGet();
    }

    @Override // ofg
    public final void p(int i) {
        if (i == 1) {
            if (!this.r) {
                this.r = true;
                if (this.H == null) {
                    try {
                        e35 e35Var = this.y;
                        Context applicationContext = this.f.getApplicationContext();
                        bfg bfgVar = new bfg(this);
                        e35Var.getClass();
                        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
                        intentFilter.addDataScheme("package");
                        keb kebVar = new keb(bfgVar);
                        re.w(applicationContext, kebVar, intentFilter, 2);
                        kebVar.b = applicationContext;
                        if (!y35.d(applicationContext)) {
                            bfgVar.a();
                            kebVar.b();
                            kebVar = null;
                        }
                        this.H = kebVar;
                    } catch (SecurityException unused) {
                    }
                }
                afg afgVar = this.x;
                afgVar.sendMessageDelayed(afgVar.obtainMessage(1), this.s);
                afgVar.sendMessageDelayed(afgVar.obtainMessage(2), this.w);
            }
            i = 1;
        }
        for (BasePendingResult basePendingResult : (BasePendingResult[]) ((Set) this.Q.b).toArray(new BasePendingResult[0])) {
            basePendingResult.e(xy6.f);
        }
        tgg tggVar = this.c;
        v99 v99Var = tggVar.n;
        if (Looper.myLooper() != v99Var.getLooper()) {
            fce.b("onUnintentionalDisconnection must only be called on the Handler thread");
            return;
        }
        v99Var.removeMessages(1);
        synchronized (tggVar.r) {
            tggVar.h = true;
            ArrayList arrayList = tggVar.b;
            ArrayList arrayList2 = new ArrayList(arrayList);
            AtomicInteger atomicInteger = tggVar.f;
            int i2 = atomicInteger.get();
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                g35 g35Var = (g35) obj;
                if (!tggVar.e || atomicInteger.get() != i2) {
                    break;
                } else if (arrayList.contains(g35Var)) {
                    g35Var.onConnectionSuspended(i);
                }
            }
            tggVar.c.clear();
            tggVar.h = false;
        }
        tggVar.e = false;
        tggVar.f.incrementAndGet();
        if (i == 2) {
            i();
        }
    }

    @Override // ofg
    public final void s(Bundle bundle) {
        while (true) {
            LinkedList linkedList = this.n;
            if (linkedList.isEmpty()) {
                tgg tggVar = this.c;
                v99 v99Var = tggVar.n;
                if (Looper.myLooper() != v99Var.getLooper()) {
                    fce.b("onConnectionSuccess must only be called on the Handler thread");
                    return;
                }
                synchronized (tggVar.r) {
                    c7i.k(!tggVar.h);
                    v99Var.removeMessages(1);
                    tggVar.h = true;
                    ArrayList arrayList = tggVar.c;
                    c7i.k(arrayList.isEmpty());
                    ArrayList arrayList2 = new ArrayList(tggVar.b);
                    AtomicInteger atomicInteger = tggVar.f;
                    int i = atomicInteger.get();
                    int size = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList2.get(i2);
                        i2++;
                        g35 g35Var = (g35) obj;
                        if (!tggVar.e || !tggVar.a.q() || atomicInteger.get() != i) {
                            break;
                        } else if (!arrayList.contains(g35Var)) {
                            g35Var.onConnected(bundle);
                        }
                    }
                    arrayList.clear();
                    tggVar.h = false;
                }
                return;
            }
            ci0 ci0Var = (ci0) linkedList.remove();
            cu cuVar = this.I;
            op opVar = ci0Var.p;
            boolean containsKey = cuVar.containsKey(ci0Var.o);
            String str = opVar != null ? opVar.c : "the API";
            StringBuilder sb = new StringBuilder(str.length() + 65);
            sb.append("GoogleApiClient is not configured to use ");
            sb.append(str);
            sb.append(" required for this call.");
            c7i.a(sb.toString(), containsKey);
            ReentrantLock reentrantLock = this.b;
            reentrantLock.lock();
            try {
                pfg pfgVar = this.d;
                if (pfgVar == null) {
                    throw new IllegalStateException("GoogleApiClient is not connected yet.");
                }
                if (this.r) {
                    LinkedList linkedList2 = this.n;
                    linkedList2.add(ci0Var);
                    while (!linkedList2.isEmpty()) {
                        ci0 ci0Var2 = (ci0) linkedList2.remove();
                        xy6 xy6Var = this.Q;
                        ((Set) xy6Var.b).add(ci0Var2);
                        ci0Var2.g.set((agg) xy6Var.c);
                        ci0Var2.o(Status.h);
                    }
                    reentrantLock.unlock();
                } else {
                    pfgVar.b(ci0Var);
                }
            } finally {
                this.b.unlock();
            }
        }
    }
}
