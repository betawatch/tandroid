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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class v3e implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ v3e(kuf kufVar) {
        this.a = (byte) 7;
        hlf hlfVar = hlf.b;
        this.b = kufVar;
    }

    /* JADX WARN: Finally extract failed */
    @Override // java.lang.Runnable
    public final void run() {
        s2e s2eVar;
        fzd fzdVar;
        int i = 3;
        m3 m3Var = null;
        long j = 0;
        switch (this.a) {
            case 0:
                m4e m4eVar = (m4e) this.b;
                if (m4eVar == null || (s2eVar = m4eVar.n) == null) {
                    return;
                }
                this.b = null;
                if (s2eVar.isDone()) {
                    Object obj = m4eVar.a;
                    if (obj == null) {
                        if (s2eVar.isDone()) {
                            if (uzd.h.f(m4eVar, null, m4e.h(s2eVar))) {
                                m4e.j(m4eVar);
                                return;
                            }
                            return;
                        }
                        dzd dzdVar = new dzd(m4eVar, s2eVar);
                        if (uzd.h.f(m4eVar, null, dzdVar)) {
                            try {
                                s2eVar.c(dzdVar, u0e.a);
                                return;
                            } catch (Throwable th) {
                                try {
                                    fzdVar = new fzd(th);
                                } catch (Error | Exception unused) {
                                    fzdVar = fzd.b;
                                }
                                uzd.h.f(m4eVar, dzdVar, fzdVar);
                                return;
                            }
                        }
                        obj = m4eVar.a;
                    }
                    if (obj instanceof czd) {
                        s2eVar.cancel(((czd) obj).a);
                        return;
                    }
                    return;
                }
                try {
                    ScheduledFuture scheduledFuture = m4eVar.r;
                    m4eVar.r = null;
                    String str = "Timed out";
                    if (scheduledFuture != null) {
                        try {
                            long abs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                            if (abs > 10) {
                                str = "Timed out (timeout delayed by " + abs + " ms after scheduled time)";
                            }
                        } catch (Throwable th2) {
                            if (uzd.h.f(m4eVar, null, new fzd(new a4e(str)))) {
                                m4e.j(m4eVar);
                            }
                            throw th2;
                        }
                    }
                    if (uzd.h.f(m4eVar, null, new fzd(new a4e(str + ": " + s2eVar.toString())))) {
                        m4e.j(m4eVar);
                    }
                    s2eVar.cancel(true);
                    return;
                } catch (Throwable th3) {
                    s2eVar.cancel(true);
                    throw th3;
                }
            case 1:
                List list = ((i4e) this.b).e;
                if (list != null) {
                    list.isEmpty();
                }
                throw null;
            case 2:
                w7f w7fVar = (w7f) this.b;
                fcf fcfVar = w7fVar.g;
                if (fcfVar != null) {
                    w7fVar.a.a((rjf) w7fVar.c.b(fcfVar).a(), sv7.z3);
                }
                w7fVar.e();
                return;
            case 3:
                alf alfVar = (alf) this.b;
                HashSet hashSet = alfVar.f;
                SharedPreferences sharedPreferences = alfVar.b;
                HashSet hashSet2 = alfVar.g;
                if (hashSet.isEmpty()) {
                    return;
                }
                long j2 = true != hashSet2.equals(hashSet) ? 86400000L : 172800000L;
                long currentTimeMillis = System.currentTimeMillis();
                long j3 = alfVar.h;
                if (j3 == 0 || currentTimeMillis - j3 >= j2) {
                    alf.i.b("Upload the feature usage report.", new Object[0]);
                    yif l = bjf.l();
                    String str2 = alf.j;
                    l.c();
                    bjf.n((bjf) l.b, str2);
                    String str3 = alfVar.c;
                    l.c();
                    bjf.m((bjf) l.b, str3);
                    bjf bjfVar = (bjf) l.a();
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(hashSet);
                    fif l2 = iif.l();
                    l2.c();
                    iif.n((iif) l2.b, arrayList);
                    l2.c();
                    iif.m((iif) l2.b, bjfVar);
                    iif iifVar = (iif) l2.a();
                    pjf m = rjf.m();
                    m.c();
                    rjf.s((rjf) m.b, iifVar);
                    alfVar.a.a((rjf) m.a(), sv7.R3);
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    if (!hashSet2.equals(hashSet)) {
                        hashSet2.clear();
                        hashSet2.addAll(hashSet);
                        Iterator it = hashSet2.iterator();
                        while (it.hasNext()) {
                            String num = Integer.toString(((chf) it.next()).a);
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
                    alfVar.h = currentTimeMillis;
                    edit.putLong("feature_usage_last_report_time", currentTimeMillis).apply();
                    return;
                }
                return;
            case 4:
                sjf sjfVar = (sjf) this.b;
                w8f w8fVar = w8f.f;
                HashMap hashMap = sjfVar.j;
                end endVar = (end) hashMap.get(w8fVar);
                if (endVar != null) {
                    end endVar2 = endVar;
                    ykd ykdVar = endVar2.a;
                    if (ykdVar == null) {
                        end endVar3 = endVar2;
                        ykd ykdVar2 = new ykd(endVar3, endVar3.c);
                        endVar2.a = ykdVar2;
                        ykdVar = ykdVar2;
                    }
                    Iterator it2 = ykdVar.iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        Object obj2 = (Collection) endVar.c.get(next);
                        if (obj2 == null) {
                            obj2 = new ArrayList(3);
                        }
                        List list2 = (List) obj2;
                        ArrayList arrayList2 = new ArrayList(list2 instanceof RandomAccess ? new fld(endVar, next, list2, null) : new m3(endVar, next, list2, (m3) null));
                        Collections.sort(arrayList2);
                        z4f z4fVar = new z4f();
                        int size = arrayList2.size();
                        long j8 = 0;
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj3 = arrayList2.get(i2);
                            i2++;
                            j8 = ((Long) obj3).longValue() + j8;
                        }
                        z4fVar.c = Long.valueOf((j8 / arrayList2.size()) & Long.MAX_VALUE);
                        z4fVar.a = Long.valueOf(sjf.a(arrayList2, 100.0d) & Long.MAX_VALUE);
                        z4fVar.f = Long.valueOf(sjf.a(arrayList2, 75.0d) & Long.MAX_VALUE);
                        z4fVar.e = Long.valueOf(sjf.a(arrayList2, 50.0d) & Long.MAX_VALUE);
                        z4fVar.d = Long.valueOf(sjf.a(arrayList2, 25.0d) & Long.MAX_VALUE);
                        z4fVar.b = Long.valueOf(sjf.a(arrayList2, 0.0d) & Long.MAX_VALUE);
                        l5f l5fVar = new l5f(z4fVar);
                        int size2 = arrayList2.size();
                        eq eqVar = new eq();
                        eqVar.c = l8f.b;
                        byd bydVar = new byd((byte) 3);
                        bydVar.c = Integer.valueOf(size2 & ConnectionsManager.DEFAULT_DATACENTER_ID);
                        bydVar.b = (v4e) next;
                        bydVar.d = l5fVar;
                        eqVar.f = new h5e(bydVar);
                        l4c.c(1, new re1(sjfVar, new oy(eqVar, 0), w8fVar, sjfVar.b(), (byte) 4));
                    }
                    hashMap.remove(w8fVar);
                    return;
                }
                return;
            case 5:
                ((cwf) this.b).g(false);
                return;
            case 6:
                DataHolder dataHolder = (DataHolder) this.b;
                int i3 = dataHolder.e;
                dataHolder.close();
                return;
            default:
                kuf kufVar = (kuf) this.b;
                hlf hlfVar = hlf.O1;
                HashMap hashMap2 = kufVar.j;
                nxf nxfVar = (nxf) hashMap2.get(hlfVar);
                if (nxfVar != null) {
                    nxf nxfVar2 = nxfVar;
                    pff pffVar = nxfVar2.a;
                    if (pffVar == null) {
                        nxf nxfVar3 = nxfVar2;
                        pff pffVar2 = new pff(nxfVar3, nxfVar3.c);
                        nxfVar2.a = pffVar2;
                        pffVar = pffVar2;
                    }
                    Iterator it3 = pffVar.iterator();
                    while (it3.hasNext()) {
                        Object next2 = it3.next();
                        Object obj4 = (Collection) nxfVar.c.get(next2);
                        if (obj4 == null) {
                            obj4 = new ArrayList(i);
                        }
                        List list3 = (List) obj4;
                        ArrayList arrayList3 = new ArrayList(list3 instanceof RandomAccess ? new sqf(nxfVar, next2, list3, m3Var) : new m3(nxfVar, next2, list3, m3Var));
                        Collections.sort(arrayList3);
                        z4f z4fVar2 = new z4f();
                        int size3 = arrayList3.size();
                        long j9 = 0;
                        int i4 = 0;
                        while (i4 < size3) {
                            Object obj5 = arrayList3.get(i4);
                            i4++;
                            j9 = ((Long) obj5).longValue() + j9;
                        }
                        z4fVar2.c = Long.valueOf((j9 / arrayList3.size()) & Long.MAX_VALUE);
                        z4fVar2.a = Long.valueOf(kuf.a(arrayList3, 100.0d) & Long.MAX_VALUE);
                        z4fVar2.f = Long.valueOf(kuf.a(arrayList3, 75.0d) & Long.MAX_VALUE);
                        z4fVar2.e = Long.valueOf(kuf.a(arrayList3, 50.0d) & Long.MAX_VALUE);
                        z4fVar2.d = Long.valueOf(kuf.a(arrayList3, 25.0d) & Long.MAX_VALUE);
                        z4fVar2.b = Long.valueOf(kuf.a(arrayList3, 0.0d) & Long.MAX_VALUE);
                        vif vifVar = new vif(z4fVar2);
                        int size4 = arrayList3.size();
                        hh4 hh4Var = new hh4();
                        hh4Var.c = nkf.b;
                        byd bydVar2 = new byd((byte) 5);
                        bydVar2.c = Integer.valueOf(size4 & ConnectionsManager.DEFAULT_DATACENTER_ID);
                        bydVar2.b = (b8e) next2;
                        bydVar2.d = vifVar;
                        hh4Var.h = new l8e(bydVar2);
                        kuf kufVar2 = kufVar;
                        hlf hlfVar2 = hlfVar;
                        l4c.c(1, new re1(kufVar2, new oy(hh4Var, 0), hlfVar2, kufVar.c(), (byte) 5));
                        hlfVar = hlfVar2;
                        kufVar = kufVar2;
                        i = 3;
                        m3Var = null;
                    }
                    hashMap2.remove(hlfVar);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ v3e(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public v3e(zkd zkdVar, DataHolder dataHolder) {
        this.a = (byte) 6;
        this.b = dataHolder;
    }

    public /* synthetic */ v3e() {
        this.a = (byte) 0;
    }
}
