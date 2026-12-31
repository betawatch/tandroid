// default package

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class bhi implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ bhi(xri xriVar, v5h v5hVar, long j) {
        xii xiiVar = xii.b;
        this.c = xriVar;
        this.d = v5hVar;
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
                hhi hhiVar = (hhi) obj2;
                o2h o2hVar = (o2h) obj;
                HashMap hashMap = hhiVar.j;
                m6i m6iVar = m6i.f;
                if (!hashMap.containsKey(m6iVar)) {
                    sp2 sp2Var = new sp2((byte) 2);
                    blg blgVar = new blg();
                    if (!sp2Var.isEmpty()) {
                        h58.d();
                        throw null;
                    }
                    blgVar.c = sp2Var;
                    hashMap.put(m6iVar, blgVar);
                }
                blg blgVar2 = (blg) hashMap.get(m6iVar);
                Long valueOf = Long.valueOf(j);
                sp2 sp2Var2 = blgVar2.c;
                Collection collection = (Collection) sp2Var2.get(o2hVar);
                if (collection == null) {
                    ArrayList arrayList = new ArrayList(3);
                    if (!arrayList.add(valueOf)) {
                        xi7.j("New Collection violated the Collection spec");
                        return;
                    } else {
                        blgVar2.d++;
                        sp2Var2.put(o2hVar, arrayList);
                    }
                } else if (collection.add(valueOf)) {
                    blgVar2.d++;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (hhiVar.c(m6iVar, elapsedRealtime)) {
                    hhiVar.i.put(m6iVar, Long.valueOf(elapsedRealtime));
                    emg.a(1, new cgg(hhiVar, (byte) 11));
                    return;
                }
                return;
            default:
                xri xriVar = (xri) obj2;
                xii xiiVar = xii.R1;
                v5h v5hVar = (v5h) obj;
                HashMap hashMap2 = xriVar.j;
                if (!hashMap2.containsKey(xiiVar)) {
                    sp2 sp2Var3 = new sp2((byte) 1);
                    avi aviVar = new avi();
                    if (!sp2Var3.isEmpty()) {
                        h58.d();
                        throw null;
                    }
                    aviVar.c = sp2Var3;
                    hashMap2.put(xiiVar, aviVar);
                }
                avi aviVar2 = (avi) hashMap2.get(xiiVar);
                Long valueOf2 = Long.valueOf(j);
                sp2 sp2Var4 = aviVar2.c;
                Collection collection2 = (Collection) sp2Var4.get(v5hVar);
                if (collection2 == null) {
                    ArrayList arrayList2 = new ArrayList(3);
                    if (!arrayList2.add(valueOf2)) {
                        xi7.j("New Collection violated the Collection spec");
                        return;
                    }
                    sp2Var4.put(v5hVar, arrayList2);
                } else {
                    collection2.add(valueOf2);
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                if (xriVar.d(xiiVar, elapsedRealtime2)) {
                    xriVar.i.put(xiiVar, Long.valueOf(elapsedRealtime2));
                    emg.a(1, new cgg(xriVar));
                    return;
                }
                return;
        }
    }

    public /* synthetic */ bhi(hhi hhiVar, o2h o2hVar, long j) {
        this.c = hhiVar;
        this.d = o2hVar;
        this.b = j;
    }
}
