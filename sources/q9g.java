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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class q9g implements d8g {
    public final Context a;
    public final q7g b;
    public final Looper c;
    public final v7g d;
    public final v7g e;
    public final Map f;
    public final q75 j;
    public Bundle k;
    public final ReentrantLock o;
    public final Set i = Collections.newSetFromMap(new WeakHashMap());
    public wu2 l = null;
    public wu2 m = null;
    public boolean n = false;
    public byte p = 0;

    public q9g(Context context, q7g q7gVar, ReentrantLock reentrantLock, Looper looper, w75 w75Var, bu buVar, bu buVar2, bi4 bi4Var, sy5 sy5Var, q75 q75Var, ArrayList arrayList, ArrayList arrayList2, bu buVar3, bu buVar4) {
        this.a = context;
        this.b = q7gVar;
        this.o = reentrantLock;
        this.c = looper;
        this.j = q75Var;
        this.d = new v7g(context, q7gVar, reentrantLock, looper, w75Var, buVar2, null, buVar4, null, arrayList2, new q8b((Object) this, (byte) 13));
        this.e = new v7g(context, q7gVar, reentrantLock, looper, w75Var, buVar, bi4Var, buVar3, sy5Var, arrayList, new whe(this, (byte) 10));
        bu buVar5 = new bu(0);
        Iterator it = ((zt) buVar2.keySet()).iterator();
        while (it.hasNext()) {
            buVar5.put((kp) it.next(), this.d);
        }
        Iterator it2 = ((zt) buVar.keySet()).iterator();
        while (it2.hasNext()) {
            buVar5.put((kp) it2.next(), this.e);
        }
        this.f = DesugarCollections.unmodifiableMap(buVar5);
    }

    @Override // d8g
    public final boolean a(bag bagVar) {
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
                    v7g v7gVar = this.e;
                    if (!(v7gVar.m instanceof h7g)) {
                        this.i.add(bagVar);
                        if (this.p == 0) {
                            this.p = (byte) 1;
                        }
                        this.m = null;
                        v7gVar.d();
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

    @Override // d8g
    public final void b() {
        this.m = null;
        this.l = null;
        this.p = (byte) 0;
        this.d.b();
        this.e.b();
        h();
    }

    @Override // d8g
    public final void c(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("authClient").println(":");
        this.e.c(str.concat("  "), fileDescriptor, printWriter, strArr);
        printWriter.append((CharSequence) str).append("anonClient").println(":");
        this.d.c(str.concat("  "), fileDescriptor, printWriter, strArr);
    }

    @Override // d8g
    public final void d() {
        this.p = (byte) 2;
        this.n = false;
        this.m = null;
        this.l = null;
        this.d.d();
        this.e.d();
    }

    @Override // d8g
    public final ji0 e(ji0 ji0Var) {
        v7g v7gVar = (v7g) this.f.get(ji0Var.o);
        ryh.i(v7gVar, "GoogleApiClient is not configured to use the API required for this call.");
        if (v7gVar != this.e) {
            v7g v7gVar2 = this.d;
            v7gVar2.getClass();
            ji0Var.l();
            return v7gVar2.m.e(ji0Var);
        }
        if (i()) {
            q75 q75Var = this.j;
            ji0Var.o(new Status(4, null, q75Var == null ? null : PendingIntent.getActivity(this.a, System.identityHashCode(this.b), q75Var.m(), f9g.a | TLObject.FLAG_27), null));
            return ji0Var;
        }
        v7g v7gVar3 = this.e;
        v7gVar3.getClass();
        ji0Var.l();
        return v7gVar3.m.e(ji0Var);
    }

    @Override // d8g
    public final void f() {
        ReentrantLock reentrantLock = this.o;
        reentrantLock.lock();
        try {
            reentrantLock.lock();
            byte b = 0;
            boolean z = this.p == 2;
            reentrantLock.unlock();
            this.e.b();
            this.m = new wu2(4, null, null);
            if (z) {
                new yi9(this.c, (byte) 1).post(new o9g(this, b));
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
    @Override // d8g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g() {
        this.o.lock();
        try {
            boolean z = false;
            if (this.d.m instanceof h7g) {
                if (!(this.e.m instanceof h7g) && !i()) {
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
            ((bag) it.next()).i.release();
        }
        set.clear();
    }

    public final boolean i() {
        wu2 wu2Var = this.m;
        return wu2Var != null && wu2Var.b == 4;
    }

    public final void j() {
        wu2 wu2Var;
        wu2 wu2Var2;
        wu2 wu2Var3 = this.l;
        v7g v7gVar = this.d;
        if (wu2Var3 == null || !wu2Var3.d()) {
            wu2 wu2Var4 = this.l;
            v7g v7gVar2 = this.e;
            if (wu2Var4 != null && (wu2Var2 = this.m) != null && wu2Var2.d()) {
                v7gVar2.b();
                wu2 wu2Var5 = this.l;
                ryh.h(wu2Var5);
                k(wu2Var5);
                return;
            }
            wu2 wu2Var6 = this.l;
            if (wu2Var6 == null || (wu2Var = this.m) == null) {
                return;
            }
            if (v7gVar2.n < v7gVar.n) {
                wu2Var6 = wu2Var;
            }
            k(wu2Var6);
            return;
        }
        wu2 wu2Var7 = this.m;
        if ((wu2Var7 == null || !wu2Var7.d()) && !i()) {
            wu2 wu2Var8 = this.m;
            if (wu2Var8 != null) {
                if (this.p == 1) {
                    h();
                    return;
                } else {
                    k(wu2Var8);
                    v7gVar.b();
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
                q7g q7gVar = this.b;
                ryh.h(q7gVar);
                q7gVar.V(this.k);
            }
        }
        h();
        this.p = (byte) 0;
    }

    public final void k(wu2 wu2Var) {
        byte b = this.p;
        if (b != 1) {
            if (b != 2) {
                Log.wtf("CompositeGAC", "Attempted to call failure callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new Exception());
                this.p = (byte) 0;
            }
            this.b.h(wu2Var);
        }
        h();
        this.p = (byte) 0;
    }
}
