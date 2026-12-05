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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class ppd implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ ppd(orf orfVar) {
        this.a = (byte) 8;
        mif mifVar = mif.b;
        this.b = orfVar;
    }

    /* JADX WARN: Finally extract failed */
    @Override // java.lang.Runnable
    public final void run() {
        xzd xzdVar;
        kwd kwdVar;
        double d = 75.0d;
        int i = 3;
        m3 m3Var = null;
        long j = 0;
        switch (this.a) {
            case 0:
                wpd wpdVar = (wpd) this.b;
                ti0 ti0Var = wpdVar.e;
                ti0Var.k(0);
                fj0 fj0Var = pwd.i;
                ti0Var.j(24, wpdVar.d, fj0Var);
                wpdVar.c(fj0Var);
                return;
            case 1:
                r1e r1eVar = (r1e) this.b;
                if (r1eVar == null || (xzdVar = r1eVar.n) == null) {
                    return;
                }
                this.b = null;
                if (xzdVar.isDone()) {
                    Object obj = r1eVar.a;
                    if (obj == null) {
                        if (xzdVar.isDone()) {
                            if (zwd.h.f(r1eVar, null, r1e.h(xzdVar))) {
                                r1e.j(r1eVar);
                                return;
                            }
                            return;
                        }
                        iwd iwdVar = new iwd(r1eVar, xzdVar);
                        if (zwd.h.f(r1eVar, null, iwdVar)) {
                            try {
                                xzdVar.c(iwdVar, zxd.a);
                                return;
                            } catch (Throwable th) {
                                try {
                                    kwdVar = new kwd(th);
                                } catch (Error | Exception unused) {
                                    kwdVar = kwd.b;
                                }
                                zwd.h.f(r1eVar, iwdVar, kwdVar);
                                return;
                            }
                        }
                        obj = r1eVar.a;
                    }
                    if (obj instanceof hwd) {
                        xzdVar.cancel(((hwd) obj).a);
                        return;
                    }
                    return;
                }
                try {
                    ScheduledFuture scheduledFuture = r1eVar.r;
                    r1eVar.r = null;
                    String str = "Timed out";
                    if (scheduledFuture != null) {
                        try {
                            long abs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                            if (abs > 10) {
                                str = "Timed out (timeout delayed by " + abs + " ms after scheduled time)";
                            }
                        } catch (Throwable th2) {
                            if (zwd.h.f(r1eVar, null, new kwd(new f1e(str)))) {
                                r1e.j(r1eVar);
                            }
                            throw th2;
                        }
                    }
                    if (zwd.h.f(r1eVar, null, new kwd(new f1e(str + ": " + xzdVar.toString())))) {
                        r1e.j(r1eVar);
                    }
                    xzdVar.cancel(true);
                    return;
                } catch (Throwable th3) {
                    xzdVar.cancel(true);
                    throw th3;
                }
            case 2:
                List list = ((n1e) this.b).e;
                if (list != null) {
                    list.isEmpty();
                }
                throw null;
            case 3:
                c5f c5fVar = (c5f) this.b;
                k9f k9fVar = c5fVar.g;
                if (k9fVar != null) {
                    c5fVar.a.a((wgf) c5fVar.c.b(k9fVar).a(), rt7.z3);
                }
                c5fVar.e();
                return;
            case 4:
                fif fifVar = (fif) this.b;
                HashSet hashSet = fifVar.f;
                SharedPreferences sharedPreferences = fifVar.b;
                HashSet hashSet2 = fifVar.g;
                if (hashSet.isEmpty()) {
                    return;
                }
                long j2 = true != hashSet2.equals(hashSet) ? 86400000L : 172800000L;
                long currentTimeMillis = System.currentTimeMillis();
                long j3 = fifVar.h;
                if (j3 == 0 || currentTimeMillis - j3 >= j2) {
                    fif.i.b("Upload the feature usage report.", new Object[0]);
                    dgf l = ggf.l();
                    String str2 = fif.j;
                    l.c();
                    ggf.n((ggf) l.b, str2);
                    String str3 = fifVar.c;
                    l.c();
                    ggf.m((ggf) l.b, str3);
                    ggf ggfVar = (ggf) l.a();
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(hashSet);
                    kff l2 = nff.l();
                    l2.c();
                    nff.n((nff) l2.b, arrayList);
                    l2.c();
                    nff.m((nff) l2.b, ggfVar);
                    nff nffVar = (nff) l2.a();
                    ugf m = wgf.m();
                    m.c();
                    wgf.s((wgf) m.b, nffVar);
                    fifVar.a.a((wgf) m.a(), rt7.R3);
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    if (!hashSet2.equals(hashSet)) {
                        hashSet2.clear();
                        hashSet2.addAll(hashSet);
                        Iterator it = hashSet2.iterator();
                        while (it.hasNext()) {
                            String num = Integer.toString(((hef) it.next()).a);
                            String i2 = a10.i("feature_usage_timestamp_reported_feature_", num);
                            if (!sharedPreferences.contains(i2)) {
                                i2 = a10.i("feature_usage_timestamp_detected_feature_", num);
                            }
                            String i3 = a10.i("feature_usage_timestamp_reported_feature_", num);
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
                    fifVar.h = currentTimeMillis;
                    edit.putLong("feature_usage_last_report_time", currentTimeMillis).apply();
                    return;
                }
                return;
            case 5:
                xgf xgfVar = (xgf) this.b;
                c6f c6fVar = c6f.f;
                HashMap hashMap = xgfVar.j;
                jkd jkdVar = (jkd) hashMap.get(c6fVar);
                if (jkdVar != null) {
                    jkd jkdVar2 = jkdVar;
                    cid cidVar = jkdVar2.a;
                    if (cidVar == null) {
                        jkd jkdVar3 = jkdVar2;
                        cid cidVar2 = new cid(jkdVar3, jkdVar3.c);
                        jkdVar2.a = cidVar2;
                        cidVar = cidVar2;
                    }
                    Iterator it2 = cidVar.iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        Object obj2 = (Collection) jkdVar.c.get(next);
                        if (obj2 == null) {
                            obj2 = new ArrayList(3);
                        }
                        List list2 = (List) obj2;
                        ArrayList arrayList2 = new ArrayList(list2 instanceof RandomAccess ? new jid(jkdVar, next, list2, null) : new m3(jkdVar, next, list2, (m3) null));
                        Collections.sort(arrayList2);
                        f2f f2fVar = new f2f();
                        int size = arrayList2.size();
                        long j6 = 0;
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj3 = arrayList2.get(i4);
                            i4++;
                            j6 = ((Long) obj3).longValue() + j6;
                        }
                        f2fVar.c = Long.valueOf((j6 / arrayList2.size()) & Long.MAX_VALUE);
                        f2fVar.a = Long.valueOf(xgf.a(arrayList2, 100.0d) & Long.MAX_VALUE);
                        f2fVar.f = Long.valueOf(xgf.a(arrayList2, d) & Long.MAX_VALUE);
                        f2fVar.e = Long.valueOf(xgf.a(arrayList2, 50.0d) & Long.MAX_VALUE);
                        f2fVar.d = Long.valueOf(xgf.a(arrayList2, 25.0d) & Long.MAX_VALUE);
                        f2fVar.b = Long.valueOf(xgf.a(arrayList2, 0.0d) & Long.MAX_VALUE);
                        r2f r2fVar = new r2f(f2fVar);
                        int size2 = arrayList2.size();
                        rp rpVar = new rp();
                        rpVar.c = r5f.b;
                        c0e c0eVar = new c0e((byte) 1);
                        c0eVar.c = Integer.valueOf(size2 & ConnectionsManager.DEFAULT_DATACENTER_ID);
                        c0eVar.b = (a2e) next;
                        c0eVar.d = r2fVar;
                        rpVar.f = new m2e(c0eVar);
                        wub.c(1, new ee1(xgfVar, new ey(rpVar, 0), c6fVar, xgfVar.b(), (byte) 4));
                        d = 75.0d;
                    }
                    hashMap.remove(c6fVar);
                    return;
                }
                return;
            case 6:
                ((gtf) this.b).g(false);
                return;
            case 7:
                DataHolder dataHolder = (DataHolder) this.b;
                int i5 = dataHolder.e;
                dataHolder.close();
                return;
            default:
                orf orfVar = (orf) this.b;
                mif mifVar = mif.O1;
                HashMap hashMap2 = orfVar.j;
                suf sufVar = (suf) hashMap2.get(mifVar);
                if (sufVar != null) {
                    suf sufVar2 = sufVar;
                    ucf ucfVar = sufVar2.a;
                    if (ucfVar == null) {
                        suf sufVar3 = sufVar2;
                        ucf ucfVar2 = new ucf(sufVar3, sufVar3.c);
                        sufVar2.a = ucfVar2;
                        ucfVar = ucfVar2;
                    }
                    Iterator it3 = ucfVar.iterator();
                    while (it3.hasNext()) {
                        Object next2 = it3.next();
                        Object obj4 = (Collection) sufVar.c.get(next2);
                        if (obj4 == null) {
                            obj4 = new ArrayList(i);
                        }
                        List list3 = (List) obj4;
                        ArrayList arrayList3 = new ArrayList(list3 instanceof RandomAccess ? new wnf(sufVar, next2, list3, m3Var) : new m3(sufVar, next2, list3, m3Var));
                        Collections.sort(arrayList3);
                        f2f f2fVar2 = new f2f();
                        int size3 = arrayList3.size();
                        long j7 = 0;
                        int i6 = 0;
                        while (i6 < size3) {
                            Object obj5 = arrayList3.get(i6);
                            i6++;
                            j7 = ((Long) obj5).longValue() + j7;
                        }
                        f2fVar2.c = Long.valueOf((j7 / arrayList3.size()) & Long.MAX_VALUE);
                        f2fVar2.a = Long.valueOf(orf.a(arrayList3, 100.0d) & Long.MAX_VALUE);
                        f2fVar2.f = Long.valueOf(orf.a(arrayList3, 75.0d) & Long.MAX_VALUE);
                        f2fVar2.e = Long.valueOf(orf.a(arrayList3, 50.0d) & Long.MAX_VALUE);
                        f2fVar2.d = Long.valueOf(orf.a(arrayList3, 25.0d) & Long.MAX_VALUE);
                        f2fVar2.b = Long.valueOf(orf.a(arrayList3, 0.0d) & Long.MAX_VALUE);
                        agf agfVar = new agf(f2fVar2);
                        int size4 = arrayList3.size();
                        jg4 jg4Var = new jg4();
                        jg4Var.c = shf.b;
                        c0e c0eVar2 = new c0e((byte) 3);
                        c0eVar2.c = Integer.valueOf(size4 & ConnectionsManager.DEFAULT_DATACENTER_ID);
                        c0eVar2.b = (g5e) next2;
                        c0eVar2.d = agfVar;
                        jg4Var.h = new q5e(c0eVar2);
                        orf orfVar2 = orfVar;
                        mif mifVar2 = mifVar;
                        wub.c(1, new ee1(orfVar2, new ey(jg4Var, 0), mifVar2, orfVar.c(), (byte) 5));
                        mifVar = mifVar2;
                        orfVar = orfVar2;
                        i = 3;
                        m3Var = null;
                    }
                    hashMap2.remove(mifVar);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ ppd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public ppd(did didVar, DataHolder dataHolder) {
        this.a = (byte) 7;
        this.b = dataHolder;
    }

    public /* synthetic */ ppd() {
        this.a = (byte) 1;
    }
}
