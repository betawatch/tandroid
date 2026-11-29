// default package

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class g9d implements Runnable {
    public final /* synthetic */ j9d a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ j9d c;
    public final Object d;

    public /* synthetic */ g9d(j9d j9dVar, Object obj, byte b) {
        this.b = b;
        this.c = j9dVar;
        this.a = j9dVar;
        this.d = obj;
    }

    public final void a() {
        sna snaVar;
        Set set;
        byte b = this.b;
        int i = 0;
        Object obj = this.d;
        j9d j9dVar = this.c;
        switch (b) {
            case 0:
                b25 b25Var = j9dVar.d;
                k9d k9dVar = j9dVar.a.e;
                Context context = j9dVar.c;
                nmb nmbVar = new nmb(b25Var);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                HashMap hashMap = (HashMap) obj;
                for (w15 w15Var : hashMap.keySet()) {
                    if (!w15Var.v() || ((e9d) hashMap.get(w15Var)).c) {
                        arrayList2.add(w15Var);
                    } else {
                        arrayList.add(w15Var);
                    }
                }
                int i2 = -1;
                if (arrayList.isEmpty()) {
                    int size = arrayList2.size();
                    while (i < size) {
                        i2 = nmbVar.n(context, (w15) arrayList2.get(i));
                        i++;
                        if (i2 == 0) {
                        }
                    }
                } else {
                    int size2 = arrayList.size();
                    while (i < size2) {
                        i2 = nmbVar.n(context, (w15) arrayList.get(i));
                        i++;
                        if (i2 != 0) {
                        }
                    }
                }
                if (i2 != 0) {
                    k9dVar.sendMessage(k9dVar.obtainMessage(1, new f9d(this, j9dVar, new cu2(i2, null, null))));
                    break;
                } else {
                    if (j9dVar.y && (snaVar = j9dVar.w) != null) {
                        snaVar.a(new hh0(snaVar));
                    }
                    for (w15 w15Var2 : hashMap.keySet()) {
                        gh0 gh0Var = (gh0) hashMap.get(w15Var2);
                        if (!w15Var2.v() || nmbVar.n(context, w15Var2) == 0) {
                            w15Var2.a(gh0Var);
                        } else {
                            k9dVar.sendMessage(k9dVar.obtainMessage(1, new c9d(this, j9dVar, gh0Var)));
                        }
                    }
                    break;
                }
                break;
            default:
                r9d r9dVar = j9dVar.a;
                m9d m9dVar = r9dVar.o;
                q0c q0cVar = j9dVar.I;
                if (q0cVar == null) {
                    set = Collections.EMPTY_SET;
                } else {
                    HashSet hashSet = new HashSet((Set) q0cVar.a);
                    Map map = (Map) q0cVar.c;
                    for (ap apVar : map.keySet()) {
                        if (!r9dVar.i.containsKey(apVar.b)) {
                            map.get(apVar).getClass();
                            xjc.d();
                            break;
                        }
                    }
                    set = hashSet;
                }
                m9dVar.G = set;
                ArrayList arrayList3 = (ArrayList) obj;
                int size3 = arrayList3.size();
                while (i < size3) {
                    ((w15) arrayList3.get(i)).j(j9dVar.F, r9dVar.o.G);
                    i++;
                }
                break;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        j9d j9dVar = this.a;
        ReentrantLock reentrantLock = j9dVar.b;
        reentrantLock.lock();
        try {
            try {
                if (!Thread.interrupted()) {
                    a();
                }
            } catch (RuntimeException e) {
                k9d k9dVar = j9dVar.a.e;
                k9dVar.sendMessage(k9dVar.obtainMessage(2, e));
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
