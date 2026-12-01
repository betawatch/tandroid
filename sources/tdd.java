// default package

import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import j$.util.DesugarCollections;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.locks.ReentrantLock;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class tdd implements icd {
    public final Context a;
    public final vbd b;
    public final Looper c;
    public final acd d;
    public final acd e;
    public final Map f;
    public final t25 j;
    public Bundle k;
    public final ReentrantLock o;
    public final Set i = Collections.newSetFromMap(new WeakHashMap());
    public zt2 l = null;
    public zt2 m = null;
    public boolean n = false;
    public byte p = 0;

    public tdd(Context context, vbd vbdVar, ReentrantLock reentrantLock, Looper looper, z25 z25Var, os osVar, os osVar2, ef4 ef4Var, su5 su5Var, t25 t25Var, ArrayList arrayList, ArrayList arrayList2, os osVar3, os osVar4) {
        this.a = context;
        this.b = vbdVar;
        this.o = reentrantLock;
        this.c = looper;
        this.j = t25Var;
        this.d = new acd(context, vbdVar, reentrantLock, looper, z25Var, osVar2, null, osVar4, null, arrayList2, new qu8(this, (byte) 26));
        this.e = new acd(context, vbdVar, reentrantLock, looper, z25Var, osVar, ef4Var, osVar3, su5Var, arrayList, new wm8((Object) this, (byte) 29));
        os osVar5 = new os(0);
        Iterator it = ((ms) osVar2.keySet()).iterator();
        while (it.hasNext()) {
            osVar5.put((wn) it.next(), this.d);
        }
        Iterator it2 = ((ms) osVar.keySet()).iterator();
        while (it2.hasNext()) {
            osVar5.put((wn) it2.next(), this.e);
        }
        this.f = DesugarCollections.unmodifiableMap(osVar5);
    }

    @Override // icd
    public final void a() {
        this.p = (byte) 2;
        this.n = false;
        this.m = null;
        this.l = null;
        this.d.a();
        this.e.a();
    }

    @Override // icd
    public final boolean b(eed eedVar) {
        ReentrantLock reentrantLock;
        this.o.lock();
        try {
            reentrantLock = this.o;
            reentrantLock.lock();
            try {
                boolean z = true;
                boolean z2 = this.p == 2;
                reentrantLock.unlock();
                if (z2 || g()) {
                    acd acdVar = this.e;
                    if (!(acdVar.m instanceof mbd)) {
                        this.i.add(eedVar);
                        if (this.p == 0) {
                            this.p = (byte) 1;
                        }
                        this.m = null;
                        acdVar.a();
                        return z;
                    }
                }
                z = false;
                return z;
            } finally {
                reentrantLock.unlock();
            }
        } finally {
            reentrantLock = this.o;
        }
    }

    @Override // icd
    public final ug0 c(ug0 ug0Var) {
        acd acdVar = (acd) this.f.get(ug0Var.o);
        w1f.i(acdVar, "GoogleApiClient is not configured to use the API required for this call.");
        if (acdVar != this.e) {
            acd acdVar2 = this.d;
            acdVar2.getClass();
            ug0Var.l();
            return acdVar2.m.c(ug0Var);
        }
        if (i()) {
            t25 t25Var = this.j;
            ug0Var.o(new Status(4, null, t25Var == null ? null : PendingIntent.getActivity(this.a, System.identityHashCode(this.b), t25Var.m(), kdd.a | TLObject.FLAG_27), null));
            return ug0Var;
        }
        acd acdVar3 = this.e;
        acdVar3.getClass();
        ug0Var.l();
        return acdVar3.m.c(ug0Var);
    }

    @Override // icd
    public final void d() {
        this.m = null;
        this.l = null;
        this.p = (byte) 0;
        this.d.d();
        this.e.d();
        h();
    }

    @Override // icd
    public final void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("authClient").println(":");
        this.e.e(str.concat("  "), fileDescriptor, printWriter, strArr);
        printWriter.append((CharSequence) str).append("anonClient").println(":");
        this.d.e(str.concat("  "), fileDescriptor, printWriter, strArr);
    }

    @Override // icd
    public final void f() {
        ReentrantLock reentrantLock = this.o;
        reentrantLock.lock();
        try {
            reentrantLock.lock();
            boolean z = this.p == 2;
            reentrantLock.unlock();
            this.e.d();
            this.m = new zt2(4, null, null);
            if (z) {
                new ud9(this.c, (byte) 1).post(new zoa((Object) this, (byte) 26));
            } else {
                h();
            }
        } catch (Throwable th) {
            throw th;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001f, code lost:
    
        if (r3.p == 1) goto L11;
     */
    @Override // icd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g() {
        this.o.lock();
        try {
            boolean z = false;
            if (this.d.m instanceof mbd) {
                if (!(this.e.m instanceof mbd) && !i()) {
                }
                z = true;
            }
            return z;
        } finally {
            this.o.unlock();
        }
    }

    public final void h() {
        Set set = this.i;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((eed) it.next()).i.release();
        }
        set.clear();
    }

    public final boolean i() {
        zt2 zt2Var = this.m;
        return zt2Var != null && zt2Var.b == 4;
    }

    public final void j() {
        zt2 zt2Var;
        zt2 zt2Var2;
        zt2 zt2Var3 = this.l;
        acd acdVar = this.d;
        if (zt2Var3 == null || !zt2Var3.c()) {
            zt2 zt2Var4 = this.l;
            acd acdVar2 = this.e;
            if (zt2Var4 != null && (zt2Var2 = this.m) != null && zt2Var2.c()) {
                acdVar2.d();
                zt2 zt2Var5 = this.l;
                w1f.h(zt2Var5);
                k(zt2Var5);
                return;
            }
            zt2 zt2Var6 = this.l;
            if (zt2Var6 == null || (zt2Var = this.m) == null) {
                return;
            }
            if (acdVar2.n < acdVar.n) {
                zt2Var6 = zt2Var;
            }
            k(zt2Var6);
            return;
        }
        zt2 zt2Var7 = this.m;
        if ((zt2Var7 == null || !zt2Var7.c()) && !i()) {
            zt2 zt2Var8 = this.m;
            if (zt2Var8 != null) {
                if (this.p == 1) {
                    h();
                    return;
                } else {
                    k(zt2Var8);
                    acdVar.d();
                    return;
                }
            }
            return;
        }
        byte b = this.p;
        if (b != 1) {
            if (b != 2) {
                Log.wtf("CompositeGAC", "Attempted to call success callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new AssertionError());
                this.p = (byte) 0;
            } else {
                vbd vbdVar = this.b;
                w1f.h(vbdVar);
                vbdVar.j1(this.k);
            }
        }
        h();
        this.p = (byte) 0;
    }

    public final void k(zt2 zt2Var) {
        byte b = this.p;
        if (b != 1) {
            if (b != 2) {
                Log.wtf("CompositeGAC", "Attempted to call failure callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new Exception());
                this.p = (byte) 0;
            }
            this.b.v(zt2Var);
        }
        h();
        this.p = (byte) 0;
    }
}
