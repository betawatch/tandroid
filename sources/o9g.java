// default package

import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.IOException;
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
import java.util.concurrent.locks.ReentrantLock;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class o9g implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ o9g(mki mkiVar) {
        this.a = (byte) 12;
        kbi kbiVar = kbi.b;
        this.b = mkiVar;
    }

    private final void a() {
        xfg xfgVar = (xfg) this.b;
        synchronized (xfg.i) {
            if (xfgVar.d()) {
                xfgVar.f(15);
            }
        }
    }

    /* JADX WARN: Finally extract failed */
    @Override // java.lang.Runnable
    public final void run() {
        xsg xsgVar;
        lpg lpgVar;
        double d = 75.0d;
        int i = 3;
        m3 m3Var = null;
        long j = 0;
        switch (this.a) {
            case 0:
                q9g q9gVar = (q9g) this.b;
                ReentrantLock reentrantLock = q9gVar.o;
                reentrantLock.lock();
                try {
                    q9gVar.j();
                    return;
                } finally {
                    reentrantLock.unlock();
                }
            case 1:
                ppf ppfVar = (ppf) this.b;
                synchronized (ppfVar.a) {
                    if (ppfVar.b()) {
                        Log.e("WakeLock", String.valueOf(ppfVar.j).concat(" ** IS FORCE-RELEASED ON TIMEOUT **"));
                        ppfVar.d();
                        if (ppfVar.b()) {
                            ppfVar.c = 1;
                            ppfVar.e();
                            return;
                        }
                        return;
                    }
                    return;
                }
            case 2:
                if (((TaskCompletionSource) this.b).trySetException(new IOException("TIMEOUT"))) {
                    Log.w("Rpc", "No response");
                    return;
                }
                return;
            case 3:
                a();
                return;
            case 4:
                uig uigVar = (uig) this.b;
                uj0 uj0Var = uigVar.d;
                uj0Var.k(0);
                fk0 fk0Var = qpg.i;
                uj0Var.j(24, fk0Var);
                uigVar.c(fk0Var);
                return;
            case 5:
                rug rugVar = (rug) this.b;
                if (rugVar == null || (xsgVar = rugVar.n) == null) {
                    return;
                }
                this.b = null;
                if (xsgVar.isDone()) {
                    Object obj = rugVar.a;
                    if (obj == null) {
                        if (xsgVar.isDone()) {
                            if (aqg.h.f(rugVar, null, rug.h(xsgVar))) {
                                rug.j(rugVar);
                                return;
                            }
                            return;
                        }
                        jpg jpgVar = new jpg(rugVar, xsgVar);
                        if (aqg.h.f(rugVar, null, jpgVar)) {
                            try {
                                xsgVar.c(jpgVar, arg.a);
                                return;
                            } catch (Throwable th) {
                                try {
                                    lpgVar = new lpg(th);
                                } catch (Error | Exception unused) {
                                    lpgVar = lpg.b;
                                }
                                aqg.h.f(rugVar, jpgVar, lpgVar);
                                return;
                            }
                        }
                        obj = rugVar.a;
                    }
                    if (obj instanceof ipg) {
                        xsgVar.cancel(((ipg) obj).a);
                        return;
                    }
                    return;
                }
                try {
                    ScheduledFuture scheduledFuture = rugVar.r;
                    rugVar.r = null;
                    String str = "Timed out";
                    if (scheduledFuture != null) {
                        try {
                            long abs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                            if (abs > 10) {
                                str = "Timed out (timeout delayed by " + abs + " ms after scheduled time)";
                            }
                        } catch (Throwable th2) {
                            if (aqg.h.f(rugVar, null, new lpg(new fug(str)))) {
                                rug.j(rugVar);
                            }
                            throw th2;
                        }
                    }
                    if (aqg.h.f(rugVar, null, new lpg(new fug(str + ": " + xsgVar.toString())))) {
                        rug.j(rugVar);
                    }
                    xsgVar.cancel(true);
                    return;
                } catch (Throwable th3) {
                    xsgVar.cancel(true);
                    throw th3;
                }
            case 6:
                List list = ((nug) this.b).e;
                if (list != null) {
                    list.isEmpty();
                }
                throw null;
            case 7:
                zxh zxhVar = (zxh) this.b;
                h2i h2iVar = zxhVar.g;
                if (h2iVar != null) {
                    zxhVar.a.a((u9i) zxhVar.c.b(h2iVar).a(), ex7.z3);
                }
                zxhVar.e();
                return;
            case 8:
                dbi dbiVar = (dbi) this.b;
                HashSet hashSet = dbiVar.f;
                SharedPreferences sharedPreferences = dbiVar.b;
                HashSet hashSet2 = dbiVar.g;
                if (hashSet.isEmpty()) {
                    return;
                }
                long j2 = true != hashSet2.equals(hashSet) ? 86400000L : 172800000L;
                long currentTimeMillis = System.currentTimeMillis();
                long j3 = dbiVar.h;
                if (j3 == 0 || currentTimeMillis - j3 >= j2) {
                    dbi.i.b("Upload the feature usage report.", new Object[0]);
                    b9i l = e9i.l();
                    String str2 = dbi.j;
                    l.c();
                    e9i.n((e9i) l.b, str2);
                    String str3 = dbiVar.c;
                    l.c();
                    e9i.m((e9i) l.b, str3);
                    e9i e9iVar = (e9i) l.a();
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(hashSet);
                    i8i l2 = l8i.l();
                    l2.c();
                    l8i.n((l8i) l2.b, arrayList);
                    l2.c();
                    l8i.m((l8i) l2.b, e9iVar);
                    l8i l8iVar = (l8i) l2.a();
                    s9i m = u9i.m();
                    m.c();
                    u9i.s((u9i) m.b, l8iVar);
                    dbiVar.a.a((u9i) m.a(), ex7.R3);
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    if (!hashSet2.equals(hashSet)) {
                        hashSet2.clear();
                        hashSet2.addAll(hashSet);
                        Iterator it = hashSet2.iterator();
                        while (it.hasNext()) {
                            String num = Integer.toString(((f7i) it.next()).a);
                            String i2 = h50.i("feature_usage_timestamp_reported_feature_", num);
                            if (!sharedPreferences.contains(i2)) {
                                i2 = h50.i("feature_usage_timestamp_detected_feature_", num);
                            }
                            String i3 = h50.i("feature_usage_timestamp_reported_feature_", num);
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
                    dbiVar.h = currentTimeMillis;
                    edit.putLong("feature_usage_last_report_time", currentTimeMillis).apply();
                    return;
                }
                return;
            case 9:
                v9i v9iVar = (v9i) this.b;
                yyh yyhVar = yyh.f;
                HashMap hashMap = v9iVar.j;
                mdg mdgVar = (mdg) hashMap.get(yyhVar);
                if (mdgVar != null) {
                    mdg mdgVar2 = mdgVar;
                    ibg ibgVar = mdgVar2.a;
                    if (ibgVar == null) {
                        mdg mdgVar3 = mdgVar2;
                        ibg ibgVar2 = new ibg(mdgVar3, mdgVar3.c);
                        mdgVar2.a = ibgVar2;
                        ibgVar = ibgVar2;
                    }
                    Iterator it2 = ibgVar.iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        Object obj2 = (Collection) mdgVar.c.get(next);
                        if (obj2 == null) {
                            obj2 = new ArrayList(3);
                        }
                        List list2 = (List) obj2;
                        ArrayList arrayList2 = new ArrayList(list2 instanceof RandomAccess ? new pbg(mdgVar, next, list2, null) : new m3(mdgVar, next, list2, (m3) null));
                        Collections.sort(arrayList2);
                        cvh cvhVar = new cvh();
                        int size = arrayList2.size();
                        long j6 = 0;
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj3 = arrayList2.get(i4);
                            i4++;
                            j6 = ((Long) obj3).longValue() + j6;
                        }
                        cvhVar.c = Long.valueOf((j6 / arrayList2.size()) & Long.MAX_VALUE);
                        cvhVar.a = Long.valueOf(v9i.a(arrayList2, 100.0d) & Long.MAX_VALUE);
                        cvhVar.f = Long.valueOf(v9i.a(arrayList2, d) & Long.MAX_VALUE);
                        cvhVar.e = Long.valueOf(v9i.a(arrayList2, 50.0d) & Long.MAX_VALUE);
                        cvhVar.d = Long.valueOf(v9i.a(arrayList2, 25.0d) & Long.MAX_VALUE);
                        cvhVar.b = Long.valueOf(v9i.a(arrayList2, 0.0d) & Long.MAX_VALUE);
                        ovh ovhVar = new ovh(cvhVar);
                        int size2 = arrayList2.size();
                        qq qqVar = new qq();
                        qqVar.c = nyh.b;
                        sbg sbgVar = new sbg((byte) 12);
                        sbgVar.c = Integer.valueOf(size2 & ConnectionsManager.DEFAULT_DATACENTER_ID);
                        sbgVar.b = (avg) next;
                        sbgVar.d = ovhVar;
                        qqVar.f = new mvg(sbgVar);
                        zkg.a(1, new ue1(v9iVar, new cz(qqVar, 0), yyhVar, v9iVar.b(), (byte) 4));
                        d = 75.0d;
                    }
                    hashMap.remove(yyhVar);
                    return;
                }
                return;
            case 10:
                ((emi) this.b).g(false);
                return;
            case 11:
                DataHolder dataHolder = (DataHolder) this.b;
                int i5 = dataHolder.e;
                dataHolder.close();
                return;
            default:
                mki mkiVar = (mki) this.b;
                kbi kbiVar = kbi.R1;
                HashMap hashMap2 = mkiVar.j;
                pni pniVar = (pni) hashMap2.get(kbiVar);
                if (pniVar != null) {
                    pni pniVar2 = pniVar;
                    r5i r5iVar = pniVar2.a;
                    if (r5iVar == null) {
                        pni pniVar3 = pniVar2;
                        r5i r5iVar2 = new r5i(pniVar3, pniVar3.c);
                        pniVar2.a = r5iVar2;
                        r5iVar = r5iVar2;
                    }
                    Iterator it3 = r5iVar.iterator();
                    while (it3.hasNext()) {
                        Object next2 = it3.next();
                        Object obj4 = (Collection) pniVar.c.get(next2);
                        if (obj4 == null) {
                            obj4 = new ArrayList(i);
                        }
                        List list3 = (List) obj4;
                        ArrayList arrayList3 = new ArrayList(list3 instanceof RandomAccess ? new ugi(pniVar, next2, list3, m3Var) : new m3(pniVar, next2, list3, m3Var));
                        Collections.sort(arrayList3);
                        cvh cvhVar2 = new cvh();
                        int size3 = arrayList3.size();
                        long j7 = 0;
                        int i6 = 0;
                        while (i6 < size3) {
                            Object obj5 = arrayList3.get(i6);
                            i6++;
                            j7 = ((Long) obj5).longValue() + j7;
                        }
                        cvhVar2.c = Long.valueOf((j7 / arrayList3.size()) & Long.MAX_VALUE);
                        cvhVar2.a = Long.valueOf(mki.a(arrayList3, 100.0d) & Long.MAX_VALUE);
                        cvhVar2.f = Long.valueOf(mki.a(arrayList3, 75.0d) & Long.MAX_VALUE);
                        cvhVar2.e = Long.valueOf(mki.a(arrayList3, 50.0d) & Long.MAX_VALUE);
                        cvhVar2.d = Long.valueOf(mki.a(arrayList3, 25.0d) & Long.MAX_VALUE);
                        cvhVar2.b = Long.valueOf(mki.a(arrayList3, 0.0d) & Long.MAX_VALUE);
                        y8i y8iVar = new y8i(cvhVar2);
                        int size4 = arrayList3.size();
                        sve sveVar = new sve((byte) 4);
                        sveVar.d = qai.b;
                        sbg sbgVar2 = new sbg((byte) 14);
                        sbgVar2.c = Integer.valueOf(size4 & ConnectionsManager.DEFAULT_DATACENTER_ID);
                        sbgVar2.b = (hyg) next2;
                        sbgVar2.d = y8iVar;
                        sveVar.h = new ryg(sbgVar2);
                        mki mkiVar2 = mkiVar;
                        kbi kbiVar2 = kbiVar;
                        zkg.a(1, new ue1(mkiVar2, new cz(sveVar, 0), kbiVar2, mkiVar.c(), (byte) 5));
                        kbiVar = kbiVar2;
                        mkiVar = mkiVar2;
                        m3Var = null;
                        i = 3;
                    }
                    hashMap2.remove(kbiVar);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ o9g(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public o9g(jbg jbgVar, DataHolder dataHolder) {
        this.a = (byte) 11;
        this.b = dataHolder;
    }

    public /* synthetic */ o9g() {
        this.a = (byte) 5;
    }
}
