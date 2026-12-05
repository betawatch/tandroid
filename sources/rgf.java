// default package

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class rgf implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ rgf(orf orfVar, g5e g5eVar, long j) {
        mif mifVar = mif.b;
        this.c = orfVar;
        this.d = g5eVar;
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
                xgf xgfVar = (xgf) obj2;
                a2e a2eVar = (a2e) obj;
                HashMap hashMap = xgfVar.j;
                c6f c6fVar = c6f.f;
                if (!hashMap.containsKey(c6fVar)) {
                    cr2 cr2Var = new cr2((byte) 2);
                    jkd jkdVar = new jkd();
                    if (!cr2Var.isEmpty()) {
                        ab8.i();
                        throw null;
                    }
                    jkdVar.c = cr2Var;
                    hashMap.put(c6fVar, jkdVar);
                }
                jkd jkdVar2 = (jkd) hashMap.get(c6fVar);
                Long valueOf = Long.valueOf(j);
                cr2 cr2Var2 = jkdVar2.c;
                Collection collection = (Collection) cr2Var2.get(a2eVar);
                if (collection == null) {
                    ArrayList arrayList = new ArrayList(3);
                    if (!arrayList.add(valueOf)) {
                        m37.b("New Collection violated the Collection spec");
                        return;
                    } else {
                        jkdVar2.d++;
                        cr2Var2.put(a2eVar, arrayList);
                    }
                } else if (collection.add(valueOf)) {
                    jkdVar2.d++;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (xgfVar.c(c6fVar, elapsedRealtime)) {
                    xgfVar.i.put(c6fVar, Long.valueOf(elapsedRealtime));
                    wub.c(1, new ppd(xgfVar, (byte) 5));
                    return;
                }
                return;
            default:
                orf orfVar = (orf) obj2;
                mif mifVar = mif.O1;
                g5e g5eVar = (g5e) obj;
                HashMap hashMap2 = orfVar.j;
                if (!hashMap2.containsKey(mifVar)) {
                    cr2 cr2Var3 = new cr2((byte) 1);
                    suf sufVar = new suf();
                    if (!cr2Var3.isEmpty()) {
                        ab8.i();
                        throw null;
                    }
                    sufVar.c = cr2Var3;
                    hashMap2.put(mifVar, sufVar);
                }
                suf sufVar2 = (suf) hashMap2.get(mifVar);
                Long valueOf2 = Long.valueOf(j);
                cr2 cr2Var4 = sufVar2.c;
                Collection collection2 = (Collection) cr2Var4.get(g5eVar);
                if (collection2 == null) {
                    ArrayList arrayList2 = new ArrayList(3);
                    if (!arrayList2.add(valueOf2)) {
                        m37.b("New Collection violated the Collection spec");
                        return;
                    }
                    cr2Var4.put(g5eVar, arrayList2);
                } else {
                    collection2.add(valueOf2);
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                if (orfVar.d(mifVar, elapsedRealtime2)) {
                    orfVar.i.put(mifVar, Long.valueOf(elapsedRealtime2));
                    wub.c(1, new ppd(orfVar));
                    return;
                }
                return;
        }
    }

    public /* synthetic */ rgf(xgf xgfVar, a2e a2eVar, long j) {
        this.c = xgfVar;
        this.d = a2eVar;
        this.b = j;
    }
}
