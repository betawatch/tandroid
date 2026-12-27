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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class mff implements zdf {
    public final Context a;
    public final mdf b;
    public final Looper c;
    public final rdf d;
    public final rdf e;
    public final Map f;
    public final sb5 j;
    public Bundle k;
    public final ReentrantLock o;
    public final Set i = Collections.newSetFromMap(new WeakHashMap());
    public nx2 l = null;
    public nx2 m = null;
    public boolean n = false;
    public byte p = 0;

    public mff(Context context, mdf mdfVar, ReentrantLock reentrantLock, Looper looper, xb5 xb5Var, pu puVar, pu puVar2, tl4 tl4Var, f46 f46Var, sb5 sb5Var, ArrayList arrayList, ArrayList arrayList2, pu puVar3, pu puVar4) {
        this.a = context;
        this.b = mdfVar;
        this.o = reentrantLock;
        this.c = looper;
        this.j = sb5Var;
        this.d = new rdf(context, mdfVar, reentrantLock, looper, xb5Var, puVar2, null, puVar4, null, arrayList2, new tee((Object) this, (byte) 5));
        this.e = new rdf(context, mdfVar, reentrantLock, looper, xb5Var, puVar, tl4Var, puVar3, f46Var, arrayList, new qs8((Object) this, (byte) 29));
        pu puVar5 = new pu(0);
        Iterator it = ((nu) puVar2.keySet()).iterator();
        while (it.hasNext()) {
            puVar5.put((xp) it.next(), this.d);
        }
        Iterator it2 = ((nu) puVar.keySet()).iterator();
        while (it2.hasNext()) {
            puVar5.put((xp) it2.next(), this.e);
        }
        this.f = DesugarCollections.unmodifiableMap(puVar5);
    }

    @Override // zdf
    public final void a() {
        this.p = (byte) 2;
        this.n = false;
        this.m = null;
        this.l = null;
        this.d.a();
        this.e.a();
    }

    @Override // zdf
    public final cj0 b(cj0 cj0Var) {
        rdf rdfVar = (rdf) this.f.get(cj0Var.o);
        g4h.i(rdfVar, "GoogleApiClient is not configured to use the API required for this call.");
        if (rdfVar != this.e) {
            rdf rdfVar2 = this.d;
            rdfVar2.getClass();
            cj0Var.l();
            return rdfVar2.m.b(cj0Var);
        }
        if (i()) {
            sb5 sb5Var = this.j;
            cj0Var.o(new Status(4, null, sb5Var == null ? null : PendingIntent.getActivity(this.a, System.identityHashCode(this.b), sb5Var.m(), bff.a | TLObject.FLAG_27), null));
            return cj0Var;
        }
        rdf rdfVar3 = this.e;
        rdfVar3.getClass();
        cj0Var.l();
        return rdfVar3.m.b(cj0Var);
    }

    @Override // zdf
    public final boolean c(zff zffVar) {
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
                    rdf rdfVar = this.e;
                    if (!(rdfVar.m instanceof ddf)) {
                        this.i.add(zffVar);
                        if (this.p == 0) {
                            this.p = (byte) 1;
                        }
                        this.m = null;
                        rdfVar.a();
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

    @Override // zdf
    public final void d() {
        this.m = null;
        this.l = null;
        this.p = (byte) 0;
        this.d.d();
        this.e.d();
        h();
    }

    @Override // zdf
    public final void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("authClient").println(":");
        this.e.e(str.concat("  "), fileDescriptor, printWriter, strArr);
        printWriter.append((CharSequence) str).append("anonClient").println(":");
        this.d.e(str.concat("  "), fileDescriptor, printWriter, strArr);
    }

    @Override // zdf
    public final void f() {
        ReentrantLock reentrantLock = this.o;
        reentrantLock.lock();
        try {
            reentrantLock.lock();
            boolean z = this.p == 2;
            reentrantLock.unlock();
            this.e.d();
            this.m = new nx2(4, null, null);
            if (z) {
                new lq9(this.c, (byte) 1).post(new d3b((Object) this, (byte) 26));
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
    @Override // zdf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g() {
        this.o.lock();
        try {
            boolean z = false;
            if (this.d.m instanceof ddf) {
                if (!(this.e.m instanceof ddf) && !i()) {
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
            ((zff) it.next()).i.release();
        }
        set.clear();
    }

    public final boolean i() {
        nx2 nx2Var = this.m;
        return nx2Var != null && nx2Var.b == 4;
    }

    public final void j() {
        nx2 nx2Var;
        nx2 nx2Var2;
        nx2 nx2Var3 = this.l;
        rdf rdfVar = this.d;
        if (nx2Var3 == null || !nx2Var3.d()) {
            nx2 nx2Var4 = this.l;
            rdf rdfVar2 = this.e;
            if (nx2Var4 != null && (nx2Var2 = this.m) != null && nx2Var2.d()) {
                rdfVar2.d();
                nx2 nx2Var5 = this.l;
                g4h.h(nx2Var5);
                k(nx2Var5);
                return;
            }
            nx2 nx2Var6 = this.l;
            if (nx2Var6 == null || (nx2Var = this.m) == null) {
                return;
            }
            if (rdfVar2.n < rdfVar.n) {
                nx2Var6 = nx2Var;
            }
            k(nx2Var6);
            return;
        }
        nx2 nx2Var7 = this.m;
        if ((nx2Var7 == null || !nx2Var7.d()) && !i()) {
            nx2 nx2Var8 = this.m;
            if (nx2Var8 != null) {
                if (this.p == 1) {
                    h();
                    return;
                } else {
                    k(nx2Var8);
                    rdfVar.d();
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
                mdf mdfVar = this.b;
                g4h.h(mdfVar);
                mdfVar.M(this.k);
            }
        }
        h();
        this.p = (byte) 0;
    }

    public final void k(nx2 nx2Var) {
        byte b = this.p;
        if (b != 1) {
            if (b != 2) {
                Log.wtf("CompositeGAC", "Attempted to call failure callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new Exception());
                this.p = (byte) 0;
            }
            this.b.e(nx2Var);
        }
        h();
        this.p = (byte) 0;
    }
}
