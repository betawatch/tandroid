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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class mdf extends ac5 implements ydf {
    public t0c H;
    public final pu I;
    public Set J;
    public final tl4 K;
    public final pu L;
    public final f46 M;
    public final hk3 N;
    public final ArrayList O;
    public Integer P;
    public final sa7 Q;
    public final ReentrantLock b;
    public final dff c;
    public zdf d;
    public final int e;
    public final Context f;
    public final Looper h;
    public final LinkedList n;
    public volatile boolean r;
    public final int s;
    public final short w;
    public final kdf x;
    public final wb5 y;

    public mdf(Context context, ReentrantLock reentrantLock, Looper looper, tl4 tl4Var, pu puVar, ArrayList arrayList, ArrayList arrayList2, pu puVar2, int i, ArrayList arrayList3) {
        wb5 wb5Var = wb5.e;
        f46 f46Var = nef.a;
        this.d = null;
        this.n = new LinkedList();
        this.s = 120000;
        this.w = (short) 5000;
        this.J = new HashSet();
        this.N = new hk3((byte) 19);
        this.P = null;
        qs8 qs8Var = new qs8((Object) this, (byte) 27);
        this.f = context;
        this.b = reentrantLock;
        this.c = new dff(looper, qs8Var);
        this.h = looper;
        int i2 = 0;
        this.x = new kdf(this, looper, (byte) 0);
        this.y = wb5Var;
        this.e = -1;
        this.L = puVar;
        this.I = puVar2;
        this.O = arrayList3;
        this.Q = new sa7((byte) 2);
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            yb5 yb5Var = (yb5) obj;
            dff dffVar = this.c;
            dffVar.getClass();
            g4h.h(yb5Var);
            synchronized (dffVar.r) {
                ArrayList arrayList4 = dffVar.b;
                if (arrayList4.contains(yb5Var)) {
                    String valueOf = String.valueOf(yb5Var);
                    StringBuilder sb = new StringBuilder(valueOf.length() + 62);
                    sb.append("registerConnectionCallbacks(): listener ");
                    sb.append(valueOf);
                    sb.append(" is already registered");
                    Log.w("GmsClientEvents", sb.toString());
                } else {
                    arrayList4.add(yb5Var);
                }
            }
            if (dffVar.a.Y0()) {
                lq9 lq9Var = dffVar.n;
                lq9Var.sendMessage(lq9Var.obtainMessage(1, yb5Var));
            }
        }
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            this.c.a((zb5) obj2);
        }
        this.K = tl4Var;
        this.M = f46Var;
    }

    public static int g(Collection collection, boolean z) {
        Iterator it = collection.iterator();
        boolean z2 = false;
        boolean z3 = false;
        while (it.hasNext()) {
            sb5 sb5Var = (sb5) it.next();
            z2 |= sb5Var.w();
            z3 |= sb5Var instanceof dgf;
        }
        if (z2) {
            return (z3 && z) ? 2 : 1;
        }
        return 3;
    }

    @Override // ydf
    public final void M(Bundle bundle) {
        while (true) {
            LinkedList linkedList = this.n;
            if (linkedList.isEmpty()) {
                dff dffVar = this.c;
                lq9 lq9Var = dffVar.n;
                if (Looper.myLooper() != lq9Var.getLooper()) {
                    dld.b("onConnectionSuccess must only be called on the Handler thread");
                    return;
                }
                synchronized (dffVar.r) {
                    g4h.k(!dffVar.h);
                    lq9Var.removeMessages(1);
                    dffVar.h = true;
                    ArrayList arrayList = dffVar.c;
                    g4h.k(arrayList.isEmpty());
                    ArrayList arrayList2 = new ArrayList(dffVar.b);
                    AtomicInteger atomicInteger = dffVar.f;
                    int i = atomicInteger.get();
                    int size = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList2.get(i2);
                        i2++;
                        yb5 yb5Var = (yb5) obj;
                        if (!dffVar.e || !dffVar.a.Y0() || atomicInteger.get() != i) {
                            break;
                        } else if (!arrayList.contains(yb5Var)) {
                            yb5Var.onConnected(bundle);
                        }
                    }
                    arrayList.clear();
                    dffVar.h = false;
                }
                return;
            }
            cj0 cj0Var = (cj0) linkedList.remove();
            pu puVar = this.I;
            zp zpVar = cj0Var.p;
            boolean containsKey = puVar.containsKey(cj0Var.o);
            String str = zpVar != null ? zpVar.c : "the API";
            StringBuilder sb = new StringBuilder(str.length() + 65);
            sb.append("GoogleApiClient is not configured to use ");
            sb.append(str);
            sb.append(" required for this call.");
            g4h.a(sb.toString(), containsKey);
            ReentrantLock reentrantLock = this.b;
            reentrantLock.lock();
            try {
                zdf zdfVar = this.d;
                if (zdfVar == null) {
                    throw new IllegalStateException("GoogleApiClient is not connected yet.");
                }
                if (this.r) {
                    LinkedList linkedList2 = this.n;
                    linkedList2.add(cj0Var);
                    while (!linkedList2.isEmpty()) {
                        cj0 cj0Var2 = (cj0) linkedList2.remove();
                        sa7 sa7Var = this.Q;
                        ((Set) sa7Var.b).add(cj0Var2);
                        cj0Var2.g.set((kef) sa7Var.c);
                        cj0Var2.o(Status.h);
                    }
                    reentrantLock.unlock();
                } else {
                    zdfVar.b(cj0Var);
                }
            } finally {
                this.b.unlock();
            }
        }
    }

    @Override // ac5
    public final boolean a(zff zffVar) {
        zdf zdfVar = this.d;
        return zdfVar != null && zdfVar.c(zffVar);
    }

    @Override // ac5
    public final void b() {
        zdf zdfVar = this.d;
        if (zdfVar != null) {
            zdfVar.f();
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
                g4h.j("Sign-in mode should have been set explicitly by auto-manage.", num != null);
            } else if (num == null) {
                this.P = Integer.valueOf(g(this.I.values(), false));
            } else if (num.intValue() == 2) {
                throw new IllegalStateException("Cannot call connect() when SignInMode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
            Integer num2 = this.P;
            g4h.h(num2);
            int intValue = num2.intValue();
            reentrantLock.lock();
            if (intValue == 3 || intValue == 1) {
                i2 = intValue;
            } else if (intValue != 2) {
                i2 = intValue;
                StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 22);
                sb.append("Illegal sign-in mode: ");
                sb.append(i2);
                g4h.a(sb.toString(), z);
                i(i2);
                j();
                reentrantLock.unlock();
            }
            z = true;
            StringBuilder sb2 = new StringBuilder(String.valueOf(i2).length() + 22);
            sb2.append("Illegal sign-in mode: ");
            sb2.append(i2);
            g4h.a(sb2.toString(), z);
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
            zdf zdfVar = this.d;
            if (zdfVar != null) {
                zdfVar.d();
            }
            Set set = (Set) this.N.b;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((al6) it.next()).b = null;
            }
            set.clear();
            LinkedList<cj0> linkedList = this.n;
            for (cj0 cj0Var : linkedList) {
                cj0Var.g.set(null);
                cj0Var.c();
            }
            linkedList.clear();
            if (this.d != null) {
                f();
                dff dffVar = this.c;
                dffVar.e = false;
                dffVar.f.incrementAndGet();
            }
            reentrantLock.unlock();
        } catch (Throwable th) {
            this.b.unlock();
            throw th;
        }
    }

    @Override // ydf
    public final void e(nx2 nx2Var) {
        wb5 wb5Var = this.y;
        Context context = this.f;
        int i = nx2Var.b;
        wb5Var.getClass();
        int i2 = rc5.e;
        if (!(i == 18 ? true : i == 1 ? rc5.d(context) : false)) {
            f();
        }
        if (this.r) {
            return;
        }
        dff dffVar = this.c;
        lq9 lq9Var = dffVar.n;
        if (Looper.myLooper() != lq9Var.getLooper()) {
            dld.b("onConnectionFailure must only be called on the Handler thread");
            return;
        }
        lq9Var.removeMessages(1);
        synchronized (dffVar.r) {
            ArrayList arrayList = dffVar.d;
            ArrayList arrayList2 = new ArrayList(arrayList);
            AtomicInteger atomicInteger = dffVar.f;
            int i3 = atomicInteger.get();
            int size = arrayList2.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                zb5 zb5Var = (zb5) obj;
                if (!dffVar.e || atomicInteger.get() != i3) {
                    break;
                } else if (arrayList.contains(zb5Var)) {
                    zb5Var.onConnectionFailed(nx2Var);
                }
            }
        }
        dffVar.e = false;
        dffVar.f.incrementAndGet();
    }

    public final boolean f() {
        if (!this.r) {
            return false;
        }
        this.r = false;
        kdf kdfVar = this.x;
        kdfVar.removeMessages(2);
        kdfVar.removeMessages(1);
        t0c t0cVar = this.H;
        if (t0cVar != null) {
            t0cVar.b();
            this.H = null;
        }
        return true;
    }

    public final /* synthetic */ void h() {
        this.b.lock();
        try {
            if (this.r) {
                j();
            }
        } finally {
            this.b.unlock();
        }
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
        pu puVar = this.I;
        Iterator it = ((iu) puVar.values()).iterator();
        boolean z = false;
        boolean z2 = false;
        while (it.hasNext()) {
            sb5 sb5Var = (sb5) it.next();
            z |= sb5Var.w();
            z2 |= sb5Var instanceof dgf;
        }
        int intValue2 = this.P.intValue();
        ArrayList arrayList = this.O;
        ReentrantLock reentrantLock2 = this.b;
        if (intValue2 == 1) {
            reentrantLock = reentrantLock2;
            if (!z) {
                dld.b("SIGN_IN_MODE_REQUIRED cannot be used on a GoogleApiClient that does not contain any authenticated APIs. Use connect() instead.");
                return;
            } else {
                if (z2) {
                    dld.b("Cannot use SIGN_IN_MODE_REQUIRED with GOOGLE_SIGN_IN_API. Use connect(SIGN_IN_MODE_OPTIONAL) instead.");
                    return;
                }
                puVar = puVar;
            }
        } else {
            if (intValue2 == 2 && z) {
                pu puVar2 = new pu(0);
                pu puVar3 = new pu(0);
                Iterator it2 = ((lu) puVar.entrySet()).iterator();
                sb5 sb5Var2 = null;
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    sb5 sb5Var3 = (sb5) entry.getValue();
                    sb5 sb5Var4 = sb5Var3;
                    sb5Var4.getClass();
                    if (true == (sb5Var4 instanceof dgf)) {
                        sb5Var2 = sb5Var3;
                    }
                    if (sb5Var3.w()) {
                        puVar2.put((xp) entry.getKey(), sb5Var3);
                    } else {
                        puVar3.put((xp) entry.getKey(), sb5Var3);
                    }
                }
                g4h.j("CompositeGoogleApiClient should not be used without any APIs that require sign-in.", !puVar2.isEmpty());
                pu puVar4 = new pu(0);
                pu puVar5 = new pu(0);
                pu puVar6 = this.L;
                Iterator it3 = ((nu) puVar6.keySet()).iterator();
                while (it3.hasNext()) {
                    zp zpVar = (zp) it3.next();
                    xp xpVar = zpVar.b;
                    if (puVar2.containsKey(xpVar)) {
                        puVar4.put(zpVar, (Boolean) puVar6.get(zpVar));
                    } else {
                        if (!puVar3.containsKey(xpVar)) {
                            dld.b("Each API in the isOptionalMap must have a corresponding client in the clients map.");
                            return;
                        }
                        puVar5.put(zpVar, (Boolean) puVar6.get(zpVar));
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    iff iffVar = (iff) arrayList.get(i2);
                    zp zpVar2 = iffVar.a;
                    if (puVar4.containsKey(zpVar2)) {
                        arrayList2.add(iffVar);
                    } else {
                        if (!puVar5.containsKey(zpVar2)) {
                            dld.b("Each ClientCallbacks must have a corresponding API in the isOptionalMap");
                            return;
                        }
                        arrayList3.add(iffVar);
                    }
                }
                this.d = new mff(this.f, this, reentrantLock2, this.h, this.y, puVar2, puVar3, this.K, this.M, sb5Var2, arrayList2, arrayList3, puVar4, puVar5);
                return;
            }
            reentrantLock = reentrantLock2;
        }
        this.d = new rdf(this.f, this, reentrantLock, this.h, this.y, puVar, this.K, this.L, this.M, arrayList, this);
    }

    public final void j() {
        this.c.e = true;
        zdf zdfVar = this.d;
        g4h.h(zdfVar);
        zdfVar.a();
    }

    @Override // ydf
    public final void s(int i) {
        if (i == 1) {
            if (!this.r) {
                this.r = true;
                if (this.H == null) {
                    try {
                        wb5 wb5Var = this.y;
                        Context applicationContext = this.f.getApplicationContext();
                        ldf ldfVar = new ldf(this);
                        wb5Var.getClass();
                        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
                        intentFilter.addDataScheme("package");
                        t0c t0cVar = new t0c(ldfVar);
                        te.w(applicationContext, t0cVar, intentFilter, 2);
                        t0cVar.b = applicationContext;
                        if (!rc5.d(applicationContext)) {
                            ldfVar.a();
                            t0cVar.b();
                            t0cVar = null;
                        }
                        this.H = t0cVar;
                    } catch (SecurityException unused) {
                    }
                }
                kdf kdfVar = this.x;
                kdfVar.sendMessageDelayed(kdfVar.obtainMessage(1), this.s);
                kdfVar.sendMessageDelayed(kdfVar.obtainMessage(2), this.w);
            }
            i = 1;
        }
        for (BasePendingResult basePendingResult : (BasePendingResult[]) ((Set) this.Q.b).toArray(new BasePendingResult[0])) {
            basePendingResult.e(sa7.f);
        }
        dff dffVar = this.c;
        lq9 lq9Var = dffVar.n;
        if (Looper.myLooper() != lq9Var.getLooper()) {
            dld.b("onUnintentionalDisconnection must only be called on the Handler thread");
            return;
        }
        lq9Var.removeMessages(1);
        synchronized (dffVar.r) {
            dffVar.h = true;
            ArrayList arrayList = dffVar.b;
            ArrayList arrayList2 = new ArrayList(arrayList);
            AtomicInteger atomicInteger = dffVar.f;
            int i2 = atomicInteger.get();
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                yb5 yb5Var = (yb5) obj;
                if (!dffVar.e || atomicInteger.get() != i2) {
                    break;
                } else if (arrayList.contains(yb5Var)) {
                    yb5Var.onConnectionSuspended(i);
                }
            }
            dffVar.c.clear();
            dffVar.h = false;
        }
        dffVar.e = false;
        dffVar.f.incrementAndGet();
        if (i == 2) {
            j();
        }
    }
}
