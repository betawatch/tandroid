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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class jdf implements pdf {
    public boolean H;
    public yu5 I;
    public boolean J;
    public boolean K;
    public final tl4 L;
    public final pu M;
    public final f46 N;
    public final rdf a;
    public final ReentrantLock b;
    public final Context c;
    public final xb5 d;
    public nx2 e;
    public int f;
    public int n;
    public l3b w;
    public boolean x;
    public boolean y;
    public boolean h = false;
    public final Bundle r = new Bundle();
    public final HashSet s = new HashSet();
    public final ArrayList O = new ArrayList();

    public jdf(rdf rdfVar, tl4 tl4Var, pu puVar, xb5 xb5Var, f46 f46Var, ReentrantLock reentrantLock, Context context) {
        this.a = rdfVar;
        this.L = tl4Var;
        this.M = puVar;
        this.d = xb5Var;
        this.N = f46Var;
        this.b = reentrantLock;
        this.c = context;
    }

    @Override // pdf
    public final void A(nx2 nx2Var, zp zpVar, boolean z) {
        if (k(1)) {
            e(nx2Var, zpVar, z);
            if (l()) {
                d();
            }
        }
    }

    @Override // pdf
    public final void B() {
        rdf rdfVar = this.a;
        HashMap hashMap = rdfVar.i;
        pu puVar = rdfVar.f;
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
            sb5 sb5Var = (sb5) puVar.get(zpVar.b);
            g4h.h(sb5Var);
            boolean booleanValue = ((Boolean) puVar2.get(zpVar)).booleanValue();
            if (sb5Var.w()) {
                this.y = true;
                if (booleanValue) {
                    this.s.add(zpVar.b);
                } else {
                    this.x = false;
                }
            }
            hashMap2.put(sb5Var, new edf(this, zpVar, booleanValue));
        }
        if (this.y) {
            tl4 tl4Var = this.L;
            g4h.h(tl4Var);
            f46 f46Var = this.N;
            g4h.h(f46Var);
            mdf mdfVar = rdfVar.o;
            tl4Var.h = Integer.valueOf(System.identityHashCode(mdfVar));
            idf idfVar = new idf(this);
            this.w = (l3b) f46Var.a(this.c, mdfVar.h, tl4Var, (n3b) tl4Var.f, idfVar, idfVar);
        }
        this.n = puVar.c;
        this.O.add(sdf.a.submit(new gdf(this, hashMap2, (byte) 0)));
    }

    @Override // pdf
    public final cj0 b(cj0 cj0Var) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    public final void c() {
        if (this.n == 0) {
            if (!this.y || this.H) {
                ArrayList arrayList = new ArrayList();
                this.h = true;
                rdf rdfVar = this.a;
                pu puVar = rdfVar.f;
                this.n = puVar.c;
                Iterator it = ((nu) puVar.keySet()).iterator();
                while (it.hasNext()) {
                    xp xpVar = (xp) it.next();
                    if (!rdfVar.i.containsKey(xpVar)) {
                        arrayList.add((sb5) puVar.get(xpVar));
                    } else if (l()) {
                        d();
                    }
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                this.O.add(sdf.a.submit(new gdf(this, arrayList, (byte) 1)));
            }
        }
    }

    public final void d() {
        rdf rdfVar = this.a;
        rdfVar.a.lock();
        try {
            rdfVar.o.f();
            rdfVar.m = new ddf(rdfVar);
            rdfVar.m.B();
            rdfVar.b.signalAll();
            rdfVar.a.unlock();
            sdf.a.execute(new d3b((Object) this, (byte) 21));
            l3b l3bVar = this.w;
            if (l3bVar != null) {
                if (this.J) {
                    yu5 yu5Var = this.I;
                    g4h.h(yu5Var);
                    boolean z = this.K;
                    try {
                        ref refVar = (ref) l3bVar.k();
                        Integer num = l3bVar.I;
                        g4h.h(num);
                        int intValue = num.intValue();
                        Parcel c = refVar.c();
                        eef.c(c, yu5Var);
                        c.writeInt(intValue);
                        c.writeInt(z ? 1 : 0);
                        refVar.d(c, 9);
                    } catch (RemoteException unused) {
                        Log.w("SignInClientImpl", "Remote service probably died when saveDefaultAccount is called");
                    }
                }
                i(false);
            }
            Iterator it = rdfVar.i.keySet().iterator();
            while (it.hasNext()) {
                sb5 sb5Var = (sb5) rdfVar.f.get((xp) it.next());
                g4h.h(sb5Var);
                sb5Var.c();
            }
            Bundle bundle = this.r;
            if (true == bundle.isEmpty()) {
                bundle = null;
            }
            rdfVar.p.M(bundle);
        } catch (Throwable th) {
            rdfVar.a.unlock();
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0013, code lost:
    
        if (r2.d.a(r3.b, null, null) != null) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(nx2 nx2Var, zp zpVar, boolean z) {
        f46 f46Var = zpVar.a;
        if (z && !nx2Var.b()) {
        }
        if (this.e == null || Integer.MAX_VALUE < this.f) {
            this.e = nx2Var;
            this.f = ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        this.a.i.put(zpVar.b, nx2Var);
    }

    @Override // pdf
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
        rdf rdfVar = this.a;
        rdfVar.o.J = Collections.EMPTY_SET;
        Iterator it = this.s.iterator();
        while (it.hasNext()) {
            xp xpVar = (xp) it.next();
            HashMap hashMap = rdfVar.i;
            if (!hashMap.containsKey(xpVar)) {
                hashMap.put(xpVar, new nx2(17, null, null));
            }
        }
    }

    public final void h(nx2 nx2Var) {
        ArrayList arrayList = this.O;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((Future) arrayList.get(i)).cancel(true);
        }
        arrayList.clear();
        i(!nx2Var.b());
        rdf rdfVar = this.a;
        rdfVar.h();
        rdfVar.p.e(nx2Var);
    }

    public final void i(boolean z) {
        l3b l3bVar = this.w;
        if (l3bVar != null) {
            if (l3bVar.q() && z) {
                try {
                    ref refVar = (ref) l3bVar.k();
                    Integer num = l3bVar.I;
                    g4h.h(num);
                    int intValue = num.intValue();
                    Parcel c = refVar.c();
                    c.writeInt(intValue);
                    refVar.d(c, 7);
                } catch (RemoteException unused) {
                    Log.w("SignInClientImpl", "Remote service probably died when clearAccountFromSessionStore is called");
                }
            }
            l3bVar.c();
            g4h.h(this.L);
            this.I = null;
        }
    }

    @Override // pdf
    public final void j(int i) {
        h(new nx2(8, null, null));
    }

    public final boolean k(int i) {
        if (this.h == i) {
            return true;
        }
        mdf mdfVar = this.a.o;
        mdfVar.getClass();
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        printWriter.append((CharSequence) "").append((CharSequence) "mContext=").println(mdfVar.f);
        printWriter.append((CharSequence) "").append((CharSequence) "mResuming=").print(mdfVar.r);
        printWriter.append((CharSequence) " mWorkQueue.size()=").print(mdfVar.n.size());
        printWriter.append((CharSequence) " mUnconsumedApiCalls.size()=").println(((Set) mdfVar.Q.b).size());
        zdf zdfVar = mdfVar.d;
        if (zdfVar != null) {
            zdfVar.e("", null, printWriter, null);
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
        h(new nx2(8, null, null));
        return false;
    }

    public final boolean l() {
        rdf rdfVar = this.a;
        int i = this.n - 1;
        this.n = i;
        if (i > 0) {
            return false;
        }
        if (i >= 0) {
            nx2 nx2Var = this.e;
            if (nx2Var == null) {
                return true;
            }
            rdfVar.n = this.f;
            h(nx2Var);
            return false;
        }
        mdf mdfVar = rdfVar.o;
        mdfVar.getClass();
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        printWriter.append((CharSequence) "").append((CharSequence) "mContext=").println(mdfVar.f);
        printWriter.append((CharSequence) "").append((CharSequence) "mResuming=").print(mdfVar.r);
        printWriter.append((CharSequence) " mWorkQueue.size()=").print(mdfVar.n.size());
        printWriter.append((CharSequence) " mUnconsumedApiCalls.size()=").println(((Set) mdfVar.Q.b).size());
        zdf zdfVar = mdfVar.d;
        if (zdfVar != null) {
            zdfVar.e("", null, printWriter, null);
        }
        Log.w("GACConnecting", stringWriter.toString());
        Log.wtf("GACConnecting", "GoogleApiClient received too many callbacks for the given step. Clients may be in an unexpected state; GoogleApiClient will now disconnect.", new Exception());
        h(new nx2(8, null, null));
        return false;
    }

    @Override // pdf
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

    @Override // pdf
    public final void a() {
    }
}
