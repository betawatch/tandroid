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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class lfg implements tfg, c55 {
    public final ReentrantLock a;
    public final Condition b;
    public final Context c;
    public final b55 d;
    public final efg e;
    public final cu f;
    public final HashMap i = new HashMap();
    public final xf4 j;
    public final cu k;
    public final iv5 l;
    public volatile jfg m;
    public int n;
    public final gfg o;
    public final sfg p;

    public lfg(Context context, gfg gfgVar, ReentrantLock reentrantLock, Looper looper, b55 b55Var, cu cuVar, xf4 xf4Var, cu cuVar2, iv5 iv5Var, ArrayList arrayList, sfg sfgVar) {
        this.c = context;
        this.a = reentrantLock;
        this.d = b55Var;
        this.f = cuVar;
        this.j = xf4Var;
        this.k = cuVar2;
        this.l = iv5Var;
        this.o = gfgVar;
        this.p = sfgVar;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((chg) arrayList.get(i)).c = this;
        }
        this.e = new efg(this, looper, (byte) 1);
        this.b = reentrantLock.newCondition();
        this.m = new ina((Object) this, (byte) 13);
    }

    @Override // tfg
    public final boolean a(qhg qhgVar) {
        return false;
    }

    @Override // tfg
    public final void b() {
        if (this.m.o0()) {
            this.i.clear();
        }
    }

    @Override // tfg
    public final void c(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("mState=").println(this.m);
        Iterator it = ((au) this.k.keySet()).iterator();
        while (it.hasNext()) {
            op opVar = (op) it.next();
            printWriter.append((CharSequence) str).append((CharSequence) opVar.c).println(":");
            w45 w45Var = (w45) this.f.get(opVar.b);
            z6i.h(w45Var);
            w45Var.e(str.concat("  "), fileDescriptor, printWriter, strArr);
        }
    }

    @Override // tfg
    public final void d() {
        this.m.d();
    }

    @Override // tfg
    public final di0 e(di0 di0Var) {
        di0Var.l();
        return this.m.e(di0Var);
    }

    @Override // tfg
    public final boolean g() {
        return this.m instanceof xeg;
    }

    public final void h() {
        this.a.lock();
        try {
            this.m = new ina((Object) this, (byte) 13);
            this.m.C0();
            this.b.signalAll();
        } finally {
            this.a.unlock();
        }
    }

    @Override // c55
    public final void onConnected(Bundle bundle) {
        this.a.lock();
        try {
            this.m.k(bundle);
        } finally {
            this.a.unlock();
        }
    }

    @Override // c55
    public final void onConnectionSuspended(int i) {
        this.a.lock();
        try {
            this.m.a0(i);
        } finally {
            this.a.unlock();
        }
    }

    @Override // tfg
    public final void f() {
    }
}
