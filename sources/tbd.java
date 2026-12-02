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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class tbd implements zbd {
    public boolean E;
    public wl5 F;
    public boolean G;
    public boolean H;
    public final df4 I;
    public final os J;
    public final ru5 K;
    public final bcd a;
    public final ReentrantLock b;
    public final Context c;
    public final y25 d;
    public zt2 e;
    public int f;
    public int n;
    public ypa w;
    public boolean x;
    public boolean y;
    public boolean h = false;
    public final Bundle r = new Bundle();
    public final HashSet s = new HashSet();
    public final ArrayList L = new ArrayList();

    public tbd(bcd bcdVar, df4 df4Var, os osVar, y25 y25Var, ru5 ru5Var, ReentrantLock reentrantLock, Context context) {
        this.a = bcdVar;
        this.I = df4Var;
        this.J = osVar;
        this.d = y25Var;
        this.K = ru5Var;
        this.b = reentrantLock;
        this.c = context;
    }

    @Override // zbd
    public final void A1(zt2 zt2Var, yn ynVar, boolean z) {
        if (i(1)) {
            e(zt2Var, ynVar, z);
            if (j()) {
                d();
            }
        }
    }

    @Override // zbd
    public final void I0(int i) {
        g(new zt2(8, null, null));
    }

    @Override // zbd
    public final void J(Bundle bundle) {
        if (i(1)) {
            if (bundle != null) {
                this.r.putAll(bundle);
            }
            if (j()) {
                d();
            }
        }
    }

    @Override // zbd
    public final void K1() {
        bcd bcdVar = this.a;
        HashMap hashMap = bcdVar.i;
        os osVar = bcdVar.f;
        hashMap.clear();
        this.y = false;
        this.e = null;
        this.h = false;
        this.x = true;
        this.E = false;
        this.G = false;
        HashMap hashMap2 = new HashMap();
        os osVar2 = this.J;
        Iterator it = ((ms) osVar2.keySet()).iterator();
        while (it.hasNext()) {
            yn ynVar = (yn) it.next();
            s25 s25Var = (s25) osVar.get(ynVar.b);
            x1f.h(s25Var);
            boolean booleanValue = ((Boolean) osVar2.get(ynVar)).booleanValue();
            if (s25Var.w()) {
                this.y = true;
                if (booleanValue) {
                    this.s.add(ynVar.b);
                } else {
                    this.x = false;
                }
            }
            hashMap2.put(s25Var, new obd(this, ynVar, booleanValue));
        }
        if (this.y) {
            df4 df4Var = this.I;
            x1f.h(df4Var);
            ru5 ru5Var = this.K;
            x1f.h(ru5Var);
            wbd wbdVar = bcdVar.o;
            df4Var.h = Integer.valueOf(System.identityHashCode(wbdVar));
            sbd sbdVar = new sbd(this);
            this.w = (ypa) ru5Var.a(this.c, wbdVar.h, df4Var, (aqa) df4Var.f, sbdVar, sbdVar);
        }
        this.n = osVar.c;
        this.L.add(ccd.a.submit(new qbd(this, hashMap2, (byte) 0)));
    }

    public final void b() {
        if (this.n == 0) {
            if (!this.y || this.E) {
                ArrayList arrayList = new ArrayList();
                this.h = true;
                bcd bcdVar = this.a;
                os osVar = bcdVar.f;
                this.n = osVar.c;
                Iterator it = ((ms) osVar.keySet()).iterator();
                while (it.hasNext()) {
                    wn wnVar = (wn) it.next();
                    if (!bcdVar.i.containsKey(wnVar)) {
                        arrayList.add((s25) osVar.get(wnVar));
                    } else if (j()) {
                        d();
                    }
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                this.L.add(ccd.a.submit(new qbd(this, arrayList, (byte) 1)));
            }
        }
    }

    @Override // zbd
    public final ug0 c(ug0 ug0Var) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    public final void d() {
        bcd bcdVar = this.a;
        bcdVar.a.lock();
        try {
            bcdVar.o.e();
            bcdVar.m = new nbd(bcdVar);
            bcdVar.m.K1();
            bcdVar.b.signalAll();
            bcdVar.a.unlock();
            ccd.a.execute(new apa(this, (byte) 21));
            ypa ypaVar = this.w;
            if (ypaVar != null) {
                if (this.G) {
                    wl5 wl5Var = this.F;
                    x1f.h(wl5Var);
                    boolean z = this.H;
                    try {
                        bdd bddVar = (bdd) ypaVar.k();
                        Integer num = ypaVar.I;
                        x1f.h(num);
                        int intValue = num.intValue();
                        Parcel c = bddVar.c();
                        ocd.c(c, wl5Var);
                        c.writeInt(intValue);
                        c.writeInt(z ? 1 : 0);
                        bddVar.d(c, 9);
                    } catch (RemoteException unused) {
                        Log.w("SignInClientImpl", "Remote service probably died when saveDefaultAccount is called");
                    }
                }
                h(false);
            }
            Iterator it = bcdVar.i.keySet().iterator();
            while (it.hasNext()) {
                s25 s25Var = (s25) bcdVar.f.get((wn) it.next());
                x1f.h(s25Var);
                s25Var.c();
            }
            Bundle bundle = this.r;
            if (true == bundle.isEmpty()) {
                bundle = null;
            }
            bcdVar.p.j1(bundle);
        } catch (Throwable th) {
            bcdVar.a.unlock();
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0013, code lost:
    
        if (r2.d.a(r3.b, null, null) != null) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(zt2 zt2Var, yn ynVar, boolean z) {
        ru5 ru5Var = ynVar.a;
        if (z && !zt2Var.b()) {
        }
        if (this.e == null || Integer.MAX_VALUE < this.f) {
            this.e = zt2Var;
            this.f = ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        this.a.i.put(ynVar.b, zt2Var);
    }

    public final void f() {
        this.y = false;
        bcd bcdVar = this.a;
        bcdVar.o.G = Collections.EMPTY_SET;
        Iterator it = this.s.iterator();
        while (it.hasNext()) {
            wn wnVar = (wn) it.next();
            HashMap hashMap = bcdVar.i;
            if (!hashMap.containsKey(wnVar)) {
                hashMap.put(wnVar, new zt2(17, null, null));
            }
        }
    }

    public final void g(zt2 zt2Var) {
        ArrayList arrayList = this.L;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((Future) arrayList.get(i)).cancel(true);
        }
        arrayList.clear();
        h(!zt2Var.b());
        bcd bcdVar = this.a;
        bcdVar.h();
        bcdVar.p.v(zt2Var);
    }

    public final void h(boolean z) {
        ypa ypaVar = this.w;
        if (ypaVar != null) {
            if (ypaVar.q() && z) {
                try {
                    bdd bddVar = (bdd) ypaVar.k();
                    Integer num = ypaVar.I;
                    x1f.h(num);
                    int intValue = num.intValue();
                    Parcel c = bddVar.c();
                    c.writeInt(intValue);
                    bddVar.d(c, 7);
                } catch (RemoteException unused) {
                    Log.w("SignInClientImpl", "Remote service probably died when clearAccountFromSessionStore is called");
                }
            }
            ypaVar.c();
            x1f.h(this.I);
            this.F = null;
        }
    }

    public final boolean i(int i) {
        if (this.h == i) {
            return true;
        }
        wbd wbdVar = this.a.o;
        wbdVar.getClass();
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        printWriter.append((CharSequence) "").append((CharSequence) "mContext=").println(wbdVar.f);
        printWriter.append((CharSequence) "").append((CharSequence) "mResuming=").print(wbdVar.r);
        printWriter.append((CharSequence) " mWorkQueue.size()=").print(wbdVar.n.size());
        printWriter.append((CharSequence) " mUnconsumedApiCalls.size()=").println(((Set) wbdVar.N.b).size());
        jcd jcdVar = wbdVar.d;
        if (jcdVar != null) {
            jcdVar.e("", null, printWriter, null);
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
        g(new zt2(8, null, null));
        return false;
    }

    public final boolean j() {
        bcd bcdVar = this.a;
        int i = this.n - 1;
        this.n = i;
        if (i > 0) {
            return false;
        }
        if (i >= 0) {
            zt2 zt2Var = this.e;
            if (zt2Var == null) {
                return true;
            }
            bcdVar.n = this.f;
            g(zt2Var);
            return false;
        }
        wbd wbdVar = bcdVar.o;
        wbdVar.getClass();
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        printWriter.append((CharSequence) "").append((CharSequence) "mContext=").println(wbdVar.f);
        printWriter.append((CharSequence) "").append((CharSequence) "mResuming=").print(wbdVar.r);
        printWriter.append((CharSequence) " mWorkQueue.size()=").print(wbdVar.n.size());
        printWriter.append((CharSequence) " mUnconsumedApiCalls.size()=").println(((Set) wbdVar.N.b).size());
        jcd jcdVar = wbdVar.d;
        if (jcdVar != null) {
            jcdVar.e("", null, printWriter, null);
        }
        Log.w("GACConnecting", stringWriter.toString());
        Log.wtf("GACConnecting", "GoogleApiClient received too many callbacks for the given step. Clients may be in an unexpected state; GoogleApiClient will now disconnect.", new Exception());
        g(new zt2(8, null, null));
        return false;
    }

    @Override // zbd
    public final boolean p1() {
        ArrayList arrayList = this.L;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((Future) arrayList.get(i)).cancel(true);
        }
        arrayList.clear();
        h(true);
        this.a.h();
        return true;
    }

    @Override // zbd
    public final void a() {
    }
}
