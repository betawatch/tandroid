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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class nkd implements tkd {
    public boolean E;
    public tp5 F;
    public boolean G;
    public boolean H;
    public final eh4 I;
    public final pt J;
    public final oy5 K;
    public final vkd a;
    public final ReentrantLock b;
    public final Context c;
    public final p65 d;
    public kv2 e;
    public int f;
    public int n;
    public cwa w;
    public boolean x;
    public boolean y;
    public boolean h = false;
    public final Bundle r = new Bundle();
    public final HashSet s = new HashSet();
    public final ArrayList L = new ArrayList();

    public nkd(vkd vkdVar, eh4 eh4Var, pt ptVar, p65 p65Var, oy5 oy5Var, ReentrantLock reentrantLock, Context context) {
        this.a = vkdVar;
        this.I = eh4Var;
        this.J = ptVar;
        this.d = p65Var;
        this.K = oy5Var;
        this.b = reentrantLock;
        this.c = context;
    }

    @Override // tkd
    public final th0 b(th0 th0Var) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    public final void c() {
        if (this.n == 0) {
            if (!this.y || this.E) {
                ArrayList arrayList = new ArrayList();
                this.h = true;
                vkd vkdVar = this.a;
                pt ptVar = vkdVar.f;
                this.n = ptVar.c;
                Iterator it = ((nt) ptVar.keySet()).iterator();
                while (it.hasNext()) {
                    yo yoVar = (yo) it.next();
                    if (!vkdVar.i.containsKey(yoVar)) {
                        arrayList.add((k65) ptVar.get(yoVar));
                    } else if (l()) {
                        e();
                    }
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                this.L.add(wkd.a.submit(new kkd(this, arrayList, (byte) 1)));
            }
        }
    }

    @Override // tkd
    public final void d(Bundle bundle) {
        if (k(1)) {
            if (bundle != null) {
                this.r.putAll(bundle);
            }
            if (l()) {
                e();
            }
        }
    }

    public final void e() {
        vkd vkdVar = this.a;
        vkdVar.a.lock();
        try {
            vkdVar.o.f();
            vkdVar.m = new hkd(vkdVar);
            vkdVar.m.r();
            vkdVar.b.signalAll();
            vkdVar.a.unlock();
            wkd.a.execute(new uva((Object) this, (byte) 21));
            cwa cwaVar = this.w;
            if (cwaVar != null) {
                if (this.G) {
                    tp5 tp5Var = this.F;
                    saf.h(tp5Var);
                    boolean z = this.H;
                    try {
                        vld vldVar = (vld) cwaVar.k();
                        Integer num = cwaVar.I;
                        saf.h(num);
                        int intValue = num.intValue();
                        Parcel c = vldVar.c();
                        ild.c(c, tp5Var);
                        c.writeInt(intValue);
                        c.writeInt(z ? 1 : 0);
                        vldVar.d(c, 9);
                    } catch (RemoteException unused) {
                        Log.w("SignInClientImpl", "Remote service probably died when saveDefaultAccount is called");
                    }
                }
                j(false);
            }
            Iterator it = vkdVar.i.keySet().iterator();
            while (it.hasNext()) {
                k65 k65Var = (k65) vkdVar.f.get((yo) it.next());
                saf.h(k65Var);
                k65Var.c();
            }
            Bundle bundle = this.r;
            if (true == bundle.isEmpty()) {
                bundle = null;
            }
            vkdVar.p.o(bundle);
        } catch (Throwable th) {
            vkdVar.a.unlock();
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0013, code lost:
    
        if (r2.d.a(r3.b, null, null) != null) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(kv2 kv2Var, ap apVar, boolean z) {
        oy5 oy5Var = apVar.a;
        if (z && !kv2Var.b()) {
        }
        if (this.e == null || Integer.MAX_VALUE < this.f) {
            this.e = kv2Var;
            this.f = ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        this.a.i.put(apVar.b, kv2Var);
    }

    public final void g() {
        this.y = false;
        vkd vkdVar = this.a;
        vkdVar.o.G = Collections.EMPTY_SET;
        Iterator it = this.s.iterator();
        while (it.hasNext()) {
            yo yoVar = (yo) it.next();
            HashMap hashMap = vkdVar.i;
            if (!hashMap.containsKey(yoVar)) {
                hashMap.put(yoVar, new kv2(17, null, null));
            }
        }
    }

    public final void h(kv2 kv2Var) {
        ArrayList arrayList = this.L;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((Future) arrayList.get(i)).cancel(true);
        }
        arrayList.clear();
        j(!kv2Var.b());
        vkd vkdVar = this.a;
        vkdVar.h();
        vkdVar.p.c(kv2Var);
    }

    @Override // tkd
    public final void i(int i) {
        h(new kv2(8, null, null));
    }

    public final void j(boolean z) {
        cwa cwaVar = this.w;
        if (cwaVar != null) {
            if (cwaVar.q() && z) {
                try {
                    vld vldVar = (vld) cwaVar.k();
                    Integer num = cwaVar.I;
                    saf.h(num);
                    int intValue = num.intValue();
                    Parcel c = vldVar.c();
                    c.writeInt(intValue);
                    vldVar.d(c, 7);
                } catch (RemoteException unused) {
                    Log.w("SignInClientImpl", "Remote service probably died when clearAccountFromSessionStore is called");
                }
            }
            cwaVar.c();
            saf.h(this.I);
            this.F = null;
        }
    }

    public final boolean k(int i) {
        if (this.h == i) {
            return true;
        }
        qkd qkdVar = this.a.o;
        qkdVar.getClass();
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        printWriter.append((CharSequence) "").append((CharSequence) "mContext=").println(qkdVar.f);
        printWriter.append((CharSequence) "").append((CharSequence) "mResuming=").print(qkdVar.r);
        printWriter.append((CharSequence) " mWorkQueue.size()=").print(qkdVar.n.size());
        printWriter.append((CharSequence) " mUnconsumedApiCalls.size()=").println(((Set) qkdVar.N.b).size());
        dld dldVar = qkdVar.d;
        if (dldVar != null) {
            dldVar.e("", null, printWriter, null);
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
        h(new kv2(8, null, null));
        return false;
    }

    public final boolean l() {
        vkd vkdVar = this.a;
        int i = this.n - 1;
        this.n = i;
        if (i > 0) {
            return false;
        }
        if (i >= 0) {
            kv2 kv2Var = this.e;
            if (kv2Var == null) {
                return true;
            }
            vkdVar.n = this.f;
            h(kv2Var);
            return false;
        }
        qkd qkdVar = vkdVar.o;
        qkdVar.getClass();
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        printWriter.append((CharSequence) "").append((CharSequence) "mContext=").println(qkdVar.f);
        printWriter.append((CharSequence) "").append((CharSequence) "mResuming=").print(qkdVar.r);
        printWriter.append((CharSequence) " mWorkQueue.size()=").print(qkdVar.n.size());
        printWriter.append((CharSequence) " mUnconsumedApiCalls.size()=").println(((Set) qkdVar.N.b).size());
        dld dldVar = qkdVar.d;
        if (dldVar != null) {
            dldVar.e("", null, printWriter, null);
        }
        Log.w("GACConnecting", stringWriter.toString());
        Log.wtf("GACConnecting", "GoogleApiClient received too many callbacks for the given step. Clients may be in an unexpected state; GoogleApiClient will now disconnect.", new Exception());
        h(new kv2(8, null, null));
        return false;
    }

    @Override // tkd
    public final boolean p() {
        ArrayList arrayList = this.L;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((Future) arrayList.get(i)).cancel(true);
        }
        arrayList.clear();
        j(true);
        this.a.h();
        return true;
    }

    @Override // tkd
    public final void q(kv2 kv2Var, ap apVar, boolean z) {
        if (k(1)) {
            f(kv2Var, apVar, z);
            if (l()) {
                e();
            }
        }
    }

    @Override // tkd
    public final void r() {
        vkd vkdVar = this.a;
        HashMap hashMap = vkdVar.i;
        pt ptVar = vkdVar.f;
        hashMap.clear();
        this.y = false;
        this.e = null;
        this.h = false;
        this.x = true;
        this.E = false;
        this.G = false;
        HashMap hashMap2 = new HashMap();
        pt ptVar2 = this.J;
        Iterator it = ((nt) ptVar2.keySet()).iterator();
        while (it.hasNext()) {
            ap apVar = (ap) it.next();
            k65 k65Var = (k65) ptVar.get(apVar.b);
            saf.h(k65Var);
            boolean booleanValue = ((Boolean) ptVar2.get(apVar)).booleanValue();
            if (k65Var.w()) {
                this.y = true;
                if (booleanValue) {
                    this.s.add(apVar.b);
                } else {
                    this.x = false;
                }
            }
            hashMap2.put(k65Var, new ikd(this, apVar, booleanValue));
        }
        if (this.y) {
            eh4 eh4Var = this.I;
            saf.h(eh4Var);
            oy5 oy5Var = this.K;
            saf.h(oy5Var);
            qkd qkdVar = vkdVar.o;
            eh4Var.h = Integer.valueOf(System.identityHashCode(qkdVar));
            mkd mkdVar = new mkd(this);
            this.w = (cwa) oy5Var.a(this.c, qkdVar.h, eh4Var, (ewa) eh4Var.f, mkdVar, mkdVar);
        }
        this.n = ptVar.c;
        this.L.add(wkd.a.submit(new kkd(this, hashMap2, (byte) 0)));
    }

    @Override // tkd
    public final void a() {
    }
}
