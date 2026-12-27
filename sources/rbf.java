// default package

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class rbf implements Runnable {
    public final /* synthetic */ ubf a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ ubf c;
    public final Object d;

    public /* synthetic */ rbf(ubf ubfVar, Object obj, byte b) {
        this.b = b;
        this.c = ubfVar;
        this.a = ubfVar;
        this.d = obj;
    }

    public final void a() {
        m2b m2bVar;
        Set set;
        byte b = this.b;
        int i = 0;
        Object obj = this.d;
        ubf ubfVar = this.c;
        switch (b) {
            case 0:
                wb5 wb5Var = ubfVar.d;
                vbf vbfVar = ubfVar.a.e;
                Context context = ubfVar.c;
                m7b m7bVar = new m7b(wb5Var);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                HashMap hashMap = (HashMap) obj;
                for (rb5 rb5Var : hashMap.keySet()) {
                    if (!rb5Var.v() || ((pbf) hashMap.get(rb5Var)).c) {
                        arrayList2.add(rb5Var);
                    } else {
                        arrayList.add(rb5Var);
                    }
                }
                int i2 = -1;
                if (arrayList.isEmpty()) {
                    int size = arrayList2.size();
                    while (i < size) {
                        i2 = m7bVar.F(context, (rb5) arrayList2.get(i));
                        i++;
                        if (i2 == 0) {
                        }
                    }
                } else {
                    int size2 = arrayList.size();
                    while (i < size2) {
                        i2 = m7bVar.F(context, (rb5) arrayList.get(i));
                        i++;
                        if (i2 != 0) {
                        }
                    }
                }
                if (i2 != 0) {
                    vbfVar.sendMessage(vbfVar.obtainMessage(1, new qbf(this, ubfVar, new mx2(i2, null, null))));
                    break;
                } else {
                    if (ubfVar.y && (m2bVar = ubfVar.w) != null) {
                        m2bVar.a(new zi0(m2bVar));
                    }
                    for (rb5 rb5Var2 : hashMap.keySet()) {
                        yi0 yi0Var = (yi0) hashMap.get(rb5Var2);
                        if (!rb5Var2.v() || m7bVar.F(context, rb5Var2) == 0) {
                            rb5Var2.a(yi0Var);
                        } else {
                            vbfVar.sendMessage(vbfVar.obtainMessage(1, new nbf(this, ubfVar, yi0Var)));
                        }
                    }
                    break;
                }
                break;
            default:
                ccf ccfVar = ubfVar.a;
                xbf xbfVar = ccfVar.o;
                sl4 sl4Var = ubfVar.L;
                if (sl4Var == null) {
                    set = Collections.EMPTY_SET;
                } else {
                    HashSet hashSet = new HashSet((Set) sl4Var.b);
                    Map map = (Map) sl4Var.d;
                    for (zp zpVar : map.keySet()) {
                        if (!ccfVar.i.containsKey(zpVar.b)) {
                            map.get(zpVar).getClass();
                            mvd.f();
                            break;
                        }
                    }
                    set = hashSet;
                }
                xbfVar.J = set;
                ArrayList arrayList3 = (ArrayList) obj;
                int size3 = arrayList3.size();
                while (i < size3) {
                    ((rb5) arrayList3.get(i)).j(ubfVar.I, ccfVar.o.J);
                    i++;
                }
                break;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        ubf ubfVar = this.a;
        ReentrantLock reentrantLock = ubfVar.b;
        reentrantLock.lock();
        try {
            try {
                if (!Thread.interrupted()) {
                    a();
                }
            } catch (RuntimeException e) {
                vbf vbfVar = ubfVar.a.e;
                vbfVar.sendMessage(vbfVar.obtainMessage(2, e));
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
