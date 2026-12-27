// default package

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Future;
import java.util.concurrent.locks.ReentrantLock;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ubf implements acf {
    public boolean H;
    public wu5 I;
    public boolean J;
    public boolean K;
    public final sl4 L;
    public final pu M;
    public final d46 N;
    public final ccf a;
    public final ReentrantLock b;
    public final Context c;
    public final wb5 d;
    public mx2 e;
    public int f;
    public int n;
    public m2b w;
    public boolean x;
    public boolean y;
    public boolean h = false;
    public final Bundle r = new Bundle();
    public final HashSet s = new HashSet();
    public final ArrayList O = new ArrayList();

    public ubf(ccf ccfVar, sl4 sl4Var, pu puVar, wb5 wb5Var, d46 d46Var, ReentrantLock reentrantLock, Context context) {
        this.a = ccfVar;
        this.L = sl4Var;
        this.M = puVar;
        this.d = wb5Var;
        this.N = d46Var;
        this.b = reentrantLock;
        this.c = context;
    }

    @Override // acf
    public final void A(mx2 mx2Var, zp zpVar, boolean z) {
        if (k(1)) {
            e(mx2Var, zpVar, z);
            if (l()) {
                d();
            }
        }
    }

    @Override // acf
    public final void B() {
        ccf ccfVar = this.a;
        HashMap hashMap = ccfVar.i;
        pu puVar = ccfVar.f;
        hashMap.clear();
        this.y = false;
        this.e = null;
        this.h = false;
        this.x = true;
        this.H = false;
        this.J = false;
        HashMap hashMap2 = new HashMap();
        pu puVar2 = this.M;
        Iterator it = ((nu) puVar2.keySet()).iterator();
        while (it.hasNext()) {
            zp zpVar = (zp) it.next();
            rb5 rb5Var = (rb5) puVar.get(zpVar.b);
            t2h.h(rb5Var);
            boolean booleanValue = ((Boolean) puVar2.get(zpVar)).booleanValue();
            if (rb5Var.w()) {
                this.y = true;
                if (booleanValue) {
                    this.s.add(zpVar.b);
                } else {
                    this.x = false;
                }
            }
            hashMap2.put(rb5Var, new pbf(this, zpVar, booleanValue));
        }
        if (this.y) {
            sl4 sl4Var = this.L;
            t2h.h(sl4Var);
            d46 d46Var = this.N;
            t2h.h(d46Var);
            xbf xbfVar = ccfVar.o;
            sl4Var.h = Integer.valueOf(System.identityHashCode(xbfVar));
            tbf tbfVar = new tbf(this);
            this.w = (m2b) d46Var.a(this.c, xbfVar.h, sl4Var, (o2b) sl4Var.f, tbfVar, tbfVar);
        }
        this.n = puVar.c;
        this.O.add(dcf.a.submit(new rbf(this, hashMap2, (byte) 0)));
    }

    @Override // acf
    public final cj0 b(cj0 cj0Var) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    public final void c() {
        if (this.n == 0) {
            if (!this.y || this.H) {
                ArrayList arrayList = new ArrayList();
                this.h = true;
                ccf ccfVar = this.a;
                pu puVar = ccfVar.f;
                this.n = puVar.c;
                Iterator it = ((nu) puVar.keySet()).iterator();
                while (it.hasNext()) {
                    xp xpVar = (xp) it.next();
                    if (!ccfVar.i.containsKey(xpVar)) {
                        arrayList.add((rb5) puVar.get(xpVar));
                    } else if (l()) {
                        d();
                    }
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                this.O.add(dcf.a.submit(new rbf(this, arrayList, (byte) 1)));
            }
        }
    }

    public final void d() {
        ccf ccfVar = this.a;
        ccfVar.a.lock();
        try {
            ccfVar.o.f();
            ccfVar.m = new obf(ccfVar);
            ccfVar.m.B();
            ccfVar.b.signalAll();
            ccfVar.a.unlock();
            dcf.a.execute(new e2b((Object) this, (byte) 21));
            m2b m2bVar = this.w;
            if (m2bVar != null) {
                if (this.J) {
                    wu5 wu5Var = this.I;
                    t2h.h(wu5Var);
                    boolean z = this.K;
                    try {
                        cdf cdfVar = (cdf) m2bVar.k();
                        Integer num = m2bVar.I;
                        t2h.h(num);
                        int intValue = num.intValue();
                        Parcel c = cdfVar.c();
                        pcf.c(c, wu5Var);
                        c.writeInt(intValue);
                        c.writeInt(z ? 1 : 0);
                        cdfVar.d(c, 9);
                    } catch (RemoteException unused) {
                        Log.w("SignInClientImpl", "Remote service probably died when saveDefaultAccount is called");
                    }
                }
                i(false);
            }
            Iterator it = ccfVar.i.keySet().iterator();
            while (it.hasNext()) {
                rb5 rb5Var = (rb5) ccfVar.f.get((xp) it.next());
                t2h.h(rb5Var);
                rb5Var.c();
            }
            Bundle bundle = this.r;
            if (true == bundle.isEmpty()) {
                bundle = null;
            }
            ccfVar.p.M(bundle);
        } catch (Throwable th) {
            ccfVar.a.unlock();
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0013, code lost:
    
        if (r2.d.a(r3.b, null, null) != null) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(mx2 mx2Var, zp zpVar, boolean z) {
        d46 d46Var = zpVar.a;
        if (z && !mx2Var.b()) {
        }
        if (this.e == null || Integer.MAX_VALUE < this.f) {
            this.e = mx2Var;
            this.f = ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        this.a.i.put(zpVar.b, mx2Var);
    }

    @Override // acf
    public final void f(Bundle bundle) {
        if (k(1)) {
            if (bundle != null) {
                this.r.putAll(bundle);
            }
            if (l()) {
                d();
            }
        }
    }

    public final void g() {
        this.y = false;
        ccf ccfVar = this.a;
        ccfVar.o.J = Collections.EMPTY_SET;
        Iterator it = this.s.iterator();
        while (it.hasNext()) {
            xp xpVar = (xp) it.next();
            HashMap hashMap = ccfVar.i;
            if (!hashMap.containsKey(xpVar)) {
                hashMap.put(xpVar, new mx2(17, null, null));
            }
        }
    }

    public final void h(mx2 mx2Var) {
        ArrayList arrayList = this.O;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((Future) arrayList.get(i)).cancel(true);
        }
        arrayList.clear();
        i(!mx2Var.b());
        ccf ccfVar = this.a;
        ccfVar.h();
        ccfVar.p.e(mx2Var);
    }

    public final void i(boolean z) {
        m2b m2bVar = this.w;
        if (m2bVar != null) {
            if (m2bVar.q() && z) {
                try {
                    cdf cdfVar = (cdf) m2bVar.k();
                    Integer num = m2bVar.I;
                    t2h.h(num);
                    int intValue = num.intValue();
                    Parcel c = cdfVar.c();
                    c.writeInt(intValue);
                    cdfVar.d(c, 7);
                } catch (RemoteException unused) {
                    Log.w("SignInClientImpl", "Remote service probably died when clearAccountFromSessionStore is called");
                }
            }
            m2bVar.c();
            t2h.h(this.L);
            this.I = null;
        }
    }

    @Override // acf
    public final void j(int i) {
        h(new mx2(8, null, null));
    }

    public final boolean k(int i) {
        if (this.h == i) {
            return true;
        }
        xbf xbfVar = this.a.o;
        xbfVar.getClass();
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        printWriter.append((CharSequence) "").append((CharSequence) "mContext=").println(xbfVar.f);
        printWriter.append((CharSequence) "").append((CharSequence) "mResuming=").print(xbfVar.r);
        printWriter.append((CharSequence) " mWorkQueue.size()=").print(xbfVar.n.size());
        printWriter.append((CharSequence) " mUnconsumedApiCalls.size()=").println(((Set) xbfVar.Q.b).size());
        kcf kcfVar = xbfVar.d;
        if (kcfVar != null) {
            kcfVar.e("", null, printWriter, null);
        }
        Log.w("GACConnecting", stringWriter.toString());
        Log.w("GACConnecting", "Unexpected callback in ".concat(toString()));
        int i2 = this.n;
        StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 22);
        sb.append("mRemainingConnections=");
        sb.append(i2);
        Log.w("GACConnecting", sb.toString());
        String str = this.h ? "STEP_GETTING_REMOTE_SERVICE" : "STEP_SERVICE_BINDINGS_AND_SIGN_IN";
        String str2 = i != 0 ? "STEP_GETTING_REMOTE_SERVICE" : "STEP_SERVICE_BINDINGS_AND_SIGN_IN";
        StringBuilder sb2 = new StringBuilder(str2.length() + str.length() + 70);
        sb2.append("GoogleApiClient connecting is in step ");
        sb2.append(str);
        sb2.append(" but received callback for step ");
        sb2.append(str2);
        Log.e("GACConnecting", sb2.toString(), new Exception());
        h(new mx2(8, null, null));
        return false;
    }

    public final boolean l() {
        ccf ccfVar = this.a;
        int i = this.n - 1;
        this.n = i;
        if (i > 0) {
            return false;
        }
        if (i >= 0) {
            mx2 mx2Var = this.e;
            if (mx2Var == null) {
                return true;
            }
            ccfVar.n = this.f;
            h(mx2Var);
            return false;
        }
        xbf xbfVar = ccfVar.o;
        xbfVar.getClass();
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        printWriter.append((CharSequence) "").append((CharSequence) "mContext=").println(xbfVar.f);
        printWriter.append((CharSequence) "").append((CharSequence) "mResuming=").print(xbfVar.r);
        printWriter.append((CharSequence) " mWorkQueue.size()=").print(xbfVar.n.size());
        printWriter.append((CharSequence) " mUnconsumedApiCalls.size()=").println(((Set) xbfVar.Q.b).size());
        kcf kcfVar = xbfVar.d;
        if (kcfVar != null) {
            kcfVar.e("", null, printWriter, null);
        }
        Log.w("GACConnecting", stringWriter.toString());
        Log.wtf("GACConnecting", "GoogleApiClient received too many callbacks for the given step. Clients may be in an unexpected state; GoogleApiClient will now disconnect.", new Exception());
        h(new mx2(8, null, null));
        return false;
    }

    @Override // acf
    public final boolean z() {
        ArrayList arrayList = this.O;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((Future) arrayList.get(i)).cancel(true);
        }
        arrayList.clear();
        i(true);
        this.a.h();
        return true;
    }

    @Override // acf
    public final void a() {
    }
}
