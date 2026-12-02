// default package

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class cff implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ cff(aqf aqfVar, r3e r3eVar, long j) {
        ygf ygfVar = ygf.b;
        this.c = aqfVar;
        this.d = r3eVar;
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
                iff iffVar = (iff) obj2;
                l0e l0eVar = (l0e) obj;
                HashMap hashMap = iffVar.j;
                m4f m4fVar = m4f.f;
                if (!hashMap.containsKey(m4fVar)) {
                    br2 br2Var = new br2((byte) 2);
                    uid uidVar = new uid();
                    if (!br2Var.isEmpty()) {
                        zf8.d();
                        throw null;
                    }
                    uidVar.c = br2Var;
                    hashMap.put(m4fVar, uidVar);
                }
                uid uidVar2 = (uid) hashMap.get(m4fVar);
                Long valueOf = Long.valueOf(j);
                br2 br2Var2 = uidVar2.c;
                Collection collection = (Collection) br2Var2.get(l0eVar);
                if (collection == null) {
                    ArrayList arrayList = new ArrayList(3);
                    if (!arrayList.add(valueOf)) {
                        b37.c("New Collection violated the Collection spec");
                        return;
                    } else {
                        uidVar2.d++;
                        br2Var2.put(l0eVar, arrayList);
                    }
                } else if (collection.add(valueOf)) {
                    uidVar2.d++;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (iffVar.c(m4fVar, elapsedRealtime)) {
                    iffVar.i.put(m4fVar, Long.valueOf(elapsedRealtime));
                    utb.c(1, new aod(iffVar, (byte) 5));
                    return;
                }
                return;
            default:
                aqf aqfVar = (aqf) obj2;
                ygf ygfVar = ygf.O1;
                r3e r3eVar = (r3e) obj;
                HashMap hashMap2 = aqfVar.j;
                if (!hashMap2.containsKey(ygfVar)) {
                    br2 br2Var3 = new br2((byte) 1);
                    dtf dtfVar = new dtf();
                    if (!br2Var3.isEmpty()) {
                        zf8.d();
                        throw null;
                    }
                    dtfVar.c = br2Var3;
                    hashMap2.put(ygfVar, dtfVar);
                }
                dtf dtfVar2 = (dtf) hashMap2.get(ygfVar);
                Long valueOf2 = Long.valueOf(j);
                br2 br2Var4 = dtfVar2.c;
                Collection collection2 = (Collection) br2Var4.get(r3eVar);
                if (collection2 == null) {
                    ArrayList arrayList2 = new ArrayList(3);
                    if (!arrayList2.add(valueOf2)) {
                        b37.c("New Collection violated the Collection spec");
                        return;
                    }
                    br2Var4.put(r3eVar, arrayList2);
                } else {
                    collection2.add(valueOf2);
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                if (aqfVar.d(ygfVar, elapsedRealtime2)) {
                    aqfVar.i.put(ygfVar, Long.valueOf(elapsedRealtime2));
                    utb.c(1, new aod(aqfVar));
                    return;
                }
                return;
        }
    }

    public /* synthetic */ cff(iff iffVar, l0e l0eVar, long j) {
        this.c = iffVar;
        this.d = l0eVar;
        this.b = j;
    }
}
