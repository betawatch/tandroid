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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class igd implements wed {
    public final Context a;
    public final jed b;
    public final Looper c;
    public final oed d;
    public final oed e;
    public final Map f;
    public final w35 j;
    public Bundle k;
    public final ReentrantLock o;
    public final Set i = Collections.newSetFromMap(new WeakHashMap());
    public su2 l = null;
    public su2 m = null;
    public boolean n = false;
    public byte p = 0;

    public igd(Context context, jed jedVar, ReentrantLock reentrantLock, Looper looper, c45 c45Var, ct ctVar, ct ctVar2, jg4 jg4Var, vv5 vv5Var, w35 w35Var, ArrayList arrayList, ArrayList arrayList2, ct ctVar3, ct ctVar4) {
        this.a = context;
        this.b = jedVar;
        this.o = reentrantLock;
        this.c = looper;
        this.j = w35Var;
        this.d = new oed(context, jedVar, reentrantLock, looper, c45Var, ctVar2, null, ctVar4, null, arrayList2, new ct8(this, (byte) 28));
        this.e = new oed(context, jedVar, reentrantLock, looper, c45Var, ctVar, jg4Var, ctVar3, vv5Var, arrayList, new mc9((Object) this, (byte) 24));
        ct ctVar5 = new ct(0);
        Iterator it = ((at) ctVar2.keySet()).iterator();
        while (it.hasNext()) {
            ctVar5.put((lo) it.next(), this.d);
        }
        Iterator it2 = ((at) ctVar.keySet()).iterator();
        while (it2.hasNext()) {
            ctVar5.put((lo) it2.next(), this.e);
        }
        this.f = DesugarCollections.unmodifiableMap(ctVar5);
    }

    @Override // wed
    public final void a() {
        this.p = (byte) 2;
        this.n = false;
        this.m = null;
        this.l = null;
        this.d.a();
        this.e.a();
    }

    @Override // wed
    public final boolean b(tgd tgdVar) {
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
                    oed oedVar = this.e;
                    if (!(oedVar.m instanceof aed)) {
                        this.i.add(tgdVar);
                        if (this.p == 0) {
                            this.p = (byte) 1;
                        }
                        this.m = null;
                        oedVar.a();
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

    @Override // wed
    public final ih0 c(ih0 ih0Var) {
        oed oedVar = (oed) this.f.get(ih0Var.o);
        n4f.i(oedVar, "GoogleApiClient is not configured to use the API required for this call.");
        if (oedVar != this.e) {
            oed oedVar2 = this.d;
            oedVar2.getClass();
            ih0Var.l();
            return oedVar2.m.c(ih0Var);
        }
        if (i()) {
            w35 w35Var = this.j;
            ih0Var.o(new Status(4, null, w35Var == null ? null : PendingIntent.getActivity(this.a, System.identityHashCode(this.b), w35Var.m(), yfd.a | TLObject.FLAG_27), null));
            return ih0Var;
        }
        oed oedVar3 = this.e;
        oedVar3.getClass();
        ih0Var.l();
        return oedVar3.m.c(ih0Var);
    }

    @Override // wed
    public final void d() {
        this.m = null;
        this.l = null;
        this.p = (byte) 0;
        this.d.d();
        this.e.d();
        h();
    }

    @Override // wed
    public final void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("authClient").println(":");
        this.e.e(str.concat("  "), fileDescriptor, printWriter, strArr);
        printWriter.append((CharSequence) str).append("anonClient").println(":");
        this.d.e(str.concat("  "), fileDescriptor, printWriter, strArr);
    }

    @Override // wed
    public final void f() {
        ReentrantLock reentrantLock = this.o;
        reentrantLock.lock();
        try {
            reentrantLock.lock();
            boolean z = this.p == 2;
            reentrantLock.unlock();
            this.e.d();
            this.m = new su2(4, null, null);
            if (z) {
                new qf9(this.c, (byte) 1).post(new wqa((Object) this, (byte) 26));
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
    @Override // wed
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g() {
        this.o.lock();
        try {
            boolean z = false;
            if (this.d.m instanceof aed) {
                if (!(this.e.m instanceof aed) && !i()) {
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
            ((tgd) it.next()).i.release();
        }
        set.clear();
    }

    public final boolean i() {
        su2 su2Var = this.m;
        return su2Var != null && su2Var.b == 4;
    }

    public final void j() {
        su2 su2Var;
        su2 su2Var2;
        su2 su2Var3 = this.l;
        oed oedVar = this.d;
        if (su2Var3 == null || !su2Var3.c()) {
            su2 su2Var4 = this.l;
            oed oedVar2 = this.e;
            if (su2Var4 != null && (su2Var2 = this.m) != null && su2Var2.c()) {
                oedVar2.d();
                su2 su2Var5 = this.l;
                n4f.h(su2Var5);
                k(su2Var5);
                return;
            }
            su2 su2Var6 = this.l;
            if (su2Var6 == null || (su2Var = this.m) == null) {
                return;
            }
            if (oedVar2.n < oedVar.n) {
                su2Var6 = su2Var;
            }
            k(su2Var6);
            return;
        }
        su2 su2Var7 = this.m;
        if ((su2Var7 == null || !su2Var7.c()) && !i()) {
            su2 su2Var8 = this.m;
            if (su2Var8 != null) {
                if (this.p == 1) {
                    h();
                    return;
                } else {
                    k(su2Var8);
                    oedVar.d();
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
                jed jedVar = this.b;
                n4f.h(jedVar);
                jedVar.h1(this.k);
            }
        }
        h();
        this.p = (byte) 0;
    }

    public final void k(su2 su2Var) {
        byte b = this.p;
        if (b != 1) {
            if (b != 2) {
                Log.wtf("CompositeGAC", "Attempted to call failure callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new Exception());
                this.p = (byte) 0;
            }
            this.b.w(su2Var);
        }
        h();
        this.p = (byte) 0;
    }
}
