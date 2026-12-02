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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class udd implements jcd {
    public final Context a;
    public final wbd b;
    public final Looper c;
    public final bcd d;
    public final bcd e;
    public final Map f;
    public final s25 j;
    public Bundle k;
    public final ReentrantLock o;
    public final Set i = Collections.newSetFromMap(new WeakHashMap());
    public zt2 l = null;
    public zt2 m = null;
    public boolean n = false;
    public byte p = 0;

    public udd(Context context, wbd wbdVar, ReentrantLock reentrantLock, Looper looper, y25 y25Var, os osVar, os osVar2, df4 df4Var, ru5 ru5Var, s25 s25Var, ArrayList arrayList, ArrayList arrayList2, os osVar3, os osVar4) {
        this.a = context;
        this.b = wbdVar;
        this.o = reentrantLock;
        this.c = looper;
        this.j = s25Var;
        this.d = new bcd(context, wbdVar, reentrantLock, looper, y25Var, osVar2, null, osVar4, null, arrayList2, new ru8(this, (byte) 26));
        this.e = new bcd(context, wbdVar, reentrantLock, looper, y25Var, osVar, df4Var, osVar3, ru5Var, arrayList, new xm8((Object) this, (byte) 29));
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

    @Override // jcd
    public final void a() {
        this.p = (byte) 2;
        this.n = false;
        this.m = null;
        this.l = null;
        this.d.a();
        this.e.a();
    }

    @Override // jcd
    public final boolean b(fed fedVar) {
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
                    bcd bcdVar = this.e;
                    if (!(bcdVar.m instanceof nbd)) {
                        this.i.add(fedVar);
                        if (this.p == 0) {
                            this.p = (byte) 1;
                        }
                        this.m = null;
                        bcdVar.a();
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

    @Override // jcd
    public final ug0 c(ug0 ug0Var) {
        bcd bcdVar = (bcd) this.f.get(ug0Var.o);
        x1f.i(bcdVar, "GoogleApiClient is not configured to use the API required for this call.");
        if (bcdVar != this.e) {
            bcd bcdVar2 = this.d;
            bcdVar2.getClass();
            ug0Var.l();
            return bcdVar2.m.c(ug0Var);
        }
        if (i()) {
            s25 s25Var = this.j;
            ug0Var.o(new Status(4, null, s25Var == null ? null : PendingIntent.getActivity(this.a, System.identityHashCode(this.b), s25Var.m(), ldd.a | TLObject.FLAG_27), null));
            return ug0Var;
        }
        bcd bcdVar3 = this.e;
        bcdVar3.getClass();
        ug0Var.l();
        return bcdVar3.m.c(ug0Var);
    }

    @Override // jcd
    public final void d() {
        this.m = null;
        this.l = null;
        this.p = (byte) 0;
        this.d.d();
        this.e.d();
        h();
    }

    @Override // jcd
    public final void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("authClient").println(":");
        this.e.e(str.concat("  "), fileDescriptor, printWriter, strArr);
        printWriter.append((CharSequence) str).append("anonClient").println(":");
        this.d.e(str.concat("  "), fileDescriptor, printWriter, strArr);
    }

    @Override // jcd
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
                new vd9(this.c, (byte) 1).post(new apa((Object) this, (byte) 26));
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
    @Override // jcd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g() {
        this.o.lock();
        try {
            boolean z = false;
            if (this.d.m instanceof nbd) {
                if (!(this.e.m instanceof nbd) && !i()) {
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
            ((fed) it.next()).i.release();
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
        bcd bcdVar = this.d;
        if (zt2Var3 == null || !zt2Var3.c()) {
            zt2 zt2Var4 = this.l;
            bcd bcdVar2 = this.e;
            if (zt2Var4 != null && (zt2Var2 = this.m) != null && zt2Var2.c()) {
                bcdVar2.d();
                zt2 zt2Var5 = this.l;
                x1f.h(zt2Var5);
                k(zt2Var5);
                return;
            }
            zt2 zt2Var6 = this.l;
            if (zt2Var6 == null || (zt2Var = this.m) == null) {
                return;
            }
            if (bcdVar2.n < bcdVar.n) {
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
                    bcdVar.d();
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
                wbd wbdVar = this.b;
                x1f.h(wbdVar);
                wbdVar.j1(this.k);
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
