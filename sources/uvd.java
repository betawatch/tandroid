// default package

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.android.gms.common.data.DataHolder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class uvd implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ uvd(uxf uxfVar) {
        this.a = (byte) 8;
        sof sofVar = sof.b;
        this.b = uxfVar;
    }

    /* JADX WARN: Finally extract failed */
    @Override // java.lang.Runnable
    public final void run() {
        d6e d6eVar;
        r2e r2eVar;
        double d = 50.0d;
        double d2 = 75.0d;
        int i = 3;
        m3 m3Var = null;
        long j = 0;
        switch (this.a) {
            case 0:
                bwd bwdVar = (bwd) this.b;
                ej0 ej0Var = bwdVar.d;
                ej0Var.k(0);
                pj0 pj0Var = w2e.i;
                ej0Var.j(24, pj0Var);
                bwdVar.c(pj0Var);
                return;
            case 1:
                w7e w7eVar = (w7e) this.b;
                if (w7eVar == null || (d6eVar = w7eVar.n) == null) {
                    return;
                }
                this.b = null;
                if (d6eVar.isDone()) {
                    Object obj = w7eVar.a;
                    if (obj == null) {
                        if (d6eVar.isDone()) {
                            if (g3e.h.f(w7eVar, null, w7e.h(d6eVar))) {
                                w7e.j(w7eVar);
                                return;
                            }
                            return;
                        }
                        p2e p2eVar = new p2e(w7eVar, d6eVar);
                        if (g3e.h.f(w7eVar, null, p2eVar)) {
                            try {
                                d6eVar.c(p2eVar, g4e.a);
                                return;
                            } catch (Throwable th) {
                                try {
                                    r2eVar = new r2e(th);
                                } catch (Error | Exception unused) {
                                    r2eVar = r2e.b;
                                }
                                g3e.h.f(w7eVar, p2eVar, r2eVar);
                                return;
                            }
                        }
                        obj = w7eVar.a;
                    }
                    if (obj instanceof o2e) {
                        d6eVar.cancel(((o2e) obj).a);
                        return;
                    }
                    return;
                }
                try {
                    ScheduledFuture scheduledFuture = w7eVar.r;
                    w7eVar.r = null;
                    String str = "Timed out";
                    if (scheduledFuture != null) {
                        try {
                            long abs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                            if (abs > 10) {
                                str = "Timed out (timeout delayed by " + abs + " ms after scheduled time)";
                            }
                        } catch (Throwable th2) {
                            if (g3e.h.f(w7eVar, null, new r2e(new k7e(str)))) {
                                w7e.j(w7eVar);
                            }
                            throw th2;
                        }
                    }
                    if (g3e.h.f(w7eVar, null, new r2e(new k7e(str + ": " + d6eVar.toString())))) {
                        w7e.j(w7eVar);
                    }
                    d6eVar.cancel(true);
                    return;
                } catch (Throwable th3) {
                    d6eVar.cancel(true);
                    throw th3;
                }
            case 2:
                List list = ((s7e) this.b).e;
                if (list != null) {
                    list.isEmpty();
                }
                throw null;
            case 3:
                hbf hbfVar = (hbf) this.b;
                qff qffVar = hbfVar.g;
                if (qffVar != null) {
                    hbfVar.a.a((cnf) hbfVar.c.b(qffVar).a(), xw7.z3);
                }
                hbfVar.e();
                return;
            case 4:
                lof lofVar = (lof) this.b;
                HashSet hashSet = lofVar.f;
                SharedPreferences sharedPreferences = lofVar.b;
                HashSet hashSet2 = lofVar.g;
                if (hashSet.isEmpty()) {
                    return;
                }
                long j2 = true != hashSet2.equals(hashSet) ? 86400000L : 172800000L;
                long currentTimeMillis = System.currentTimeMillis();
                long j3 = lofVar.h;
                if (j3 == 0 || currentTimeMillis - j3 >= j2) {
                    lof.i.b("Upload the feature usage report.", new Object[0]);
                    jmf l = mmf.l();
                    String str2 = lof.j;
                    l.c();
                    mmf.n((mmf) l.b, str2);
                    String str3 = lofVar.c;
                    l.c();
                    mmf.m((mmf) l.b, str3);
                    mmf mmfVar = (mmf) l.a();
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(hashSet);
                    qlf l2 = tlf.l();
                    l2.c();
                    tlf.n((tlf) l2.b, arrayList);
                    l2.c();
                    tlf.m((tlf) l2.b, mmfVar);
                    tlf tlfVar = (tlf) l2.a();
                    anf m = cnf.m();
                    m.c();
                    cnf.s((cnf) m.b, tlfVar);
                    lofVar.a.a((cnf) m.a(), xw7.R3);
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    if (!hashSet2.equals(hashSet)) {
                        hashSet2.clear();
                        hashSet2.addAll(hashSet);
                        Iterator it = hashSet2.iterator();
                        while (it.hasNext()) {
                            String num = Integer.toString(((nkf) it.next()).a);
                            String j4 = o40.j("feature_usage_timestamp_reported_feature_", num);
                            if (!sharedPreferences.contains(j4)) {
                                j4 = o40.j("feature_usage_timestamp_detected_feature_", num);
                            }
                            String j5 = o40.j("feature_usage_timestamp_reported_feature_", num);
                            if (!TextUtils.equals(j4, j5)) {
                                long j6 = j;
                                long j7 = sharedPreferences.getLong(j4, j6);
                                edit.remove(j4);
                                if (j7 != j6) {
                                    edit.putLong(j5, j7);
                                }
                                j = j6;
                            }
                        }
                    }
                    lofVar.h = currentTimeMillis;
                    edit.putLong("feature_usage_last_report_time", currentTimeMillis).apply();
                    return;
                }
                return;
            case 5:
                dnf dnfVar = (dnf) this.b;
                hcf hcfVar = hcf.f;
                HashMap hashMap = dnfVar.j;
                oqd oqdVar = (oqd) hashMap.get(hcfVar);
                if (oqdVar != null) {
                    oqd oqdVar2 = oqdVar;
                    iod iodVar = oqdVar2.a;
                    if (iodVar == null) {
                        oqd oqdVar3 = oqdVar2;
                        iod iodVar2 = new iod(oqdVar3, oqdVar3.c);
                        oqdVar2.a = iodVar2;
                        iodVar = iodVar2;
                    }
                    Iterator it2 = iodVar.iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        Object obj2 = (Collection) oqdVar.c.get(next);
                        if (obj2 == null) {
                            obj2 = new ArrayList(3);
                        }
                        List list2 = (List) obj2;
                        ArrayList arrayList2 = new ArrayList(list2 instanceof RandomAccess ? new pod(oqdVar, next, list2, null) : new m3(oqdVar, next, list2, (m3) null));
                        Collections.sort(arrayList2);
                        k8f k8fVar = new k8f();
                        int size = arrayList2.size();
                        long j8 = 0;
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj3 = arrayList2.get(i2);
                            i2++;
                            j8 = ((Long) obj3).longValue() + j8;
                        }
                        k8fVar.c = Long.valueOf((j8 / arrayList2.size()) & Long.MAX_VALUE);
                        k8fVar.a = Long.valueOf(dnf.a(arrayList2, 100.0d) & Long.MAX_VALUE);
                        k8fVar.f = Long.valueOf(dnf.a(arrayList2, d2) & Long.MAX_VALUE);
                        k8fVar.e = Long.valueOf(dnf.a(arrayList2, 50.0d) & Long.MAX_VALUE);
                        k8fVar.d = Long.valueOf(dnf.a(arrayList2, 25.0d) & Long.MAX_VALUE);
                        k8fVar.b = Long.valueOf(dnf.a(arrayList2, 0.0d) & Long.MAX_VALUE);
                        w8f w8fVar = new w8f(k8fVar);
                        int size2 = arrayList2.size();
                        eq eqVar = new eq();
                        eqVar.c = wbf.b;
                        b0e b0eVar = new b0e((byte) 4);
                        b0eVar.c = Integer.valueOf(size2 & ConnectionsManager.DEFAULT_DATACENTER_ID);
                        b0eVar.b = (f8e) next;
                        b0eVar.d = w8fVar;
                        eqVar.f = new r8e(b0eVar);
                        m0c.c(1, new ne1(dnfVar, new oy(eqVar, 0), hcfVar, dnfVar.b(), (byte) 4));
                        d2 = 75.0d;
                    }
                    hashMap.remove(hcfVar);
                    return;
                }
                return;
            case 6:
                ((mzf) this.b).g(false);
                return;
            case 7:
                DataHolder dataHolder = (DataHolder) this.b;
                int i3 = dataHolder.e;
                dataHolder.close();
                return;
            default:
                uxf uxfVar = (uxf) this.b;
                sof sofVar = sof.O1;
                HashMap hashMap2 = uxfVar.j;
                x0g x0gVar = (x0g) hashMap2.get(sofVar);
                if (x0gVar != null) {
                    x0g x0gVar2 = x0gVar;
                    ajf ajfVar = x0gVar2.a;
                    if (ajfVar == null) {
                        x0g x0gVar3 = x0gVar2;
                        ajf ajfVar2 = new ajf(x0gVar3, x0gVar3.c);
                        x0gVar2.a = ajfVar2;
                        ajfVar = ajfVar2;
                    }
                    Iterator it3 = ajfVar.iterator();
                    while (it3.hasNext()) {
                        Object next2 = it3.next();
                        Object obj4 = (Collection) x0gVar.c.get(next2);
                        if (obj4 == null) {
                            obj4 = new ArrayList(i);
                        }
                        List list3 = (List) obj4;
                        ArrayList arrayList3 = new ArrayList(list3 instanceof RandomAccess ? new cuf(x0gVar, next2, list3, m3Var) : new m3(x0gVar, next2, list3, m3Var));
                        Collections.sort(arrayList3);
                        k8f k8fVar2 = new k8f();
                        int size3 = arrayList3.size();
                        long j9 = 0;
                        int i4 = 0;
                        while (i4 < size3) {
                            Object obj5 = arrayList3.get(i4);
                            i4++;
                            j9 = ((Long) obj5).longValue() + j9;
                        }
                        k8fVar2.c = Long.valueOf((j9 / arrayList3.size()) & Long.MAX_VALUE);
                        k8fVar2.a = Long.valueOf(uxf.a(arrayList3, 100.0d) & Long.MAX_VALUE);
                        k8fVar2.f = Long.valueOf(uxf.a(arrayList3, 75.0d) & Long.MAX_VALUE);
                        k8fVar2.e = Long.valueOf(uxf.a(arrayList3, d) & Long.MAX_VALUE);
                        k8fVar2.d = Long.valueOf(uxf.a(arrayList3, 25.0d) & Long.MAX_VALUE);
                        k8fVar2.b = Long.valueOf(uxf.a(arrayList3, 0.0d) & Long.MAX_VALUE);
                        gmf gmfVar = new gmf(k8fVar2);
                        int size4 = arrayList3.size();
                        qac qacVar = new qac((byte) 4);
                        qacVar.d = ynf.b;
                        b0e b0eVar2 = new b0e((byte) 6);
                        b0eVar2.c = Integer.valueOf(size4 & ConnectionsManager.DEFAULT_DATACENTER_ID);
                        b0eVar2.b = (lbe) next2;
                        b0eVar2.d = gmfVar;
                        qacVar.h = new vbe(b0eVar2);
                        uxf uxfVar2 = uxfVar;
                        sof sofVar2 = sofVar;
                        m0c.c(1, new ne1(uxfVar2, new oy(qacVar, 0), sofVar2, uxfVar.c(), (byte) 5));
                        sofVar = sofVar2;
                        uxfVar = uxfVar2;
                        d = 50.0d;
                        i = 3;
                        m3Var = null;
                    }
                    hashMap2.remove(sofVar);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ uvd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public uvd(jod jodVar, DataHolder dataHolder) {
        this.a = (byte) 7;
        this.b = dataHolder;
    }

    public /* synthetic */ uvd() {
        this.a = (byte) 1;
    }
}
