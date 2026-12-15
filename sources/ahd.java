// default package

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ahd implements Runnable {
    public final /* synthetic */ dhd a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ dhd c;
    public final Object d;

    public /* synthetic */ ahd(dhd dhdVar, Object obj, byte b) {
        this.b = b;
        this.c = dhdVar;
        this.a = dhdVar;
        this.d = obj;
    }

    public final void a() {
        lua luaVar;
        Set set;
        byte b = this.b;
        int i = 0;
        Object obj = this.d;
        dhd dhdVar = this.c;
        switch (b) {
            case 0:
                h65 h65Var = dhdVar.d;
                ehd ehdVar = dhdVar.a.e;
                Context context = dhdVar.c;
                ugc ugcVar = new ugc(h65Var);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                HashMap hashMap = (HashMap) obj;
                for (b65 b65Var : hashMap.keySet()) {
                    if (!b65Var.v() || ((ygd) hashMap.get(b65Var)).c) {
                        arrayList2.add(b65Var);
                    } else {
                        arrayList.add(b65Var);
                    }
                }
                int i2 = -1;
                if (arrayList.isEmpty()) {
                    int size = arrayList2.size();
                    while (i < size) {
                        i2 = ugcVar.y(context, (b65) arrayList2.get(i));
                        i++;
                        if (i2 == 0) {
                        }
                    }
                } else {
                    int size2 = arrayList.size();
                    while (i < size2) {
                        i2 = ugcVar.y(context, (b65) arrayList.get(i));
                        i++;
                        if (i2 != 0) {
                        }
                    }
                }
                if (i2 != 0) {
                    ehdVar.sendMessage(ehdVar.obtainMessage(1, new zgd(this, dhdVar, new mv2(i2, null, null))));
                    break;
                } else {
                    if (dhdVar.y && (luaVar = dhdVar.w) != null) {
                        luaVar.a(new qh0(luaVar));
                    }
                    for (b65 b65Var2 : hashMap.keySet()) {
                        ph0 ph0Var = (ph0) hashMap.get(b65Var2);
                        if (!b65Var2.v() || ugcVar.y(context, b65Var2) == 0) {
                            b65Var2.a(ph0Var);
                        } else {
                            ehdVar.sendMessage(ehdVar.obtainMessage(1, new wgd(this, dhdVar, ph0Var)));
                        }
                    }
                    break;
                }
                break;
            default:
                lhd lhdVar = dhdVar.a;
                ghd ghdVar = lhdVar.o;
                hh4 hh4Var = dhdVar.I;
                if (hh4Var == null) {
                    set = Collections.EMPTY_SET;
                } else {
                    HashSet hashSet = new HashSet((Set) hh4Var.b);
                    Map map = (Map) hh4Var.d;
                    for (ap apVar : map.keySet()) {
                        if (!lhdVar.i.containsKey(apVar.b)) {
                            map.get(apVar).getClass();
                            rfc.e();
                            break;
                        }
                    }
                    set = hashSet;
                }
                ghdVar.G = set;
                ArrayList arrayList3 = (ArrayList) obj;
                int size3 = arrayList3.size();
                while (i < size3) {
                    ((b65) arrayList3.get(i)).j(dhdVar.F, lhdVar.o.G);
                    i++;
                }
                break;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        dhd dhdVar = this.a;
        ReentrantLock reentrantLock = dhdVar.b;
        reentrantLock.lock();
        try {
            try {
                if (!Thread.interrupted()) {
                    a();
                }
            } catch (RuntimeException e) {
                ehd ehdVar = dhdVar.a.e;
                ehdVar.sendMessage(ehdVar.obtainMessage(2, e));
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
