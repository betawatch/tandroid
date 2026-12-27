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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class rdf implements zdf, yb5 {
    public final ReentrantLock a;
    public final Condition b;
    public final Context c;
    public final xb5 d;
    public final kdf e;
    public final pu f;
    public final HashMap i = new HashMap();
    public final tl4 j;
    public final pu k;
    public final f46 l;
    public volatile pdf m;
    public int n;
    public final mdf o;
    public final ydf p;

    public rdf(Context context, mdf mdfVar, ReentrantLock reentrantLock, Looper looper, xb5 xb5Var, pu puVar, tl4 tl4Var, pu puVar2, f46 f46Var, ArrayList arrayList, ydf ydfVar) {
        this.c = context;
        this.a = reentrantLock;
        this.d = xb5Var;
        this.f = puVar;
        this.j = tl4Var;
        this.k = puVar2;
        this.l = f46Var;
        this.o = mdfVar;
        this.p = ydfVar;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((iff) arrayList.get(i)).c = this;
        }
        this.e = new kdf(this, looper, (byte) 1);
        this.b = reentrantLock.newCondition();
        this.m = new tee((Object) this, (byte) 3);
    }

    @Override // zdf
    public final void a() {
        this.m.a();
    }

    @Override // zdf
    public final cj0 b(cj0 cj0Var) {
        cj0Var.l();
        return this.m.b(cj0Var);
    }

    @Override // zdf
    public final boolean c(zff zffVar) {
        return false;
    }

    @Override // zdf
    public final void d() {
        if (this.m.z()) {
            this.i.clear();
        }
    }

    @Override // zdf
    public final void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("mState=").println(this.m);
        Iterator it = ((nu) this.k.keySet()).iterator();
        while (it.hasNext()) {
            zp zpVar = (zp) it.next();
            printWriter.append((CharSequence) str).append((CharSequence) zpVar.c).println(":");
            sb5 sb5Var = (sb5) this.f.get(zpVar.b);
            g4h.h(sb5Var);
            sb5Var.e(str.concat("  "), fileDescriptor, printWriter, strArr);
        }
    }

    @Override // zdf
    public final boolean g() {
        return this.m instanceof ddf;
    }

    public final void h() {
        this.a.lock();
        try {
            this.m = new tee((Object) this, (byte) 3);
            this.m.B();
            this.b.signalAll();
        } finally {
            this.a.unlock();
        }
    }

    @Override // yb5
    public final void onConnected(Bundle bundle) {
        this.a.lock();
        try {
            this.m.f(bundle);
        } finally {
            this.a.unlock();
        }
    }

    @Override // yb5
    public final void onConnectionSuspended(int i) {
        this.a.lock();
        try {
            this.m.j(i);
        } finally {
            this.a.unlock();
        }
    }

    @Override // zdf
    public final void f() {
    }
}
