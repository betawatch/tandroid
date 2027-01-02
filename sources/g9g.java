// default package

import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.Objects;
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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class g9g implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ g9g(qri qriVar) {
        this.a = (byte) 18;
        rii riiVar = rii.b;
        this.b = qriVar;
    }

    private final void a() {
        hng hngVar = (hng) this.b;
        synchronized (hng.i) {
            if (hngVar.d()) {
                hngVar.f(15);
            }
        }
    }

    /* JADX WARN: Finally extract failed */
    @Override // java.lang.Runnable
    public final void run() {
        e0h e0hVar;
        swg swgVar;
        double d = 50.0d;
        double d2 = 75.0d;
        int i = 3;
        n3 n3Var = null;
        long j = 0;
        switch (this.a) {
            case 0:
                if (l9g.h.remove(this)) {
                    pm.r(this);
                    ((hm1) this.b).run();
                    return;
                }
                return;
            case 1:
                zeg zegVar = (zeg) this.b;
                f35 f35Var = zegVar.d;
                Context context = zegVar.c;
                f35Var.getClass();
                if (y35.a.getAndSet(true)) {
                    return;
                }
                try {
                    NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
                    if (notificationManager != null) {
                        notificationManager.cancel(10436);
                        return;
                    }
                    return;
                } catch (SecurityException e) {
                    Log.d("GooglePlayServicesUtil", "Suppressing Security Exception %s in cancelAvailabilityErrorNotifications.", e);
                    return;
                }
            case 2:
                ((kfg) this.b).a();
                return;
            case 3:
                a35 a35Var = ((kfg) ((pcb) this.b).b).b;
                a35Var.d(a35Var.getClass().getName().concat(" disconnecting because it was signed out."));
                return;
            case 4:
                ((yfg) this.b).k.b(new ks2(4, null, null));
                return;
            case 5:
                return;
            case 6:
                ahg ahgVar = (ahg) this.b;
                ReentrantLock reentrantLock = ahgVar.o;
                reentrantLock.lock();
                try {
                    ahgVar.j();
                    return;
                } finally {
                    reentrantLock.unlock();
                }
            case 7:
                qxf qxfVar = (qxf) this.b;
                synchronized (qxfVar.a) {
                    if (qxfVar.b()) {
                        Log.e("WakeLock", String.valueOf(qxfVar.j).concat(" ** IS FORCE-RELEASED ON TIMEOUT **"));
                        qxfVar.d();
                        if (qxfVar.b()) {
                            qxfVar.c = 1;
                            qxfVar.e();
                            return;
                        }
                        return;
                    }
                    return;
                }
            case 8:
                if (((TaskCompletionSource) this.b).trySetException(new IOException("TIMEOUT"))) {
                    Log.w("Rpc", "No response");
                    return;
                }
                return;
            case 9:
                a();
                return;
            case 10:
                eqg eqgVar = (eqg) this.b;
                nj0 nj0Var = eqgVar.d;
                nj0Var.k(0);
                yj0 yj0Var = xwg.i;
                nj0Var.j(24, yj0Var);
                eqgVar.c(yj0Var);
                return;
            case 11:
                y1h y1hVar = (y1h) this.b;
                if (y1hVar == null || (e0hVar = y1hVar.n) == null) {
                    return;
                }
                this.b = null;
                if (e0hVar.isDone()) {
                    Object obj = y1hVar.a;
                    if (obj == null) {
                        if (e0hVar.isDone()) {
                            if (hxg.h.f(y1hVar, null, y1h.h(e0hVar))) {
                                y1h.j(y1hVar);
                                return;
                            }
                            return;
                        }
                        rwg rwgVar = new rwg(y1hVar, e0hVar);
                        if (hxg.h.f(y1hVar, null, rwgVar)) {
                            try {
                                e0hVar.c(rwgVar, hyg.a);
                                return;
                            } catch (Throwable th) {
                                try {
                                    swgVar = new swg(th);
                                } catch (Error | Exception unused) {
                                    swgVar = swg.b;
                                }
                                hxg.h.f(y1hVar, rwgVar, swgVar);
                                return;
                            }
                        }
                        obj = y1hVar.a;
                    }
                    if (obj instanceof qwg) {
                        e0hVar.cancel(((qwg) obj).a);
                        return;
                    }
                    return;
                }
                try {
                    ScheduledFuture scheduledFuture = y1hVar.r;
                    y1hVar.r = null;
                    String str = "Timed out";
                    if (scheduledFuture != null) {
                        try {
                            long abs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                            if (abs > 10) {
                                str = "Timed out (timeout delayed by " + abs + " ms after scheduled time)";
                            }
                        } catch (Throwable th2) {
                            if (hxg.h.f(y1hVar, null, new swg(new m1h(str)))) {
                                y1h.j(y1hVar);
                            }
                            throw th2;
                        }
                    }
                    if (hxg.h.f(y1hVar, null, new swg(new m1h(str + ": " + e0hVar.toString())))) {
                        y1h.j(y1hVar);
                    }
                    e0hVar.cancel(true);
                    return;
                } catch (Throwable th3) {
                    e0hVar.cancel(true);
                    throw th3;
                }
            case 12:
                List list = ((u1h) this.b).e;
                if (list != null) {
                    list.isEmpty();
                }
                throw null;
            case 13:
                g5i g5iVar = (g5i) this.b;
                q9i q9iVar = g5iVar.g;
                if (q9iVar != null) {
                    g5iVar.a.a((ahi) g5iVar.c.b(q9iVar).a(), jq7.z3);
                }
                g5iVar.e();
                return;
            case 14:
                kii kiiVar = (kii) this.b;
                HashSet hashSet = kiiVar.f;
                SharedPreferences sharedPreferences = kiiVar.b;
                HashSet hashSet2 = kiiVar.g;
                if (hashSet.isEmpty()) {
                    return;
                }
                long j2 = true != hashSet2.equals(hashSet) ? 86400000L : 172800000L;
                long currentTimeMillis = System.currentTimeMillis();
                long j3 = kiiVar.h;
                if (j3 == 0 || currentTimeMillis - j3 >= j2) {
                    kii.i.b("Upload the feature usage report.", new Object[0]);
                    hgi l = kgi.l();
                    String str2 = kii.j;
                    l.c();
                    kgi.n((kgi) l.b, str2);
                    String str3 = kiiVar.c;
                    l.c();
                    kgi.m((kgi) l.b, str3);
                    kgi kgiVar = (kgi) l.a();
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(hashSet);
                    pfi l2 = sfi.l();
                    l2.c();
                    sfi.n((sfi) l2.b, arrayList);
                    l2.c();
                    sfi.m((sfi) l2.b, kgiVar);
                    sfi sfiVar = (sfi) l2.a();
                    ygi m = ahi.m();
                    m.c();
                    ahi.s((ahi) m.b, sfiVar);
                    kiiVar.a.a((ahi) m.a(), jq7.R3);
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    if (!hashSet2.equals(hashSet)) {
                        hashSet2.clear();
                        hashSet2.addAll(hashSet);
                        Iterator it = hashSet2.iterator();
                        while (it.hasNext()) {
                            String num = Integer.toString(((mei) it.next()).a);
                            String i2 = b50.i("feature_usage_timestamp_reported_feature_", num);
                            if (!sharedPreferences.contains(i2)) {
                                i2 = b50.i("feature_usage_timestamp_detected_feature_", num);
                            }
                            String i3 = b50.i("feature_usage_timestamp_reported_feature_", num);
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
                    kiiVar.h = currentTimeMillis;
                    edit.putLong("feature_usage_last_report_time", currentTimeMillis).apply();
                    return;
                }
                return;
            case 15:
                bhi bhiVar = (bhi) this.b;
                f6i f6iVar = f6i.f;
                HashMap hashMap = bhiVar.j;
                vkg vkgVar = (vkg) hashMap.get(f6iVar);
                if (vkgVar != null) {
                    vkg vkgVar2 = vkgVar;
                    sig sigVar = vkgVar2.a;
                    if (sigVar == null) {
                        vkg vkgVar3 = vkgVar2;
                        sig sigVar2 = new sig(vkgVar3, vkgVar3.c);
                        vkgVar2.a = sigVar2;
                        sigVar = sigVar2;
                    }
                    Iterator it2 = sigVar.iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        Object obj2 = (Collection) vkgVar.c.get(next);
                        if (obj2 == null) {
                            obj2 = new ArrayList(3);
                        }
                        List list2 = (List) obj2;
                        ArrayList arrayList2 = new ArrayList(list2 instanceof RandomAccess ? new zig(vkgVar, next, list2, null) : new n3(vkgVar, next, list2, (n3) null));
                        Collections.sort(arrayList2);
                        k2i k2iVar = new k2i();
                        int size = arrayList2.size();
                        long j6 = 0;
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj3 = arrayList2.get(i4);
                            i4++;
                            j6 = ((Long) obj3).longValue() + j6;
                        }
                        k2iVar.c = Long.valueOf((j6 / arrayList2.size()) & Long.MAX_VALUE);
                        k2iVar.a = Long.valueOf(bhi.a(arrayList2, 100.0d) & Long.MAX_VALUE);
                        k2iVar.f = Long.valueOf(bhi.a(arrayList2, d2) & Long.MAX_VALUE);
                        k2iVar.e = Long.valueOf(bhi.a(arrayList2, 50.0d) & Long.MAX_VALUE);
                        k2iVar.d = Long.valueOf(bhi.a(arrayList2, 25.0d) & Long.MAX_VALUE);
                        k2iVar.b = Long.valueOf(bhi.a(arrayList2, 0.0d) & Long.MAX_VALUE);
                        w2i w2iVar = new w2i(k2iVar);
                        int size2 = arrayList2.size();
                        sq sqVar = new sq();
                        sqVar.c = u5i.b;
                        mlf mlfVar = new mlf((byte) 19);
                        mlfVar.c = Integer.valueOf(size2 & ConnectionsManager.DEFAULT_DATACENTER_ID);
                        mlfVar.b = (h2h) next;
                        mlfVar.d = w2iVar;
                        sqVar.f = new t2h(mlfVar);
                        zlg.a(1, new zd1(bhiVar, new xy(sqVar, 0), f6iVar, bhiVar.b(), (byte) 4));
                        d2 = 75.0d;
                    }
                    hashMap.remove(f6iVar);
                    return;
                }
                return;
            case 16:
                ((iti) this.b).g(false);
                return;
            case 17:
                DataHolder dataHolder = (DataHolder) this.b;
                int i5 = dataHolder.e;
                dataHolder.close();
                return;
            default:
                qri qriVar = (qri) this.b;
                rii riiVar = rii.R1;
                HashMap hashMap2 = qriVar.j;
                tui tuiVar = (tui) hashMap2.get(riiVar);
                if (tuiVar != null) {
                    tui tuiVar2 = tuiVar;
                    zci zciVar = tuiVar2.a;
                    if (zciVar == null) {
                        tui tuiVar3 = tuiVar2;
                        zci zciVar2 = new zci(tuiVar3, tuiVar3.c);
                        tuiVar2.a = zciVar2;
                        zciVar = zciVar2;
                    }
                    Iterator it3 = zciVar.iterator();
                    while (it3.hasNext()) {
                        Object next2 = it3.next();
                        Object obj4 = (Collection) tuiVar.c.get(next2);
                        if (obj4 == null) {
                            obj4 = new ArrayList(i);
                        }
                        List list3 = (List) obj4;
                        ArrayList arrayList3 = new ArrayList(list3 instanceof RandomAccess ? new yni(tuiVar, next2, list3, n3Var) : new n3(tuiVar, next2, list3, n3Var));
                        Collections.sort(arrayList3);
                        k2i k2iVar2 = new k2i();
                        int size3 = arrayList3.size();
                        long j7 = 0;
                        int i6 = 0;
                        while (i6 < size3) {
                            Object obj5 = arrayList3.get(i6);
                            i6++;
                            j7 = ((Long) obj5).longValue() + j7;
                        }
                        k2iVar2.c = Long.valueOf((j7 / arrayList3.size()) & Long.MAX_VALUE);
                        k2iVar2.a = Long.valueOf(qri.a(arrayList3, 100.0d) & Long.MAX_VALUE);
                        k2iVar2.f = Long.valueOf(qri.a(arrayList3, 75.0d) & Long.MAX_VALUE);
                        k2iVar2.e = Long.valueOf(qri.a(arrayList3, d) & Long.MAX_VALUE);
                        k2iVar2.d = Long.valueOf(qri.a(arrayList3, 25.0d) & Long.MAX_VALUE);
                        k2iVar2.b = Long.valueOf(qri.a(arrayList3, 0.0d) & Long.MAX_VALUE);
                        egi egiVar = new egi(k2iVar2);
                        int size4 = arrayList3.size();
                        s4f s4fVar = new s4f((byte) 4);
                        s4fVar.d = xhi.b;
                        mlf mlfVar2 = new mlf((byte) 21);
                        mlfVar2.c = Integer.valueOf(size4 & ConnectionsManager.DEFAULT_DATACENTER_ID);
                        mlfVar2.b = (o5h) next2;
                        mlfVar2.d = egiVar;
                        s4fVar.h = new y5h(mlfVar2);
                        qri qriVar2 = qriVar;
                        rii riiVar2 = riiVar;
                        zlg.a(1, new zd1(qriVar2, new xy(s4fVar, 0), riiVar2, qriVar.c(), (byte) 5));
                        riiVar = riiVar2;
                        qriVar = qriVar2;
                        d = 50.0d;
                        i = 3;
                        n3Var = null;
                    }
                    hashMap2.remove(riiVar);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ g9g(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ g9g(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj2;
    }

    public /* synthetic */ g9g() {
        this.a = (byte) 11;
    }

    public g9g(yfg yfgVar) {
        this.a = (byte) 4;
        Objects.requireNonNull(yfgVar);
        this.b = yfgVar;
    }
}
