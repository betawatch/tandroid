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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class omd implements dld {
    public final Context a;
    public final qkd b;
    public final Looper c;
    public final vkd d;
    public final vkd e;
    public final Map f;
    public final k65 j;
    public Bundle k;
    public final ReentrantLock o;
    public final Set i = Collections.newSetFromMap(new WeakHashMap());
    public kv2 l = null;
    public kv2 m = null;
    public boolean n = false;
    public byte p = 0;

    public omd(Context context, qkd qkdVar, ReentrantLock reentrantLock, Looper looper, p65 p65Var, pt ptVar, pt ptVar2, eh4 eh4Var, oy5 oy5Var, k65 k65Var, ArrayList arrayList, ArrayList arrayList2, pt ptVar3, pt ptVar4) {
        this.a = context;
        this.b = qkdVar;
        this.o = reentrantLock;
        this.c = looper;
        this.j = k65Var;
        byte b = 3;
        this.d = new vkd(context, qkdVar, reentrantLock, looper, p65Var, ptVar2, null, ptVar4, null, arrayList2, new rdd(this, b));
        this.e = new vkd(context, qkdVar, reentrantLock, looper, p65Var, ptVar, eh4Var, ptVar3, oy5Var, arrayList, new dgd(this, b));
        pt ptVar5 = new pt(0);
        Iterator it = ((nt) ptVar2.keySet()).iterator();
        while (it.hasNext()) {
            ptVar5.put((yo) it.next(), this.d);
        }
        Iterator it2 = ((nt) ptVar.keySet()).iterator();
        while (it2.hasNext()) {
            ptVar5.put((yo) it2.next(), this.e);
        }
        this.f = DesugarCollections.unmodifiableMap(ptVar5);
    }

    @Override // dld
    public final void a() {
        this.p = (byte) 2;
        this.n = false;
        this.m = null;
        this.l = null;
        this.d.a();
        this.e.a();
    }

    @Override // dld
    public final th0 b(th0 th0Var) {
        vkd vkdVar = (vkd) this.f.get(th0Var.o);
        saf.i(vkdVar, "GoogleApiClient is not configured to use the API required for this call.");
        if (vkdVar != this.e) {
            vkd vkdVar2 = this.d;
            vkdVar2.getClass();
            th0Var.l();
            return vkdVar2.m.b(th0Var);
        }
        if (i()) {
            k65 k65Var = this.j;
            th0Var.o(new Status(4, null, k65Var == null ? null : PendingIntent.getActivity(this.a, System.identityHashCode(this.b), k65Var.m(), fmd.a | TLObject.FLAG_27), null));
            return th0Var;
        }
        vkd vkdVar3 = this.e;
        vkdVar3.getClass();
        th0Var.l();
        return vkdVar3.m.b(th0Var);
    }

    @Override // dld
    public final boolean c(zmd zmdVar) {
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
                    vkd vkdVar = this.e;
                    if (!(vkdVar.m instanceof hkd)) {
                        this.i.add(zmdVar);
                        if (this.p == 0) {
                            this.p = (byte) 1;
                        }
                        this.m = null;
                        vkdVar.a();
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

    @Override // dld
    public final void d() {
        this.m = null;
        this.l = null;
        this.p = (byte) 0;
        this.d.d();
        this.e.d();
        h();
    }

    @Override // dld
    public final void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("authClient").println(":");
        this.e.e(str.concat("  "), fileDescriptor, printWriter, strArr);
        printWriter.append((CharSequence) str).append("anonClient").println(":");
        this.d.e(str.concat("  "), fileDescriptor, printWriter, strArr);
    }

    @Override // dld
    public final void f() {
        ReentrantLock reentrantLock = this.o;
        reentrantLock.lock();
        try {
            reentrantLock.lock();
            boolean z = this.p == 2;
            reentrantLock.unlock();
            this.e.d();
            this.m = new kv2(4, null, null);
            if (z) {
                new yj9(this.c, (byte) 1).post(new uva((Object) this, (byte) 26));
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
    @Override // dld
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g() {
        this.o.lock();
        try {
            boolean z = false;
            if (this.d.m instanceof hkd) {
                if (!(this.e.m instanceof hkd) && !i()) {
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
            ((zmd) it.next()).i.release();
        }
        set.clear();
    }

    public final boolean i() {
        kv2 kv2Var = this.m;
        return kv2Var != null && kv2Var.b == 4;
    }

    public final void j() {
        kv2 kv2Var;
        kv2 kv2Var2;
        kv2 kv2Var3 = this.l;
        vkd vkdVar = this.d;
        if (kv2Var3 == null || !kv2Var3.d()) {
            kv2 kv2Var4 = this.l;
            vkd vkdVar2 = this.e;
            if (kv2Var4 != null && (kv2Var2 = this.m) != null && kv2Var2.d()) {
                vkdVar2.d();
                kv2 kv2Var5 = this.l;
                saf.h(kv2Var5);
                k(kv2Var5);
                return;
            }
            kv2 kv2Var6 = this.l;
            if (kv2Var6 == null || (kv2Var = this.m) == null) {
                return;
            }
            if (vkdVar2.n < vkdVar.n) {
                kv2Var6 = kv2Var;
            }
            k(kv2Var6);
            return;
        }
        kv2 kv2Var7 = this.m;
        if ((kv2Var7 == null || !kv2Var7.d()) && !i()) {
            kv2 kv2Var8 = this.m;
            if (kv2Var8 != null) {
                if (this.p == 1) {
                    h();
                    return;
                } else {
                    k(kv2Var8);
                    vkdVar.d();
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
                qkd qkdVar = this.b;
                saf.h(qkdVar);
                qkdVar.o(this.k);
            }
        }
        h();
        this.p = (byte) 0;
    }

    public final void k(kv2 kv2Var) {
        byte b = this.p;
        if (b != 1) {
            if (b != 2) {
                Log.wtf("CompositeGAC", "Attempted to call failure callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new Exception());
                this.p = (byte) 0;
            }
            this.b.c(kv2Var);
        }
        h();
        this.p = (byte) 0;
    }
}
