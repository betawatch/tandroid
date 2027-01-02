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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ahg implements pfg {
    public final Context a;
    public final cfg b;
    public final Looper c;
    public final hfg d;
    public final hfg e;
    public final Map f;
    public final a35 j;
    public Bundle k;
    public final ReentrantLock o;
    public final Set i = Collections.newSetFromMap(new WeakHashMap());
    public ks2 l = null;
    public ks2 m = null;
    public boolean n = false;
    public byte p = 0;

    public ahg(Context context, cfg cfgVar, ReentrantLock reentrantLock, Looper looper, f35 f35Var, cu cuVar, cu cuVar2, ee4 ee4Var, jt5 jt5Var, a35 a35Var, ArrayList arrayList, ArrayList arrayList2, cu cuVar3, cu cuVar4) {
        this.a = context;
        this.b = cfgVar;
        this.o = reentrantLock;
        this.c = looper;
        this.j = a35Var;
        this.d = new hfg(context, cfgVar, reentrantLock, looper, f35Var, cuVar2, null, cuVar4, null, arrayList2, new abb((Object) this, (byte) 11));
        this.e = new hfg(context, cfgVar, reentrantLock, looper, f35Var, cuVar, ee4Var, cuVar3, jt5Var, arrayList, new cla(this, (byte) 16));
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

    @Override // pfg
    public final void a() {
        this.p = (byte) 2;
        this.n = false;
        this.m = null;
        this.l = null;
        this.d.a();
        this.e.a();
    }

    @Override // pfg
    public final ci0 b(ci0 ci0Var) {
        hfg hfgVar = (hfg) this.f.get(ci0Var.o);
        c7i.i(hfgVar, "GoogleApiClient is not configured to use the API required for this call.");
        if (hfgVar != this.e) {
            hfg hfgVar2 = this.d;
            hfgVar2.getClass();
            ci0Var.l();
            return hfgVar2.m.b(ci0Var);
        }
        if (i()) {
            a35 a35Var = this.j;
            ci0Var.o(new Status(4, null, a35Var == null ? null : PendingIntent.getActivity(this.a, System.identityHashCode(this.b), a35Var.m(), rgg.a | TLObject.FLAG_27), null));
            return ci0Var;
        }
        hfg hfgVar3 = this.e;
        hfgVar3.getClass();
        ci0Var.l();
        return hfgVar3.m.b(ci0Var);
    }

    @Override // pfg
    public final boolean c(lhg lhgVar) {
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
                    hfg hfgVar = this.e;
                    if (!(hfgVar.m instanceof teg)) {
                        this.i.add(lhgVar);
                        if (this.p == 0) {
                            this.p = (byte) 1;
                        }
                        this.m = null;
                        hfgVar.a();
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

    @Override // pfg
    public final void d() {
        this.m = null;
        this.l = null;
        this.p = (byte) 0;
        this.d.d();
        this.e.d();
        h();
    }

    @Override // pfg
    public final void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("authClient").println(":");
        this.e.e(str.concat("  "), fileDescriptor, printWriter, strArr);
        printWriter.append((CharSequence) str).append("anonClient").println(":");
        this.d.e(str.concat("  "), fileDescriptor, printWriter, strArr);
    }

    @Override // pfg
    public final void f() {
        ReentrantLock reentrantLock = this.o;
        reentrantLock.lock();
        try {
            reentrantLock.lock();
            boolean z = this.p == 2;
            reentrantLock.unlock();
            this.e.d();
            this.m = new ks2(4, null, null);
            if (z) {
                new v99(this.c, (byte) 1).post(new g9g(this, (byte) 6));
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
    @Override // pfg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g() {
        this.o.lock();
        try {
            boolean z = false;
            if (this.d.m instanceof teg) {
                if (!(this.e.m instanceof teg) && !i()) {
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
            ((lhg) it.next()).i.release();
        }
        set.clear();
    }

    public final boolean i() {
        ks2 ks2Var = this.m;
        return ks2Var != null && ks2Var.b == 4;
    }

    public final void j() {
        ks2 ks2Var;
        ks2 ks2Var2;
        ks2 ks2Var3 = this.l;
        hfg hfgVar = this.d;
        if (ks2Var3 == null || !ks2Var3.d()) {
            ks2 ks2Var4 = this.l;
            hfg hfgVar2 = this.e;
            if (ks2Var4 != null && (ks2Var2 = this.m) != null && ks2Var2.d()) {
                hfgVar2.d();
                ks2 ks2Var5 = this.l;
                c7i.h(ks2Var5);
                k(ks2Var5);
                return;
            }
            ks2 ks2Var6 = this.l;
            if (ks2Var6 == null || (ks2Var = this.m) == null) {
                return;
            }
            if (hfgVar2.n < hfgVar.n) {
                ks2Var6 = ks2Var;
            }
            k(ks2Var6);
            return;
        }
        ks2 ks2Var7 = this.m;
        if ((ks2Var7 == null || !ks2Var7.d()) && !i()) {
            ks2 ks2Var8 = this.m;
            if (ks2Var8 != null) {
                if (this.p == 1) {
                    h();
                    return;
                } else {
                    k(ks2Var8);
                    hfgVar.d();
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
                cfg cfgVar = this.b;
                c7i.h(cfgVar);
                cfgVar.s(this.k);
            }
        }
        h();
        this.p = (byte) 0;
    }

    public final void k(ks2 ks2Var) {
        byte b = this.p;
        if (b != 1) {
            if (b != 2) {
                Log.wtf("CompositeGAC", "Attempted to call failure callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new Exception());
                this.p = (byte) 0;
            }
            this.b.k(ks2Var);
        }
        h();
        this.p = (byte) 0;
    }
}
