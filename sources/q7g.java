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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class q7g extends z75 implements c8g {
    public drb H;
    public final bu I;
    public Set J;
    public final bi4 K;
    public final bu L;
    public final sy5 M;
    public final zd3 N;
    public final ArrayList O;
    public Integer P;
    public final c57 Q;
    public final ReentrantLock b;
    public final h9g c;
    public d8g d;
    public final int e;
    public final Context f;
    public final Looper h;
    public final LinkedList n;
    public volatile boolean r;
    public final int s;
    public final short w;
    public final o7g x;
    public final v75 y;

    public q7g(Context context, ReentrantLock reentrantLock, Looper looper, bi4 bi4Var, bu buVar, ArrayList arrayList, ArrayList arrayList2, bu buVar2, int i, ArrayList arrayList3) {
        v75 v75Var = v75.e;
        sy5 sy5Var = r8g.a;
        this.d = null;
        this.n = new LinkedList();
        this.s = 120000;
        this.w = (short) 5000;
        this.J = new HashSet();
        this.N = new zd3();
        this.P = null;
        whe wheVar = new whe(this, (byte) 8);
        this.f = context;
        this.b = reentrantLock;
        this.c = new h9g(looper, wheVar);
        this.h = looper;
        int i2 = 0;
        this.x = new o7g(this, looper, (byte) 0);
        this.y = v75Var;
        this.e = -1;
        this.L = buVar;
        this.I = buVar2;
        this.O = arrayList3;
        this.Q = new c57((byte) 2);
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            x75 x75Var = (x75) obj;
            h9g h9gVar = this.c;
            h9gVar.getClass();
            ryh.h(x75Var);
            synchronized (h9gVar.r) {
                ArrayList arrayList4 = h9gVar.b;
                if (arrayList4.contains(x75Var)) {
                    String valueOf = String.valueOf(x75Var);
                    StringBuilder sb = new StringBuilder(valueOf.length() + 62);
                    sb.append("registerConnectionCallbacks(): listener ");
                    sb.append(valueOf);
                    sb.append(" is already registered");
                    Log.w("GmsClientEvents", sb.toString());
                } else {
                    arrayList4.add(x75Var);
                }
            }
            if (h9gVar.a.c()) {
                yi9 yi9Var = h9gVar.n;
                yi9Var.sendMessage(yi9Var.obtainMessage(1, x75Var));
            }
        }
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            this.c.a((y75) obj2);
        }
        this.K = bi4Var;
        this.M = sy5Var;
    }

    public static int f(Collection collection, boolean z) {
        Iterator it = collection.iterator();
        boolean z2 = false;
        boolean z3 = false;
        while (it.hasNext()) {
            q75 q75Var = (q75) it.next();
            z2 |= q75Var.w();
            z3 |= q75Var instanceof fag;
        }
        if (z2) {
            return (z3 && z) ? 2 : 1;
        }
        return 3;
    }

    @Override // c8g
    public final void I(int i) {
        if (i == 1) {
            if (!this.r) {
                this.r = true;
                if (this.H == null) {
                    try {
                        v75 v75Var = this.y;
                        Context applicationContext = this.f.getApplicationContext();
                        p7g p7gVar = new p7g(this);
                        v75Var.getClass();
                        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
                        intentFilter.addDataScheme("package");
                        drb drbVar = new drb(p7gVar);
                        pe.w(applicationContext, drbVar, intentFilter, 2);
                        drbVar.b = applicationContext;
                        if (!p85.d(applicationContext)) {
                            p7gVar.a();
                            drbVar.b();
                            drbVar = null;
                        }
                        this.H = drbVar;
                    } catch (SecurityException unused) {
                    }
                }
                o7g o7gVar = this.x;
                o7gVar.sendMessageDelayed(o7gVar.obtainMessage(1), this.s);
                o7gVar.sendMessageDelayed(o7gVar.obtainMessage(2), this.w);
            }
            i = 1;
        }
        for (BasePendingResult basePendingResult : (BasePendingResult[]) ((Set) this.Q.b).toArray(new BasePendingResult[0])) {
            basePendingResult.e(c57.f);
        }
        h9g h9gVar = this.c;
        yi9 yi9Var = h9gVar.n;
        if (Looper.myLooper() != yi9Var.getLooper()) {
            rfe.b("onUnintentionalDisconnection must only be called on the Handler thread");
            return;
        }
        yi9Var.removeMessages(1);
        synchronized (h9gVar.r) {
            h9gVar.h = true;
            ArrayList arrayList = h9gVar.b;
            ArrayList arrayList2 = new ArrayList(arrayList);
            AtomicInteger atomicInteger = h9gVar.f;
            int i2 = atomicInteger.get();
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                x75 x75Var = (x75) obj;
                if (!h9gVar.e || atomicInteger.get() != i2) {
                    break;
                } else if (arrayList.contains(x75Var)) {
                    x75Var.onConnectionSuspended(i);
                }
            }
            h9gVar.c.clear();
            h9gVar.h = false;
        }
        h9gVar.e = false;
        h9gVar.f.incrementAndGet();
        if (i == 2) {
            j();
        }
    }

    @Override // c8g
    public final void V(Bundle bundle) {
        while (true) {
            LinkedList linkedList = this.n;
            if (linkedList.isEmpty()) {
                h9g h9gVar = this.c;
                yi9 yi9Var = h9gVar.n;
                if (Looper.myLooper() != yi9Var.getLooper()) {
                    rfe.b("onConnectionSuccess must only be called on the Handler thread");
                    return;
                }
                synchronized (h9gVar.r) {
                    ryh.k(!h9gVar.h);
                    yi9Var.removeMessages(1);
                    h9gVar.h = true;
                    ArrayList arrayList = h9gVar.c;
                    ryh.k(arrayList.isEmpty());
                    ArrayList arrayList2 = new ArrayList(h9gVar.b);
                    AtomicInteger atomicInteger = h9gVar.f;
                    int i = atomicInteger.get();
                    int size = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList2.get(i2);
                        i2++;
                        x75 x75Var = (x75) obj;
                        if (!h9gVar.e || !h9gVar.a.c() || atomicInteger.get() != i) {
                            break;
                        } else if (!arrayList.contains(x75Var)) {
                            x75Var.onConnected(bundle);
                        }
                    }
                    arrayList.clear();
                    h9gVar.h = false;
                }
                return;
            }
            ji0 ji0Var = (ji0) linkedList.remove();
            bu buVar = this.I;
            mp mpVar = ji0Var.p;
            boolean containsKey = buVar.containsKey(ji0Var.o);
            String str = mpVar != null ? mpVar.c : "the API";
            StringBuilder sb = new StringBuilder(str.length() + 65);
            sb.append("GoogleApiClient is not configured to use ");
            sb.append(str);
            sb.append(" required for this call.");
            ryh.a(sb.toString(), containsKey);
            ReentrantLock reentrantLock = this.b;
            reentrantLock.lock();
            try {
                d8g d8gVar = this.d;
                if (d8gVar == null) {
                    throw new IllegalStateException("GoogleApiClient is not connected yet.");
                }
                if (this.r) {
                    LinkedList linkedList2 = this.n;
                    linkedList2.add(ji0Var);
                    while (!linkedList2.isEmpty()) {
                        ji0 ji0Var2 = (ji0) linkedList2.remove();
                        c57 c57Var = this.Q;
                        ((Set) c57Var.b).add(ji0Var2);
                        ji0Var2.g.set((o8g) c57Var.c);
                        ji0Var2.o(Status.h);
                    }
                    reentrantLock.unlock();
                } else {
                    d8gVar.e(ji0Var);
                }
            } finally {
                this.b.unlock();
            }
        }
    }

    @Override // z75
    public final boolean a(bag bagVar) {
        d8g d8gVar = this.d;
        return d8gVar != null && d8gVar.a(bagVar);
    }

    @Override // z75
    public final void b() {
        d8g d8gVar = this.d;
        if (d8gVar != null) {
            d8gVar.f();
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
                ryh.j("Sign-in mode should have been set explicitly by auto-manage.", num != null);
            } else if (num == null) {
                this.P = Integer.valueOf(f(this.I.values(), false));
            } else if (num.intValue() == 2) {
                throw new IllegalStateException("Cannot call connect() when SignInMode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
            Integer num2 = this.P;
            ryh.h(num2);
            int intValue = num2.intValue();
            reentrantLock.lock();
            if (intValue == 3 || intValue == 1) {
                i2 = intValue;
            } else if (intValue != 2) {
                i2 = intValue;
                StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 22);
                sb.append("Illegal sign-in mode: ");
                sb.append(i2);
                ryh.a(sb.toString(), z);
                i(i2);
                j();
                reentrantLock.unlock();
            }
            z = true;
            StringBuilder sb2 = new StringBuilder(String.valueOf(i2).length() + 22);
            sb2.append("Illegal sign-in mode: ");
            sb2.append(i2);
            ryh.a(sb2.toString(), z);
            i(i2);
            j();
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
            this.Q.M();
            d8g d8gVar = this.d;
            if (d8gVar != null) {
                d8gVar.b();
            }
            Set set = (Set) this.N.b;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((ze6) it.next()).b = null;
            }
            set.clear();
            LinkedList<ji0> linkedList = this.n;
            for (ji0 ji0Var : linkedList) {
                ji0Var.g.set(null);
                ji0Var.c();
            }
            linkedList.clear();
            if (this.d != null) {
                e();
                h9g h9gVar = this.c;
                h9gVar.e = false;
                h9gVar.f.incrementAndGet();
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
        o7g o7gVar = this.x;
        o7gVar.removeMessages(2);
        o7gVar.removeMessages(1);
        drb drbVar = this.H;
        if (drbVar != null) {
            drbVar.b();
            this.H = null;
        }
        return true;
    }

    public final /* synthetic */ void g() {
        this.b.lock();
        try {
            if (this.r) {
                j();
            }
        } finally {
            this.b.unlock();
        }
    }

    @Override // c8g
    public final void h(wu2 wu2Var) {
        v75 v75Var = this.y;
        Context context = this.f;
        int i = wu2Var.b;
        v75Var.getClass();
        int i2 = p85.e;
        if (!(i == 18 ? true : i == 1 ? p85.d(context) : false)) {
            e();
        }
        if (this.r) {
            return;
        }
        h9g h9gVar = this.c;
        yi9 yi9Var = h9gVar.n;
        if (Looper.myLooper() != yi9Var.getLooper()) {
            rfe.b("onConnectionFailure must only be called on the Handler thread");
            return;
        }
        yi9Var.removeMessages(1);
        synchronized (h9gVar.r) {
            ArrayList arrayList = h9gVar.d;
            ArrayList arrayList2 = new ArrayList(arrayList);
            AtomicInteger atomicInteger = h9gVar.f;
            int i3 = atomicInteger.get();
            int size = arrayList2.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                y75 y75Var = (y75) obj;
                if (!h9gVar.e || atomicInteger.get() != i3) {
                    break;
                } else if (arrayList.contains(y75Var)) {
                    y75Var.onConnectionFailed(wu2Var);
                }
            }
        }
        h9gVar.e = false;
        h9gVar.f.incrementAndGet();
    }

    public final void i(int i) {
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
        bu buVar = this.I;
        Iterator it = ((ut) buVar.values()).iterator();
        boolean z = false;
        boolean z2 = false;
        while (it.hasNext()) {
            q75 q75Var = (q75) it.next();
            z |= q75Var.w();
            z2 |= q75Var instanceof fag;
        }
        int intValue2 = this.P.intValue();
        ArrayList arrayList = this.O;
        ReentrantLock reentrantLock2 = this.b;
        if (intValue2 == 1) {
            reentrantLock = reentrantLock2;
            if (!z) {
                rfe.b("SIGN_IN_MODE_REQUIRED cannot be used on a GoogleApiClient that does not contain any authenticated APIs. Use connect() instead.");
                return;
            } else {
                if (z2) {
                    rfe.b("Cannot use SIGN_IN_MODE_REQUIRED with GOOGLE_SIGN_IN_API. Use connect(SIGN_IN_MODE_OPTIONAL) instead.");
                    return;
                }
                buVar = buVar;
            }
        } else {
            if (intValue2 == 2 && z) {
                bu buVar2 = new bu(0);
                bu buVar3 = new bu(0);
                Iterator it2 = ((xt) buVar.entrySet()).iterator();
                q75 q75Var2 = null;
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    q75 q75Var3 = (q75) entry.getValue();
                    q75 q75Var4 = q75Var3;
                    q75Var4.getClass();
                    if (true == (q75Var4 instanceof fag)) {
                        q75Var2 = q75Var3;
                    }
                    if (q75Var3.w()) {
                        buVar2.put((kp) entry.getKey(), q75Var3);
                    } else {
                        buVar3.put((kp) entry.getKey(), q75Var3);
                    }
                }
                ryh.j("CompositeGoogleApiClient should not be used without any APIs that require sign-in.", !buVar2.isEmpty());
                bu buVar4 = new bu(0);
                bu buVar5 = new bu(0);
                bu buVar6 = this.L;
                Iterator it3 = ((zt) buVar6.keySet()).iterator();
                while (it3.hasNext()) {
                    mp mpVar = (mp) it3.next();
                    kp kpVar = mpVar.b;
                    if (buVar2.containsKey(kpVar)) {
                        buVar4.put(mpVar, (Boolean) buVar6.get(mpVar));
                    } else {
                        if (!buVar3.containsKey(kpVar)) {
                            rfe.b("Each API in the isOptionalMap must have a corresponding client in the clients map.");
                            return;
                        }
                        buVar5.put(mpVar, (Boolean) buVar6.get(mpVar));
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    m9g m9gVar = (m9g) arrayList.get(i2);
                    mp mpVar2 = m9gVar.a;
                    if (buVar4.containsKey(mpVar2)) {
                        arrayList2.add(m9gVar);
                    } else {
                        if (!buVar5.containsKey(mpVar2)) {
                            rfe.b("Each ClientCallbacks must have a corresponding API in the isOptionalMap");
                            return;
                        }
                        arrayList3.add(m9gVar);
                    }
                }
                this.d = new q9g(this.f, this, reentrantLock2, this.h, this.y, buVar2, buVar3, this.K, this.M, q75Var2, arrayList2, arrayList3, buVar4, buVar5);
                return;
            }
            reentrantLock = reentrantLock2;
        }
        this.d = new v7g(this.f, this, reentrantLock, this.h, this.y, buVar, this.K, this.L, this.M, arrayList, this);
    }

    public final void j() {
        this.c.e = true;
        d8g d8gVar = this.d;
        ryh.h(d8gVar);
        d8gVar.d();
    }
}
