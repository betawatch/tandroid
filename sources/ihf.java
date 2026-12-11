// default package

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class ihf implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ihf(fsf fsfVar, x5e x5eVar, long j) {
        djf djfVar = djf.b;
        this.c = fsfVar;
        this.d = x5eVar;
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
                ohf ohfVar = (ohf) obj2;
                r2e r2eVar = (r2e) obj;
                HashMap hashMap = ohfVar.j;
                r6f r6fVar = r6f.f;
                if (!hashMap.containsKey(r6fVar)) {
                    kr2 kr2Var = new kr2((byte) 2);
                    ald aldVar = new ald();
                    if (!kr2Var.isEmpty()) {
                        dc8.i();
                        throw null;
                    }
                    aldVar.c = kr2Var;
                    hashMap.put(r6fVar, aldVar);
                }
                ald aldVar2 = (ald) hashMap.get(r6fVar);
                Long valueOf = Long.valueOf(j);
                kr2 kr2Var2 = aldVar2.c;
                Collection collection = (Collection) kr2Var2.get(r2eVar);
                if (collection == null) {
                    ArrayList arrayList = new ArrayList(3);
                    if (!arrayList.add(valueOf)) {
                        k47.b("New Collection violated the Collection spec");
                        return;
                    } else {
                        aldVar2.d++;
                        kr2Var2.put(r2eVar, arrayList);
                    }
                } else if (collection.add(valueOf)) {
                    aldVar2.d++;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (ohfVar.c(r6fVar, elapsedRealtime)) {
                    ohfVar.i.put(r6fVar, Long.valueOf(elapsedRealtime));
                    gwb.c(1, new r1e(ohfVar, (byte) 3));
                    return;
                }
                return;
            default:
                fsf fsfVar = (fsf) obj2;
                djf djfVar = djf.O1;
                x5e x5eVar = (x5e) obj;
                HashMap hashMap2 = fsfVar.j;
                if (!hashMap2.containsKey(djfVar)) {
                    kr2 kr2Var3 = new kr2((byte) 1);
                    jvf jvfVar = new jvf();
                    if (!kr2Var3.isEmpty()) {
                        dc8.i();
                        throw null;
                    }
                    jvfVar.c = kr2Var3;
                    hashMap2.put(djfVar, jvfVar);
                }
                jvf jvfVar2 = (jvf) hashMap2.get(djfVar);
                Long valueOf2 = Long.valueOf(j);
                kr2 kr2Var4 = jvfVar2.c;
                Collection collection2 = (Collection) kr2Var4.get(x5eVar);
                if (collection2 == null) {
                    ArrayList arrayList2 = new ArrayList(3);
                    if (!arrayList2.add(valueOf2)) {
                        k47.b("New Collection violated the Collection spec");
                        return;
                    }
                    kr2Var4.put(x5eVar, arrayList2);
                } else {
                    collection2.add(valueOf2);
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                if (fsfVar.d(djfVar, elapsedRealtime2)) {
                    fsfVar.i.put(djfVar, Long.valueOf(elapsedRealtime2));
                    gwb.c(1, new r1e(fsfVar));
                    return;
                }
                return;
        }
    }

    public /* synthetic */ ihf(ohf ohfVar, r2e r2eVar, long j) {
        this.c = ohfVar;
        this.d = r2eVar;
        this.b = j;
    }
}
