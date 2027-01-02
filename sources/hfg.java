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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class hfg implements pfg, g35 {
    public final ReentrantLock a;
    public final Condition b;
    public final Context c;
    public final f35 d;
    public final afg e;
    public final cu f;
    public final HashMap i = new HashMap();
    public final ee4 j;
    public final cu k;
    public final jt5 l;
    public volatile ffg m;
    public int n;
    public final cfg o;
    public final ofg p;

    public hfg(Context context, cfg cfgVar, ReentrantLock reentrantLock, Looper looper, f35 f35Var, cu cuVar, ee4 ee4Var, cu cuVar2, jt5 jt5Var, ArrayList arrayList, ofg ofgVar) {
        this.c = context;
        this.a = reentrantLock;
        this.d = f35Var;
        this.f = cuVar;
        this.j = ee4Var;
        this.k = cuVar2;
        this.l = jt5Var;
        this.o = cfgVar;
        this.p = ofgVar;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((xgg) arrayList.get(i)).c = this;
        }
        this.e = new afg(this, looper, (byte) 1);
        this.b = reentrantLock.newCondition();
        this.m = new abb((Object) this, (byte) 9);
    }

    @Override // pfg
    public final void a() {
        this.m.a();
    }

    @Override // pfg
    public final ci0 b(ci0 ci0Var) {
        ci0Var.l();
        return this.m.b(ci0Var);
    }

    @Override // pfg
    public final boolean c(lhg lhgVar) {
        return false;
    }

    @Override // pfg
    public final void d() {
        if (this.m.t()) {
            this.i.clear();
        }
    }

    @Override // pfg
    public final void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("mState=").println(this.m);
        Iterator it = ((au) this.k.keySet()).iterator();
        while (it.hasNext()) {
            op opVar = (op) it.next();
            printWriter.append((CharSequence) str).append((CharSequence) opVar.c).println(":");
            a35 a35Var = (a35) this.f.get(opVar.b);
            c7i.h(a35Var);
            a35Var.e(str.concat("  "), fileDescriptor, printWriter, strArr);
        }
    }

    @Override // pfg
    public final boolean g() {
        return this.m instanceof teg;
    }

    public final void h() {
        this.a.lock();
        try {
            this.m = new abb((Object) this, (byte) 9);
            this.m.y();
            this.b.signalAll();
        } finally {
            this.a.unlock();
        }
    }

    @Override // g35
    public final void onConnected(Bundle bundle) {
        this.a.lock();
        try {
            this.m.d(bundle);
        } finally {
            this.a.unlock();
        }
    }

    @Override // g35
    public final void onConnectionSuspended(int i) {
        this.a.lock();
        try {
            this.m.q(i);
        } finally {
            this.a.unlock();
        }
    }

    @Override // pfg
    public final void f() {
    }
}
