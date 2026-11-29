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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class kbd implements z9d {
    public final Context a;
    public final m9d b;
    public final Looper c;
    public final r9d d;
    public final r9d e;
    public final Map f;
    public final w15 j;
    public Bundle k;
    public final ReentrantLock o;
    public final Set i = Collections.newSetFromMap(new WeakHashMap());
    public cu2 l = null;
    public cu2 m = null;
    public boolean n = false;
    public byte p = 0;

    public kbd(Context context, m9d m9dVar, ReentrantLock reentrantLock, Looper looper, b25 b25Var, qt qtVar, qt qtVar2, q0c q0cVar, mt5 mt5Var, w15 w15Var, ArrayList arrayList, ArrayList arrayList2, qt qtVar3, qt qtVar4) {
        this.a = context;
        this.b = m9dVar;
        this.o = reentrantLock;
        this.c = looper;
        this.j = w15Var;
        this.d = new r9d(context, m9dVar, reentrantLock, looper, b25Var, qtVar2, null, qtVar4, null, arrayList2, new e29(this, (byte) 24));
        this.e = new r9d(context, m9dVar, reentrantLock, looper, b25Var, qtVar, q0cVar, qtVar3, mt5Var, arrayList, new et8((Object) this, (byte) 27));
        qt qtVar5 = new qt(0);
        Iterator it = ((ot) qtVar2.keySet()).iterator();
        while (it.hasNext()) {
            qtVar5.put((yo) it.next(), this.d);
        }
        Iterator it2 = ((ot) qtVar.keySet()).iterator();
        while (it2.hasNext()) {
            qtVar5.put((yo) it2.next(), this.e);
        }
        this.f = DesugarCollections.unmodifiableMap(qtVar5);
    }

    @Override // z9d
    public final void a() {
        this.p = (byte) 2;
        this.n = false;
        this.m = null;
        this.l = null;
        this.d.a();
        this.e.a();
    }

    @Override // z9d
    public final boolean b(wbd wbdVar) {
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
                    r9d r9dVar = this.e;
                    if (!(r9dVar.m instanceof d9d)) {
                        this.i.add(wbdVar);
                        if (this.p == 0) {
                            this.p = (byte) 1;
                        }
                        this.m = null;
                        r9dVar.a();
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

    @Override // z9d
    public final kh0 c(kh0 kh0Var) {
        r9d r9dVar = (r9d) this.f.get(kh0Var.o);
        hze.i(r9dVar, "GoogleApiClient is not configured to use the API required for this call.");
        if (r9dVar != this.e) {
            r9d r9dVar2 = this.d;
            r9dVar2.getClass();
            kh0Var.l();
            return r9dVar2.m.c(kh0Var);
        }
        if (i()) {
            w15 w15Var = this.j;
            kh0Var.o(new Status(4, null, w15Var == null ? null : PendingIntent.getActivity(this.a, System.identityHashCode(this.b), w15Var.m(), bbd.a | TLObject.FLAG_27), null));
            return kh0Var;
        }
        r9d r9dVar3 = this.e;
        r9dVar3.getClass();
        kh0Var.l();
        return r9dVar3.m.c(kh0Var);
    }

    @Override // z9d
    public final void d() {
        this.m = null;
        this.l = null;
        this.p = (byte) 0;
        this.d.d();
        this.e.d();
        h();
    }

    @Override // z9d
    public final void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("authClient").println(":");
        this.e.e(str.concat("  "), fileDescriptor, printWriter, strArr);
        printWriter.append((CharSequence) str).append("anonClient").println(":");
        this.d.e(str.concat("  "), fileDescriptor, printWriter, strArr);
    }

    @Override // z9d
    public final void f() {
        ReentrantLock reentrantLock = this.o;
        reentrantLock.lock();
        try {
            reentrantLock.lock();
            boolean z = this.p == 2;
            reentrantLock.unlock();
            this.e.d();
            this.m = new cu2(4, null, null);
            if (z) {
                new tb9(this.c, (byte) 1).post(new mpa((Object) this, (byte) 24));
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
    @Override // z9d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g() {
        this.o.lock();
        try {
            boolean z = false;
            if (this.d.m instanceof d9d) {
                if (!(this.e.m instanceof d9d) && !i()) {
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
            ((wbd) it.next()).i.release();
        }
        set.clear();
    }

    public final boolean i() {
        cu2 cu2Var = this.m;
        return cu2Var != null && cu2Var.b == 4;
    }

    public final void j() {
        cu2 cu2Var;
        cu2 cu2Var2;
        cu2 cu2Var3 = this.l;
        r9d r9dVar = this.d;
        if (cu2Var3 == null || !cu2Var3.c()) {
            cu2 cu2Var4 = this.l;
            r9d r9dVar2 = this.e;
            if (cu2Var4 != null && (cu2Var2 = this.m) != null && cu2Var2.c()) {
                r9dVar2.d();
                cu2 cu2Var5 = this.l;
                hze.h(cu2Var5);
                k(cu2Var5);
                return;
            }
            cu2 cu2Var6 = this.l;
            if (cu2Var6 == null || (cu2Var = this.m) == null) {
                return;
            }
            if (r9dVar2.n < r9dVar.n) {
                cu2Var6 = cu2Var;
            }
            k(cu2Var6);
            return;
        }
        cu2 cu2Var7 = this.m;
        if ((cu2Var7 == null || !cu2Var7.c()) && !i()) {
            cu2 cu2Var8 = this.m;
            if (cu2Var8 != null) {
                if (this.p == 1) {
                    h();
                    return;
                } else {
                    k(cu2Var8);
                    r9dVar.d();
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
                m9d m9dVar = this.b;
                hze.h(m9dVar);
                m9dVar.g1(this.k);
            }
        }
        h();
        this.p = (byte) 0;
    }

    public final void k(cu2 cu2Var) {
        byte b = this.p;
        if (b != 1) {
            if (b != 2) {
                Log.wtf("CompositeGAC", "Attempted to call failure callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new Exception());
                this.p = (byte) 0;
            }
            this.b.v(cu2Var);
        }
        h();
        this.p = (byte) 0;
    }
}
