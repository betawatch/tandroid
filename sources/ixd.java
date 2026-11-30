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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ixd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ixd(xnf xnfVar) {
        this.a = (byte) 6;
        vef vefVar = vef.b;
        this.b = xnfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        double d = 75.0d;
        m3 m3Var = null;
        int i = 3;
        long j = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                List list = ((vxd) obj).e;
                if (list != null) {
                    list.isEmpty();
                }
                throw null;
            case 1:
                l1f l1fVar = (l1f) obj;
                t5f t5fVar = l1fVar.g;
                if (t5fVar != null) {
                    l1fVar.a.a((edf) l1fVar.c.b(t5fVar).a(), lq7.z3);
                }
                l1fVar.e();
                return;
            case 2:
                oef oefVar = (oef) obj;
                HashSet hashSet = oefVar.f;
                SharedPreferences sharedPreferences = oefVar.b;
                HashSet hashSet2 = oefVar.g;
                if (hashSet.isEmpty()) {
                    return;
                }
                long j2 = true != hashSet2.equals(hashSet) ? 86400000L : 172800000L;
                long currentTimeMillis = System.currentTimeMillis();
                long j3 = oefVar.h;
                if (j3 == 0 || currentTimeMillis - j3 >= j2) {
                    oef.i.b("Upload the feature usage report.", new Object[0]);
                    mcf l = pcf.l();
                    String str = oef.j;
                    l.c();
                    pcf.n((pcf) l.b, str);
                    String str2 = oefVar.c;
                    l.c();
                    pcf.m((pcf) l.b, str2);
                    pcf pcfVar = (pcf) l.a();
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(hashSet);
                    tbf l2 = wbf.l();
                    l2.c();
                    wbf.n((wbf) l2.b, arrayList);
                    l2.c();
                    wbf.m((wbf) l2.b, pcfVar);
                    wbf wbfVar = (wbf) l2.a();
                    cdf m = edf.m();
                    m.c();
                    edf.s((edf) m.b, wbfVar);
                    oefVar.a.a((edf) m.a(), lq7.R3);
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    if (!hashSet2.equals(hashSet)) {
                        hashSet2.clear();
                        hashSet2.addAll(hashSet);
                        Iterator it = hashSet2.iterator();
                        while (it.hasNext()) {
                            String num = Integer.toString(((qaf) it.next()).a);
                            String i2 = b00.i("feature_usage_timestamp_reported_feature_", num);
                            if (!sharedPreferences.contains(i2)) {
                                i2 = b00.i("feature_usage_timestamp_detected_feature_", num);
                            }
                            String i3 = b00.i("feature_usage_timestamp_reported_feature_", num);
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
                    oefVar.h = currentTimeMillis;
                    edit.putLong("feature_usage_last_report_time", currentTimeMillis).apply();
                    return;
                }
                return;
            case 3:
                fdf fdfVar = (fdf) obj;
                HashMap hashMap = fdfVar.j;
                l2f l2fVar = l2f.f;
                rgd rgdVar = (rgd) hashMap.get(l2fVar);
                if (rgdVar != null) {
                    rgd rgdVar2 = rgdVar;
                    led ledVar = rgdVar2.a;
                    if (ledVar == null) {
                        rgd rgdVar3 = rgdVar2;
                        led ledVar2 = new led(rgdVar3, rgdVar3.c);
                        rgdVar2.a = ledVar2;
                        ledVar = ledVar2;
                    }
                    Iterator it2 = ledVar.iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        Object obj2 = (Collection) rgdVar.c.get(next);
                        if (obj2 == null) {
                            obj2 = new ArrayList(3);
                        }
                        List list2 = (List) obj2;
                        ArrayList arrayList2 = new ArrayList(list2 instanceof RandomAccess ? new sed(rgdVar, next, list2, null) : new m3(rgdVar, next, list2, (m3) null));
                        Collections.sort(arrayList2);
                        oye oyeVar = new oye();
                        int size = arrayList2.size();
                        long j6 = 0;
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj3 = arrayList2.get(i4);
                            i4++;
                            j6 = ((Long) obj3).longValue() + j6;
                        }
                        oyeVar.c = Long.valueOf((j6 / arrayList2.size()) & Long.MAX_VALUE);
                        oyeVar.a = Long.valueOf(fdf.a(arrayList2, 100.0d) & Long.MAX_VALUE);
                        oyeVar.f = Long.valueOf(fdf.a(arrayList2, d) & Long.MAX_VALUE);
                        oyeVar.e = Long.valueOf(fdf.a(arrayList2, 50.0d) & Long.MAX_VALUE);
                        oyeVar.d = Long.valueOf(fdf.a(arrayList2, 25.0d) & Long.MAX_VALUE);
                        oyeVar.b = Long.valueOf(fdf.a(arrayList2, 0.0d) & Long.MAX_VALUE);
                        aze azeVar = new aze(oyeVar);
                        int size2 = arrayList2.size();
                        ep epVar = new ep();
                        epVar.c = a2f.b;
                        jwd jwdVar = new jwd((byte) 1);
                        jwdVar.c = Integer.valueOf(size2 & ConnectionsManager.DEFAULT_DATACENTER_ID);
                        jwdVar.b = (iyd) next;
                        jwdVar.d = azeVar;
                        epVar.f = new uyd(jwdVar);
                        fdf fdfVar2 = fdfVar;
                        l2f l2fVar2 = l2fVar;
                        irb.c(1, new fd1(fdfVar2, new qx(epVar, 0), l2fVar2, fdfVar.b(), (byte) 3));
                        l2fVar = l2fVar2;
                        fdfVar = fdfVar2;
                        d = 75.0d;
                    }
                    hashMap.remove(l2fVar);
                    return;
                }
                return;
            case 4:
                ((ppf) obj).g(false);
                return;
            case 5:
                DataHolder dataHolder = (DataHolder) obj;
                int i5 = dataHolder.e;
                dataHolder.close();
                return;
            default:
                xnf xnfVar = (xnf) obj;
                vef vefVar = vef.O1;
                HashMap hashMap2 = xnfVar.j;
                arf arfVar = (arf) hashMap2.get(vefVar);
                if (arfVar != null) {
                    arf arfVar2 = arfVar;
                    d9f d9fVar = arfVar2.a;
                    if (d9fVar == null) {
                        arf arfVar3 = arfVar2;
                        d9f d9fVar2 = new d9f(arfVar3, arfVar3.c);
                        arfVar2.a = d9fVar2;
                        d9fVar = d9fVar2;
                    }
                    Iterator it3 = d9fVar.iterator();
                    while (it3.hasNext()) {
                        Object next2 = it3.next();
                        Object obj4 = (Collection) arfVar.c.get(next2);
                        if (obj4 == null) {
                            obj4 = new ArrayList(i);
                        }
                        List list3 = (List) obj4;
                        ArrayList arrayList3 = new ArrayList(list3 instanceof RandomAccess ? new fkf(arfVar, next2, list3, m3Var) : new m3(arfVar, next2, list3, m3Var));
                        Collections.sort(arrayList3);
                        oye oyeVar2 = new oye();
                        int size3 = arrayList3.size();
                        long j7 = 0;
                        int i6 = 0;
                        while (i6 < size3) {
                            Object obj5 = arrayList3.get(i6);
                            i6++;
                            j7 = ((Long) obj5).longValue() + j7;
                        }
                        oyeVar2.c = Long.valueOf((j7 / arrayList3.size()) & Long.MAX_VALUE);
                        oyeVar2.a = Long.valueOf(xnf.a(arrayList3, 100.0d) & Long.MAX_VALUE);
                        oyeVar2.f = Long.valueOf(xnf.a(arrayList3, 75.0d) & Long.MAX_VALUE);
                        oyeVar2.e = Long.valueOf(xnf.a(arrayList3, 50.0d) & Long.MAX_VALUE);
                        oyeVar2.d = Long.valueOf(xnf.a(arrayList3, 25.0d) & Long.MAX_VALUE);
                        oyeVar2.b = Long.valueOf(xnf.a(arrayList3, 0.0d) & Long.MAX_VALUE);
                        jcf jcfVar = new jcf(oyeVar2);
                        int size4 = arrayList3.size();
                        ie4 ie4Var = new ie4();
                        ie4Var.c = bef.b;
                        jwd jwdVar2 = new jwd((byte) 3);
                        jwdVar2.c = Integer.valueOf(size4 & ConnectionsManager.DEFAULT_DATACENTER_ID);
                        jwdVar2.b = (o1e) next2;
                        jwdVar2.d = jcfVar;
                        ie4Var.h = new y1e(jwdVar2);
                        xnf xnfVar2 = xnfVar;
                        vef vefVar2 = vefVar;
                        irb.c(1, new fd1(xnfVar2, new qx(ie4Var, 0), vefVar2, xnfVar.c(), (byte) 4));
                        vefVar = vefVar2;
                        xnfVar = xnfVar2;
                        m3Var = null;
                        i = 3;
                    }
                    hashMap2.remove(vefVar);
                    return;
                }
                return;
        }
    }

    public ixd(med medVar, DataHolder dataHolder) {
        this.a = (byte) 5;
        this.b = dataHolder;
    }

    public /* synthetic */ ixd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
