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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ifd extends p55 implements ufd {
    public dpb E;
    public final ot F;
    public Set G;
    public final rg4 H;
    public final ot I;
    public final ex5 J;
    public final cv4 K;
    public final ArrayList L;
    public Integer M;
    public final i37 N;
    public final ReentrantLock b;
    public final zgd c;
    public vfd d;
    public final int e;
    public final Context f;
    public final Looper h;
    public final LinkedList n;
    public volatile boolean r;
    public final int s;
    public final short w;
    public final gfd x;
    public final l55 y;

    public ifd(Context context, ReentrantLock reentrantLock, Looper looper, rg4 rg4Var, ot otVar, ArrayList arrayList, ArrayList arrayList2, ot otVar2, int i, ArrayList arrayList3) {
        l55 l55Var = l55.e;
        ex5 ex5Var = jgd.a;
        this.d = null;
        this.n = new LinkedList();
        this.s = 120000;
        this.w = (short) 5000;
        this.G = new HashSet();
        this.K = new cv4((byte) 9);
        this.M = null;
        dk9 dk9Var = new dk9((Object) this, (byte) 20);
        this.f = context;
        this.b = reentrantLock;
        this.c = new zgd(looper, dk9Var);
        this.h = looper;
        int i2 = 0;
        this.x = new gfd(this, looper, (byte) 0);
        this.y = l55Var;
        this.e = -1;
        this.I = otVar;
        this.F = otVar2;
        this.L = arrayList3;
        this.N = new i37((byte) 2);
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            n55 n55Var = (n55) obj;
            zgd zgdVar = this.c;
            zgdVar.getClass();
            o5f.h(n55Var);
            synchronized (zgdVar.r) {
                ArrayList arrayList4 = zgdVar.b;
                if (arrayList4.contains(n55Var)) {
                    String valueOf = String.valueOf(n55Var);
                    StringBuilder sb = new StringBuilder(valueOf.length() + 62);
                    sb.append("registerConnectionCallbacks(): listener ");
                    sb.append(valueOf);
                    sb.append(" is already registered");
                    Log.w("GmsClientEvents", sb.toString());
                } else {
                    arrayList4.add(n55Var);
                }
            }
            if (zgdVar.a.m()) {
                eh9 eh9Var = zgdVar.n;
                eh9Var.sendMessage(eh9Var.obtainMessage(1, n55Var));
            }
        }
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            this.c.a((o55) obj2);
        }
        this.H = rg4Var;
        this.J = ex5Var;
    }

    public static int f(Collection collection, boolean z) {
        Iterator it = collection.iterator();
        boolean z2 = false;
        boolean z3 = false;
        while (it.hasNext()) {
            h55 h55Var = (h55) it.next();
            z2 |= h55Var.w();
            z3 |= h55Var instanceof whd;
        }
        if (z2) {
            return (z3 && z) ? 2 : 1;
        }
        return 3;
    }

    @Override // ufd
    public final void A0(int i) {
        if (i == 1) {
            if (!this.r) {
                this.r = true;
                if (this.E == null) {
                    try {
                        l55 l55Var = this.y;
                        Context applicationContext = this.f.getApplicationContext();
                        hfd hfdVar = new hfd(this);
                        l55Var.getClass();
                        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
                        intentFilter.addDataScheme("package");
                        dpb dpbVar = new dpb(hfdVar);
                        td.o(applicationContext, dpbVar, intentFilter, 2);
                        dpbVar.b = applicationContext;
                        if (!f65.d(applicationContext)) {
                            hfdVar.a();
                            dpbVar.b();
                            dpbVar = null;
                        }
                        this.E = dpbVar;
                    } catch (SecurityException unused) {
                    }
                }
                gfd gfdVar = this.x;
                gfdVar.sendMessageDelayed(gfdVar.obtainMessage(1), this.s);
                gfdVar.sendMessageDelayed(gfdVar.obtainMessage(2), this.w);
            }
            i = 1;
        }
        for (BasePendingResult basePendingResult : (BasePendingResult[]) ((Set) this.N.b).toArray(new BasePendingResult[0])) {
            basePendingResult.e(i37.f);
        }
        zgd zgdVar = this.c;
        eh9 eh9Var = zgdVar.n;
        if (Looper.myLooper() != eh9Var.getLooper()) {
            bqb.d("onUnintentionalDisconnection must only be called on the Handler thread");
            return;
        }
        eh9Var.removeMessages(1);
        synchronized (zgdVar.r) {
            zgdVar.h = true;
            ArrayList arrayList = zgdVar.b;
            ArrayList arrayList2 = new ArrayList(arrayList);
            AtomicInteger atomicInteger = zgdVar.f;
            int i2 = atomicInteger.get();
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                n55 n55Var = (n55) obj;
                if (!zgdVar.e || atomicInteger.get() != i2) {
                    break;
                } else if (arrayList.contains(n55Var)) {
                    n55Var.onConnectionSuspended(i);
                }
            }
            zgdVar.c.clear();
            zgdVar.h = false;
        }
        zgdVar.e = false;
        zgdVar.f.incrementAndGet();
        if (i == 2) {
            i();
        }
    }

    @Override // p55
    public final boolean a(shd shdVar) {
        vfd vfdVar = this.d;
        return vfdVar != null && vfdVar.b(shdVar);
    }

    @Override // p55
    public final void b() {
        vfd vfdVar = this.d;
        if (vfdVar != null) {
            vfdVar.f();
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
                o5f.j("Sign-in mode should have been set explicitly by auto-manage.", num != null);
            } else if (num == null) {
                this.M = Integer.valueOf(f(this.F.values(), false));
            } else if (num.intValue() == 2) {
                throw new IllegalStateException("Cannot call connect() when SignInMode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
            Integer num2 = this.M;
            o5f.h(num2);
            int intValue = num2.intValue();
            reentrantLock.lock();
            if (intValue == 3 || intValue == 1) {
                i2 = intValue;
            } else if (intValue != 2) {
                i2 = intValue;
                StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 22);
                sb.append("Illegal sign-in mode: ");
                sb.append(i2);
                o5f.a(sb.toString(), z);
                h(i2);
                i();
                reentrantLock.unlock();
            }
            z = true;
            StringBuilder sb2 = new StringBuilder(String.valueOf(i2).length() + 22);
            sb2.append("Illegal sign-in mode: ");
            sb2.append(i2);
            o5f.a(sb2.toString(), z);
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
            vfd vfdVar = this.d;
            if (vfdVar != null) {
                vfdVar.d();
            }
            Set set = (Set) this.K.a;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((td6) it.next()).b = null;
            }
            set.clear();
            LinkedList<sh0> linkedList = this.n;
            for (sh0 sh0Var : linkedList) {
                sh0Var.g.set(null);
                sh0Var.c();
            }
            linkedList.clear();
            if (this.d != null) {
                e();
                zgd zgdVar = this.c;
                zgdVar.e = false;
                zgdVar.f.incrementAndGet();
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
        gfd gfdVar = this.x;
        gfdVar.removeMessages(2);
        gfdVar.removeMessages(1);
        dpb dpbVar = this.E;
        if (dpbVar != null) {
            dpbVar.b();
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

    @Override // ufd
    public final void g1(Bundle bundle) {
        while (true) {
            LinkedList linkedList = this.n;
            if (linkedList.isEmpty()) {
                zgd zgdVar = this.c;
                eh9 eh9Var = zgdVar.n;
                if (Looper.myLooper() != eh9Var.getLooper()) {
                    bqb.d("onConnectionSuccess must only be called on the Handler thread");
                    return;
                }
                synchronized (zgdVar.r) {
                    o5f.k(!zgdVar.h);
                    eh9Var.removeMessages(1);
                    zgdVar.h = true;
                    ArrayList arrayList = zgdVar.c;
                    o5f.k(arrayList.isEmpty());
                    ArrayList arrayList2 = new ArrayList(zgdVar.b);
                    AtomicInteger atomicInteger = zgdVar.f;
                    int i = atomicInteger.get();
                    int size = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList2.get(i2);
                        i2++;
                        n55 n55Var = (n55) obj;
                        if (!zgdVar.e || !zgdVar.a.m() || atomicInteger.get() != i) {
                            break;
                        } else if (!arrayList.contains(n55Var)) {
                            n55Var.onConnected(bundle);
                        }
                    }
                    arrayList.clear();
                    zgdVar.h = false;
                }
                return;
            }
            sh0 sh0Var = (sh0) linkedList.remove();
            ot otVar = this.F;
            zo zoVar = sh0Var.p;
            boolean containsKey = otVar.containsKey(sh0Var.o);
            String str = zoVar != null ? zoVar.c : "the API";
            StringBuilder sb = new StringBuilder(str.length() + 65);
            sb.append("GoogleApiClient is not configured to use ");
            sb.append(str);
            sb.append(" required for this call.");
            o5f.a(sb.toString(), containsKey);
            ReentrantLock reentrantLock = this.b;
            reentrantLock.lock();
            try {
                vfd vfdVar = this.d;
                if (vfdVar == null) {
                    throw new IllegalStateException("GoogleApiClient is not connected yet.");
                }
                if (this.r) {
                    LinkedList linkedList2 = this.n;
                    linkedList2.add(sh0Var);
                    while (!linkedList2.isEmpty()) {
                        sh0 sh0Var2 = (sh0) linkedList2.remove();
                        i37 i37Var = this.N;
                        ((Set) i37Var.b).add(sh0Var2);
                        sh0Var2.g.set((ggd) i37Var.c);
                        sh0Var2.o(Status.h);
                    }
                    reentrantLock.unlock();
                } else {
                    vfdVar.c(sh0Var);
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
        ot otVar = this.F;
        Iterator it = ((ht) otVar.values()).iterator();
        boolean z = false;
        boolean z2 = false;
        while (it.hasNext()) {
            h55 h55Var = (h55) it.next();
            z |= h55Var.w();
            z2 |= h55Var instanceof whd;
        }
        int intValue2 = this.M.intValue();
        ArrayList arrayList = this.L;
        ReentrantLock reentrantLock2 = this.b;
        if (intValue2 == 1) {
            reentrantLock = reentrantLock2;
            if (!z) {
                bqb.d("SIGN_IN_MODE_REQUIRED cannot be used on a GoogleApiClient that does not contain any authenticated APIs. Use connect() instead.");
                return;
            } else {
                if (z2) {
                    bqb.d("Cannot use SIGN_IN_MODE_REQUIRED with GOOGLE_SIGN_IN_API. Use connect(SIGN_IN_MODE_OPTIONAL) instead.");
                    return;
                }
                otVar = otVar;
            }
        } else {
            if (intValue2 == 2 && z) {
                ot otVar2 = new ot(0);
                ot otVar3 = new ot(0);
                Iterator it2 = ((kt) otVar.entrySet()).iterator();
                h55 h55Var2 = null;
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    h55 h55Var3 = (h55) entry.getValue();
                    h55 h55Var4 = h55Var3;
                    h55Var4.getClass();
                    if (true == (h55Var4 instanceof whd)) {
                        h55Var2 = h55Var3;
                    }
                    if (h55Var3.w()) {
                        otVar2.put((xo) entry.getKey(), h55Var3);
                    } else {
                        otVar3.put((xo) entry.getKey(), h55Var3);
                    }
                }
                o5f.j("CompositeGoogleApiClient should not be used without any APIs that require sign-in.", !otVar2.isEmpty());
                ot otVar4 = new ot(0);
                ot otVar5 = new ot(0);
                ot otVar6 = this.I;
                Iterator it3 = ((mt) otVar6.keySet()).iterator();
                while (it3.hasNext()) {
                    zo zoVar = (zo) it3.next();
                    xo xoVar = zoVar.b;
                    if (otVar2.containsKey(xoVar)) {
                        otVar4.put(zoVar, (Boolean) otVar6.get(zoVar));
                    } else {
                        if (!otVar3.containsKey(xoVar)) {
                            bqb.d("Each API in the isOptionalMap must have a corresponding client in the clients map.");
                            return;
                        }
                        otVar5.put(zoVar, (Boolean) otVar6.get(zoVar));
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    dhd dhdVar = (dhd) arrayList.get(i2);
                    zo zoVar2 = dhdVar.a;
                    if (otVar4.containsKey(zoVar2)) {
                        arrayList2.add(dhdVar);
                    } else {
                        if (!otVar5.containsKey(zoVar2)) {
                            bqb.d("Each ClientCallbacks must have a corresponding API in the isOptionalMap");
                            return;
                        }
                        arrayList3.add(dhdVar);
                    }
                }
                this.d = new hhd(this.f, this, reentrantLock2, this.h, this.y, otVar2, otVar3, this.H, this.J, h55Var2, arrayList2, arrayList3, otVar4, otVar5);
                return;
            }
            reentrantLock = reentrantLock2;
        }
        this.d = new nfd(this.f, this, reentrantLock, this.h, this.y, otVar, this.H, this.I, this.J, arrayList, this);
    }

    public final void i() {
        this.c.e = true;
        vfd vfdVar = this.d;
        o5f.h(vfdVar);
        vfdVar.a();
    }

    @Override // ufd
    public final void v(bv2 bv2Var) {
        l55 l55Var = this.y;
        Context context = this.f;
        int i = bv2Var.b;
        l55Var.getClass();
        int i2 = f65.e;
        if (!(i == 18 ? true : i == 1 ? f65.d(context) : false)) {
            e();
        }
        if (this.r) {
            return;
        }
        zgd zgdVar = this.c;
        eh9 eh9Var = zgdVar.n;
        if (Looper.myLooper() != eh9Var.getLooper()) {
            bqb.d("onConnectionFailure must only be called on the Handler thread");
            return;
        }
        eh9Var.removeMessages(1);
        synchronized (zgdVar.r) {
            ArrayList arrayList = zgdVar.d;
            ArrayList arrayList2 = new ArrayList(arrayList);
            AtomicInteger atomicInteger = zgdVar.f;
            int i3 = atomicInteger.get();
            int size = arrayList2.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                o55 o55Var = (o55) obj;
                if (!zgdVar.e || atomicInteger.get() != i3) {
                    break;
                } else if (arrayList.contains(o55Var)) {
                    o55Var.onConnectionFailed(bv2Var);
                }
            }
        }
        zgdVar.e = false;
        zgdVar.f.incrementAndGet();
    }
}
