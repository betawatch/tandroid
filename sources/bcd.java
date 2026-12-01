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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class bcd implements jcd, z25 {
    public final ReentrantLock a;
    public final Condition b;
    public final Context c;
    public final y25 d;
    public final ubd e;
    public final os f;
    public final HashMap i = new HashMap();
    public final df4 j;
    public final os k;
    public final ru5 l;
    public volatile zbd m;
    public int n;
    public final wbd o;
    public final icd p;

    public bcd(Context context, wbd wbdVar, ReentrantLock reentrantLock, Looper looper, y25 y25Var, os osVar, df4 df4Var, os osVar2, ru5 ru5Var, ArrayList arrayList, icd icdVar) {
        this.c = context;
        this.a = reentrantLock;
        this.d = y25Var;
        this.f = osVar;
        this.j = df4Var;
        this.k = osVar2;
        this.l = ru5Var;
        this.o = wbdVar;
        this.p = icdVar;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((rdd) arrayList.get(i)).c = this;
        }
        this.e = new ubd(this, looper, (byte) 1);
        this.b = reentrantLock.newCondition();
        this.m = new ru8(this, (byte) 24);
    }

    @Override // jcd
    public final void a() {
        this.m.a();
    }

    @Override // jcd
    public final boolean b(fed fedVar) {
        return false;
    }

    @Override // jcd
    public final ug0 c(ug0 ug0Var) {
        ug0Var.l();
        return this.m.c(ug0Var);
    }

    @Override // jcd
    public final void d() {
        if (this.m.p1()) {
            this.i.clear();
        }
    }

    @Override // jcd
    public final void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("mState=").println(this.m);
        Iterator it = ((ms) this.k.keySet()).iterator();
        while (it.hasNext()) {
            yn ynVar = (yn) it.next();
            printWriter.append((CharSequence) str).append((CharSequence) ynVar.c).println(":");
            s25 s25Var = (s25) this.f.get(ynVar.b);
            x1f.h(s25Var);
            s25Var.e(str.concat("  "), fileDescriptor, printWriter, strArr);
        }
    }

    @Override // jcd
    public final boolean g() {
        return this.m instanceof nbd;
    }

    public final void h() {
        this.a.lock();
        try {
            this.m = new ru8(this, (byte) 24);
            this.m.K1();
            this.b.signalAll();
        } finally {
            this.a.unlock();
        }
    }

    @Override // z25
    public final void onConnected(Bundle bundle) {
        this.a.lock();
        try {
            this.m.J(bundle);
        } finally {
            this.a.unlock();
        }
    }

    @Override // z25
    public final void onConnectionSuspended(int i) {
        this.a.lock();
        try {
            this.m.I0(i);
        } finally {
            this.a.unlock();
        }
    }

    @Override // jcd
    public final void f() {
    }
}
