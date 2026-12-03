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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class sed implements hdd {
    public final Context a;
    public final ucd b;
    public final Looper c;
    public final zcd d;
    public final zcd e;
    public final Map f;
    public final m35 j;
    public Bundle k;
    public final ReentrantLock o;
    public final Set i = Collections.newSetFromMap(new WeakHashMap());
    public ru2 l = null;
    public ru2 m = null;
    public boolean n = false;
    public byte p = 0;

    public sed(Context context, ucd ucdVar, ReentrantLock reentrantLock, Looper looper, s35 s35Var, bt btVar, bt btVar2, yf4 yf4Var, lv5 lv5Var, m35 m35Var, ArrayList arrayList, ArrayList arrayList2, bt btVar3, bt btVar4) {
        this.a = context;
        this.b = ucdVar;
        this.o = reentrantLock;
        this.c = looper;
        this.j = m35Var;
        this.d = new zcd(context, ucdVar, reentrantLock, looper, s35Var, btVar2, null, btVar4, null, arrayList2, new u59(this, (byte) 23));
        this.e = new zcd(context, ucdVar, reentrantLock, looper, s35Var, btVar, yf4Var, btVar3, lv5Var, arrayList, new xc9((Object) this, (byte) 22));
        bt btVar5 = new bt(0);
        Iterator it = ((zs) btVar2.keySet()).iterator();
        while (it.hasNext()) {
            btVar5.put((ko) it.next(), this.d);
        }
        Iterator it2 = ((zs) btVar.keySet()).iterator();
        while (it2.hasNext()) {
            btVar5.put((ko) it2.next(), this.e);
        }
        this.f = DesugarCollections.unmodifiableMap(btVar5);
    }

    @Override // hdd
    public final void a() {
        this.p = (byte) 2;
        this.n = false;
        this.m = null;
        this.l = null;
        this.d.a();
        this.e.a();
    }

    @Override // hdd
    public final boolean b(efd efdVar) {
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
                    zcd zcdVar = this.e;
                    if (!(zcdVar.m instanceof lcd)) {
                        this.i.add(efdVar);
                        if (this.p == 0) {
                            this.p = (byte) 1;
                        }
                        this.m = null;
                        zcdVar.a();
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

    @Override // hdd
    public final hh0 c(hh0 hh0Var) {
        zcd zcdVar = (zcd) this.f.get(hh0Var.o);
        u2f.i(zcdVar, "GoogleApiClient is not configured to use the API required for this call.");
        if (zcdVar != this.e) {
            zcd zcdVar2 = this.d;
            zcdVar2.getClass();
            hh0Var.l();
            return zcdVar2.m.c(hh0Var);
        }
        if (i()) {
            m35 m35Var = this.j;
            hh0Var.o(new Status(4, null, m35Var == null ? null : PendingIntent.getActivity(this.a, System.identityHashCode(this.b), m35Var.m(), jed.a | TLObject.FLAG_27), null));
            return hh0Var;
        }
        zcd zcdVar3 = this.e;
        zcdVar3.getClass();
        hh0Var.l();
        return zcdVar3.m.c(hh0Var);
    }

    @Override // hdd
    public final void d() {
        this.m = null;
        this.l = null;
        this.p = (byte) 0;
        this.d.d();
        this.e.d();
        h();
    }

    @Override // hdd
    public final void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("authClient").println(":");
        this.e.e(str.concat("  "), fileDescriptor, printWriter, strArr);
        printWriter.append((CharSequence) str).append("anonClient").println(":");
        this.d.e(str.concat("  "), fileDescriptor, printWriter, strArr);
    }

    @Override // hdd
    public final void f() {
        ReentrantLock reentrantLock = this.o;
        reentrantLock.lock();
        try {
            reentrantLock.lock();
            boolean z = this.p == 2;
            reentrantLock.unlock();
            this.e.d();
            this.m = new ru2(4, null, null);
            if (z) {
                new ke9(this.c, (byte) 1).post(new opa((Object) this, (byte) 26));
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
    @Override // hdd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g() {
        this.o.lock();
        try {
            boolean z = false;
            if (this.d.m instanceof lcd) {
                if (!(this.e.m instanceof lcd) && !i()) {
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
            ((efd) it.next()).i.release();
        }
        set.clear();
    }

    public final boolean i() {
        ru2 ru2Var = this.m;
        return ru2Var != null && ru2Var.b == 4;
    }

    public final void j() {
        ru2 ru2Var;
        ru2 ru2Var2;
        ru2 ru2Var3 = this.l;
        zcd zcdVar = this.d;
        if (ru2Var3 == null || !ru2Var3.c()) {
            ru2 ru2Var4 = this.l;
            zcd zcdVar2 = this.e;
            if (ru2Var4 != null && (ru2Var2 = this.m) != null && ru2Var2.c()) {
                zcdVar2.d();
                ru2 ru2Var5 = this.l;
                u2f.h(ru2Var5);
                k(ru2Var5);
                return;
            }
            ru2 ru2Var6 = this.l;
            if (ru2Var6 == null || (ru2Var = this.m) == null) {
                return;
            }
            if (zcdVar2.n < zcdVar.n) {
                ru2Var6 = ru2Var;
            }
            k(ru2Var6);
            return;
        }
        ru2 ru2Var7 = this.m;
        if ((ru2Var7 == null || !ru2Var7.c()) && !i()) {
            ru2 ru2Var8 = this.m;
            if (ru2Var8 != null) {
                if (this.p == 1) {
                    h();
                    return;
                } else {
                    k(ru2Var8);
                    zcdVar.d();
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
                ucd ucdVar = this.b;
                u2f.h(ucdVar);
                ucdVar.g1(this.k);
            }
        }
        h();
        this.p = (byte) 0;
    }

    public final void k(ru2 ru2Var) {
        byte b = this.p;
        if (b != 1) {
            if (b != 2) {
                Log.wtf("CompositeGAC", "Attempted to call failure callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new Exception());
                this.p = (byte) 0;
            }
            this.b.f(ru2Var);
        }
        h();
        this.p = (byte) 0;
    }
}
