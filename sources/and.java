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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final /* synthetic */ class and implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ and(apf apfVar) {
        this.a = (byte) 8;
        yff yffVar = yff.b;
        this.b = apfVar;
    }

    /* JADX WARN: Finally extract failed */
    @Override // java.lang.Runnable
    public final void run() {
        ixd ixdVar;
        wtd wtdVar;
        double d = 75.0d;
        int i = 3;
        m3 m3Var = null;
        long j = 0;
        switch (this.a) {
            case 0:
                hnd hndVar = (hnd) this.b;
                fi0 fi0Var = hndVar.e;
                fi0Var.k(0);
                ri0 ri0Var = bud.i;
                fi0Var.j(24, hndVar.d, ri0Var);
                hndVar.c(ri0Var);
                return;
            case 1:
                czd czdVar = (czd) this.b;
                if (czdVar == null || (ixdVar = czdVar.n) == null) {
                    return;
                }
                this.b = null;
                if (ixdVar.isDone()) {
                    Object obj = czdVar.a;
                    if (obj == null) {
                        if (ixdVar.isDone()) {
                            if (lud.h.f(czdVar, null, czd.h(ixdVar))) {
                                czd.j(czdVar);
                                return;
                            }
                            return;
                        }
                        utd utdVar = new utd(czdVar, ixdVar);
                        if (lud.h.f(czdVar, null, utdVar)) {
                            try {
                                ixdVar.c(utdVar, lvd.a);
                                return;
                            } catch (Throwable th) {
                                try {
                                    wtdVar = new wtd(th);
                                } catch (Error | Exception unused) {
                                    wtdVar = wtd.b;
                                }
                                lud.h.f(czdVar, utdVar, wtdVar);
                                return;
                            }
                        }
                        obj = czdVar.a;
                    }
                    if (obj instanceof ttd) {
                        ixdVar.cancel(((ttd) obj).a);
                        return;
                    }
                    return;
                }
                try {
                    ScheduledFuture scheduledFuture = czdVar.r;
                    czdVar.r = null;
                    String str = "Timed out";
                    if (scheduledFuture != null) {
                        try {
                            long abs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                            if (abs > 10) {
                                str = "Timed out (timeout delayed by " + abs + " ms after scheduled time)";
                            }
                        } catch (Throwable th2) {
                            if (lud.h.f(czdVar, null, new wtd(new qyd(str)))) {
                                czd.j(czdVar);
                            }
                            throw th2;
                        }
                    }
                    if (lud.h.f(czdVar, null, new wtd(new qyd(str + ": " + ixdVar.toString())))) {
                        czd.j(czdVar);
                    }
                    ixdVar.cancel(true);
                    return;
                } catch (Throwable th3) {
                    ixdVar.cancel(true);
                    throw th3;
                }
            case 2:
                List list = ((yyd) this.b).e;
                if (list != null) {
                    list.isEmpty();
                }
                throw null;
            case 3:
                o2f o2fVar = (o2f) this.b;
                w6f w6fVar = o2fVar.g;
                if (w6fVar != null) {
                    o2fVar.a.a((hef) o2fVar.c.b(w6fVar).a(), or7.z3);
                }
                o2fVar.e();
                return;
            case 4:
                rff rffVar = (rff) this.b;
                HashSet hashSet = rffVar.f;
                SharedPreferences sharedPreferences = rffVar.b;
                HashSet hashSet2 = rffVar.g;
                if (hashSet.isEmpty()) {
                    return;
                }
                long j2 = true != hashSet2.equals(hashSet) ? 86400000L : 172800000L;
                long currentTimeMillis = System.currentTimeMillis();
                long j3 = rffVar.h;
                if (j3 == 0 || currentTimeMillis - j3 >= j2) {
                    rff.i.b("Upload the feature usage report.", new Object[0]);
                    pdf l = sdf.l();
                    String str2 = rff.j;
                    l.c();
                    sdf.n((sdf) l.b, str2);
                    String str3 = rffVar.c;
                    l.c();
                    sdf.m((sdf) l.b, str3);
                    sdf sdfVar = (sdf) l.a();
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(hashSet);
                    wcf l2 = zcf.l();
                    l2.c();
                    zcf.n((zcf) l2.b, arrayList);
                    l2.c();
                    zcf.m((zcf) l2.b, sdfVar);
                    zcf zcfVar = (zcf) l2.a();
                    fef m = hef.m();
                    m.c();
                    hef.s((hef) m.b, zcfVar);
                    rffVar.a.a((hef) m.a(), or7.R3);
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    if (!hashSet2.equals(hashSet)) {
                        hashSet2.clear();
                        hashSet2.addAll(hashSet);
                        Iterator it = hashSet2.iterator();
                        while (it.hasNext()) {
                            String num = Integer.toString(((tbf) it.next()).a);
                            String i2 = m00.i("feature_usage_timestamp_reported_feature_", num);
                            if (!sharedPreferences.contains(i2)) {
                                i2 = m00.i("feature_usage_timestamp_detected_feature_", num);
                            }
                            String i3 = m00.i("feature_usage_timestamp_reported_feature_", num);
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
                    rffVar.h = currentTimeMillis;
                    edit.putLong("feature_usage_last_report_time", currentTimeMillis).apply();
                    return;
                }
                return;
            case 5:
                ief iefVar = (ief) this.b;
                o3f o3fVar = o3f.f;
                HashMap hashMap = iefVar.j;
                vhd vhdVar = (vhd) hashMap.get(o3fVar);
                if (vhdVar != null) {
                    vhd vhdVar2 = vhdVar;
                    pfd pfdVar = vhdVar2.a;
                    if (pfdVar == null) {
                        vhd vhdVar3 = vhdVar2;
                        pfd pfdVar2 = new pfd(vhdVar3, vhdVar3.c);
                        vhdVar2.a = pfdVar2;
                        pfdVar = pfdVar2;
                    }
                    Iterator it2 = pfdVar.iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        Object obj2 = (Collection) vhdVar.c.get(next);
                        if (obj2 == null) {
                            obj2 = new ArrayList(3);
                        }
                        List list2 = (List) obj2;
                        ArrayList arrayList2 = new ArrayList(list2 instanceof RandomAccess ? new wfd(vhdVar, next, list2, null) : new m3(vhdVar, next, list2, (m3) null));
                        Collections.sort(arrayList2);
                        rze rzeVar = new rze();
                        int size = arrayList2.size();
                        long j6 = 0;
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj3 = arrayList2.get(i4);
                            i4++;
                            j6 = ((Long) obj3).longValue() + j6;
                        }
                        rzeVar.c = Long.valueOf((j6 / arrayList2.size()) & Long.MAX_VALUE);
                        rzeVar.a = Long.valueOf(ief.a(arrayList2, 100.0d) & Long.MAX_VALUE);
                        rzeVar.f = Long.valueOf(ief.a(arrayList2, d) & Long.MAX_VALUE);
                        rzeVar.e = Long.valueOf(ief.a(arrayList2, 50.0d) & Long.MAX_VALUE);
                        rzeVar.d = Long.valueOf(ief.a(arrayList2, 25.0d) & Long.MAX_VALUE);
                        rzeVar.b = Long.valueOf(ief.a(arrayList2, 0.0d) & Long.MAX_VALUE);
                        d0f d0fVar = new d0f(rzeVar);
                        int size2 = arrayList2.size();
                        dp dpVar = new dp();
                        dpVar.c = d3f.b;
                        nxd nxdVar = new nxd((byte) 1);
                        nxdVar.c = Integer.valueOf(size2 & ConnectionsManager.DEFAULT_DATACENTER_ID);
                        nxdVar.b = (lzd) next;
                        nxdVar.d = d0fVar;
                        dpVar.f = new xzd(nxdVar);
                        psb.c(1, new rd1(iefVar, new px(dpVar, 0), o3fVar, iefVar.b(), (byte) 4));
                        d = 75.0d;
                    }
                    hashMap.remove(o3fVar);
                    return;
                }
                return;
            case 6:
                ((sqf) this.b).g(false);
                return;
            case 7:
                DataHolder dataHolder = (DataHolder) this.b;
                int i5 = dataHolder.e;
                dataHolder.close();
                return;
            default:
                apf apfVar = (apf) this.b;
                yff yffVar = yff.O1;
                HashMap hashMap2 = apfVar.j;
                dsf dsfVar = (dsf) hashMap2.get(yffVar);
                if (dsfVar != null) {
                    dsf dsfVar2 = dsfVar;
                    gaf gafVar = dsfVar2.a;
                    if (gafVar == null) {
                        dsf dsfVar3 = dsfVar2;
                        gaf gafVar2 = new gaf(dsfVar3, dsfVar3.c);
                        dsfVar2.a = gafVar2;
                        gafVar = gafVar2;
                    }
                    Iterator it3 = gafVar.iterator();
                    while (it3.hasNext()) {
                        Object next2 = it3.next();
                        Object obj4 = (Collection) dsfVar.c.get(next2);
                        if (obj4 == null) {
                            obj4 = new ArrayList(i);
                        }
                        List list3 = (List) obj4;
                        ArrayList arrayList3 = new ArrayList(list3 instanceof RandomAccess ? new ilf(dsfVar, next2, list3, m3Var) : new m3(dsfVar, next2, list3, m3Var));
                        Collections.sort(arrayList3);
                        rze rzeVar2 = new rze();
                        int size3 = arrayList3.size();
                        long j7 = 0;
                        int i6 = 0;
                        while (i6 < size3) {
                            Object obj5 = arrayList3.get(i6);
                            i6++;
                            j7 = ((Long) obj5).longValue() + j7;
                        }
                        rzeVar2.c = Long.valueOf((j7 / arrayList3.size()) & Long.MAX_VALUE);
                        rzeVar2.a = Long.valueOf(apf.a(arrayList3, 100.0d) & Long.MAX_VALUE);
                        rzeVar2.f = Long.valueOf(apf.a(arrayList3, 75.0d) & Long.MAX_VALUE);
                        rzeVar2.e = Long.valueOf(apf.a(arrayList3, 50.0d) & Long.MAX_VALUE);
                        rzeVar2.d = Long.valueOf(apf.a(arrayList3, 25.0d) & Long.MAX_VALUE);
                        rzeVar2.b = Long.valueOf(apf.a(arrayList3, 0.0d) & Long.MAX_VALUE);
                        mdf mdfVar = new mdf(rzeVar2);
                        int size4 = arrayList3.size();
                        df4 df4Var = new df4();
                        df4Var.c = eff.b;
                        nxd nxdVar2 = new nxd((byte) 3);
                        nxdVar2.c = Integer.valueOf(size4 & ConnectionsManager.DEFAULT_DATACENTER_ID);
                        nxdVar2.b = (r2e) next2;
                        nxdVar2.d = mdfVar;
                        df4Var.h = new b3e(nxdVar2);
                        apf apfVar2 = apfVar;
                        yff yffVar2 = yffVar;
                        psb.c(1, new rd1(apfVar2, new px(df4Var, 0), yffVar2, apfVar.c(), (byte) 5));
                        yffVar = yffVar2;
                        apfVar = apfVar2;
                        i = 3;
                        m3Var = null;
                    }
                    hashMap2.remove(yffVar);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ and(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public and(qfd qfdVar, DataHolder dataHolder) {
        this.a = (byte) 7;
        this.b = dataHolder;
    }

    public /* synthetic */ and() {
        this.a = (byte) 1;
    }
}
