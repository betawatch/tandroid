// default package

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ngd implements Runnable {
    public final /* synthetic */ qgd a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ qgd c;
    public final Object d;

    public /* synthetic */ ngd(qgd qgdVar, Object obj, byte b) {
        this.b = b;
        this.c = qgdVar;
        this.a = qgdVar;
        this.d = obj;
    }

    public final void a() {
        fua fuaVar;
        Set set;
        byte b = this.b;
        int i = 0;
        Object obj = this.d;
        qgd qgdVar = this.c;
        switch (b) {
            case 0:
                c65 c65Var = qgdVar.d;
                rgd rgdVar = qgdVar.a.e;
                Context context = qgdVar.c;
                bza bzaVar = new bza(c65Var);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                HashMap hashMap = (HashMap) obj;
                for (w55 w55Var : hashMap.keySet()) {
                    if (!w55Var.v() || ((lgd) hashMap.get(w55Var)).c) {
                        arrayList2.add(w55Var);
                    } else {
                        arrayList.add(w55Var);
                    }
                }
                int i2 = -1;
                if (arrayList.isEmpty()) {
                    int size = arrayList2.size();
                    while (i < size) {
                        i2 = bzaVar.s(context, (w55) arrayList2.get(i));
                        i++;
                        if (i2 == 0) {
                        }
                    }
                } else {
                    int size2 = arrayList.size();
                    while (i < size2) {
                        i2 = bzaVar.s(context, (w55) arrayList.get(i));
                        i++;
                        if (i2 != 0) {
                        }
                    }
                }
                if (i2 != 0) {
                    rgdVar.sendMessage(rgdVar.obtainMessage(1, new mgd(this, qgdVar, new mv2(i2, null, null))));
                    break;
                } else {
                    if (qgdVar.y && (fuaVar = qgdVar.w) != null) {
                        fuaVar.a(new qh0(fuaVar));
                    }
                    for (w55 w55Var2 : hashMap.keySet()) {
                        ph0 ph0Var = (ph0) hashMap.get(w55Var2);
                        if (!w55Var2.v() || bzaVar.s(context, w55Var2) == 0) {
                            w55Var2.a(ph0Var);
                        } else {
                            rgdVar.sendMessage(rgdVar.obtainMessage(1, new jgd(this, qgdVar, ph0Var)));
                        }
                    }
                    break;
                }
                break;
            default:
                ygd ygdVar = qgdVar.a;
                tgd tgdVar = ygdVar.o;
                eh4 eh4Var = qgdVar.I;
                if (eh4Var == null) {
                    set = Collections.EMPTY_SET;
                } else {
                    HashSet hashSet = new HashSet((Set) eh4Var.b);
                    Map map = (Map) eh4Var.d;
                    for (ap apVar : map.keySet()) {
                        if (!ygdVar.i.containsKey(apVar.b)) {
                            map.get(apVar).getClass();
                            gfc.e();
                            break;
                        }
                    }
                    set = hashSet;
                }
                tgdVar.G = set;
                ArrayList arrayList3 = (ArrayList) obj;
                int size3 = arrayList3.size();
                while (i < size3) {
                    ((w55) arrayList3.get(i)).j(qgdVar.F, ygdVar.o.G);
                    i++;
                }
                break;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        qgd qgdVar = this.a;
        ReentrantLock reentrantLock = qgdVar.b;
        reentrantLock.lock();
        try {
            try {
                if (!Thread.interrupted()) {
                    a();
                }
            } catch (RuntimeException e) {
                rgd rgdVar = qgdVar.a.e;
                rgdVar.sendMessage(rgdVar.obtainMessage(2, e));
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
