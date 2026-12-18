// default package

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class utf implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ utf(s4g s4gVar, jie jieVar, long j) {
        qvf qvfVar = qvf.b;
        this.c = s4gVar;
        this.d = jieVar;
        this.b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                auf aufVar = (auf) obj2;
                cfe cfeVar = (cfe) obj;
                HashMap hashMap = aufVar.j;
                fjf fjfVar = fjf.f;
                if (!hashMap.containsKey(fjfVar)) {
                    bt2 bt2Var = new bt2((byte) 2);
                    qxd qxdVar = new qxd();
                    if (!bt2Var.isEmpty()) {
                        ce8.d();
                        throw null;
                    }
                    qxdVar.c = bt2Var;
                    hashMap.put(fjfVar, qxdVar);
                }
                qxd qxdVar2 = (qxd) hashMap.get(fjfVar);
                Long valueOf = Long.valueOf(j);
                bt2 bt2Var2 = qxdVar2.c;
                Collection collection = (Collection) bt2Var2.get(cfeVar);
                if (collection == null) {
                    ArrayList arrayList = new ArrayList(3);
                    if (!arrayList.add(valueOf)) {
                        tr7.i("New Collection violated the Collection spec");
                        return;
                    } else {
                        qxdVar2.d++;
                        bt2Var2.put(cfeVar, arrayList);
                    }
                } else if (collection.add(valueOf)) {
                    qxdVar2.d++;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (aufVar.c(fjfVar, elapsedRealtime)) {
                    aufVar.i.put(fjfVar, Long.valueOf(elapsedRealtime));
                    mke.a(1, new cee(aufVar, (byte) 4));
                    return;
                }
                return;
            default:
                s4g s4gVar = (s4g) obj2;
                qvf qvfVar = qvf.R1;
                jie jieVar = (jie) obj;
                HashMap hashMap2 = s4gVar.j;
                if (!hashMap2.containsKey(qvfVar)) {
                    bt2 bt2Var3 = new bt2((byte) 1);
                    v7g v7gVar = new v7g();
                    if (!bt2Var3.isEmpty()) {
                        ce8.d();
                        throw null;
                    }
                    v7gVar.c = bt2Var3;
                    hashMap2.put(qvfVar, v7gVar);
                }
                v7g v7gVar2 = (v7g) hashMap2.get(qvfVar);
                Long valueOf2 = Long.valueOf(j);
                bt2 bt2Var4 = v7gVar2.c;
                Collection collection2 = (Collection) bt2Var4.get(jieVar);
                if (collection2 == null) {
                    ArrayList arrayList2 = new ArrayList(3);
                    if (!arrayList2.add(valueOf2)) {
                        tr7.i("New Collection violated the Collection spec");
                        return;
                    }
                    bt2Var4.put(jieVar, arrayList2);
                } else {
                    collection2.add(valueOf2);
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                if (s4gVar.d(qvfVar, elapsedRealtime2)) {
                    s4gVar.i.put(qvfVar, Long.valueOf(elapsedRealtime2));
                    mke.a(1, new cee(s4gVar));
                    return;
                }
                return;
        }
    }

    public /* synthetic */ utf(auf aufVar, cfe cfeVar, long j) {
        this.c = aufVar;
        this.d = cfeVar;
        this.b = j;
    }
}
