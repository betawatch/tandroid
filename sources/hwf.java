// default package

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class hwf implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ hwf(e7g e7gVar, zke zkeVar, long j) {
        dyf dyfVar = dyf.b;
        this.c = e7gVar;
        this.d = zkeVar;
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
                nwf nwfVar = (nwf) obj2;
                she sheVar = (she) obj;
                HashMap hashMap = nwfVar.j;
                slf slfVar = slf.f;
                if (!hashMap.containsKey(slfVar)) {
                    eu2 eu2Var = new eu2((byte) 2);
                    e0e e0eVar = new e0e();
                    if (!eu2Var.isEmpty()) {
                        qf8.d();
                        throw null;
                    }
                    e0eVar.c = eu2Var;
                    hashMap.put(slfVar, e0eVar);
                }
                e0e e0eVar2 = (e0e) hashMap.get(slfVar);
                Long valueOf = Long.valueOf(j);
                eu2 eu2Var2 = e0eVar2.c;
                Collection collection = (Collection) eu2Var2.get(sheVar);
                if (collection == null) {
                    ArrayList arrayList = new ArrayList(3);
                    if (!arrayList.add(valueOf)) {
                        ft7.h("New Collection violated the Collection spec");
                        return;
                    } else {
                        e0eVar2.d++;
                        eu2Var2.put(sheVar, arrayList);
                    }
                } else if (collection.add(valueOf)) {
                    e0eVar2.d++;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (nwfVar.c(slfVar, elapsedRealtime)) {
                    nwfVar.i.put(slfVar, Long.valueOf(elapsedRealtime));
                    ide.a(1, new f5e(nwfVar, (byte) 5));
                    return;
                }
                return;
            default:
                e7g e7gVar = (e7g) obj2;
                dyf dyfVar = dyf.R1;
                zke zkeVar = (zke) obj;
                HashMap hashMap2 = e7gVar.j;
                if (!hashMap2.containsKey(dyfVar)) {
                    eu2 eu2Var3 = new eu2((byte) 1);
                    hag hagVar = new hag();
                    if (!eu2Var3.isEmpty()) {
                        qf8.d();
                        throw null;
                    }
                    hagVar.c = eu2Var3;
                    hashMap2.put(dyfVar, hagVar);
                }
                hag hagVar2 = (hag) hashMap2.get(dyfVar);
                Long valueOf2 = Long.valueOf(j);
                eu2 eu2Var4 = hagVar2.c;
                Collection collection2 = (Collection) eu2Var4.get(zkeVar);
                if (collection2 == null) {
                    ArrayList arrayList2 = new ArrayList(3);
                    if (!arrayList2.add(valueOf2)) {
                        ft7.h("New Collection violated the Collection spec");
                        return;
                    }
                    eu2Var4.put(zkeVar, arrayList2);
                } else {
                    collection2.add(valueOf2);
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                if (e7gVar.d(dyfVar, elapsedRealtime2)) {
                    e7gVar.i.put(dyfVar, Long.valueOf(elapsedRealtime2));
                    ide.a(1, new f5e(e7gVar));
                    return;
                }
                return;
        }
    }

    public /* synthetic */ hwf(nwf nwfVar, she sheVar, long j) {
        this.c = nwfVar;
        this.d = sheVar;
        this.b = j;
    }
}
