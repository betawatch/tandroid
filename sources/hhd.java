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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class hhd implements vfd {
    public final Context a;
    public final ifd b;
    public final Looper c;
    public final nfd d;
    public final nfd e;
    public final Map f;
    public final h55 j;
    public Bundle k;
    public final ReentrantLock o;
    public final Set i = Collections.newSetFromMap(new WeakHashMap());
    public bv2 l = null;
    public bv2 m = null;
    public boolean n = false;
    public byte p = 0;

    public hhd(Context context, ifd ifdVar, ReentrantLock reentrantLock, Looper looper, m55 m55Var, ot otVar, ot otVar2, rg4 rg4Var, ex5 ex5Var, h55 h55Var, ArrayList arrayList, ArrayList arrayList2, ot otVar3, ot otVar4) {
        this.a = context;
        this.b = ifdVar;
        this.o = reentrantLock;
        this.c = looper;
        this.j = h55Var;
        this.d = new nfd(context, ifdVar, reentrantLock, looper, m55Var, otVar2, null, otVar4, null, arrayList2, new n19(this, (byte) 26));
        this.e = new nfd(context, ifdVar, reentrantLock, looper, m55Var, otVar, rg4Var, otVar3, ex5Var, arrayList, new dk9((Object) this, (byte) 22));
        ot otVar5 = new ot(0);
        Iterator it = ((mt) otVar2.keySet()).iterator();
        while (it.hasNext()) {
            otVar5.put((xo) it.next(), this.d);
        }
        Iterator it2 = ((mt) otVar.keySet()).iterator();
        while (it2.hasNext()) {
            otVar5.put((xo) it2.next(), this.e);
        }
        this.f = DesugarCollections.unmodifiableMap(otVar5);
    }

    @Override // vfd
    public final void a() {
        this.p = (byte) 2;
        this.n = false;
        this.m = null;
        this.l = null;
        this.d.a();
        this.e.a();
    }

    @Override // vfd
    public final boolean b(shd shdVar) {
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
                    nfd nfdVar = this.e;
                    if (!(nfdVar.m instanceof zed)) {
                        this.i.add(shdVar);
                        if (this.p == 0) {
                            this.p = (byte) 1;
                        }
                        this.m = null;
                        nfdVar.a();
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

    @Override // vfd
    public final sh0 c(sh0 sh0Var) {
        nfd nfdVar = (nfd) this.f.get(sh0Var.o);
        o5f.i(nfdVar, "GoogleApiClient is not configured to use the API required for this call.");
        if (nfdVar != this.e) {
            nfd nfdVar2 = this.d;
            nfdVar2.getClass();
            sh0Var.l();
            return nfdVar2.m.c(sh0Var);
        }
        if (i()) {
            h55 h55Var = this.j;
            sh0Var.o(new Status(4, null, h55Var == null ? null : PendingIntent.getActivity(this.a, System.identityHashCode(this.b), h55Var.m(), xgd.a | TLObject.FLAG_27), null));
            return sh0Var;
        }
        nfd nfdVar3 = this.e;
        nfdVar3.getClass();
        sh0Var.l();
        return nfdVar3.m.c(sh0Var);
    }

    @Override // vfd
    public final void d() {
        this.m = null;
        this.l = null;
        this.p = (byte) 0;
        this.d.d();
        this.e.d();
        h();
    }

    @Override // vfd
    public final void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("authClient").println(":");
        this.e.e(str.concat("  "), fileDescriptor, printWriter, strArr);
        printWriter.append((CharSequence) str).append("anonClient").println(":");
        this.d.e(str.concat("  "), fileDescriptor, printWriter, strArr);
    }

    @Override // vfd
    public final void f() {
        ReentrantLock reentrantLock = this.o;
        reentrantLock.lock();
        try {
            reentrantLock.lock();
            boolean z = this.p == 2;
            reentrantLock.unlock();
            this.e.d();
            this.m = new bv2(4, null, null);
            if (z) {
                new eh9(this.c, (byte) 1).post(new fsa((Object) this, (byte) 25));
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
    @Override // vfd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g() {
        this.o.lock();
        try {
            boolean z = false;
            if (this.d.m instanceof zed) {
                if (!(this.e.m instanceof zed) && !i()) {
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
            ((shd) it.next()).i.release();
        }
        set.clear();
    }

    public final boolean i() {
        bv2 bv2Var = this.m;
        return bv2Var != null && bv2Var.b == 4;
    }

    public final void j() {
        bv2 bv2Var;
        bv2 bv2Var2;
        bv2 bv2Var3 = this.l;
        nfd nfdVar = this.d;
        if (bv2Var3 == null || !bv2Var3.c()) {
            bv2 bv2Var4 = this.l;
            nfd nfdVar2 = this.e;
            if (bv2Var4 != null && (bv2Var2 = this.m) != null && bv2Var2.c()) {
                nfdVar2.d();
                bv2 bv2Var5 = this.l;
                o5f.h(bv2Var5);
                k(bv2Var5);
                return;
            }
            bv2 bv2Var6 = this.l;
            if (bv2Var6 == null || (bv2Var = this.m) == null) {
                return;
            }
            if (nfdVar2.n < nfdVar.n) {
                bv2Var6 = bv2Var;
            }
            k(bv2Var6);
            return;
        }
        bv2 bv2Var7 = this.m;
        if ((bv2Var7 == null || !bv2Var7.c()) && !i()) {
            bv2 bv2Var8 = this.m;
            if (bv2Var8 != null) {
                if (this.p == 1) {
                    h();
                    return;
                } else {
                    k(bv2Var8);
                    nfdVar.d();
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
                ifd ifdVar = this.b;
                o5f.h(ifdVar);
                ifdVar.g1(this.k);
            }
        }
        h();
        this.p = (byte) 0;
    }

    public final void k(bv2 bv2Var) {
        byte b = this.p;
        if (b != 1) {
            if (b != 2) {
                Log.wtf("CompositeGAC", "Attempted to call failure callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new Exception());
                this.p = (byte) 0;
            }
            this.b.v(bv2Var);
        }
        h();
        this.p = (byte) 0;
    }
}
