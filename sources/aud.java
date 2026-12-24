// default package

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class aud implements Runnable {
    public final /* synthetic */ dud a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ dud c;
    public final Object d;

    public /* synthetic */ aud(dud dudVar, Object obj, byte b) {
        this.b = b;
        this.c = dudVar;
        this.a = dudVar;
        this.d = obj;
    }

    public final void a() {
        t3b t3bVar;
        Set set;
        byte b = this.b;
        int i = 0;
        Object obj = this.d;
        dud dudVar = this.c;
        switch (b) {
            case 0:
                dc5 dc5Var = dudVar.d;
                eud eudVar = dudVar.a.e;
                Context context = dudVar.c;
                s8b s8bVar = new s8b(dc5Var);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                HashMap hashMap = (HashMap) obj;
                for (yb5 yb5Var : hashMap.keySet()) {
                    if (!yb5Var.v() || ((ytd) hashMap.get(yb5Var)).c) {
                        arrayList2.add(yb5Var);
                    } else {
                        arrayList.add(yb5Var);
                    }
                }
                int i2 = -1;
                if (arrayList.isEmpty()) {
                    int size = arrayList2.size();
                    while (i < size) {
                        i2 = s8bVar.G(context, (yb5) arrayList2.get(i));
                        i++;
                        if (i2 == 0) {
                        }
                    }
                } else {
                    int size2 = arrayList.size();
                    while (i < size2) {
                        i2 = s8bVar.G(context, (yb5) arrayList.get(i));
                        i++;
                        if (i2 != 0) {
                        }
                    }
                }
                if (i2 != 0) {
                    eudVar.sendMessage(eudVar.obtainMessage(1, new ztd(this, dudVar, new vx2(i2, null, null))));
                    break;
                } else {
                    if (dudVar.y && (t3bVar = dudVar.w) != null) {
                        t3bVar.a(new cj0(t3bVar));
                    }
                    for (yb5 yb5Var2 : hashMap.keySet()) {
                        bj0 bj0Var = (bj0) hashMap.get(yb5Var2);
                        if (!yb5Var2.v() || s8bVar.G(context, yb5Var2) == 0) {
                            yb5Var2.a(bj0Var);
                        } else {
                            eudVar.sendMessage(eudVar.obtainMessage(1, new wtd(this, dudVar, bj0Var)));
                        }
                    }
                    break;
                }
                break;
            default:
                lud ludVar = dudVar.a;
                gud gudVar = ludVar.o;
                am4 am4Var = dudVar.L;
                if (am4Var == null) {
                    set = Collections.EMPTY_SET;
                } else {
                    HashSet hashSet = new HashSet((Set) am4Var.b);
                    Map map = (Map) am4Var.d;
                    for (bq bqVar : map.keySet()) {
                        if (!ludVar.i.containsKey(bqVar.b)) {
                            map.get(bqVar).getClass();
                            w5c.o();
                            break;
                        }
                    }
                    set = hashSet;
                }
                gudVar.J = set;
                ArrayList arrayList3 = (ArrayList) obj;
                int size3 = arrayList3.size();
                while (i < size3) {
                    ((yb5) arrayList3.get(i)).j(dudVar.I, ludVar.o.J);
                    i++;
                }
                break;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        dud dudVar = this.a;
        ReentrantLock reentrantLock = dudVar.b;
        reentrantLock.lock();
        try {
            try {
                if (!Thread.interrupted()) {
                    a();
                }
            } catch (RuntimeException e) {
                eud eudVar = dudVar.a.e;
                eudVar.sendMessage(eudVar.obtainMessage(2, e));
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
