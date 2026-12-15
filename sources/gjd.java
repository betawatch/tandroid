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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class gjd implements thd {
    public final Context a;
    public final ghd b;
    public final Looper c;
    public final lhd d;
    public final lhd e;
    public final Map f;
    public final b65 j;
    public Bundle k;
    public final ReentrantLock o;
    public final Set i = Collections.newSetFromMap(new WeakHashMap());
    public mv2 l = null;
    public mv2 m = null;
    public boolean n = false;
    public byte p = 0;

    public gjd(Context context, ghd ghdVar, ReentrantLock reentrantLock, Looper looper, h65 h65Var, pt ptVar, pt ptVar2, hh4 hh4Var, dy5 dy5Var, b65 b65Var, ArrayList arrayList, ArrayList arrayList2, pt ptVar3, pt ptVar4) {
        this.a = context;
        this.b = ghdVar;
        this.o = reentrantLock;
        this.c = looper;
        this.j = b65Var;
        this.d = new lhd(context, ghdVar, reentrantLock, looper, h65Var, ptVar2, null, ptVar4, null, arrayList2, new ejd((Object) this, (byte) 0));
        this.e = new lhd(context, ghdVar, reentrantLock, looper, h65Var, ptVar, hh4Var, ptVar3, dy5Var, arrayList, new zid(this, (byte) 1));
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

    @Override // thd
    public final void a() {
        this.p = (byte) 2;
        this.n = false;
        this.m = null;
        this.l = null;
        this.d.a();
        this.e.a();
    }

    @Override // thd
    public final boolean b(rjd rjdVar) {
        ReentrantLock reentrantLock;
        this.o.lock();
        try {
            reentrantLock = this.o;
            reentrantLock.lock();
            try {
                boolean z = true;
                boolean z2 = this.p == 2;
                reentrantLock.unlock();
                if (z2 || f()) {
                    lhd lhdVar = this.e;
                    if (!(lhdVar.m instanceof xgd)) {
                        this.i.add(rjdVar);
                        if (this.p == 0) {
                            this.p = (byte) 1;
                        }
                        this.m = null;
                        lhdVar.a();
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

    @Override // thd
    public final void c() {
        this.m = null;
        this.l = null;
        this.p = (byte) 0;
        this.d.c();
        this.e.c();
        h();
    }

    @Override // thd
    public final void d(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("authClient").println(":");
        this.e.d(str.concat("  "), fileDescriptor, printWriter, strArr);
        printWriter.append((CharSequence) str).append("anonClient").println(":");
        this.d.d(str.concat("  "), fileDescriptor, printWriter, strArr);
    }

    @Override // thd
    public final void e() {
        ReentrantLock reentrantLock = this.o;
        reentrantLock.lock();
        try {
            reentrantLock.lock();
            boolean z = this.p == 2;
            reentrantLock.unlock();
            this.e.c();
            this.m = new mv2(4, null, null);
            if (z) {
                new di9(this.c, (byte) 1).post(new dua((Object) this, (byte) 25));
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
    @Override // thd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f() {
        this.o.lock();
        try {
            boolean z = false;
            if (this.d.m instanceof xgd) {
                if (!(this.e.m instanceof xgd) && !i()) {
                }
                z = true;
            }
            return z;
        } finally {
            this.o.unlock();
        }
    }

    @Override // thd
    public final th0 g(th0 th0Var) {
        lhd lhdVar = (lhd) this.f.get(th0Var.o);
        n7f.i(lhdVar, "GoogleApiClient is not configured to use the API required for this call.");
        if (lhdVar != this.e) {
            lhd lhdVar2 = this.d;
            lhdVar2.getClass();
            th0Var.l();
            return lhdVar2.m.g(th0Var);
        }
        if (i()) {
            b65 b65Var = this.j;
            th0Var.o(new Status(4, null, b65Var == null ? null : PendingIntent.getActivity(this.a, System.identityHashCode(this.b), b65Var.m(), vid.a | TLObject.FLAG_27), null));
            return th0Var;
        }
        lhd lhdVar3 = this.e;
        lhdVar3.getClass();
        th0Var.l();
        return lhdVar3.m.g(th0Var);
    }

    public final void h() {
        Set set = this.i;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((rjd) it.next()).i.release();
        }
        set.clear();
    }

    public final boolean i() {
        mv2 mv2Var = this.m;
        return mv2Var != null && mv2Var.b == 4;
    }

    public final void j() {
        mv2 mv2Var;
        mv2 mv2Var2;
        mv2 mv2Var3 = this.l;
        lhd lhdVar = this.d;
        if (mv2Var3 == null || !mv2Var3.c()) {
            mv2 mv2Var4 = this.l;
            lhd lhdVar2 = this.e;
            if (mv2Var4 != null && (mv2Var2 = this.m) != null && mv2Var2.c()) {
                lhdVar2.c();
                mv2 mv2Var5 = this.l;
                n7f.h(mv2Var5);
                k(mv2Var5);
                return;
            }
            mv2 mv2Var6 = this.l;
            if (mv2Var6 == null || (mv2Var = this.m) == null) {
                return;
            }
            if (lhdVar2.n < lhdVar.n) {
                mv2Var6 = mv2Var;
            }
            k(mv2Var6);
            return;
        }
        mv2 mv2Var7 = this.m;
        if ((mv2Var7 == null || !mv2Var7.c()) && !i()) {
            mv2 mv2Var8 = this.m;
            if (mv2Var8 != null) {
                if (this.p == 1) {
                    h();
                    return;
                } else {
                    k(mv2Var8);
                    lhdVar.c();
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
                ghd ghdVar = this.b;
                n7f.h(ghdVar);
                ghdVar.d(this.k);
            }
        }
        h();
        this.p = (byte) 0;
    }

    public final void k(mv2 mv2Var) {
        byte b = this.p;
        if (b != 1) {
            if (b != 2) {
                Log.wtf("CompositeGAC", "Attempted to call failure callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new Exception());
                this.p = (byte) 0;
            }
            this.b.a(mv2Var);
        }
        h();
        this.p = (byte) 0;
    }
}
