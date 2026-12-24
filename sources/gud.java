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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class gud extends gc5 implements sud {
    public a1c H;
    public final ru I;
    public Set J;
    public final am4 K;
    public final ru L;
    public final n46 M;
    public final oo4 N;
    public final ArrayList O;
    public Integer P;
    public final ab7 Q;
    public final ReentrantLock b;
    public final xvd c;
    public tud d;
    public final int e;
    public final Context f;
    public final Looper h;
    public final LinkedList n;
    public volatile boolean r;
    public final int s;
    public final short w;
    public final eud x;
    public final cc5 y;

    public gud(Context context, ReentrantLock reentrantLock, Looper looper, am4 am4Var, ru ruVar, ArrayList arrayList, ArrayList arrayList2, ru ruVar2, int i, ArrayList arrayList3) {
        cc5 cc5Var = cc5.e;
        n46 n46Var = hvd.a;
        this.d = null;
        this.n = new LinkedList();
        this.s = 120000;
        this.w = (short) 5000;
        this.J = new HashSet();
        this.N = new oo4((byte) 13);
        this.P = null;
        nc5 nc5Var = new nc5();
        nc5Var.a = this;
        this.f = context;
        this.b = reentrantLock;
        this.c = new xvd(looper, nc5Var);
        this.h = looper;
        int i2 = 0;
        this.x = new eud(this, looper, (byte) 0);
        this.y = cc5Var;
        this.e = -1;
        this.L = ruVar;
        this.I = ruVar2;
        this.O = arrayList3;
        this.Q = new ab7((byte) 2);
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ec5 ec5Var = (ec5) obj;
            xvd xvdVar = this.c;
            xvdVar.getClass();
            zkf.h(ec5Var);
            synchronized (xvdVar.r) {
                ArrayList arrayList4 = xvdVar.b;
                if (arrayList4.contains(ec5Var)) {
                    String valueOf = String.valueOf(ec5Var);
                    StringBuilder sb = new StringBuilder(valueOf.length() + 62);
                    sb.append("registerConnectionCallbacks(): listener ");
                    sb.append(valueOf);
                    sb.append(" is already registered");
                    Log.w("GmsClientEvents", sb.toString());
                } else {
                    arrayList4.add(ec5Var);
                }
            }
            if (xvdVar.a.a()) {
                rq9 rq9Var = xvdVar.n;
                rq9Var.sendMessage(rq9Var.obtainMessage(1, ec5Var));
            }
        }
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            this.c.a((fc5) obj2);
        }
        this.K = am4Var;
        this.M = n46Var;
    }

    public static int g(Collection collection, boolean z) {
        Iterator it = collection.iterator();
        boolean z2 = false;
        boolean z3 = false;
        while (it.hasNext()) {
            yb5 yb5Var = (yb5) it.next();
            z2 |= yb5Var.w();
            z3 |= yb5Var instanceof wwd;
        }
        if (z2) {
            return (z3 && z) ? 2 : 1;
        }
        return 3;
    }

    @Override // sud
    public final void O(Bundle bundle) {
        while (true) {
            LinkedList linkedList = this.n;
            if (linkedList.isEmpty()) {
                xvd xvdVar = this.c;
                rq9 rq9Var = xvdVar.n;
                if (Looper.myLooper() != rq9Var.getLooper()) {
                    w5c.h("onConnectionSuccess must only be called on the Handler thread");
                    return;
                }
                synchronized (xvdVar.r) {
                    zkf.k(!xvdVar.h);
                    rq9Var.removeMessages(1);
                    xvdVar.h = true;
                    ArrayList arrayList = xvdVar.c;
                    zkf.k(arrayList.isEmpty());
                    ArrayList arrayList2 = new ArrayList(xvdVar.b);
                    AtomicInteger atomicInteger = xvdVar.f;
                    int i = atomicInteger.get();
                    int size = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList2.get(i2);
                        i2++;
                        ec5 ec5Var = (ec5) obj;
                        if (!xvdVar.e || !xvdVar.a.a() || atomicInteger.get() != i) {
                            break;
                        } else if (!arrayList.contains(ec5Var)) {
                            ec5Var.onConnected(bundle);
                        }
                    }
                    arrayList.clear();
                    xvdVar.h = false;
                }
                return;
            }
            fj0 fj0Var = (fj0) linkedList.remove();
            ru ruVar = this.I;
            bq bqVar = fj0Var.p;
            boolean containsKey = ruVar.containsKey(fj0Var.o);
            String str = bqVar != null ? bqVar.c : "the API";
            StringBuilder sb = new StringBuilder(str.length() + 65);
            sb.append("GoogleApiClient is not configured to use ");
            sb.append(str);
            sb.append(" required for this call.");
            zkf.a(sb.toString(), containsKey);
            ReentrantLock reentrantLock = this.b;
            reentrantLock.lock();
            try {
                tud tudVar = this.d;
                if (tudVar == null) {
                    throw new IllegalStateException("GoogleApiClient is not connected yet.");
                }
                if (this.r) {
                    LinkedList linkedList2 = this.n;
                    linkedList2.add(fj0Var);
                    while (!linkedList2.isEmpty()) {
                        fj0 fj0Var2 = (fj0) linkedList2.remove();
                        ab7 ab7Var = this.Q;
                        ((Set) ab7Var.b).add(fj0Var2);
                        fj0Var2.g.set((evd) ab7Var.c);
                        fj0Var2.o(Status.h);
                    }
                    reentrantLock.unlock();
                } else {
                    tudVar.c(fj0Var);
                }
            } finally {
                this.b.unlock();
            }
        }
    }

    @Override // gc5
    public final boolean a(swd swdVar) {
        tud tudVar = this.d;
        return tudVar != null && tudVar.a(swdVar);
    }

    @Override // gc5
    public final void b() {
        tud tudVar = this.d;
        if (tudVar != null) {
            tudVar.f();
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
                zkf.j("Sign-in mode should have been set explicitly by auto-manage.", num != null);
            } else if (num == null) {
                this.P = Integer.valueOf(g(this.I.values(), false));
            } else if (num.intValue() == 2) {
                throw new IllegalStateException("Cannot call connect() when SignInMode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
            Integer num2 = this.P;
            zkf.h(num2);
            int intValue = num2.intValue();
            reentrantLock.lock();
            if (intValue == 3 || intValue == 1) {
                i2 = intValue;
            } else if (intValue != 2) {
                i2 = intValue;
                StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 22);
                sb.append("Illegal sign-in mode: ");
                sb.append(i2);
                zkf.a(sb.toString(), z);
                i(i2);
                k();
                reentrantLock.unlock();
            }
            z = true;
            StringBuilder sb2 = new StringBuilder(String.valueOf(i2).length() + 22);
            sb2.append("Illegal sign-in mode: ");
            sb2.append(i2);
            zkf.a(sb2.toString(), z);
            i(i2);
            k();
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
            this.Q.U();
            tud tudVar = this.d;
            if (tudVar != null) {
                tudVar.d();
            }
            Set set = (Set) this.N.b;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((gl6) it.next()).b = null;
            }
            set.clear();
            LinkedList<fj0> linkedList = this.n;
            for (fj0 fj0Var : linkedList) {
                fj0Var.g.set(null);
                fj0Var.c();
            }
            linkedList.clear();
            if (this.d != null) {
                e();
                xvd xvdVar = this.c;
                xvdVar.e = false;
                xvdVar.f.incrementAndGet();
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
        eud eudVar = this.x;
        eudVar.removeMessages(2);
        eudVar.removeMessages(1);
        a1c a1cVar = this.H;
        if (a1cVar != null) {
            a1cVar.b();
            this.H = null;
        }
        return true;
    }

    @Override // sud
    public final void f(vx2 vx2Var) {
        cc5 cc5Var = this.y;
        Context context = this.f;
        int i = vx2Var.b;
        cc5Var.getClass();
        int i2 = xc5.e;
        if (!(i == 18 ? true : i == 1 ? xc5.d(context) : false)) {
            e();
        }
        if (this.r) {
            return;
        }
        xvd xvdVar = this.c;
        rq9 rq9Var = xvdVar.n;
        if (Looper.myLooper() != rq9Var.getLooper()) {
            w5c.h("onConnectionFailure must only be called on the Handler thread");
            return;
        }
        rq9Var.removeMessages(1);
        synchronized (xvdVar.r) {
            ArrayList arrayList = xvdVar.d;
            ArrayList arrayList2 = new ArrayList(arrayList);
            AtomicInteger atomicInteger = xvdVar.f;
            int i3 = atomicInteger.get();
            int size = arrayList2.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                fc5 fc5Var = (fc5) obj;
                if (!xvdVar.e || atomicInteger.get() != i3) {
                    break;
                } else if (arrayList.contains(fc5Var)) {
                    fc5Var.onConnectionFailed(vx2Var);
                }
            }
        }
        xvdVar.e = false;
        xvdVar.f.incrementAndGet();
    }

    public final /* synthetic */ void h() {
        this.b.lock();
        try {
            if (this.r) {
                k();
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
        ru ruVar = this.I;
        Iterator it = ((ku) ruVar.values()).iterator();
        boolean z = false;
        boolean z2 = false;
        while (it.hasNext()) {
            yb5 yb5Var = (yb5) it.next();
            z |= yb5Var.w();
            z2 |= yb5Var instanceof wwd;
        }
        int intValue2 = this.P.intValue();
        ArrayList arrayList = this.O;
        ReentrantLock reentrantLock2 = this.b;
        if (intValue2 == 1) {
            reentrantLock = reentrantLock2;
            if (!z) {
                w5c.h("SIGN_IN_MODE_REQUIRED cannot be used on a GoogleApiClient that does not contain any authenticated APIs. Use connect() instead.");
                return;
            } else {
                if (z2) {
                    w5c.h("Cannot use SIGN_IN_MODE_REQUIRED with GOOGLE_SIGN_IN_API. Use connect(SIGN_IN_MODE_OPTIONAL) instead.");
                    return;
                }
                ruVar = ruVar;
            }
        } else {
            if (intValue2 == 2 && z) {
                ru ruVar2 = new ru(0);
                ru ruVar3 = new ru(0);
                Iterator it2 = ((nu) ruVar.entrySet()).iterator();
                yb5 yb5Var2 = null;
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    yb5 yb5Var3 = (yb5) entry.getValue();
                    yb5 yb5Var4 = yb5Var3;
                    yb5Var4.getClass();
                    if (true == (yb5Var4 instanceof wwd)) {
                        yb5Var2 = yb5Var3;
                    }
                    if (yb5Var3.w()) {
                        ruVar2.put((zp) entry.getKey(), yb5Var3);
                    } else {
                        ruVar3.put((zp) entry.getKey(), yb5Var3);
                    }
                }
                zkf.j("CompositeGoogleApiClient should not be used without any APIs that require sign-in.", !ruVar2.isEmpty());
                ru ruVar4 = new ru(0);
                ru ruVar5 = new ru(0);
                ru ruVar6 = this.L;
                Iterator it3 = ((pu) ruVar6.keySet()).iterator();
                while (it3.hasNext()) {
                    bq bqVar = (bq) it3.next();
                    zp zpVar = bqVar.b;
                    if (ruVar2.containsKey(zpVar)) {
                        ruVar4.put(bqVar, (Boolean) ruVar6.get(bqVar));
                    } else {
                        if (!ruVar3.containsKey(zpVar)) {
                            w5c.h("Each API in the isOptionalMap must have a corresponding client in the clients map.");
                            return;
                        }
                        ruVar5.put(bqVar, (Boolean) ruVar6.get(bqVar));
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    cwd cwdVar = (cwd) arrayList.get(i2);
                    bq bqVar2 = cwdVar.a;
                    if (ruVar4.containsKey(bqVar2)) {
                        arrayList2.add(cwdVar);
                    } else {
                        if (!ruVar5.containsKey(bqVar2)) {
                            w5c.h("Each ClientCallbacks must have a corresponding API in the isOptionalMap");
                            return;
                        }
                        arrayList3.add(cwdVar);
                    }
                }
                this.d = new gwd(this.f, this, reentrantLock2, this.h, this.y, ruVar2, ruVar3, this.K, this.M, yb5Var2, arrayList2, arrayList3, ruVar4, ruVar5);
                return;
            }
            reentrantLock = reentrantLock2;
        }
        this.d = new lud(this.f, this, reentrantLock, this.h, this.y, ruVar, this.K, this.L, this.M, arrayList, this);
    }

    @Override // sud
    public final void j(int i) {
        if (i == 1) {
            if (!this.r) {
                this.r = true;
                if (this.H == null) {
                    try {
                        cc5 cc5Var = this.y;
                        Context applicationContext = this.f.getApplicationContext();
                        fud fudVar = new fud(this);
                        cc5Var.getClass();
                        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
                        intentFilter.addDataScheme("package");
                        a1c a1cVar = new a1c(fudVar);
                        ue.w(applicationContext, a1cVar, intentFilter, 2);
                        a1cVar.b = applicationContext;
                        if (!xc5.d(applicationContext)) {
                            fudVar.a();
                            a1cVar.b();
                            a1cVar = null;
                        }
                        this.H = a1cVar;
                    } catch (SecurityException unused) {
                    }
                }
                eud eudVar = this.x;
                eudVar.sendMessageDelayed(eudVar.obtainMessage(1), this.s);
                eudVar.sendMessageDelayed(eudVar.obtainMessage(2), this.w);
            }
            i = 1;
        }
        for (BasePendingResult basePendingResult : (BasePendingResult[]) ((Set) this.Q.b).toArray(new BasePendingResult[0])) {
            basePendingResult.e(ab7.f);
        }
        xvd xvdVar = this.c;
        rq9 rq9Var = xvdVar.n;
        if (Looper.myLooper() != rq9Var.getLooper()) {
            w5c.h("onUnintentionalDisconnection must only be called on the Handler thread");
            return;
        }
        rq9Var.removeMessages(1);
        synchronized (xvdVar.r) {
            xvdVar.h = true;
            ArrayList arrayList = xvdVar.b;
            ArrayList arrayList2 = new ArrayList(arrayList);
            AtomicInteger atomicInteger = xvdVar.f;
            int i2 = atomicInteger.get();
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                ec5 ec5Var = (ec5) obj;
                if (!xvdVar.e || atomicInteger.get() != i2) {
                    break;
                } else if (arrayList.contains(ec5Var)) {
                    ec5Var.onConnectionSuspended(i);
                }
            }
            xvdVar.c.clear();
            xvdVar.h = false;
        }
        xvdVar.e = false;
        xvdVar.f.incrementAndGet();
        if (i == 2) {
            k();
        }
    }

    public final void k() {
        this.c.e = true;
        tud tudVar = this.d;
        zkf.h(tudVar);
        tudVar.b();
    }
}
