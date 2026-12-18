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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class cee implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ cee(s4g s4gVar) {
        this.a = (byte) 7;
        qvf qvfVar = qvf.b;
        this.b = s4gVar;
    }

    /* JADX WARN: Finally extract failed */
    @Override // java.lang.Runnable
    public final void run() {
        zce zceVar;
        n9e n9eVar;
        double d = 75.0d;
        int i = 3;
        m3 m3Var = null;
        long j = 0;
        switch (this.a) {
            case 0:
                tee teeVar = (tee) this.b;
                if (teeVar == null || (zceVar = teeVar.n) == null) {
                    return;
                }
                this.b = null;
                if (zceVar.isDone()) {
                    Object obj = teeVar.a;
                    if (obj == null) {
                        if (zceVar.isDone()) {
                            if (cae.h.f(teeVar, null, tee.h(zceVar))) {
                                tee.j(teeVar);
                                return;
                            }
                            return;
                        }
                        l9e l9eVar = new l9e(teeVar, zceVar);
                        if (cae.h.f(teeVar, null, l9eVar)) {
                            try {
                                zceVar.c(l9eVar, cbe.a);
                                return;
                            } catch (Throwable th) {
                                try {
                                    n9eVar = new n9e(th);
                                } catch (Error | Exception unused) {
                                    n9eVar = n9e.b;
                                }
                                cae.h.f(teeVar, l9eVar, n9eVar);
                                return;
                            }
                        }
                        obj = teeVar.a;
                    }
                    if (obj instanceof k9e) {
                        zceVar.cancel(((k9e) obj).a);
                        return;
                    }
                    return;
                }
                try {
                    ScheduledFuture scheduledFuture = teeVar.r;
                    teeVar.r = null;
                    String str = "Timed out";
                    if (scheduledFuture != null) {
                        try {
                            long abs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                            if (abs > 10) {
                                str = "Timed out (timeout delayed by " + abs + " ms after scheduled time)";
                            }
                        } catch (Throwable th2) {
                            if (cae.h.f(teeVar, null, new n9e(new hee(str)))) {
                                tee.j(teeVar);
                            }
                            throw th2;
                        }
                    }
                    if (cae.h.f(teeVar, null, new n9e(new hee(str + ": " + zceVar.toString())))) {
                        tee.j(teeVar);
                    }
                    zceVar.cancel(true);
                    return;
                } catch (Throwable th3) {
                    zceVar.cancel(true);
                    throw th3;
                }
            case 1:
                List list = ((pee) this.b).e;
                if (list != null) {
                    list.isEmpty();
                }
                throw null;
            case 2:
                fif fifVar = (fif) this.b;
                nmf nmfVar = fifVar.g;
                if (nmfVar != null) {
                    fifVar.a.a((ztf) fifVar.c.b(nmfVar).a(), v18.z3);
                }
                fifVar.e();
                return;
            case 3:
                jvf jvfVar = (jvf) this.b;
                HashSet hashSet = jvfVar.f;
                SharedPreferences sharedPreferences = jvfVar.b;
                HashSet hashSet2 = jvfVar.g;
                if (hashSet.isEmpty()) {
                    return;
                }
                long j2 = true != hashSet2.equals(hashSet) ? 86400000L : 172800000L;
                long currentTimeMillis = System.currentTimeMillis();
                long j3 = jvfVar.h;
                if (j3 == 0 || currentTimeMillis - j3 >= j2) {
                    jvf.i.b("Upload the feature usage report.", new Object[0]);
                    gtf l = jtf.l();
                    String str2 = jvf.j;
                    l.c();
                    jtf.n((jtf) l.b, str2);
                    String str3 = jvfVar.c;
                    l.c();
                    jtf.m((jtf) l.b, str3);
                    jtf jtfVar = (jtf) l.a();
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(hashSet);
                    osf l2 = qsf.l();
                    l2.c();
                    qsf.n((qsf) l2.b, arrayList);
                    l2.c();
                    qsf.m((qsf) l2.b, jtfVar);
                    qsf qsfVar = (qsf) l2.a();
                    xtf m = ztf.m();
                    m.c();
                    ztf.s((ztf) m.b, qsfVar);
                    jvfVar.a.a((ztf) m.a(), v18.R3);
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    if (!hashSet2.equals(hashSet)) {
                        hashSet2.clear();
                        hashSet2.addAll(hashSet);
                        Iterator it = hashSet2.iterator();
                        while (it.hasNext()) {
                            String num = Integer.toString(((krf) it.next()).a);
                            String i2 = y40.i("feature_usage_timestamp_reported_feature_", num);
                            if (!sharedPreferences.contains(i2)) {
                                i2 = y40.i("feature_usage_timestamp_detected_feature_", num);
                            }
                            String i3 = y40.i("feature_usage_timestamp_reported_feature_", num);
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
                    jvfVar.h = currentTimeMillis;
                    edit.putLong("feature_usage_last_report_time", currentTimeMillis).apply();
                    return;
                }
                return;
            case 4:
                auf aufVar = (auf) this.b;
                fjf fjfVar = fjf.f;
                HashMap hashMap = aufVar.j;
                qxd qxdVar = (qxd) hashMap.get(fjfVar);
                if (qxdVar != null) {
                    qxd qxdVar2 = qxdVar;
                    nvd nvdVar = qxdVar2.a;
                    if (nvdVar == null) {
                        qxd qxdVar3 = qxdVar2;
                        nvd nvdVar2 = new nvd(qxdVar3, qxdVar3.c);
                        qxdVar2.a = nvdVar2;
                        nvdVar = nvdVar2;
                    }
                    Iterator it2 = nvdVar.iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        Object obj2 = (Collection) qxdVar.c.get(next);
                        if (obj2 == null) {
                            obj2 = new ArrayList(3);
                        }
                        List list2 = (List) obj2;
                        ArrayList arrayList2 = new ArrayList(list2 instanceof RandomAccess ? new uvd(qxdVar, next, list2, null) : new m3(qxdVar, next, list2, (m3) null));
                        Collections.sort(arrayList2);
                        iff iffVar = new iff();
                        int size = arrayList2.size();
                        long j6 = 0;
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj3 = arrayList2.get(i4);
                            i4++;
                            j6 = ((Long) obj3).longValue() + j6;
                        }
                        iffVar.c = Long.valueOf((j6 / arrayList2.size()) & Long.MAX_VALUE);
                        iffVar.a = Long.valueOf(auf.a(arrayList2, 100.0d) & Long.MAX_VALUE);
                        iffVar.f = Long.valueOf(auf.a(arrayList2, d) & Long.MAX_VALUE);
                        iffVar.e = Long.valueOf(auf.a(arrayList2, 50.0d) & Long.MAX_VALUE);
                        iffVar.d = Long.valueOf(auf.a(arrayList2, 25.0d) & Long.MAX_VALUE);
                        iffVar.b = Long.valueOf(auf.a(arrayList2, 0.0d) & Long.MAX_VALUE);
                        uff uffVar = new uff(iffVar);
                        int size2 = arrayList2.size();
                        fq fqVar = new fq();
                        fqVar.c = uif.b;
                        r2e r2eVar = new r2e((byte) 7);
                        r2eVar.c = Integer.valueOf(size2 & ConnectionsManager.DEFAULT_DATACENTER_ID);
                        r2eVar.b = (cfe) next;
                        r2eVar.d = uffVar;
                        fqVar.f = new ofe(r2eVar);
                        mke.a(1, new if1(aufVar, new ty(fqVar, 0), fjfVar, aufVar.b(), (byte) 4));
                        d = 75.0d;
                    }
                    hashMap.remove(fjfVar);
                    return;
                }
                return;
            case 5:
                ((k6g) this.b).g(false);
                return;
            case 6:
                DataHolder dataHolder = (DataHolder) this.b;
                int i5 = dataHolder.e;
                dataHolder.close();
                return;
            default:
                s4g s4gVar = (s4g) this.b;
                qvf qvfVar = qvf.R1;
                HashMap hashMap2 = s4gVar.j;
                v7g v7gVar = (v7g) hashMap2.get(qvfVar);
                if (v7gVar != null) {
                    v7g v7gVar2 = v7gVar;
                    xpf xpfVar = v7gVar2.a;
                    if (xpfVar == null) {
                        v7g v7gVar3 = v7gVar2;
                        xpf xpfVar2 = new xpf(v7gVar3, v7gVar3.c);
                        v7gVar2.a = xpfVar2;
                        xpfVar = xpfVar2;
                    }
                    Iterator it3 = xpfVar.iterator();
                    while (it3.hasNext()) {
                        Object next2 = it3.next();
                        Object obj4 = (Collection) v7gVar.c.get(next2);
                        if (obj4 == null) {
                            obj4 = new ArrayList(i);
                        }
                        List list3 = (List) obj4;
                        ArrayList arrayList3 = new ArrayList(list3 instanceof RandomAccess ? new a1g(v7gVar, next2, list3, m3Var) : new m3(v7gVar, next2, list3, m3Var));
                        Collections.sort(arrayList3);
                        iff iffVar2 = new iff();
                        int size3 = arrayList3.size();
                        long j7 = 0;
                        int i6 = 0;
                        while (i6 < size3) {
                            Object obj5 = arrayList3.get(i6);
                            i6++;
                            j7 = ((Long) obj5).longValue() + j7;
                        }
                        iffVar2.c = Long.valueOf((j7 / arrayList3.size()) & Long.MAX_VALUE);
                        iffVar2.a = Long.valueOf(s4g.a(arrayList3, 100.0d) & Long.MAX_VALUE);
                        iffVar2.f = Long.valueOf(s4g.a(arrayList3, 75.0d) & Long.MAX_VALUE);
                        iffVar2.e = Long.valueOf(s4g.a(arrayList3, 50.0d) & Long.MAX_VALUE);
                        iffVar2.d = Long.valueOf(s4g.a(arrayList3, 25.0d) & Long.MAX_VALUE);
                        iffVar2.b = Long.valueOf(s4g.a(arrayList3, 0.0d) & Long.MAX_VALUE);
                        dtf dtfVar = new dtf(iffVar2);
                        int size4 = arrayList3.size();
                        wk4 wk4Var = new wk4();
                        wk4Var.c = wuf.b;
                        r2e r2eVar2 = new r2e((byte) 9);
                        r2eVar2.c = Integer.valueOf(size4 & ConnectionsManager.DEFAULT_DATACENTER_ID);
                        r2eVar2.b = (jie) next2;
                        r2eVar2.d = dtfVar;
                        wk4Var.h = new tie(r2eVar2);
                        s4g s4gVar2 = s4gVar;
                        qvf qvfVar2 = qvfVar;
                        mke.a(1, new if1(s4gVar2, new ty(wk4Var, 0), qvfVar2, s4gVar.c(), (byte) 5));
                        qvfVar = qvfVar2;
                        s4gVar = s4gVar2;
                        m3Var = null;
                        i = 3;
                    }
                    hashMap2.remove(qvfVar);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ cee(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public cee(ovd ovdVar, DataHolder dataHolder) {
        this.a = (byte) 6;
        this.b = dataHolder;
    }

    public /* synthetic */ cee() {
        this.a = (byte) 0;
    }
}
