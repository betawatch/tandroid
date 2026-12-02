// default package

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final /* synthetic */ class cef implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ cef(apf apfVar, r2e r2eVar, long j) {
        yff yffVar = yff.b;
        this.c = apfVar;
        this.d = r2eVar;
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
                ief iefVar = (ief) obj2;
                lzd lzdVar = (lzd) obj;
                HashMap hashMap = iefVar.j;
                o3f o3fVar = o3f.f;
                if (!hashMap.containsKey(o3fVar)) {
                    oq2 oq2Var = new oq2((byte) 2);
                    vhd vhdVar = new vhd();
                    if (!oq2Var.isEmpty()) {
                        af8.d();
                        throw null;
                    }
                    vhdVar.c = oq2Var;
                    hashMap.put(o3fVar, vhdVar);
                }
                vhd vhdVar2 = (vhd) hashMap.get(o3fVar);
                Long valueOf = Long.valueOf(j);
                oq2 oq2Var2 = vhdVar2.c;
                Collection collection = (Collection) oq2Var2.get(lzdVar);
                if (collection == null) {
                    ArrayList arrayList = new ArrayList(3);
                    if (!arrayList.add(valueOf)) {
                        h27.c("New Collection violated the Collection spec");
                        return;
                    } else {
                        vhdVar2.d++;
                        oq2Var2.put(lzdVar, arrayList);
                    }
                } else if (collection.add(valueOf)) {
                    vhdVar2.d++;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (iefVar.c(o3fVar, elapsedRealtime)) {
                    iefVar.i.put(o3fVar, Long.valueOf(elapsedRealtime));
                    psb.c(1, new and(iefVar, (byte) 5));
                    return;
                }
                return;
            default:
                apf apfVar = (apf) obj2;
                yff yffVar = yff.O1;
                r2e r2eVar = (r2e) obj;
                HashMap hashMap2 = apfVar.j;
                if (!hashMap2.containsKey(yffVar)) {
                    oq2 oq2Var3 = new oq2((byte) 1);
                    dsf dsfVar = new dsf();
                    if (!oq2Var3.isEmpty()) {
                        af8.d();
                        throw null;
                    }
                    dsfVar.c = oq2Var3;
                    hashMap2.put(yffVar, dsfVar);
                }
                dsf dsfVar2 = (dsf) hashMap2.get(yffVar);
                Long valueOf2 = Long.valueOf(j);
                oq2 oq2Var4 = dsfVar2.c;
                Collection collection2 = (Collection) oq2Var4.get(r2eVar);
                if (collection2 == null) {
                    ArrayList arrayList2 = new ArrayList(3);
                    if (!arrayList2.add(valueOf2)) {
                        h27.c("New Collection violated the Collection spec");
                        return;
                    }
                    oq2Var4.put(r2eVar, arrayList2);
                } else {
                    collection2.add(valueOf2);
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                if (apfVar.d(yffVar, elapsedRealtime2)) {
                    apfVar.i.put(yffVar, Long.valueOf(elapsedRealtime2));
                    psb.c(1, new and(apfVar));
                    return;
                }
                return;
        }
    }

    public /* synthetic */ cef(ief iefVar, lzd lzdVar, long j) {
        this.c = iefVar;
        this.d = lzdVar;
        this.b = j;
    }
}
