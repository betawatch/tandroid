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
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class r1e implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ r1e(fsf fsfVar) {
        this.a = (byte) 6;
        djf djfVar = djf.b;
        this.b = fsfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        double d = 75.0d;
        int i = 3;
        m3 m3Var = null;
        long j = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                List list = ((e2e) obj).e;
                if (list != null) {
                    list.isEmpty();
                }
                throw null;
            case 1:
                r5f r5fVar = (r5f) obj;
                aaf aafVar = r5fVar.g;
                if (aafVar != null) {
                    r5fVar.a.a((nhf) r5fVar.c.b(aafVar).a(), ru7.z3);
                }
                r5fVar.e();
                return;
            case 2:
                wif wifVar = (wif) obj;
                HashSet hashSet = wifVar.f;
                SharedPreferences sharedPreferences = wifVar.b;
                HashSet hashSet2 = wifVar.g;
                if (hashSet.isEmpty()) {
                    return;
                }
                long j2 = true != hashSet2.equals(hashSet) ? 86400000L : 172800000L;
                long currentTimeMillis = System.currentTimeMillis();
                long j3 = wifVar.h;
                if (j3 == 0 || currentTimeMillis - j3 >= j2) {
                    wif.i.b("Upload the feature usage report.", new Object[0]);
                    ugf l = xgf.l();
                    String str = wif.j;
                    l.c();
                    xgf.n((xgf) l.b, str);
                    String str2 = wifVar.c;
                    l.c();
                    xgf.m((xgf) l.b, str2);
                    xgf xgfVar = (xgf) l.a();
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(hashSet);
                    bgf l2 = egf.l();
                    l2.c();
                    egf.n((egf) l2.b, arrayList);
                    l2.c();
                    egf.m((egf) l2.b, xgfVar);
                    egf egfVar = (egf) l2.a();
                    lhf m = nhf.m();
                    m.c();
                    nhf.s((nhf) m.b, egfVar);
                    wifVar.a.a((nhf) m.a(), ru7.R3);
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    if (!hashSet2.equals(hashSet)) {
                        hashSet2.clear();
                        hashSet2.addAll(hashSet);
                        Iterator it = hashSet2.iterator();
                        while (it.hasNext()) {
                            String num = Integer.toString(((yef) it.next()).a);
                            String i2 = j10.i("feature_usage_timestamp_reported_feature_", num);
                            if (!sharedPreferences.contains(i2)) {
                                i2 = j10.i("feature_usage_timestamp_detected_feature_", num);
                            }
                            String i3 = j10.i("feature_usage_timestamp_reported_feature_", num);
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
                    wifVar.h = currentTimeMillis;
                    edit.putLong("feature_usage_last_report_time", currentTimeMillis).apply();
                    return;
                }
                return;
            case 3:
                ohf ohfVar = (ohf) obj;
                HashMap hashMap = ohfVar.j;
                r6f r6fVar = r6f.f;
                ald aldVar = (ald) hashMap.get(r6fVar);
                if (aldVar != null) {
                    ald aldVar2 = aldVar;
                    tid tidVar = aldVar2.a;
                    if (tidVar == null) {
                        ald aldVar3 = aldVar2;
                        tid tidVar2 = new tid(aldVar3, aldVar3.c);
                        aldVar2.a = tidVar2;
                        tidVar = tidVar2;
                    }
                    Iterator it2 = tidVar.iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        Object obj2 = (Collection) aldVar.c.get(next);
                        if (obj2 == null) {
                            obj2 = new ArrayList(3);
                        }
                        List list2 = (List) obj2;
                        ArrayList arrayList2 = new ArrayList(list2 instanceof RandomAccess ? new ajd(aldVar, next, list2, null) : new m3(aldVar, next, list2, (m3) null));
                        Collections.sort(arrayList2);
                        u2f u2fVar = new u2f();
                        int size = arrayList2.size();
                        long j6 = 0;
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj3 = arrayList2.get(i4);
                            i4++;
                            j6 = ((Long) obj3).longValue() + j6;
                        }
                        u2fVar.c = Long.valueOf((j6 / arrayList2.size()) & Long.MAX_VALUE);
                        u2fVar.a = Long.valueOf(ohf.a(arrayList2, 100.0d) & Long.MAX_VALUE);
                        u2fVar.f = Long.valueOf(ohf.a(arrayList2, d) & Long.MAX_VALUE);
                        u2fVar.e = Long.valueOf(ohf.a(arrayList2, 50.0d) & Long.MAX_VALUE);
                        u2fVar.d = Long.valueOf(ohf.a(arrayList2, 25.0d) & Long.MAX_VALUE);
                        u2fVar.b = Long.valueOf(ohf.a(arrayList2, 0.0d) & Long.MAX_VALUE);
                        g3f g3fVar = new g3f(u2fVar);
                        int size2 = arrayList2.size();
                        dq dqVar = new dq();
                        dqVar.c = g6f.b;
                        r0e r0eVar = new r0e((byte) 2);
                        r0eVar.c = Integer.valueOf(size2 & ConnectionsManager.DEFAULT_DATACENTER_ID);
                        r0eVar.b = (r2e) next;
                        r0eVar.d = g3fVar;
                        dqVar.f = new d3e(r0eVar);
                        ohf ohfVar2 = ohfVar;
                        r6f r6fVar2 = r6fVar;
                        gwb.c(1, new ne1(ohfVar2, new ny(dqVar, 0), r6fVar2, ohfVar.b(), (byte) 4));
                        r6fVar = r6fVar2;
                        ohfVar = ohfVar2;
                        d = 75.0d;
                    }
                    hashMap.remove(r6fVar);
                    return;
                }
                return;
            case 4:
                ((xtf) obj).g(false);
                return;
            case 5:
                DataHolder dataHolder = (DataHolder) obj;
                int i5 = dataHolder.e;
                dataHolder.close();
                return;
            default:
                fsf fsfVar = (fsf) obj;
                djf djfVar = djf.O1;
                HashMap hashMap2 = fsfVar.j;
                jvf jvfVar = (jvf) hashMap2.get(djfVar);
                if (jvfVar != null) {
                    jvf jvfVar2 = jvfVar;
                    ldf ldfVar = jvfVar2.a;
                    if (ldfVar == null) {
                        jvf jvfVar3 = jvfVar2;
                        ldf ldfVar2 = new ldf(jvfVar3, jvfVar3.c);
                        jvfVar2.a = ldfVar2;
                        ldfVar = ldfVar2;
                    }
                    Iterator it3 = ldfVar.iterator();
                    while (it3.hasNext()) {
                        Object next2 = it3.next();
                        Object obj4 = (Collection) jvfVar.c.get(next2);
                        if (obj4 == null) {
                            obj4 = new ArrayList(i);
                        }
                        List list3 = (List) obj4;
                        ArrayList arrayList3 = new ArrayList(list3 instanceof RandomAccess ? new nof(jvfVar, next2, list3, m3Var) : new m3(jvfVar, next2, list3, m3Var));
                        Collections.sort(arrayList3);
                        u2f u2fVar2 = new u2f();
                        int size3 = arrayList3.size();
                        long j7 = 0;
                        int i6 = 0;
                        while (i6 < size3) {
                            Object obj5 = arrayList3.get(i6);
                            i6++;
                            j7 = ((Long) obj5).longValue() + j7;
                        }
                        u2fVar2.c = Long.valueOf((j7 / arrayList3.size()) & Long.MAX_VALUE);
                        u2fVar2.a = Long.valueOf(fsf.a(arrayList3, 100.0d) & Long.MAX_VALUE);
                        u2fVar2.f = Long.valueOf(fsf.a(arrayList3, 75.0d) & Long.MAX_VALUE);
                        u2fVar2.e = Long.valueOf(fsf.a(arrayList3, 50.0d) & Long.MAX_VALUE);
                        u2fVar2.d = Long.valueOf(fsf.a(arrayList3, 25.0d) & Long.MAX_VALUE);
                        u2fVar2.b = Long.valueOf(fsf.a(arrayList3, 0.0d) & Long.MAX_VALUE);
                        rgf rgfVar = new rgf(u2fVar2);
                        int size4 = arrayList3.size();
                        qg4 qg4Var = new qg4();
                        qg4Var.c = jif.b;
                        r0e r0eVar2 = new r0e((byte) 4);
                        r0eVar2.c = Integer.valueOf(size4 & ConnectionsManager.DEFAULT_DATACENTER_ID);
                        r0eVar2.b = (x5e) next2;
                        r0eVar2.d = rgfVar;
                        qg4Var.h = new h6e(r0eVar2);
                        fsf fsfVar2 = fsfVar;
                        djf djfVar2 = djfVar;
                        gwb.c(1, new ne1(fsfVar2, new ny(qg4Var, 0), djfVar2, fsfVar.c(), (byte) 5));
                        djfVar = djfVar2;
                        fsfVar = fsfVar2;
                        m3Var = null;
                        i = 3;
                    }
                    hashMap2.remove(djfVar);
                    return;
                }
                return;
        }
    }

    public r1e(uid uidVar, DataHolder dataHolder) {
        this.a = (byte) 5;
        this.b = dataHolder;
    }

    public /* synthetic */ r1e(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
