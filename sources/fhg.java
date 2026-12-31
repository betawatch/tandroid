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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class fhg implements tfg {
    public final Context a;
    public final gfg b;
    public final Looper c;
    public final lfg d;
    public final lfg e;
    public final Map f;
    public final w45 j;
    public Bundle k;
    public final ReentrantLock o;
    public final Set i = Collections.newSetFromMap(new WeakHashMap());
    public gt2 l = null;
    public gt2 m = null;
    public boolean n = false;
    public byte p = 0;

    public fhg(Context context, gfg gfgVar, ReentrantLock reentrantLock, Looper looper, b55 b55Var, cu cuVar, cu cuVar2, xf4 xf4Var, iv5 iv5Var, w45 w45Var, ArrayList arrayList, ArrayList arrayList2, cu cuVar3, cu cuVar4) {
        this.a = context;
        this.b = gfgVar;
        this.o = reentrantLock;
        this.c = looper;
        this.j = w45Var;
        this.d = new lfg(context, gfgVar, reentrantLock, looper, b55Var, cuVar2, null, cuVar4, null, arrayList2, new ina((Object) this, (byte) 15));
        this.e = new lfg(context, gfgVar, reentrantLock, looper, b55Var, cuVar, xf4Var, cuVar3, iv5Var, arrayList, new m59(this, (byte) 29));
        cu cuVar5 = new cu(0);
        Iterator it = ((au) cuVar2.keySet()).iterator();
        while (it.hasNext()) {
            cuVar5.put((mp) it.next(), this.d);
        }
        Iterator it2 = ((au) cuVar.keySet()).iterator();
        while (it2.hasNext()) {
            cuVar5.put((mp) it2.next(), this.e);
        }
        this.f = DesugarCollections.unmodifiableMap(cuVar5);
    }

    @Override // tfg
    public final boolean a(qhg qhgVar) {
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
                    lfg lfgVar = this.e;
                    if (!(lfgVar.m instanceof xeg)) {
                        this.i.add(qhgVar);
                        if (this.p == 0) {
                            this.p = (byte) 1;
                        }
                        this.m = null;
                        lfgVar.d();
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

    @Override // tfg
    public final void b() {
        this.m = null;
        this.l = null;
        this.p = (byte) 0;
        this.d.b();
        this.e.b();
        h();
    }

    @Override // tfg
    public final void c(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("authClient").println(":");
        this.e.c(str.concat("  "), fileDescriptor, printWriter, strArr);
        printWriter.append((CharSequence) str).append("anonClient").println(":");
        this.d.c(str.concat("  "), fileDescriptor, printWriter, strArr);
    }

    @Override // tfg
    public final void d() {
        this.p = (byte) 2;
        this.n = false;
        this.m = null;
        this.l = null;
        this.d.d();
        this.e.d();
    }

    @Override // tfg
    public final di0 e(di0 di0Var) {
        lfg lfgVar = (lfg) this.f.get(di0Var.o);
        z6i.i(lfgVar, "GoogleApiClient is not configured to use the API required for this call.");
        if (lfgVar != this.e) {
            lfg lfgVar2 = this.d;
            lfgVar2.getClass();
            di0Var.l();
            return lfgVar2.m.e(di0Var);
        }
        if (i()) {
            w45 w45Var = this.j;
            di0Var.o(new Status(4, null, w45Var == null ? null : PendingIntent.getActivity(this.a, System.identityHashCode(this.b), w45Var.m(), wgg.a | TLObject.FLAG_27), null));
            return di0Var;
        }
        lfg lfgVar3 = this.e;
        lfgVar3.getClass();
        di0Var.l();
        return lfgVar3.m.e(di0Var);
    }

    @Override // tfg
    public final void f() {
        ReentrantLock reentrantLock = this.o;
        reentrantLock.lock();
        try {
            reentrantLock.lock();
            byte b = 2;
            boolean z = this.p == 2;
            reentrantLock.unlock();
            this.e.b();
            this.m = new gt2(4, null, null);
            if (z) {
                new od9(this.c, (byte) 1).post(new cgg(this, b));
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
    @Override // tfg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g() {
        this.o.lock();
        try {
            boolean z = false;
            if (this.d.m instanceof xeg) {
                if (!(this.e.m instanceof xeg) && !i()) {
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
            ((qhg) it.next()).i.release();
        }
        set.clear();
    }

    public final boolean i() {
        gt2 gt2Var = this.m;
        return gt2Var != null && gt2Var.b == 4;
    }

    public final void j() {
        gt2 gt2Var;
        gt2 gt2Var2;
        gt2 gt2Var3 = this.l;
        lfg lfgVar = this.d;
        if (gt2Var3 == null || !gt2Var3.d()) {
            gt2 gt2Var4 = this.l;
            lfg lfgVar2 = this.e;
            if (gt2Var4 != null && (gt2Var2 = this.m) != null && gt2Var2.d()) {
                lfgVar2.b();
                gt2 gt2Var5 = this.l;
                z6i.h(gt2Var5);
                k(gt2Var5);
                return;
            }
            gt2 gt2Var6 = this.l;
            if (gt2Var6 == null || (gt2Var = this.m) == null) {
                return;
            }
            if (lfgVar2.n < lfgVar.n) {
                gt2Var6 = gt2Var;
            }
            k(gt2Var6);
            return;
        }
        gt2 gt2Var7 = this.m;
        if ((gt2Var7 == null || !gt2Var7.d()) && !i()) {
            gt2 gt2Var8 = this.m;
            if (gt2Var8 != null) {
                if (this.p == 1) {
                    h();
                    return;
                } else {
                    k(gt2Var8);
                    lfgVar.b();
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
                gfg gfgVar = this.b;
                z6i.h(gfgVar);
                gfgVar.p0(this.k);
            }
        }
        h();
        this.p = (byte) 0;
    }

    public final void k(gt2 gt2Var) {
        byte b = this.p;
        if (b != 1) {
            if (b != 2) {
                Log.wtf("CompositeGAC", "Attempted to call failure callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new Exception());
                this.p = (byte) 0;
            }
            this.b.j(gt2Var);
        }
        h();
        this.p = (byte) 0;
    }
}
