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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class t3e implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ t3e(iuf iufVar) {
        this.a = (byte) 7;
        flf flfVar = flf.b;
        this.b = iufVar;
    }

    /* JADX WARN: Finally extract failed */
    @Override // java.lang.Runnable
    public final void run() {
        q2e q2eVar;
        dzd dzdVar;
        int i = 3;
        m3 m3Var = null;
        long j = 0;
        switch (this.a) {
            case 0:
                k4e k4eVar = (k4e) this.b;
                if (k4eVar == null || (q2eVar = k4eVar.n) == null) {
                    return;
                }
                this.b = null;
                if (q2eVar.isDone()) {
                    Object obj = k4eVar.a;
                    if (obj == null) {
                        if (q2eVar.isDone()) {
                            if (szd.h.f(k4eVar, null, k4e.h(q2eVar))) {
                                k4e.j(k4eVar);
                                return;
                            }
                            return;
                        }
                        bzd bzdVar = new bzd(k4eVar, q2eVar);
                        if (szd.h.f(k4eVar, null, bzdVar)) {
                            try {
                                q2eVar.c(bzdVar, s0e.a);
                                return;
                            } catch (Throwable th) {
                                try {
                                    dzdVar = new dzd(th);
                                } catch (Error | Exception unused) {
                                    dzdVar = dzd.b;
                                }
                                szd.h.f(k4eVar, bzdVar, dzdVar);
                                return;
                            }
                        }
                        obj = k4eVar.a;
                    }
                    if (obj instanceof azd) {
                        q2eVar.cancel(((azd) obj).a);
                        return;
                    }
                    return;
                }
                try {
                    ScheduledFuture scheduledFuture = k4eVar.r;
                    k4eVar.r = null;
                    String str = "Timed out";
                    if (scheduledFuture != null) {
                        try {
                            long abs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                            if (abs > 10) {
                                str = "Timed out (timeout delayed by " + abs + " ms after scheduled time)";
                            }
                        } catch (Throwable th2) {
                            if (szd.h.f(k4eVar, null, new dzd(new y3e(str)))) {
                                k4e.j(k4eVar);
                            }
                            throw th2;
                        }
                    }
                    if (szd.h.f(k4eVar, null, new dzd(new y3e(str + ": " + q2eVar.toString())))) {
                        k4e.j(k4eVar);
                    }
                    q2eVar.cancel(true);
                    return;
                } catch (Throwable th3) {
                    q2eVar.cancel(true);
                    throw th3;
                }
            case 1:
                List list = ((g4e) this.b).e;
                if (list != null) {
                    list.isEmpty();
                }
                throw null;
            case 2:
                u7f u7fVar = (u7f) this.b;
                dcf dcfVar = u7fVar.g;
                if (dcfVar != null) {
                    u7fVar.a.a((pjf) u7fVar.c.b(dcfVar).a(), rv7.z3);
                }
                u7fVar.e();
                return;
            case 3:
                ykf ykfVar = (ykf) this.b;
                HashSet hashSet = ykfVar.f;
                SharedPreferences sharedPreferences = ykfVar.b;
                HashSet hashSet2 = ykfVar.g;
                if (hashSet.isEmpty()) {
                    return;
                }
                long j2 = true != hashSet2.equals(hashSet) ? 86400000L : 172800000L;
                long currentTimeMillis = System.currentTimeMillis();
                long j3 = ykfVar.h;
                if (j3 == 0 || currentTimeMillis - j3 >= j2) {
                    ykf.i.b("Upload the feature usage report.", new Object[0]);
                    wif l = zif.l();
                    String str2 = ykf.j;
                    l.c();
                    zif.n((zif) l.b, str2);
                    String str3 = ykfVar.c;
                    l.c();
                    zif.m((zif) l.b, str3);
                    zif zifVar = (zif) l.a();
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(hashSet);
                    dif l2 = gif.l();
                    l2.c();
                    gif.n((gif) l2.b, arrayList);
                    l2.c();
                    gif.m((gif) l2.b, zifVar);
                    gif gifVar = (gif) l2.a();
                    njf m = pjf.m();
                    m.c();
                    pjf.s((pjf) m.b, gifVar);
                    ykfVar.a.a((pjf) m.a(), rv7.R3);
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    if (!hashSet2.equals(hashSet)) {
                        hashSet2.clear();
                        hashSet2.addAll(hashSet);
                        Iterator it = hashSet2.iterator();
                        while (it.hasNext()) {
                            String num = Integer.toString(((ahf) it.next()).a);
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
                    ykfVar.h = currentTimeMillis;
                    edit.putLong("feature_usage_last_report_time", currentTimeMillis).apply();
                    return;
                }
                return;
            case 4:
                qjf qjfVar = (qjf) this.b;
                u8f u8fVar = u8f.f;
                HashMap hashMap = qjfVar.j;
                cnd cndVar = (cnd) hashMap.get(u8fVar);
                if (cndVar != null) {
                    cnd cndVar2 = cndVar;
                    wkd wkdVar = cndVar2.a;
                    if (wkdVar == null) {
                        cnd cndVar3 = cndVar2;
                        wkd wkdVar2 = new wkd(cndVar3, cndVar3.c);
                        cndVar2.a = wkdVar2;
                        wkdVar = wkdVar2;
                    }
                    Iterator it2 = wkdVar.iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        Object obj2 = (Collection) cndVar.c.get(next);
                        if (obj2 == null) {
                            obj2 = new ArrayList(3);
                        }
                        List list2 = (List) obj2;
                        ArrayList arrayList2 = new ArrayList(list2 instanceof RandomAccess ? new dld(cndVar, next, list2, null) : new m3(cndVar, next, list2, (m3) null));
                        Collections.sort(arrayList2);
                        x4f x4fVar = new x4f();
                        int size = arrayList2.size();
                        long j8 = 0;
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj3 = arrayList2.get(i2);
                            i2++;
                            j8 = ((Long) obj3).longValue() + j8;
                        }
                        x4fVar.c = Long.valueOf((j8 / arrayList2.size()) & Long.MAX_VALUE);
                        x4fVar.a = Long.valueOf(qjf.a(arrayList2, 100.0d) & Long.MAX_VALUE);
                        x4fVar.f = Long.valueOf(qjf.a(arrayList2, 75.0d) & Long.MAX_VALUE);
                        x4fVar.e = Long.valueOf(qjf.a(arrayList2, 50.0d) & Long.MAX_VALUE);
                        x4fVar.d = Long.valueOf(qjf.a(arrayList2, 25.0d) & Long.MAX_VALUE);
                        x4fVar.b = Long.valueOf(qjf.a(arrayList2, 0.0d) & Long.MAX_VALUE);
                        j5f j5fVar = new j5f(x4fVar);
                        int size2 = arrayList2.size();
                        eq eqVar = new eq();
                        eqVar.c = j8f.b;
                        zxd zxdVar = new zxd((byte) 3);
                        zxdVar.c = Integer.valueOf(size2 & ConnectionsManager.DEFAULT_DATACENTER_ID);
                        zxdVar.b = (t4e) next;
                        zxdVar.d = j5fVar;
                        eqVar.f = new f5e(zxdVar);
                        j4c.c(1, new re1(qjfVar, new oy(eqVar, 0), u8fVar, qjfVar.b(), (byte) 4));
                    }
                    hashMap.remove(u8fVar);
                    return;
                }
                return;
            case 5:
                ((awf) this.b).g(false);
                return;
            case 6:
                DataHolder dataHolder = (DataHolder) this.b;
                int i3 = dataHolder.e;
                dataHolder.close();
                return;
            default:
                iuf iufVar = (iuf) this.b;
                flf flfVar = flf.O1;
                HashMap hashMap2 = iufVar.j;
                lxf lxfVar = (lxf) hashMap2.get(flfVar);
                if (lxfVar != null) {
                    lxf lxfVar2 = lxfVar;
                    nff nffVar = lxfVar2.a;
                    if (nffVar == null) {
                        lxf lxfVar3 = lxfVar2;
                        nff nffVar2 = new nff(lxfVar3, lxfVar3.c);
                        lxfVar2.a = nffVar2;
                        nffVar = nffVar2;
                    }
                    Iterator it3 = nffVar.iterator();
                    while (it3.hasNext()) {
                        Object next2 = it3.next();
                        Object obj4 = (Collection) lxfVar.c.get(next2);
                        if (obj4 == null) {
                            obj4 = new ArrayList(i);
                        }
                        List list3 = (List) obj4;
                        ArrayList arrayList3 = new ArrayList(list3 instanceof RandomAccess ? new qqf(lxfVar, next2, list3, m3Var) : new m3(lxfVar, next2, list3, m3Var));
                        Collections.sort(arrayList3);
                        x4f x4fVar2 = new x4f();
                        int size3 = arrayList3.size();
                        long j9 = 0;
                        int i4 = 0;
                        while (i4 < size3) {
                            Object obj5 = arrayList3.get(i4);
                            i4++;
                            j9 = ((Long) obj5).longValue() + j9;
                        }
                        x4fVar2.c = Long.valueOf((j9 / arrayList3.size()) & Long.MAX_VALUE);
                        x4fVar2.a = Long.valueOf(iuf.a(arrayList3, 100.0d) & Long.MAX_VALUE);
                        x4fVar2.f = Long.valueOf(iuf.a(arrayList3, 75.0d) & Long.MAX_VALUE);
                        x4fVar2.e = Long.valueOf(iuf.a(arrayList3, 50.0d) & Long.MAX_VALUE);
                        x4fVar2.d = Long.valueOf(iuf.a(arrayList3, 25.0d) & Long.MAX_VALUE);
                        x4fVar2.b = Long.valueOf(iuf.a(arrayList3, 0.0d) & Long.MAX_VALUE);
                        tif tifVar = new tif(x4fVar2);
                        int size4 = arrayList3.size();
                        gh4 gh4Var = new gh4();
                        gh4Var.c = lkf.b;
                        zxd zxdVar2 = new zxd((byte) 5);
                        zxdVar2.c = Integer.valueOf(size4 & ConnectionsManager.DEFAULT_DATACENTER_ID);
                        zxdVar2.b = (z7e) next2;
                        zxdVar2.d = tifVar;
                        gh4Var.h = new j8e(zxdVar2);
                        iuf iufVar2 = iufVar;
                        flf flfVar2 = flfVar;
                        j4c.c(1, new re1(iufVar2, new oy(gh4Var, 0), flfVar2, iufVar.c(), (byte) 5));
                        flfVar = flfVar2;
                        iufVar = iufVar2;
                        i = 3;
                        m3Var = null;
                    }
                    hashMap2.remove(flfVar);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ t3e(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public t3e(xkd xkdVar, DataHolder dataHolder) {
        this.a = (byte) 6;
        this.b = dataHolder;
    }

    public /* synthetic */ t3e() {
        this.a = (byte) 0;
    }
}
