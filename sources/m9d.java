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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class m9d extends e25 implements y9d {
    public qjb E;
    public final qt F;
    public Set G;
    public final q0c H;
    public final qt I;
    public final mt5 J;
    public final a54 K;
    public final ArrayList L;
    public Integer M;
    public final nz6 N;
    public final ReentrantLock b;
    public final dbd c;
    public z9d d;
    public final int e;
    public final Context f;
    public final Looper h;
    public final LinkedList n;
    public volatile boolean r;
    public final int s;
    public final short w;
    public final k9d x;
    public final a25 y;

    public m9d(Context context, ReentrantLock reentrantLock, Looper looper, q0c q0cVar, qt qtVar, ArrayList arrayList, ArrayList arrayList2, qt qtVar2, int i, ArrayList arrayList3) {
        a25 a25Var = a25.e;
        mt5 mt5Var = nad.a;
        this.d = null;
        this.n = new LinkedList();
        this.s = 120000;
        this.w = (short) 5000;
        this.G = new HashSet();
        this.K = new a54((byte) 14);
        this.M = null;
        et8 et8Var = new et8((Object) this, (byte) 25);
        this.f = context;
        this.b = reentrantLock;
        this.c = new dbd(looper, et8Var);
        this.h = looper;
        int i2 = 0;
        this.x = new k9d(this, looper, (byte) 0);
        this.y = a25Var;
        this.e = -1;
        this.I = qtVar;
        this.F = qtVar2;
        this.L = arrayList3;
        this.N = new nz6((byte) 2);
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            c25 c25Var = (c25) obj;
            dbd dbdVar = this.c;
            dbdVar.getClass();
            hze.h(c25Var);
            synchronized (dbdVar.r) {
                ArrayList arrayList4 = dbdVar.b;
                if (arrayList4.contains(c25Var)) {
                    String valueOf = String.valueOf(c25Var);
                    StringBuilder sb = new StringBuilder(valueOf.length() + 62);
                    sb.append("registerConnectionCallbacks(): listener ");
                    sb.append(valueOf);
                    sb.append(" is already registered");
                    Log.w("GmsClientEvents", sb.toString());
                } else {
                    arrayList4.add(c25Var);
                }
            }
            if (dbdVar.a.l()) {
                tb9 tb9Var = dbdVar.n;
                tb9Var.sendMessage(tb9Var.obtainMessage(1, c25Var));
            }
        }
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            this.c.a((d25) obj2);
        }
        this.H = q0cVar;
        this.J = mt5Var;
    }

    public static int f(Collection collection, boolean z) {
        Iterator it = collection.iterator();
        boolean z2 = false;
        boolean z3 = false;
        while (it.hasNext()) {
            w15 w15Var = (w15) it.next();
            z2 |= w15Var.w();
            z3 |= w15Var instanceof acd;
        }
        if (z2) {
            return (z3 && z) ? 2 : 1;
        }
        return 3;
    }

    @Override // e25
    public final boolean a(wbd wbdVar) {
        z9d z9dVar = this.d;
        return z9dVar != null && z9dVar.b(wbdVar);
    }

    @Override // e25
    public final void b() {
        z9d z9dVar = this.d;
        if (z9dVar != null) {
            z9dVar.f();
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
                hze.j("Sign-in mode should have been set explicitly by auto-manage.", num != null);
            } else if (num == null) {
                this.M = Integer.valueOf(f(this.F.values(), false));
            } else if (num.intValue() == 2) {
                throw new IllegalStateException("Cannot call connect() when SignInMode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
            Integer num2 = this.M;
            hze.h(num2);
            int intValue = num2.intValue();
            reentrantLock.lock();
            if (intValue == 3 || intValue == 1) {
                i2 = intValue;
            } else if (intValue != 2) {
                i2 = intValue;
                StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 22);
                sb.append("Illegal sign-in mode: ");
                sb.append(i2);
                hze.a(sb.toString(), z);
                h(i2);
                i();
                reentrantLock.unlock();
            }
            z = true;
            StringBuilder sb2 = new StringBuilder(String.valueOf(i2).length() + 22);
            sb2.append("Illegal sign-in mode: ");
            sb2.append(i2);
            hze.a(sb2.toString(), z);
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
            this.N.S();
            z9d z9dVar = this.d;
            if (z9dVar != null) {
                z9dVar.d();
            }
            Set set = (Set) this.K.b;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((y96) it.next()).b = null;
            }
            set.clear();
            LinkedList<kh0> linkedList = this.n;
            for (kh0 kh0Var : linkedList) {
                kh0Var.g.set(null);
                kh0Var.c();
            }
            linkedList.clear();
            if (this.d != null) {
                e();
                dbd dbdVar = this.c;
                dbdVar.e = false;
                dbdVar.f.incrementAndGet();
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
        k9d k9dVar = this.x;
        k9dVar.removeMessages(2);
        k9dVar.removeMessages(1);
        qjb qjbVar = this.E;
        if (qjbVar != null) {
            qjbVar.b();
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

    @Override // y9d
    public final void g1(Bundle bundle) {
        while (true) {
            LinkedList linkedList = this.n;
            if (linkedList.isEmpty()) {
                dbd dbdVar = this.c;
                tb9 tb9Var = dbdVar.n;
                if (Looper.myLooper() != tb9Var.getLooper()) {
                    okb.g("onConnectionSuccess must only be called on the Handler thread");
                    return;
                }
                synchronized (dbdVar.r) {
                    hze.k(!dbdVar.h);
                    tb9Var.removeMessages(1);
                    dbdVar.h = true;
                    ArrayList arrayList = dbdVar.c;
                    hze.k(arrayList.isEmpty());
                    ArrayList arrayList2 = new ArrayList(dbdVar.b);
                    AtomicInteger atomicInteger = dbdVar.f;
                    int i = atomicInteger.get();
                    int size = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList2.get(i2);
                        i2++;
                        c25 c25Var = (c25) obj;
                        if (!dbdVar.e || !dbdVar.a.l() || atomicInteger.get() != i) {
                            break;
                        } else if (!arrayList.contains(c25Var)) {
                            c25Var.onConnected(bundle);
                        }
                    }
                    arrayList.clear();
                    dbdVar.h = false;
                }
                return;
            }
            kh0 kh0Var = (kh0) linkedList.remove();
            qt qtVar = this.F;
            ap apVar = kh0Var.p;
            boolean containsKey = qtVar.containsKey(kh0Var.o);
            String str = apVar != null ? apVar.c : "the API";
            StringBuilder sb = new StringBuilder(str.length() + 65);
            sb.append("GoogleApiClient is not configured to use ");
            sb.append(str);
            sb.append(" required for this call.");
            hze.a(sb.toString(), containsKey);
            ReentrantLock reentrantLock = this.b;
            reentrantLock.lock();
            try {
                z9d z9dVar = this.d;
                if (z9dVar == null) {
                    throw new IllegalStateException("GoogleApiClient is not connected yet.");
                }
                if (this.r) {
                    LinkedList linkedList2 = this.n;
                    linkedList2.add(kh0Var);
                    while (!linkedList2.isEmpty()) {
                        kh0 kh0Var2 = (kh0) linkedList2.remove();
                        nz6 nz6Var = this.N;
                        ((Set) nz6Var.b).add(kh0Var2);
                        kh0Var2.g.set((kad) nz6Var.c);
                        kh0Var2.o(Status.h);
                    }
                    reentrantLock.unlock();
                } else {
                    z9dVar.c(kh0Var);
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
        qt qtVar = this.F;
        Iterator it = ((kt) qtVar.values()).iterator();
        boolean z = false;
        boolean z2 = false;
        while (it.hasNext()) {
            w15 w15Var = (w15) it.next();
            z |= w15Var.w();
            z2 |= w15Var instanceof acd;
        }
        int intValue2 = this.M.intValue();
        ArrayList arrayList = this.L;
        ReentrantLock reentrantLock2 = this.b;
        if (intValue2 == 1) {
            reentrantLock = reentrantLock2;
            if (!z) {
                okb.g("SIGN_IN_MODE_REQUIRED cannot be used on a GoogleApiClient that does not contain any authenticated APIs. Use connect() instead.");
                return;
            } else {
                if (z2) {
                    okb.g("Cannot use SIGN_IN_MODE_REQUIRED with GOOGLE_SIGN_IN_API. Use connect(SIGN_IN_MODE_OPTIONAL) instead.");
                    return;
                }
                qtVar = qtVar;
            }
        } else {
            if (intValue2 == 2 && z) {
                qt qtVar2 = new qt(0);
                qt qtVar3 = new qt(0);
                Iterator it2 = ((mt) qtVar.entrySet()).iterator();
                w15 w15Var2 = null;
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    w15 w15Var3 = (w15) entry.getValue();
                    w15 w15Var4 = w15Var3;
                    w15Var4.getClass();
                    if (true == (w15Var4 instanceof acd)) {
                        w15Var2 = w15Var3;
                    }
                    if (w15Var3.w()) {
                        qtVar2.put((yo) entry.getKey(), w15Var3);
                    } else {
                        qtVar3.put((yo) entry.getKey(), w15Var3);
                    }
                }
                hze.j("CompositeGoogleApiClient should not be used without any APIs that require sign-in.", !qtVar2.isEmpty());
                qt qtVar4 = new qt(0);
                qt qtVar5 = new qt(0);
                qt qtVar6 = this.I;
                Iterator it3 = ((ot) qtVar6.keySet()).iterator();
                while (it3.hasNext()) {
                    ap apVar = (ap) it3.next();
                    yo yoVar = apVar.b;
                    if (qtVar2.containsKey(yoVar)) {
                        qtVar4.put(apVar, (Boolean) qtVar6.get(apVar));
                    } else {
                        if (!qtVar3.containsKey(yoVar)) {
                            okb.g("Each API in the isOptionalMap must have a corresponding client in the clients map.");
                            return;
                        }
                        qtVar5.put(apVar, (Boolean) qtVar6.get(apVar));
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    hbd hbdVar = (hbd) arrayList.get(i2);
                    ap apVar2 = hbdVar.a;
                    if (qtVar4.containsKey(apVar2)) {
                        arrayList2.add(hbdVar);
                    } else {
                        if (!qtVar5.containsKey(apVar2)) {
                            okb.g("Each ClientCallbacks must have a corresponding API in the isOptionalMap");
                            return;
                        }
                        arrayList3.add(hbdVar);
                    }
                }
                this.d = new kbd(this.f, this, reentrantLock2, this.h, this.y, qtVar2, qtVar3, this.H, this.J, w15Var2, arrayList2, arrayList3, qtVar4, qtVar5);
                return;
            }
            reentrantLock = reentrantLock2;
        }
        this.d = new r9d(this.f, this, reentrantLock, this.h, this.y, qtVar, this.H, this.I, this.J, arrayList, this);
    }

    public final void i() {
        this.c.e = true;
        z9d z9dVar = this.d;
        hze.h(z9dVar);
        z9dVar.a();
    }

    @Override // y9d
    public final void v(cu2 cu2Var) {
        a25 a25Var = this.y;
        Context context = this.f;
        int i = cu2Var.b;
        a25Var.getClass();
        int i2 = u25.e;
        if (!(i == 18 ? true : i == 1 ? u25.d(context) : false)) {
            e();
        }
        if (this.r) {
            return;
        }
        dbd dbdVar = this.c;
        tb9 tb9Var = dbdVar.n;
        if (Looper.myLooper() != tb9Var.getLooper()) {
            okb.g("onConnectionFailure must only be called on the Handler thread");
            return;
        }
        tb9Var.removeMessages(1);
        synchronized (dbdVar.r) {
            ArrayList arrayList = dbdVar.d;
            ArrayList arrayList2 = new ArrayList(arrayList);
            AtomicInteger atomicInteger = dbdVar.f;
            int i3 = atomicInteger.get();
            int size = arrayList2.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                d25 d25Var = (d25) obj;
                if (!dbdVar.e || atomicInteger.get() != i3) {
                    break;
                } else if (arrayList.contains(d25Var)) {
                    d25Var.onConnectionFailed(cu2Var);
                }
            }
        }
        dbdVar.e = false;
        dbdVar.f.incrementAndGet();
    }

    @Override // y9d
    public final void z0(int i) {
        if (i == 1) {
            if (!this.r) {
                this.r = true;
                if (this.E == null) {
                    try {
                        a25 a25Var = this.y;
                        Context applicationContext = this.f.getApplicationContext();
                        l9d l9dVar = new l9d(this);
                        a25Var.getClass();
                        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
                        intentFilter.addDataScheme("package");
                        qjb qjbVar = new qjb(l9dVar);
                        rs.n(applicationContext, qjbVar, intentFilter);
                        qjbVar.b = applicationContext;
                        if (!u25.d(applicationContext)) {
                            l9dVar.a();
                            qjbVar.b();
                            qjbVar = null;
                        }
                        this.E = qjbVar;
                    } catch (SecurityException unused) {
                    }
                }
                k9d k9dVar = this.x;
                k9dVar.sendMessageDelayed(k9dVar.obtainMessage(1), this.s);
                k9dVar.sendMessageDelayed(k9dVar.obtainMessage(2), this.w);
            }
            i = 1;
        }
        for (BasePendingResult basePendingResult : (BasePendingResult[]) ((Set) this.N.b).toArray(new BasePendingResult[0])) {
            basePendingResult.e(nz6.f);
        }
        dbd dbdVar = this.c;
        tb9 tb9Var = dbdVar.n;
        if (Looper.myLooper() != tb9Var.getLooper()) {
            okb.g("onUnintentionalDisconnection must only be called on the Handler thread");
            return;
        }
        tb9Var.removeMessages(1);
        synchronized (dbdVar.r) {
            dbdVar.h = true;
            ArrayList arrayList = dbdVar.b;
            ArrayList arrayList2 = new ArrayList(arrayList);
            AtomicInteger atomicInteger = dbdVar.f;
            int i2 = atomicInteger.get();
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                c25 c25Var = (c25) obj;
                if (!dbdVar.e || atomicInteger.get() != i2) {
                    break;
                } else if (arrayList.contains(c25Var)) {
                    c25Var.onConnectionSuspended(i);
                }
            }
            dbdVar.c.clear();
            dbdVar.h = false;
        }
        dbdVar.e = false;
        dbdVar.f.incrementAndGet();
        if (i == 2) {
            i();
        }
    }
}
