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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ttd implements gsd {
    public final Context a;
    public final trd b;
    public final Looper c;
    public final yrd d;
    public final yrd e;
    public final Map f;
    public final oa5 j;
    public Bundle k;
    public final ReentrantLock o;
    public final Set i = Collections.newSetFromMap(new WeakHashMap());
    public sw2 l = null;
    public sw2 m = null;
    public boolean n = false;
    public byte p = 0;

    public ttd(Context context, trd trdVar, ReentrantLock reentrantLock, Looper looper, va5 va5Var, rt rtVar, rt rtVar2, wk4 wk4Var, g36 g36Var, oa5 oa5Var, ArrayList arrayList, ArrayList arrayList2, rt rtVar3, rt rtVar4) {
        this.a = context;
        this.b = trdVar;
        this.o = reentrantLock;
        this.c = looper;
        this.j = oa5Var;
        this.d = new yrd(context, trdVar, reentrantLock, looper, va5Var, rtVar2, null, rtVar4, null, arrayList2, new zzb((Object) this, (byte) 9));
        this.e = new yrd(context, trdVar, reentrantLock, looper, va5Var, rtVar, wk4Var, rtVar3, g36Var, arrayList, new d99((Object) this, (byte) 24));
        rt rtVar5 = new rt(0);
        Iterator it = ((pt) rtVar2.keySet()).iterator();
        while (it.hasNext()) {
            rtVar5.put((zo) it.next(), this.d);
        }
        Iterator it2 = ((pt) rtVar.keySet()).iterator();
        while (it2.hasNext()) {
            rtVar5.put((zo) it2.next(), this.e);
        }
        this.f = DesugarCollections.unmodifiableMap(rtVar5);
    }

    @Override // gsd
    public final void a() {
        this.p = (byte) 2;
        this.n = false;
        this.m = null;
        this.l = null;
        this.d.a();
        this.e.a();
    }

    @Override // gsd
    public final fi0 b(fi0 fi0Var) {
        yrd yrdVar = (yrd) this.f.get(fi0Var.o);
        mif.i(yrdVar, "GoogleApiClient is not configured to use the API required for this call.");
        if (yrdVar != this.e) {
            yrd yrdVar2 = this.d;
            yrdVar2.getClass();
            fi0Var.l();
            return yrdVar2.m.b(fi0Var);
        }
        if (i()) {
            oa5 oa5Var = this.j;
            fi0Var.o(new Status(4, null, oa5Var == null ? null : PendingIntent.getActivity(this.a, System.identityHashCode(this.b), oa5Var.m(), itd.a | TLObject.FLAG_27), null));
            return fi0Var;
        }
        yrd yrdVar3 = this.e;
        yrdVar3.getClass();
        fi0Var.l();
        return yrdVar3.m.b(fi0Var);
    }

    @Override // gsd
    public final boolean c(fud fudVar) {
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
                    yrd yrdVar = this.e;
                    if (!(yrdVar.m instanceof krd)) {
                        this.i.add(fudVar);
                        if (this.p == 0) {
                            this.p = (byte) 1;
                        }
                        this.m = null;
                        yrdVar.a();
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

    @Override // gsd
    public final void d() {
        this.m = null;
        this.l = null;
        this.p = (byte) 0;
        this.d.d();
        this.e.d();
        h();
    }

    @Override // gsd
    public final void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("authClient").println(":");
        this.e.e(str.concat("  "), fileDescriptor, printWriter, strArr);
        printWriter.append((CharSequence) str).append("anonClient").println(":");
        this.d.e(str.concat("  "), fileDescriptor, printWriter, strArr);
    }

    @Override // gsd
    public final void f() {
        ReentrantLock reentrantLock = this.o;
        reentrantLock.lock();
        try {
            reentrantLock.lock();
            boolean z = this.p == 2;
            reentrantLock.unlock();
            this.e.d();
            this.m = new sw2(4, null, null);
            if (z) {
                new yo9(this.c, (byte) 1).post(new x1b((Object) this, (byte) 25));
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
    @Override // gsd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g() {
        this.o.lock();
        try {
            boolean z = false;
            if (this.d.m instanceof krd) {
                if (!(this.e.m instanceof krd) && !i()) {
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
            ((fud) it.next()).i.release();
        }
        set.clear();
    }

    public final boolean i() {
        sw2 sw2Var = this.m;
        return sw2Var != null && sw2Var.b == 4;
    }

    public final void j() {
        sw2 sw2Var;
        sw2 sw2Var2;
        sw2 sw2Var3 = this.l;
        yrd yrdVar = this.d;
        if (sw2Var3 == null || !sw2Var3.c()) {
            sw2 sw2Var4 = this.l;
            yrd yrdVar2 = this.e;
            if (sw2Var4 != null && (sw2Var2 = this.m) != null && sw2Var2.c()) {
                yrdVar2.d();
                sw2 sw2Var5 = this.l;
                mif.h(sw2Var5);
                k(sw2Var5);
                return;
            }
            sw2 sw2Var6 = this.l;
            if (sw2Var6 == null || (sw2Var = this.m) == null) {
                return;
            }
            if (yrdVar2.n < yrdVar.n) {
                sw2Var6 = sw2Var;
            }
            k(sw2Var6);
            return;
        }
        sw2 sw2Var7 = this.m;
        if ((sw2Var7 == null || !sw2Var7.c()) && !i()) {
            sw2 sw2Var8 = this.m;
            if (sw2Var8 != null) {
                if (this.p == 1) {
                    h();
                    return;
                } else {
                    k(sw2Var8);
                    yrdVar.d();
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
                trd trdVar = this.b;
                mif.h(trdVar);
                trdVar.y(this.k);
            }
        }
        h();
        this.p = (byte) 0;
    }

    public final void k(sw2 sw2Var) {
        byte b = this.p;
        if (b != 1) {
            if (b != 2) {
                Log.wtf("CompositeGAC", "Attempted to call failure callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new Exception());
                this.p = (byte) 0;
            }
            this.b.e(sw2Var);
        }
        h();
        this.p = (byte) 0;
    }
}
