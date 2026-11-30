// default package

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class hbf implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ hbf(fmf fmfVar, vzd vzdVar, long j) {
        ddf ddfVar = ddf.b;
        this.c = fmfVar;
        this.d = vzdVar;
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
                nbf nbfVar = (nbf) obj2;
                pwd pwdVar = (pwd) obj;
                HashMap hashMap = nbfVar.j;
                s0f s0fVar = s0f.f;
                if (!hashMap.containsKey(s0fVar)) {
                    up2 up2Var = new up2((byte) 2);
                    zed zedVar = new zed();
                    if (!up2Var.isEmpty()) {
                        q09.c();
                        throw null;
                    }
                    zedVar.c = up2Var;
                    hashMap.put(s0fVar, zedVar);
                }
                zed zedVar2 = (zed) hashMap.get(s0fVar);
                Long valueOf = Long.valueOf(j);
                up2 up2Var2 = zedVar2.c;
                Collection collection = (Collection) up2Var2.get(pwdVar);
                if (collection == null) {
                    ArrayList arrayList = new ArrayList(3);
                    if (!arrayList.add(valueOf)) {
                        l07.e("New Collection violated the Collection spec");
                        return;
                    } else {
                        zedVar2.d++;
                        up2Var2.put(pwdVar, arrayList);
                    }
                } else if (collection.add(valueOf)) {
                    zedVar2.d++;
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (nbfVar.c(s0fVar, elapsedRealtime)) {
                    nbfVar.i.put(s0fVar, Long.valueOf(elapsedRealtime));
                    mqb.c(1, new ake(nbfVar, (byte) 2));
                    return;
                }
                return;
            default:
                fmf fmfVar = (fmf) obj2;
                ddf ddfVar = ddf.O1;
                vzd vzdVar = (vzd) obj;
                HashMap hashMap2 = fmfVar.j;
                if (!hashMap2.containsKey(ddfVar)) {
                    up2 up2Var3 = new up2((byte) 1);
                    ipf ipfVar = new ipf();
                    if (!up2Var3.isEmpty()) {
                        q09.c();
                        throw null;
                    }
                    ipfVar.c = up2Var3;
                    hashMap2.put(ddfVar, ipfVar);
                }
                ipf ipfVar2 = (ipf) hashMap2.get(ddfVar);
                Long valueOf2 = Long.valueOf(j);
                up2 up2Var4 = ipfVar2.c;
                Collection collection2 = (Collection) up2Var4.get(vzdVar);
                if (collection2 == null) {
                    ArrayList arrayList2 = new ArrayList(3);
                    if (!arrayList2.add(valueOf2)) {
                        l07.e("New Collection violated the Collection spec");
                        return;
                    }
                    up2Var4.put(vzdVar, arrayList2);
                } else {
                    collection2.add(valueOf2);
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                if (fmfVar.d(ddfVar, elapsedRealtime2)) {
                    fmfVar.i.put(ddfVar, Long.valueOf(elapsedRealtime2));
                    mqb.c(1, new ake(fmfVar));
                    return;
                }
                return;
        }
    }

    public /* synthetic */ hbf(nbf nbfVar, pwd pwdVar, long j) {
        this.c = nbfVar;
        this.d = pwdVar;
        this.b = j;
    }
}
