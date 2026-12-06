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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class f1e implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ f1e(urf urfVar) {
        this.a = (byte) 7;
        sif sifVar = sif.b;
        this.b = urfVar;
    }

    /* JADX WARN: Finally extract failed */
    @Override // java.lang.Runnable
    public final void run() {
        b0e b0eVar;
        pwd pwdVar;
        double d = 75.0d;
        int i = 3;
        m3 m3Var = null;
        long j = 0;
        switch (this.a) {
            case 0:
                w1e w1eVar = (w1e) this.b;
                if (w1eVar == null || (b0eVar = w1eVar.n) == null) {
                    return;
                }
                this.b = null;
                if (b0eVar.isDone()) {
                    Object obj = w1eVar.a;
                    if (obj == null) {
                        if (b0eVar.isDone()) {
                            if (exd.h.f(w1eVar, null, w1e.h(b0eVar))) {
                                w1e.j(w1eVar);
                                return;
                            }
                            return;
                        }
                        nwd nwdVar = new nwd(w1eVar, b0eVar);
                        if (exd.h.f(w1eVar, null, nwdVar)) {
                            try {
                                b0eVar.c(nwdVar, eyd.a);
                                return;
                            } catch (Throwable th) {
                                try {
                                    pwdVar = new pwd(th);
                                } catch (Error | Exception unused) {
                                    pwdVar = pwd.b;
                                }
                                exd.h.f(w1eVar, nwdVar, pwdVar);
                                return;
                            }
                        }
                        obj = w1eVar.a;
                    }
                    if (obj instanceof mwd) {
                        b0eVar.cancel(((mwd) obj).a);
                        return;
                    }
                    return;
                }
                try {
                    ScheduledFuture scheduledFuture = w1eVar.r;
                    w1eVar.r = null;
                    String str = "Timed out";
                    if (scheduledFuture != null) {
                        try {
                            long abs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                            if (abs > 10) {
                                str = "Timed out (timeout delayed by " + abs + " ms after scheduled time)";
                            }
                        } catch (Throwable th2) {
                            if (exd.h.f(w1eVar, null, new pwd(new k1e(str)))) {
                                w1e.j(w1eVar);
                            }
                            throw th2;
                        }
                    }
                    if (exd.h.f(w1eVar, null, new pwd(new k1e(str + ": " + b0eVar.toString())))) {
                        w1e.j(w1eVar);
                    }
                    b0eVar.cancel(true);
                    return;
                } catch (Throwable th3) {
                    b0eVar.cancel(true);
                    throw th3;
                }
            case 1:
                List list = ((s1e) this.b).e;
                if (list != null) {
                    list.isEmpty();
                }
                throw null;
            case 2:
                g5f g5fVar = (g5f) this.b;
                p9f p9fVar = g5fVar.g;
                if (p9fVar != null) {
                    g5fVar.a.a((chf) g5fVar.c.b(p9fVar).a(), yt7.z3);
                }
                g5fVar.e();
                return;
            case 3:
                lif lifVar = (lif) this.b;
                HashSet hashSet = lifVar.f;
                SharedPreferences sharedPreferences = lifVar.b;
                HashSet hashSet2 = lifVar.g;
                if (hashSet.isEmpty()) {
                    return;
                }
                long j2 = true != hashSet2.equals(hashSet) ? 86400000L : 172800000L;
                long currentTimeMillis = System.currentTimeMillis();
                long j3 = lifVar.h;
                if (j3 == 0 || currentTimeMillis - j3 >= j2) {
                    lif.i.b("Upload the feature usage report.", new Object[0]);
                    jgf l = mgf.l();
                    String str2 = lif.j;
                    l.c();
                    mgf.n((mgf) l.b, str2);
                    String str3 = lifVar.c;
                    l.c();
                    mgf.m((mgf) l.b, str3);
                    mgf mgfVar = (mgf) l.a();
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(hashSet);
                    qff l2 = tff.l();
                    l2.c();
                    tff.n((tff) l2.b, arrayList);
                    l2.c();
                    tff.m((tff) l2.b, mgfVar);
                    tff tffVar = (tff) l2.a();
                    ahf m = chf.m();
                    m.c();
                    chf.s((chf) m.b, tffVar);
                    lifVar.a.a((chf) m.a(), yt7.R3);
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    if (!hashSet2.equals(hashSet)) {
                        hashSet2.clear();
                        hashSet2.addAll(hashSet);
                        Iterator it = hashSet2.iterator();
                        while (it.hasNext()) {
                            String num = Integer.toString(((nef) it.next()).a);
                            String i2 = f10.i("feature_usage_timestamp_reported_feature_", num);
                            if (!sharedPreferences.contains(i2)) {
                                i2 = f10.i("feature_usage_timestamp_detected_feature_", num);
                            }
                            String i3 = f10.i("feature_usage_timestamp_reported_feature_", num);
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
                    lifVar.h = currentTimeMillis;
                    edit.putLong("feature_usage_last_report_time", currentTimeMillis).apply();
                    return;
                }
                return;
            case 4:
                dhf dhfVar = (dhf) this.b;
                g6f g6fVar = g6f.f;
                HashMap hashMap = dhfVar.j;
                okd okdVar = (okd) hashMap.get(g6fVar);
                if (okdVar != null) {
                    okd okdVar2 = okdVar;
                    iid iidVar = okdVar2.a;
                    if (iidVar == null) {
                        okd okdVar3 = okdVar2;
                        iid iidVar2 = new iid(okdVar3, okdVar3.c);
                        okdVar2.a = iidVar2;
                        iidVar = iidVar2;
                    }
                    Iterator it2 = iidVar.iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        Object obj2 = (Collection) okdVar.c.get(next);
                        if (obj2 == null) {
                            obj2 = new ArrayList(3);
                        }
                        List list2 = (List) obj2;
                        ArrayList arrayList2 = new ArrayList(list2 instanceof RandomAccess ? new pid(okdVar, next, list2, null) : new m3(okdVar, next, list2, (m3) null));
                        Collections.sort(arrayList2);
                        j2f j2fVar = new j2f();
                        int size = arrayList2.size();
                        long j6 = 0;
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj3 = arrayList2.get(i4);
                            i4++;
                            j6 = ((Long) obj3).longValue() + j6;
                        }
                        j2fVar.c = Long.valueOf((j6 / arrayList2.size()) & Long.MAX_VALUE);
                        j2fVar.a = Long.valueOf(dhf.a(arrayList2, 100.0d) & Long.MAX_VALUE);
                        j2fVar.f = Long.valueOf(dhf.a(arrayList2, d) & Long.MAX_VALUE);
                        j2fVar.e = Long.valueOf(dhf.a(arrayList2, 50.0d) & Long.MAX_VALUE);
                        j2fVar.d = Long.valueOf(dhf.a(arrayList2, 25.0d) & Long.MAX_VALUE);
                        j2fVar.b = Long.valueOf(dhf.a(arrayList2, 0.0d) & Long.MAX_VALUE);
                        v2f v2fVar = new v2f(j2fVar);
                        int size2 = arrayList2.size();
                        wp wpVar = new wp();
                        wpVar.c = v5f.b;
                        g0e g0eVar = new g0e((byte) 1);
                        g0eVar.c = Integer.valueOf(size2 & ConnectionsManager.DEFAULT_DATACENTER_ID);
                        g0eVar.b = (f2e) next;
                        g0eVar.d = v2fVar;
                        wpVar.f = new r2e(g0eVar);
                        pvb.c(1, new je1(dhfVar, new jy(wpVar, 0), g6fVar, dhfVar.b(), (byte) 4));
                        d = 75.0d;
                    }
                    hashMap.remove(g6fVar);
                    return;
                }
                return;
            case 5:
                ((mtf) this.b).g(false);
                return;
            case 6:
                DataHolder dataHolder = (DataHolder) this.b;
                int i5 = dataHolder.e;
                dataHolder.close();
                return;
            default:
                urf urfVar = (urf) this.b;
                sif sifVar = sif.O1;
                HashMap hashMap2 = urfVar.j;
                yuf yufVar = (yuf) hashMap2.get(sifVar);
                if (yufVar != null) {
                    yuf yufVar2 = yufVar;
                    adf adfVar = yufVar2.a;
                    if (adfVar == null) {
                        yuf yufVar3 = yufVar2;
                        adf adfVar2 = new adf(yufVar3, yufVar3.c);
                        yufVar2.a = adfVar2;
                        adfVar = adfVar2;
                    }
                    Iterator it3 = adfVar.iterator();
                    while (it3.hasNext()) {
                        Object next2 = it3.next();
                        Object obj4 = (Collection) yufVar.c.get(next2);
                        if (obj4 == null) {
                            obj4 = new ArrayList(i);
                        }
                        List list3 = (List) obj4;
                        ArrayList arrayList3 = new ArrayList(list3 instanceof RandomAccess ? new cof(yufVar, next2, list3, m3Var) : new m3(yufVar, next2, list3, m3Var));
                        Collections.sort(arrayList3);
                        j2f j2fVar2 = new j2f();
                        int size3 = arrayList3.size();
                        long j7 = 0;
                        int i6 = 0;
                        while (i6 < size3) {
                            Object obj5 = arrayList3.get(i6);
                            i6++;
                            j7 = ((Long) obj5).longValue() + j7;
                        }
                        j2fVar2.c = Long.valueOf((j7 / arrayList3.size()) & Long.MAX_VALUE);
                        j2fVar2.a = Long.valueOf(urf.a(arrayList3, 100.0d) & Long.MAX_VALUE);
                        j2fVar2.f = Long.valueOf(urf.a(arrayList3, 75.0d) & Long.MAX_VALUE);
                        j2fVar2.e = Long.valueOf(urf.a(arrayList3, 50.0d) & Long.MAX_VALUE);
                        j2fVar2.d = Long.valueOf(urf.a(arrayList3, 25.0d) & Long.MAX_VALUE);
                        j2fVar2.b = Long.valueOf(urf.a(arrayList3, 0.0d) & Long.MAX_VALUE);
                        ggf ggfVar = new ggf(j2fVar2);
                        int size4 = arrayList3.size();
                        ng4 ng4Var = new ng4();
                        ng4Var.c = yhf.b;
                        g0e g0eVar2 = new g0e((byte) 3);
                        g0eVar2.c = Integer.valueOf(size4 & ConnectionsManager.DEFAULT_DATACENTER_ID);
                        g0eVar2.b = (l5e) next2;
                        g0eVar2.d = ggfVar;
                        ng4Var.h = new v5e(g0eVar2);
                        urf urfVar2 = urfVar;
                        sif sifVar2 = sifVar;
                        pvb.c(1, new je1(urfVar2, new jy(ng4Var, 0), sifVar2, urfVar.c(), (byte) 5));
                        sifVar = sifVar2;
                        urfVar = urfVar2;
                        i = 3;
                        m3Var = null;
                    }
                    hashMap2.remove(sifVar);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ f1e(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public f1e(jid jidVar, DataHolder dataHolder) {
        this.a = (byte) 6;
        this.b = dataHolder;
    }

    public /* synthetic */ f1e() {
        this.a = (byte) 0;
    }
}
