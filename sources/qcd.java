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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class qcd implements fbd {
    public final Context a;
    public final sad b;
    public final Looper c;
    public final xad d;
    public final xad e;
    public final Map f;
    public final v15 j;
    public Bundle k;
    public final ReentrantLock o;
    public final Set i = Collections.newSetFromMap(new WeakHashMap());
    public gt2 l = null;
    public gt2 m = null;
    public boolean n = false;
    public byte p = 0;

    public qcd(Context context, sad sadVar, ReentrantLock reentrantLock, Looper looper, a25 a25Var, ps psVar, ps psVar2, ie4 ie4Var, ut5 ut5Var, v15 v15Var, ArrayList arrayList, ArrayList arrayList2, ps psVar3, ps psVar4) {
        this.a = context;
        this.b = sadVar;
        this.o = reentrantLock;
        this.c = looper;
        this.j = v15Var;
        this.d = new xad(context, sadVar, reentrantLock, looper, a25Var, psVar2, null, psVar4, null, arrayList2, new d39(this, (byte) 24));
        this.e = new xad(context, sadVar, reentrantLock, looper, a25Var, psVar, ie4Var, psVar3, ut5Var, arrayList, new du8((Object) this, (byte) 27));
        ps psVar5 = new ps(0);
        Iterator it = ((ns) psVar2.keySet()).iterator();
        while (it.hasNext()) {
            psVar5.put((xn) it.next(), this.d);
        }
        Iterator it2 = ((ns) psVar.keySet()).iterator();
        while (it2.hasNext()) {
            psVar5.put((xn) it2.next(), this.e);
        }
        this.f = DesugarCollections.unmodifiableMap(psVar5);
    }

    @Override // fbd
    public final void a() {
        this.p = (byte) 2;
        this.n = false;
        this.m = null;
        this.l = null;
        this.d.a();
        this.e.a();
    }

    @Override // fbd
    public final boolean b(cdd cddVar) {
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
                    xad xadVar = this.e;
                    if (!(xadVar.m instanceof jad)) {
                        this.i.add(cddVar);
                        if (this.p == 0) {
                            this.p = (byte) 1;
                        }
                        this.m = null;
                        xadVar.a();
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

    @Override // fbd
    public final jg0 c(jg0 jg0Var) {
        xad xadVar = (xad) this.f.get(jg0Var.o);
        r0f.i(xadVar, "GoogleApiClient is not configured to use the API required for this call.");
        if (xadVar != this.e) {
            xad xadVar2 = this.d;
            xadVar2.getClass();
            jg0Var.l();
            return xadVar2.m.c(jg0Var);
        }
        if (i()) {
            v15 v15Var = this.j;
            jg0Var.o(new Status(4, null, v15Var == null ? null : PendingIntent.getActivity(this.a, System.identityHashCode(this.b), v15Var.m(), hcd.a | TLObject.FLAG_27), null));
            return jg0Var;
        }
        xad xadVar3 = this.e;
        xadVar3.getClass();
        jg0Var.l();
        return xadVar3.m.c(jg0Var);
    }

    @Override // fbd
    public final void d() {
        this.m = null;
        this.l = null;
        this.p = (byte) 0;
        this.d.d();
        this.e.d();
        h();
    }

    @Override // fbd
    public final void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("authClient").println(":");
        this.e.e(str.concat("  "), fileDescriptor, printWriter, strArr);
        printWriter.append((CharSequence) str).append("anonClient").println(":");
        this.d.e(str.concat("  "), fileDescriptor, printWriter, strArr);
    }

    @Override // fbd
    public final void f() {
        ReentrantLock reentrantLock = this.o;
        reentrantLock.lock();
        try {
            reentrantLock.lock();
            boolean z = this.p == 2;
            reentrantLock.unlock();
            this.e.d();
            this.m = new gt2(4, null, null);
            if (z) {
                new qc9(this.c, (byte) 1).post(new mqa((Object) this, (byte) 24));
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
    @Override // fbd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g() {
        this.o.lock();
        try {
            boolean z = false;
            if (this.d.m instanceof jad) {
                if (!(this.e.m instanceof jad) && !i()) {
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
            ((cdd) it.next()).i.release();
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
        xad xadVar = this.d;
        if (gt2Var3 == null || !gt2Var3.c()) {
            gt2 gt2Var4 = this.l;
            xad xadVar2 = this.e;
            if (gt2Var4 != null && (gt2Var2 = this.m) != null && gt2Var2.c()) {
                xadVar2.d();
                gt2 gt2Var5 = this.l;
                r0f.h(gt2Var5);
                k(gt2Var5);
                return;
            }
            gt2 gt2Var6 = this.l;
            if (gt2Var6 == null || (gt2Var = this.m) == null) {
                return;
            }
            if (xadVar2.n < xadVar.n) {
                gt2Var6 = gt2Var;
            }
            k(gt2Var6);
            return;
        }
        gt2 gt2Var7 = this.m;
        if ((gt2Var7 == null || !gt2Var7.c()) && !i()) {
            gt2 gt2Var8 = this.m;
            if (gt2Var8 != null) {
                if (this.p == 1) {
                    h();
                    return;
                } else {
                    k(gt2Var8);
                    xadVar.d();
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
                sad sadVar = this.b;
                r0f.h(sadVar);
                sadVar.g1(this.k);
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
            this.b.v(gt2Var);
        }
        h();
        this.p = (byte) 0;
    }
}
