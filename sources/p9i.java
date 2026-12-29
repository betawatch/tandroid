// default package

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class p9i implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ p9i(mki mkiVar, hyg hygVar, long j) {
        kbi kbiVar = kbi.b;
        this.c = mkiVar;
        this.d = hygVar;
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
                v9i v9iVar = (v9i) obj2;
                avg avgVar = (avg) obj;
                HashMap hashMap = v9iVar.j;
                yyh yyhVar = yyh.f;
                if (!hashMap.containsKey(yyhVar)) {
                    ir2 ir2Var = new ir2((byte) 2);
                    mdg mdgVar = new mdg();
                    if (!ir2Var.isEmpty()) {
                        s98.d();
                        throw null;
                    }
                    mdgVar.c = ir2Var;
                    hashMap.put(yyhVar, mdgVar);
                }
                mdg mdgVar2 = (mdg) hashMap.get(yyhVar);
                Long valueOf = Long.valueOf(j);
                ir2 ir2Var2 = mdgVar2.c;
                Collection collection = (Collection) ir2Var2.get(avgVar);
                if (collection == null) {
                    ArrayList arrayList = new ArrayList(3);
                    if (!arrayList.add(valueOf)) {
                        dn7.j("New Collection violated the Collection spec");
                        return;
                    } else {
                        mdgVar2.d++;
                        ir2Var2.put(avgVar, arrayList);
                    }
                } else if (collection.add(valueOf)) {
                    mdgVar2.d++;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (v9iVar.c(yyhVar, elapsedRealtime)) {
                    v9iVar.i.put(yyhVar, Long.valueOf(elapsedRealtime));
                    zkg.a(1, new o9g(v9iVar, (byte) 9));
                    return;
                }
                return;
            default:
                mki mkiVar = (mki) obj2;
                kbi kbiVar = kbi.R1;
                hyg hygVar = (hyg) obj;
                HashMap hashMap2 = mkiVar.j;
                if (!hashMap2.containsKey(kbiVar)) {
                    ir2 ir2Var3 = new ir2((byte) 1);
                    pni pniVar = new pni();
                    if (!ir2Var3.isEmpty()) {
                        s98.d();
                        throw null;
                    }
                    pniVar.c = ir2Var3;
                    hashMap2.put(kbiVar, pniVar);
                }
                pni pniVar2 = (pni) hashMap2.get(kbiVar);
                Long valueOf2 = Long.valueOf(j);
                ir2 ir2Var4 = pniVar2.c;
                Collection collection2 = (Collection) ir2Var4.get(hygVar);
                if (collection2 == null) {
                    ArrayList arrayList2 = new ArrayList(3);
                    if (!arrayList2.add(valueOf2)) {
                        dn7.j("New Collection violated the Collection spec");
                        return;
                    }
                    ir2Var4.put(hygVar, arrayList2);
                } else {
                    collection2.add(valueOf2);
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                if (mkiVar.d(kbiVar, elapsedRealtime2)) {
                    mkiVar.i.put(kbiVar, Long.valueOf(elapsedRealtime2));
                    zkg.a(1, new o9g(mkiVar));
                    return;
                }
                return;
        }
    }

    public /* synthetic */ p9i(v9i v9iVar, avg avgVar, long j) {
        this.c = v9iVar;
        this.d = avgVar;
        this.b = j;
    }
}
