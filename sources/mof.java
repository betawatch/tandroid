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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class mof implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ mof(lqh lqhVar) {
        this.a = (byte) 8;
        jhh jhhVar = jhh.b;
        this.b = lqhVar;
    }

    /* JADX WARN: Finally extract failed */
    @Override // java.lang.Runnable
    public final void run() {
        wyf wyfVar;
        kvf kvfVar;
        double d = 75.0d;
        int i = 3;
        m3 m3Var = null;
        long j = 0;
        switch (this.a) {
            case 0:
                uof uofVar = (uof) this.b;
                nk0 nk0Var = uofVar.d;
                nk0Var.k(0);
                yk0 yk0Var = pvf.i;
                nk0Var.j(24, yk0Var);
                uofVar.c(yk0Var);
                return;
            case 1:
                p0g p0gVar = (p0g) this.b;
                if (p0gVar == null || (wyfVar = p0gVar.n) == null) {
                    return;
                }
                this.b = null;
                if (wyfVar.isDone()) {
                    Object obj = p0gVar.a;
                    if (obj == null) {
                        if (wyfVar.isDone()) {
                            if (zvf.h.f(p0gVar, null, p0g.h(wyfVar))) {
                                p0g.j(p0gVar);
                                return;
                            }
                            return;
                        }
                        ivf ivfVar = new ivf(p0gVar, wyfVar);
                        if (zvf.h.f(p0gVar, null, ivfVar)) {
                            try {
                                wyfVar.c(ivfVar, zwf.a);
                                return;
                            } catch (Throwable th) {
                                try {
                                    kvfVar = new kvf(th);
                                } catch (Error | Exception unused) {
                                    kvfVar = kvf.b;
                                }
                                zvf.h.f(p0gVar, ivfVar, kvfVar);
                                return;
                            }
                        }
                        obj = p0gVar.a;
                    }
                    if (obj instanceof hvf) {
                        wyfVar.cancel(((hvf) obj).a);
                        return;
                    }
                    return;
                }
                try {
                    ScheduledFuture scheduledFuture = p0gVar.r;
                    p0gVar.r = null;
                    String str = "Timed out";
                    if (scheduledFuture != null) {
                        try {
                            long abs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                            if (abs > 10) {
                                str = "Timed out (timeout delayed by " + abs + " ms after scheduled time)";
                            }
                        } catch (Throwable th2) {
                            if (zvf.h.f(p0gVar, null, new kvf(new d0g(str)))) {
                                p0g.j(p0gVar);
                            }
                            throw th2;
                        }
                    }
                    if (zvf.h.f(p0gVar, null, new kvf(new d0g(str + ": " + wyfVar.toString())))) {
                        p0g.j(p0gVar);
                    }
                    wyfVar.cancel(true);
                    return;
                } catch (Throwable th3) {
                    wyfVar.cancel(true);
                    throw th3;
                }
            case 2:
                List list = ((l0g) this.b).e;
                if (list != null) {
                    list.isEmpty();
                }
                throw null;
            case 3:
                y3h y3hVar = (y3h) this.b;
                h8h h8hVar = y3hVar.g;
                if (h8hVar != null) {
                    y3hVar.a.a((sfh) y3hVar.c.b(h8hVar).a(), e38.z3);
                }
                y3hVar.e();
                return;
            case 4:
                chh chhVar = (chh) this.b;
                HashSet hashSet = chhVar.f;
                SharedPreferences sharedPreferences = chhVar.b;
                HashSet hashSet2 = chhVar.g;
                if (hashSet.isEmpty()) {
                    return;
                }
                long j2 = true != hashSet2.equals(hashSet) ? 86400000L : 172800000L;
                long currentTimeMillis = System.currentTimeMillis();
                long j3 = chhVar.h;
                if (j3 == 0 || currentTimeMillis - j3 >= j2) {
                    chh.i.b("Upload the feature usage report.", new Object[0]);
                    zeh l = cfh.l();
                    String str2 = chh.j;
                    l.c();
                    cfh.n((cfh) l.b, str2);
                    String str3 = chhVar.c;
                    l.c();
                    cfh.m((cfh) l.b, str3);
                    cfh cfhVar = (cfh) l.a();
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(hashSet);
                    heh l2 = keh.l();
                    l2.c();
                    keh.n((keh) l2.b, arrayList);
                    l2.c();
                    keh.m((keh) l2.b, cfhVar);
                    keh kehVar = (keh) l2.a();
                    qfh m = sfh.m();
                    m.c();
                    sfh.s((sfh) m.b, kehVar);
                    chhVar.a.a((sfh) m.a(), e38.R3);
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    if (!hashSet2.equals(hashSet)) {
                        hashSet2.clear();
                        hashSet2.addAll(hashSet);
                        Iterator it = hashSet2.iterator();
                        while (it.hasNext()) {
                            String num = Integer.toString(((edh) it.next()).a);
                            String i2 = w50.i("feature_usage_timestamp_reported_feature_", num);
                            if (!sharedPreferences.contains(i2)) {
                                i2 = w50.i("feature_usage_timestamp_detected_feature_", num);
                            }
                            String i3 = w50.i("feature_usage_timestamp_reported_feature_", num);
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
                    chhVar.h = currentTimeMillis;
                    edit.putLong("feature_usage_last_report_time", currentTimeMillis).apply();
                    return;
                }
                return;
            case 5:
                tfh tfhVar = (tfh) this.b;
                y4h y4hVar = y4h.f;
                HashMap hashMap = tfhVar.j;
                ljf ljfVar = (ljf) hashMap.get(y4hVar);
                if (ljfVar != null) {
                    ljf ljfVar2 = ljfVar;
                    ihf ihfVar = ljfVar2.a;
                    if (ihfVar == null) {
                        ljf ljfVar3 = ljfVar2;
                        ihf ihfVar2 = new ihf(ljfVar3, ljfVar3.c);
                        ljfVar2.a = ihfVar2;
                        ihfVar = ihfVar2;
                    }
                    Iterator it2 = ihfVar.iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        Object obj2 = (Collection) ljfVar.c.get(next);
                        if (obj2 == null) {
                            obj2 = new ArrayList(3);
                        }
                        List list2 = (List) obj2;
                        ArrayList arrayList2 = new ArrayList(list2 instanceof RandomAccess ? new phf(ljfVar, next, list2, null) : new m3(ljfVar, next, list2, (m3) null));
                        Collections.sort(arrayList2);
                        b1h b1hVar = new b1h();
                        int size = arrayList2.size();
                        long j6 = 0;
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj3 = arrayList2.get(i4);
                            i4++;
                            j6 = ((Long) obj3).longValue() + j6;
                        }
                        b1hVar.c = Long.valueOf((j6 / arrayList2.size()) & Long.MAX_VALUE);
                        b1hVar.a = Long.valueOf(tfh.a(arrayList2, 100.0d) & Long.MAX_VALUE);
                        b1hVar.f = Long.valueOf(tfh.a(arrayList2, d) & Long.MAX_VALUE);
                        b1hVar.e = Long.valueOf(tfh.a(arrayList2, 50.0d) & Long.MAX_VALUE);
                        b1hVar.d = Long.valueOf(tfh.a(arrayList2, 25.0d) & Long.MAX_VALUE);
                        b1hVar.b = Long.valueOf(tfh.a(arrayList2, 0.0d) & Long.MAX_VALUE);
                        n1h n1hVar = new n1h(b1hVar);
                        int size2 = arrayList2.size();
                        dr drVar = new dr();
                        drVar.c = n4h.b;
                        nof nofVar = new nof((byte) 7);
                        nofVar.c = Integer.valueOf(size2 & ConnectionsManager.DEFAULT_DATACENTER_ID);
                        nofVar.b = (y0g) next;
                        nofVar.d = n1hVar;
                        drVar.f = new k1g(nofVar);
                        kuf.a(1, new cg1(tfhVar, new rz(drVar, 0), y4hVar, tfhVar.b(), (byte) 4));
                        d = 75.0d;
                    }
                    hashMap.remove(y4hVar);
                    return;
                }
                return;
            case 6:
                ((dsh) this.b).g(false);
                return;
            case 7:
                DataHolder dataHolder = (DataHolder) this.b;
                int i5 = dataHolder.e;
                dataHolder.close();
                return;
            default:
                lqh lqhVar = (lqh) this.b;
                jhh jhhVar = jhh.R1;
                HashMap hashMap2 = lqhVar.j;
                oth othVar = (oth) hashMap2.get(jhhVar);
                if (othVar != null) {
                    oth othVar2 = othVar;
                    qbh qbhVar = othVar2.a;
                    if (qbhVar == null) {
                        oth othVar3 = othVar2;
                        qbh qbhVar2 = new qbh(othVar3, othVar3.c);
                        othVar2.a = qbhVar2;
                        qbhVar = qbhVar2;
                    }
                    Iterator it3 = qbhVar.iterator();
                    while (it3.hasNext()) {
                        Object next2 = it3.next();
                        Object obj4 = (Collection) othVar.c.get(next2);
                        if (obj4 == null) {
                            obj4 = new ArrayList(i);
                        }
                        List list3 = (List) obj4;
                        ArrayList arrayList3 = new ArrayList(list3 instanceof RandomAccess ? new smh(othVar, next2, list3, m3Var) : new m3(othVar, next2, list3, m3Var));
                        Collections.sort(arrayList3);
                        b1h b1hVar2 = new b1h();
                        int size3 = arrayList3.size();
                        long j7 = 0;
                        int i6 = 0;
                        while (i6 < size3) {
                            Object obj5 = arrayList3.get(i6);
                            i6++;
                            j7 = ((Long) obj5).longValue() + j7;
                        }
                        b1hVar2.c = Long.valueOf((j7 / arrayList3.size()) & Long.MAX_VALUE);
                        b1hVar2.a = Long.valueOf(lqh.a(arrayList3, 100.0d) & Long.MAX_VALUE);
                        b1hVar2.f = Long.valueOf(lqh.a(arrayList3, 75.0d) & Long.MAX_VALUE);
                        b1hVar2.e = Long.valueOf(lqh.a(arrayList3, 50.0d) & Long.MAX_VALUE);
                        b1hVar2.d = Long.valueOf(lqh.a(arrayList3, 25.0d) & Long.MAX_VALUE);
                        b1hVar2.b = Long.valueOf(lqh.a(arrayList3, 0.0d) & Long.MAX_VALUE);
                        weh wehVar = new weh(b1hVar2);
                        int size4 = arrayList3.size();
                        r1e r1eVar = new r1e((byte) 4);
                        r1eVar.d = pgh.b;
                        nof nofVar2 = new nof((byte) 9);
                        nofVar2.c = Integer.valueOf(size4 & ConnectionsManager.DEFAULT_DATACENTER_ID);
                        nofVar2.b = (f4g) next2;
                        nofVar2.d = wehVar;
                        r1eVar.h = new p4g(nofVar2);
                        lqh lqhVar2 = lqhVar;
                        jhh jhhVar2 = jhhVar;
                        kuf.a(1, new cg1(lqhVar2, new rz(r1eVar, 0), jhhVar2, lqhVar.c(), (byte) 5));
                        jhhVar = jhhVar2;
                        lqhVar = lqhVar2;
                        m3Var = null;
                        i = 3;
                    }
                    hashMap2.remove(jhhVar);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ mof(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public mof(jhf jhfVar, DataHolder dataHolder) {
        this.a = (byte) 7;
        this.b = dataHolder;
    }

    public /* synthetic */ mof() {
        this.a = (byte) 1;
    }
}
