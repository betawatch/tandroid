// default package

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class kjf implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ kjf(iuf iufVar, z7e z7eVar, long j) {
        flf flfVar = flf.b;
        this.c = iufVar;
        this.d = z7eVar;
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
                qjf qjfVar = (qjf) obj2;
                t4e t4eVar = (t4e) obj;
                HashMap hashMap = qjfVar.j;
                u8f u8fVar = u8f.f;
                if (!hashMap.containsKey(u8fVar)) {
                    wr2 wr2Var = new wr2((byte) 2);
                    cnd cndVar = new cnd();
                    if (!wr2Var.isEmpty()) {
                        id8.h();
                        throw null;
                    }
                    cndVar.c = wr2Var;
                    hashMap.put(u8fVar, cndVar);
                }
                cnd cndVar2 = (cnd) hashMap.get(u8fVar);
                Long valueOf = Long.valueOf(j);
                wr2 wr2Var2 = cndVar2.c;
                Collection collection = (Collection) wr2Var2.get(t4eVar);
                if (collection == null) {
                    ArrayList arrayList = new ArrayList(3);
                    if (!arrayList.add(valueOf)) {
                        i57.a("New Collection violated the Collection spec");
                        return;
                    } else {
                        cndVar2.d++;
                        wr2Var2.put(t4eVar, arrayList);
                    }
                } else if (collection.add(valueOf)) {
                    cndVar2.d++;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (qjfVar.c(u8fVar, elapsedRealtime)) {
                    qjfVar.i.put(u8fVar, Long.valueOf(elapsedRealtime));
                    j4c.c(1, new t3e(qjfVar, (byte) 4));
                    return;
                }
                return;
            default:
                iuf iufVar = (iuf) obj2;
                flf flfVar = flf.O1;
                z7e z7eVar = (z7e) obj;
                HashMap hashMap2 = iufVar.j;
                if (!hashMap2.containsKey(flfVar)) {
                    wr2 wr2Var3 = new wr2((byte) 1);
                    lxf lxfVar = new lxf();
                    if (!wr2Var3.isEmpty()) {
                        id8.h();
                        throw null;
                    }
                    lxfVar.c = wr2Var3;
                    hashMap2.put(flfVar, lxfVar);
                }
                lxf lxfVar2 = (lxf) hashMap2.get(flfVar);
                Long valueOf2 = Long.valueOf(j);
                wr2 wr2Var4 = lxfVar2.c;
                Collection collection2 = (Collection) wr2Var4.get(z7eVar);
                if (collection2 == null) {
                    ArrayList arrayList2 = new ArrayList(3);
                    if (!arrayList2.add(valueOf2)) {
                        i57.a("New Collection violated the Collection spec");
                        return;
                    }
                    wr2Var4.put(z7eVar, arrayList2);
                } else {
                    collection2.add(valueOf2);
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                if (iufVar.d(flfVar, elapsedRealtime2)) {
                    iufVar.i.put(flfVar, Long.valueOf(elapsedRealtime2));
                    j4c.c(1, new t3e(iufVar));
                    return;
                }
                return;
        }
    }

    public /* synthetic */ kjf(qjf qjfVar, t4e t4eVar, long j) {
        this.c = qjfVar;
        this.d = t4eVar;
        this.b = j;
    }
}
