// default package

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class jed implements Runnable {
    public final /* synthetic */ med a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ med c;
    public final Object d;

    public /* synthetic */ jed(med medVar, Object obj, byte b) {
        this.b = b;
        this.c = medVar;
        this.a = medVar;
        this.d = obj;
    }

    public final void a() {
        hsa hsaVar;
        Set set;
        byte b = this.b;
        int i = 0;
        Object obj = this.d;
        med medVar = this.c;
        switch (b) {
            case 0:
                i45 i45Var = medVar.d;
                ned nedVar = medVar.a.e;
                Context context = medVar.c;
                bec becVar = new bec(i45Var);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                HashMap hashMap = (HashMap) obj;
                for (c45 c45Var : hashMap.keySet()) {
                    if (!c45Var.v() || ((hed) hashMap.get(c45Var)).c) {
                        arrayList2.add(c45Var);
                    } else {
                        arrayList.add(c45Var);
                    }
                }
                int i2 = -1;
                if (arrayList.isEmpty()) {
                    int size = arrayList2.size();
                    while (i < size) {
                        i2 = becVar.w(context, (c45) arrayList2.get(i));
                        i++;
                        if (i2 == 0) {
                        }
                    }
                } else {
                    int size2 = arrayList.size();
                    while (i < size2) {
                        i2 = becVar.w(context, (c45) arrayList.get(i));
                        i++;
                        if (i2 != 0) {
                        }
                    }
                }
                if (i2 != 0) {
                    nedVar.sendMessage(nedVar.obtainMessage(1, new ied(this, medVar, new wu2(i2, null, null))));
                    break;
                } else {
                    if (medVar.y && (hsaVar = medVar.w) != null) {
                        hsaVar.a(new jh0(hsaVar));
                    }
                    for (c45 c45Var2 : hashMap.keySet()) {
                        ih0 ih0Var = (ih0) hashMap.get(c45Var2);
                        if (!c45Var2.v() || becVar.w(context, c45Var2) == 0) {
                            c45Var2.a(ih0Var);
                        } else {
                            nedVar.sendMessage(nedVar.obtainMessage(1, new fed(this, medVar, ih0Var)));
                        }
                    }
                    break;
                }
                break;
            default:
                ued uedVar = medVar.a;
                ped pedVar = uedVar.o;
                ng4 ng4Var = medVar.I;
                if (ng4Var == null) {
                    set = Collections.EMPTY_SET;
                } else {
                    HashSet hashSet = new HashSet((Set) ng4Var.b);
                    Map map = (Map) ng4Var.d;
                    for (so soVar : map.keySet()) {
                        if (!uedVar.i.containsKey(soVar.b)) {
                            map.get(soVar).getClass();
                            lec.d();
                            break;
                        }
                    }
                    set = hashSet;
                }
                pedVar.G = set;
                ArrayList arrayList3 = (ArrayList) obj;
                int size3 = arrayList3.size();
                while (i < size3) {
                    ((c45) arrayList3.get(i)).j(medVar.F, uedVar.o.G);
                    i++;
                }
                break;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        med medVar = this.a;
        ReentrantLock reentrantLock = medVar.b;
        reentrantLock.lock();
        try {
            try {
                if (!Thread.interrupted()) {
                    a();
                }
            } catch (RuntimeException e) {
                ned nedVar = medVar.a.e;
                nedVar.sendMessage(nedVar.obtainMessage(2, e));
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
