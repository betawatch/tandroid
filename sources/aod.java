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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class aod implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ aod(aqf aqfVar) {
        this.a = (byte) 8;
        ygf ygfVar = ygf.b;
        this.b = aqfVar;
    }

    /* JADX WARN: Finally extract failed */
    @Override // java.lang.Runnable
    public final void run() {
        iyd iydVar;
        vud vudVar;
        double d = 75.0d;
        int i = 3;
        m3 m3Var = null;
        long j = 0;
        switch (this.a) {
            case 0:
                hod hodVar = (hod) this.b;
                si0 si0Var = hodVar.e;
                si0Var.k(0);
                ej0 ej0Var = avd.i;
                si0Var.j(24, hodVar.d, ej0Var);
                hodVar.c(ej0Var);
                return;
            case 1:
                c0e c0eVar = (c0e) this.b;
                if (c0eVar == null || (iydVar = c0eVar.n) == null) {
                    return;
                }
                this.b = null;
                if (iydVar.isDone()) {
                    Object obj = c0eVar.a;
                    if (obj == null) {
                        if (iydVar.isDone()) {
                            if (kvd.h.f(c0eVar, null, c0e.h(iydVar))) {
                                c0e.j(c0eVar);
                                return;
                            }
                            return;
                        }
                        tud tudVar = new tud(c0eVar, iydVar);
                        if (kvd.h.f(c0eVar, null, tudVar)) {
                            try {
                                iydVar.c(tudVar, kwd.a);
                                return;
                            } catch (Throwable th) {
                                try {
                                    vudVar = new vud(th);
                                } catch (Error | Exception unused) {
                                    vudVar = vud.b;
                                }
                                kvd.h.f(c0eVar, tudVar, vudVar);
                                return;
                            }
                        }
                        obj = c0eVar.a;
                    }
                    if (obj instanceof sud) {
                        iydVar.cancel(((sud) obj).a);
                        return;
                    }
                    return;
                }
                try {
                    ScheduledFuture scheduledFuture = c0eVar.r;
                    c0eVar.r = null;
                    String str = "Timed out";
                    if (scheduledFuture != null) {
                        try {
                            long abs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                            if (abs > 10) {
                                str = "Timed out (timeout delayed by " + abs + " ms after scheduled time)";
                            }
                        } catch (Throwable th2) {
                            if (kvd.h.f(c0eVar, null, new vud(new qzd(str)))) {
                                c0e.j(c0eVar);
                            }
                            throw th2;
                        }
                    }
                    if (kvd.h.f(c0eVar, null, new vud(new qzd(str + ": " + iydVar.toString())))) {
                        c0e.j(c0eVar);
                    }
                    iydVar.cancel(true);
                    return;
                } catch (Throwable th3) {
                    iydVar.cancel(true);
                    throw th3;
                }
            case 2:
                List list = ((yzd) this.b).e;
                if (list != null) {
                    list.isEmpty();
                }
                throw null;
            case 3:
                m3f m3fVar = (m3f) this.b;
                v7f v7fVar = m3fVar.g;
                if (v7fVar != null) {
                    m3fVar.a.a((hff) m3fVar.c.b(v7fVar).a(), es7.z3);
                }
                m3fVar.e();
                return;
            case 4:
                rgf rgfVar = (rgf) this.b;
                HashSet hashSet = rgfVar.f;
                SharedPreferences sharedPreferences = rgfVar.b;
                HashSet hashSet2 = rgfVar.g;
                if (hashSet.isEmpty()) {
                    return;
                }
                long j2 = true != hashSet2.equals(hashSet) ? 86400000L : 172800000L;
                long currentTimeMillis = System.currentTimeMillis();
                long j3 = rgfVar.h;
                if (j3 == 0 || currentTimeMillis - j3 >= j2) {
                    rgf.i.b("Upload the feature usage report.", new Object[0]);
                    pef l = sef.l();
                    String str2 = rgf.j;
                    l.c();
                    sef.n((sef) l.b, str2);
                    String str3 = rgfVar.c;
                    l.c();
                    sef.m((sef) l.b, str3);
                    sef sefVar = (sef) l.a();
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(hashSet);
                    wdf l2 = zdf.l();
                    l2.c();
                    zdf.n((zdf) l2.b, arrayList);
                    l2.c();
                    zdf.m((zdf) l2.b, sefVar);
                    zdf zdfVar = (zdf) l2.a();
                    fff m = hff.m();
                    m.c();
                    hff.s((hff) m.b, zdfVar);
                    rgfVar.a.a((hff) m.a(), es7.R3);
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    if (!hashSet2.equals(hashSet)) {
                        hashSet2.clear();
                        hashSet2.addAll(hashSet);
                        Iterator it = hashSet2.iterator();
                        while (it.hasNext()) {
                            String num = Integer.toString(((tcf) it.next()).a);
                            String i2 = z00.i("feature_usage_timestamp_reported_feature_", num);
                            if (!sharedPreferences.contains(i2)) {
                                i2 = z00.i("feature_usage_timestamp_detected_feature_", num);
                            }
                            String i3 = z00.i("feature_usage_timestamp_reported_feature_", num);
                            if (!TextUtils.equals(i2, i3)) {
                                long j4 = j;
                                long j5 = sharedPreferences.getLong(i2, j4);
                                edit.remove(i2);
                                if (j5 != j4) {
                                    edit.putLong(i3, j5);
                                }
                                j = j4;
                            }
                        }
                    }
                    rgfVar.h = currentTimeMillis;
                    edit.putLong("feature_usage_last_report_time", currentTimeMillis).apply();
                    return;
                }
                return;
            case 5:
                iff iffVar = (iff) this.b;
                m4f m4fVar = m4f.f;
                HashMap hashMap = iffVar.j;
                uid uidVar = (uid) hashMap.get(m4fVar);
                if (uidVar != null) {
                    uid uidVar2 = uidVar;
                    ogd ogdVar = uidVar2.a;
                    if (ogdVar == null) {
                        uid uidVar3 = uidVar2;
                        ogd ogdVar2 = new ogd(uidVar3, uidVar3.c);
                        uidVar2.a = ogdVar2;
                        ogdVar = ogdVar2;
                    }
                    Iterator it2 = ogdVar.iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        Object obj2 = (Collection) uidVar.c.get(next);
                        if (obj2 == null) {
                            obj2 = new ArrayList(3);
                        }
                        List list2 = (List) obj2;
                        ArrayList arrayList2 = new ArrayList(list2 instanceof RandomAccess ? new vgd(uidVar, next, list2, null) : new m3(uidVar, next, list2, (m3) null));
                        Collections.sort(arrayList2);
                        p0f p0fVar = new p0f();
                        int size = arrayList2.size();
                        long j6 = 0;
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj3 = arrayList2.get(i4);
                            i4++;
                            j6 = ((Long) obj3).longValue() + j6;
                        }
                        p0fVar.c = Long.valueOf((j6 / arrayList2.size()) & Long.MAX_VALUE);
                        p0fVar.a = Long.valueOf(iff.a(arrayList2, 100.0d) & Long.MAX_VALUE);
                        p0fVar.f = Long.valueOf(iff.a(arrayList2, d) & Long.MAX_VALUE);
                        p0fVar.e = Long.valueOf(iff.a(arrayList2, 50.0d) & Long.MAX_VALUE);
                        p0fVar.d = Long.valueOf(iff.a(arrayList2, 25.0d) & Long.MAX_VALUE);
                        p0fVar.b = Long.valueOf(iff.a(arrayList2, 0.0d) & Long.MAX_VALUE);
                        b1f b1fVar = new b1f(p0fVar);
                        int size2 = arrayList2.size();
                        qp qpVar = new qp();
                        qpVar.c = b4f.b;
                        nyd nydVar = new nyd((byte) 1);
                        nydVar.c = Integer.valueOf(size2 & ConnectionsManager.DEFAULT_DATACENTER_ID);
                        nydVar.b = (l0e) next;
                        nydVar.d = b1fVar;
                        qpVar.f = new x0e(nydVar);
                        utb.c(1, new de1(iffVar, new dy(qpVar, 0), m4fVar, iffVar.b(), (byte) 4));
                        d = 75.0d;
                    }
                    hashMap.remove(m4fVar);
                    return;
                }
                return;
            case 6:
                ((srf) this.b).g(false);
                return;
            case 7:
                DataHolder dataHolder = (DataHolder) this.b;
                int i5 = dataHolder.e;
                dataHolder.close();
                return;
            default:
                aqf aqfVar = (aqf) this.b;
                ygf ygfVar = ygf.O1;
                HashMap hashMap2 = aqfVar.j;
                dtf dtfVar = (dtf) hashMap2.get(ygfVar);
                if (dtfVar != null) {
                    dtf dtfVar2 = dtfVar;
                    gbf gbfVar = dtfVar2.a;
                    if (gbfVar == null) {
                        dtf dtfVar3 = dtfVar2;
                        gbf gbfVar2 = new gbf(dtfVar3, dtfVar3.c);
                        dtfVar2.a = gbfVar2;
                        gbfVar = gbfVar2;
                    }
                    Iterator it3 = gbfVar.iterator();
                    while (it3.hasNext()) {
                        Object next2 = it3.next();
                        Object obj4 = (Collection) dtfVar.c.get(next2);
                        if (obj4 == null) {
                            obj4 = new ArrayList(i);
                        }
                        List list3 = (List) obj4;
                        ArrayList arrayList3 = new ArrayList(list3 instanceof RandomAccess ? new imf(dtfVar, next2, list3, m3Var) : new m3(dtfVar, next2, list3, m3Var));
                        Collections.sort(arrayList3);
                        p0f p0fVar2 = new p0f();
                        int size3 = arrayList3.size();
                        long j7 = 0;
                        int i6 = 0;
                        while (i6 < size3) {
                            Object obj5 = arrayList3.get(i6);
                            i6++;
                            j7 = ((Long) obj5).longValue() + j7;
                        }
                        p0fVar2.c = Long.valueOf((j7 / arrayList3.size()) & Long.MAX_VALUE);
                        p0fVar2.a = Long.valueOf(aqf.a(arrayList3, 100.0d) & Long.MAX_VALUE);
                        p0fVar2.f = Long.valueOf(aqf.a(arrayList3, 75.0d) & Long.MAX_VALUE);
                        p0fVar2.e = Long.valueOf(aqf.a(arrayList3, 50.0d) & Long.MAX_VALUE);
                        p0fVar2.d = Long.valueOf(aqf.a(arrayList3, 25.0d) & Long.MAX_VALUE);
                        p0fVar2.b = Long.valueOf(aqf.a(arrayList3, 0.0d) & Long.MAX_VALUE);
                        mef mefVar = new mef(p0fVar2);
                        int size4 = arrayList3.size();
                        zf4 zf4Var = new zf4();
                        zf4Var.c = egf.b;
                        nyd nydVar2 = new nyd((byte) 3);
                        nydVar2.c = Integer.valueOf(size4 & ConnectionsManager.DEFAULT_DATACENTER_ID);
                        nydVar2.b = (r3e) next2;
                        nydVar2.d = mefVar;
                        zf4Var.h = new b4e(nydVar2);
                        aqf aqfVar2 = aqfVar;
                        ygf ygfVar2 = ygfVar;
                        utb.c(1, new de1(aqfVar2, new dy(zf4Var, 0), ygfVar2, aqfVar.c(), (byte) 5));
                        ygfVar = ygfVar2;
                        aqfVar = aqfVar2;
                        i = 3;
                        m3Var = null;
                    }
                    hashMap2.remove(ygfVar);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ aod(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public aod(pgd pgdVar, DataHolder dataHolder) {
        this.a = (byte) 7;
        this.b = dataHolder;
    }

    public /* synthetic */ aod() {
        this.a = (byte) 1;
    }
}
