// default package

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class tbf implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ tbf(rmf rmfVar, i0e i0eVar, long j) {
        pdf pdfVar = pdf.b;
        this.c = rmfVar;
        this.d = i0eVar;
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
                zbf zbfVar = (zbf) obj2;
                cxd cxdVar = (cxd) obj;
                HashMap hashMap = zbfVar.j;
                e1f e1fVar = e1f.f;
                if (!hashMap.containsKey(e1fVar)) {
                    rq2 rq2Var = new rq2((byte) 2);
                    lfd lfdVar = new lfd();
                    if (!rq2Var.isEmpty()) {
                        vr8.c();
                        throw null;
                    }
                    lfdVar.c = rq2Var;
                    hashMap.put(e1fVar, lfdVar);
                }
                lfd lfdVar2 = (lfd) hashMap.get(e1fVar);
                Long valueOf = Long.valueOf(j);
                rq2 rq2Var2 = lfdVar2.c;
                Collection collection = (Collection) rq2Var2.get(cxdVar);
                if (collection == null) {
                    ArrayList arrayList = new ArrayList(3);
                    if (!arrayList.add(valueOf)) {
                        c17.c("New Collection violated the Collection spec");
                        return;
                    } else {
                        lfdVar2.d++;
                        rq2Var2.put(cxdVar, arrayList);
                    }
                } else if (collection.add(valueOf)) {
                    lfdVar2.d++;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (zbfVar.c(e1fVar, elapsedRealtime)) {
                    zbfVar.i.put(e1fVar, Long.valueOf(elapsedRealtime));
                    yqb.c(1, new cwd(zbfVar, (byte) 3));
                    return;
                }
                return;
            default:
                rmf rmfVar = (rmf) obj2;
                pdf pdfVar = pdf.O1;
                i0e i0eVar = (i0e) obj;
                HashMap hashMap2 = rmfVar.j;
                if (!hashMap2.containsKey(pdfVar)) {
                    rq2 rq2Var3 = new rq2((byte) 1);
                    upf upfVar = new upf();
                    if (!rq2Var3.isEmpty()) {
                        vr8.c();
                        throw null;
                    }
                    upfVar.c = rq2Var3;
                    hashMap2.put(pdfVar, upfVar);
                }
                upf upfVar2 = (upf) hashMap2.get(pdfVar);
                Long valueOf2 = Long.valueOf(j);
                rq2 rq2Var4 = upfVar2.c;
                Collection collection2 = (Collection) rq2Var4.get(i0eVar);
                if (collection2 == null) {
                    ArrayList arrayList2 = new ArrayList(3);
                    if (!arrayList2.add(valueOf2)) {
                        c17.c("New Collection violated the Collection spec");
                        return;
                    }
                    rq2Var4.put(i0eVar, arrayList2);
                } else {
                    collection2.add(valueOf2);
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                if (rmfVar.d(pdfVar, elapsedRealtime2)) {
                    rmfVar.i.put(pdfVar, Long.valueOf(elapsedRealtime2));
                    yqb.c(1, new cwd(rmfVar));
                    return;
                }
                return;
        }
    }

    public /* synthetic */ tbf(zbf zbfVar, cxd cxdVar, long j) {
        this.c = zbfVar;
        this.d = cxdVar;
        this.b = j;
    }
}
