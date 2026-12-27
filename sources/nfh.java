// default package

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class nfh implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ nfh(lqh lqhVar, f4g f4gVar, long j) {
        jhh jhhVar = jhh.b;
        this.c = lqhVar;
        this.d = f4gVar;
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
                tfh tfhVar = (tfh) obj2;
                y0g y0gVar = (y0g) obj;
                HashMap hashMap = tfhVar.j;
                y4h y4hVar = y4h.f;
                if (!hashMap.containsKey(y4hVar)) {
                    wt2 wt2Var = new wt2((byte) 2);
                    ljf ljfVar = new ljf();
                    if (!wt2Var.isEmpty()) {
                        lf8.d();
                        throw null;
                    }
                    ljfVar.c = wt2Var;
                    hashMap.put(y4hVar, ljfVar);
                }
                ljf ljfVar2 = (ljf) hashMap.get(y4hVar);
                Long valueOf = Long.valueOf(j);
                wt2 wt2Var2 = ljfVar2.c;
                Collection collection = (Collection) wt2Var2.get(y0gVar);
                if (collection == null) {
                    ArrayList arrayList = new ArrayList(3);
                    if (!arrayList.add(valueOf)) {
                        bt7.j("New Collection violated the Collection spec");
                        return;
                    } else {
                        ljfVar2.d++;
                        wt2Var2.put(y0gVar, arrayList);
                    }
                } else if (collection.add(valueOf)) {
                    ljfVar2.d++;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (tfhVar.c(y4hVar, elapsedRealtime)) {
                    tfhVar.i.put(y4hVar, Long.valueOf(elapsedRealtime));
                    kuf.a(1, new mof(tfhVar, (byte) 5));
                    return;
                }
                return;
            default:
                lqh lqhVar = (lqh) obj2;
                jhh jhhVar = jhh.R1;
                f4g f4gVar = (f4g) obj;
                HashMap hashMap2 = lqhVar.j;
                if (!hashMap2.containsKey(jhhVar)) {
                    wt2 wt2Var3 = new wt2((byte) 1);
                    oth othVar = new oth();
                    if (!wt2Var3.isEmpty()) {
                        lf8.d();
                        throw null;
                    }
                    othVar.c = wt2Var3;
                    hashMap2.put(jhhVar, othVar);
                }
                oth othVar2 = (oth) hashMap2.get(jhhVar);
                Long valueOf2 = Long.valueOf(j);
                wt2 wt2Var4 = othVar2.c;
                Collection collection2 = (Collection) wt2Var4.get(f4gVar);
                if (collection2 == null) {
                    ArrayList arrayList2 = new ArrayList(3);
                    if (!arrayList2.add(valueOf2)) {
                        bt7.j("New Collection violated the Collection spec");
                        return;
                    }
                    wt2Var4.put(f4gVar, arrayList2);
                } else {
                    collection2.add(valueOf2);
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                if (lqhVar.d(jhhVar, elapsedRealtime2)) {
                    lqhVar.i.put(jhhVar, Long.valueOf(elapsedRealtime2));
                    kuf.a(1, new mof(lqhVar));
                    return;
                }
                return;
        }
    }

    public /* synthetic */ nfh(tfh tfhVar, y0g y0gVar, long j) {
        this.c = tfhVar;
        this.d = y0gVar;
        this.b = j;
    }
}
