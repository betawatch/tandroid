// default package

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class ojf implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ojf(muf mufVar, d8e d8eVar, long j) {
        jlf jlfVar = jlf.b;
        this.c = mufVar;
        this.d = d8eVar;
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
                ujf ujfVar = (ujf) obj2;
                x4e x4eVar = (x4e) obj;
                HashMap hashMap = ujfVar.j;
                y8f y8fVar = y8f.f;
                if (!hashMap.containsKey(y8fVar)) {
                    wr2 wr2Var = new wr2((byte) 2);
                    gnd gndVar = new gnd();
                    if (!wr2Var.isEmpty()) {
                        ld8.h();
                        throw null;
                    }
                    gndVar.c = wr2Var;
                    hashMap.put(y8fVar, gndVar);
                }
                gnd gndVar2 = (gnd) hashMap.get(y8fVar);
                Long valueOf = Long.valueOf(j);
                wr2 wr2Var2 = gndVar2.c;
                Collection collection = (Collection) wr2Var2.get(x4eVar);
                if (collection == null) {
                    ArrayList arrayList = new ArrayList(3);
                    if (!arrayList.add(valueOf)) {
                        l57.a("New Collection violated the Collection spec");
                        return;
                    } else {
                        gndVar2.d++;
                        wr2Var2.put(x4eVar, arrayList);
                    }
                } else if (collection.add(valueOf)) {
                    gndVar2.d++;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (ujfVar.c(y8fVar, elapsedRealtime)) {
                    ujfVar.i.put(y8fVar, Long.valueOf(elapsedRealtime));
                    n4c.c(1, new x3e(ujfVar, (byte) 4));
                    return;
                }
                return;
            default:
                muf mufVar = (muf) obj2;
                jlf jlfVar = jlf.O1;
                d8e d8eVar = (d8e) obj;
                HashMap hashMap2 = mufVar.j;
                if (!hashMap2.containsKey(jlfVar)) {
                    wr2 wr2Var3 = new wr2((byte) 1);
                    pxf pxfVar = new pxf();
                    if (!wr2Var3.isEmpty()) {
                        ld8.h();
                        throw null;
                    }
                    pxfVar.c = wr2Var3;
                    hashMap2.put(jlfVar, pxfVar);
                }
                pxf pxfVar2 = (pxf) hashMap2.get(jlfVar);
                Long valueOf2 = Long.valueOf(j);
                wr2 wr2Var4 = pxfVar2.c;
                Collection collection2 = (Collection) wr2Var4.get(d8eVar);
                if (collection2 == null) {
                    ArrayList arrayList2 = new ArrayList(3);
                    if (!arrayList2.add(valueOf2)) {
                        l57.a("New Collection violated the Collection spec");
                        return;
                    }
                    wr2Var4.put(d8eVar, arrayList2);
                } else {
                    collection2.add(valueOf2);
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                if (mufVar.d(jlfVar, elapsedRealtime2)) {
                    mufVar.i.put(jlfVar, Long.valueOf(elapsedRealtime2));
                    n4c.c(1, new x3e(mufVar));
                    return;
                }
                return;
        }
    }

    public /* synthetic */ ojf(ujf ujfVar, x4e x4eVar, long j) {
        this.c = ujfVar;
        this.d = x4eVar;
        this.b = j;
    }
}
