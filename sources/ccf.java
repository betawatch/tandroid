// default package

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ccf implements kcf, xb5 {
    public final ReentrantLock a;
    public final Condition b;
    public final Context c;
    public final wb5 d;
    public final vbf e;
    public final pu f;
    public final HashMap i = new HashMap();
    public final sl4 j;
    public final pu k;
    public final d46 l;
    public volatile acf m;
    public int n;
    public final xbf o;
    public final jcf p;

    public ccf(Context context, xbf xbfVar, ReentrantLock reentrantLock, Looper looper, wb5 wb5Var, pu puVar, sl4 sl4Var, pu puVar2, d46 d46Var, ArrayList arrayList, jcf jcfVar) {
        this.c = context;
        this.a = reentrantLock;
        this.d = wb5Var;
        this.f = puVar;
        this.j = sl4Var;
        this.k = puVar2;
        this.l = d46Var;
        this.o = xbfVar;
        this.p = jcfVar;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((tdf) arrayList.get(i)).c = this;
        }
        this.e = new vbf(this, looper, (byte) 1);
        this.b = reentrantLock.newCondition();
        this.m = new hde((Object) this, (byte) 3);
    }

    @Override // kcf
    public final void a() {
        this.m.a();
    }

    @Override // kcf
    public final cj0 b(cj0 cj0Var) {
        cj0Var.l();
        return this.m.b(cj0Var);
    }

    @Override // kcf
    public final boolean c(kef kefVar) {
        return false;
    }

    @Override // kcf
    public final void d() {
        if (this.m.z()) {
            this.i.clear();
        }
    }

    @Override // kcf
    public final void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("mState=").println(this.m);
        Iterator it = ((nu) this.k.keySet()).iterator();
        while (it.hasNext()) {
            zp zpVar = (zp) it.next();
            printWriter.append((CharSequence) str).append((CharSequence) zpVar.c).println(":");
            rb5 rb5Var = (rb5) this.f.get(zpVar.b);
            t2h.h(rb5Var);
            rb5Var.e(str.concat("  "), fileDescriptor, printWriter, strArr);
        }
    }

    @Override // kcf
    public final boolean g() {
        return this.m instanceof obf;
    }

    public final void h() {
        this.a.lock();
        try {
            this.m = new hde((Object) this, (byte) 3);
            this.m.B();
            this.b.signalAll();
        } finally {
            this.a.unlock();
        }
    }

    @Override // xb5
    public final void onConnected(Bundle bundle) {
        this.a.lock();
        try {
            this.m.f(bundle);
        } finally {
            this.a.unlock();
        }
    }

    @Override // xb5
    public final void onConnectionSuspended(int i) {
        this.a.lock();
        try {
            this.m.j(i);
        } finally {
            this.a.unlock();
        }
    }

    @Override // kcf
    public final void f() {
    }
}
