// default package

import android.app.ActivityManager;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class i65 implements Handler.Callback {
    public static final Status F = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status G = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object H = new Object();
    public static i65 I;
    public volatile boolean E;
    public int a;
    public boolean b;
    public mub c;
    public pe4 d;
    public final Context e;
    public final d65 f;
    public final qgc h;
    public final AtomicInteger n;
    public final AtomicInteger r;
    public final ConcurrentHashMap s;
    public final rt w;
    public final rt x;
    public final ai9 y;

    public i65(Context context, Looper looper) {
        d65 d65Var = d65.e;
        this.a = 10000;
        this.b = false;
        this.n = new AtomicInteger(1);
        this.r = new AtomicInteger(0);
        this.s = new ConcurrentHashMap(5, 0.75f, 1);
        this.w = new rt(0);
        this.x = new rt(0);
        this.E = true;
        this.e = context;
        ai9 ai9Var = new ai9(looper, this);
        this.y = ai9Var;
        this.f = d65Var;
        this.h = new qgc(d65Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = ote.d;
        if (bool == null) {
            bool = Boolean.valueOf(e7f.a() && packageManager.hasSystemFeature("android.hardware.type.automotive"));
            ote.d = bool;
        }
        if (bool.booleanValue()) {
            this.E = false;
        }
        ai9Var.sendMessage(ai9Var.obtainMessage(6));
    }

    public static void a() {
        synchronized (H) {
            i65 i65Var = I;
            if (i65Var != null) {
                i65Var.r.incrementAndGet();
                ai9 ai9Var = i65Var.y;
                ai9Var.sendMessageAtFrontOfQueue(ai9Var.obtainMessage(10));
            }
        }
    }

    public static Status d(hp hpVar, mv2 mv2Var) {
        String str = hpVar.b.c;
        String valueOf = String.valueOf(mv2Var);
        StringBuilder sb = new StringBuilder(str.length() + 63 + valueOf.length());
        sb.append("API: ");
        sb.append(str);
        sb.append(" is not available on this device. Connection failed with: ");
        sb.append(valueOf);
        return new Status(17, sb.toString(), mv2Var.c, mv2Var);
    }

    public static i65 e(Context context) {
        i65 i65Var;
        synchronized (H) {
            i65Var = I;
            if (i65Var == null) {
                Looper looper = zof.a().getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = d65.d;
                i65 i65Var2 = new i65(applicationContext, looper);
                I = i65Var2;
                i65Var = i65Var2;
            }
        }
        return i65Var;
    }

    public final khd b(c65 c65Var) {
        hp hpVar = c65Var.f;
        ConcurrentHashMap concurrentHashMap = this.s;
        khd khdVar = (khd) concurrentHashMap.get(hpVar);
        if (khdVar == null) {
            khdVar = new khd(this, c65Var);
            concurrentHashMap.put(hpVar, khdVar);
        }
        if (khdVar.b.w()) {
            this.x.add(hpVar);
        }
        khdVar.o();
        return khdVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(TaskCompletionSource taskCompletionSource, int i, c65 c65Var) {
        qhd qhdVar;
        i65 i65Var;
        long j;
        long j2;
        if (i == 0) {
            return;
        }
        hp hpVar = c65Var.f;
        if (f()) {
            zv9 zv9Var = (zv9) yv9.z().b;
            boolean z = true;
            if (zv9Var != null) {
                if (zv9Var.b) {
                    boolean z2 = zv9Var.c;
                    khd khdVar = (khd) this.s.get(hpVar);
                    if (khdVar != null) {
                        y55 y55Var = khdVar.b;
                        if (y55Var instanceof rh0) {
                            y55 y55Var2 = y55Var;
                            if (y55Var2.B != null && !y55Var2.r()) {
                                ov2 a = qhd.a(khdVar, y55Var2, i);
                                if (a != null) {
                                    khdVar.n++;
                                    z = a.c;
                                }
                            }
                        }
                    }
                    z = z2;
                }
            }
            if (z) {
                long currentTimeMillis = System.currentTimeMillis();
                j2 = SystemClock.elapsedRealtime();
                j = currentTimeMillis;
            } else {
                j = 0;
                j2 = 0;
            }
            i65Var = this;
            qhdVar = new qhd(i65Var, i, hpVar, j, j2);
            if (qhdVar == null) {
                Task task = taskCompletionSource.getTask();
                ai9 ai9Var = i65Var.y;
                Objects.requireNonNull(ai9Var);
                task.addOnCompleteListener(new wk5(ai9Var, (byte) 2), qhdVar);
                return;
            }
            return;
        }
        qhdVar = null;
        i65Var = this;
        if (qhdVar == null) {
        }
    }

    public final boolean f() {
        if (this.b) {
            return false;
        }
        zv9 zv9Var = (zv9) yv9.z().b;
        if (zv9Var != null && !zv9Var.b) {
            return false;
        }
        int z = this.h.z(203400000);
        return z == -1 || z == 0;
    }

    public final boolean g(mv2 mv2Var, int i) {
        PendingIntent pendingIntent;
        d65 d65Var = this.f;
        d65Var.getClass();
        Context context = this.e;
        if (!yw5.f(context)) {
            boolean b = mv2Var.b();
            int i2 = mv2Var.b;
            if (b) {
                pendingIntent = mv2Var.c;
            } else {
                pendingIntent = null;
                Intent a = d65Var.a(i2, context, null);
                if (a != null) {
                    pendingIntent = PendingIntent.getActivity(context, 0, a, 201326592);
                }
            }
            if (pendingIntent != null) {
                int i3 = GoogleApiActivity.b;
                Intent intent = new Intent(context, (Class<?>) GoogleApiActivity.class);
                intent.putExtra("pending_intent", pendingIntent);
                intent.putExtra("failing_client_id", i);
                intent.putExtra("notify_manager", true);
                d65Var.g(context, i2, PendingIntent.getActivity(context, 0, intent, rid.a | TLObject.FLAG_27));
                Integer num = mv2Var.e;
                dhd dhdVar = new dhd(num == null ? -1 : num.intValue(), mv2Var.b, System.currentTimeMillis(), context.getPackageName(), false);
                pe4 pe4Var = d65Var.c;
                if (pe4Var == null) {
                    pe4Var = new pe4(context, pe4.n, xo.g, b65.c);
                    d65Var.c = pe4Var;
                }
                xtb b2 = ytb.b();
                b2.c = new xb4[]{std.b};
                b2.b = false;
                b2.a = new vid(dhdVar, (byte) 0);
                pe4Var.e(2, b2.a());
                return true;
            }
        }
        return false;
    }

    public final void h(mv2 mv2Var, int i) {
        if (g(mv2Var, i)) {
            return;
        }
        ai9 ai9Var = this.y;
        ai9Var.sendMessage(ai9Var.obtainMessage(5, i, 0, mv2Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:161:0x02ef  */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean handleMessage(Message message) {
        khd khdVar;
        boolean z;
        xb4[] f;
        ap apVar = pe4.o;
        int i = message.what;
        nub nubVar = nub.b;
        Context context = this.e;
        ai9 ai9Var = this.y;
        ConcurrentHashMap concurrentHashMap = this.s;
        switch (i) {
            case 1:
                this.a = (int) (true != ((Boolean) message.obj).booleanValue() ? 300000L : 10000L);
                ai9Var.removeMessages(12);
                Iterator it = concurrentHashMap.keySet().iterator();
                while (it.hasNext()) {
                    ai9Var.sendMessageDelayed(ai9Var.obtainMessage(12, (hp) it.next()), this.a);
                }
                return true;
            case 2:
                message.obj.getClass();
                nfc.e();
                return false;
            case 3:
                for (khd khdVar2 : concurrentHashMap.values()) {
                    j7f.d(khdVar2.o.y);
                    khdVar2.m = null;
                    khdVar2.o();
                }
                return true;
            case 4:
            case 8:
            case 13:
                vhd vhdVar = (vhd) message.obj;
                c65 c65Var = vhdVar.c;
                nid nidVar = vhdVar.a;
                khd khdVar3 = (khd) concurrentHashMap.get(c65Var.f);
                if (khdVar3 == null) {
                    khdVar3 = b(c65Var);
                }
                if (!khdVar3.b.w() || this.r.get() == vhdVar.b) {
                    khdVar3.m(nidVar);
                    return true;
                }
                nidVar.a(F);
                khdVar3.n();
                return true;
            case 5:
                int i2 = message.arg1;
                mv2 mv2Var = (mv2) message.obj;
                Iterator it2 = concurrentHashMap.values().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        khdVar = (khd) it2.next();
                        if (khdVar.i == i2) {
                        }
                    } else {
                        khdVar = null;
                    }
                }
                if (khdVar == null) {
                    StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 65);
                    sb.append("Could not find API instance ");
                    sb.append(i2);
                    sb.append(" while trying to fail enqueued calls.");
                    Log.wtf("GoogleApiManager", sb.toString(), new Exception());
                    return true;
                }
                int i3 = mv2Var.b;
                if (i3 != 13) {
                    khdVar.g(d(khdVar.c, mv2Var));
                    return true;
                }
                this.f.getClass();
                int i4 = x65.e;
                String d = mv2.d(i3);
                String str = mv2Var.d;
                StringBuilder sb2 = new StringBuilder(d.length() + 69 + String.valueOf(str).length());
                sb2.append("Error resolution was canceled by the user, original error message: ");
                sb2.append(d);
                sb2.append(": ");
                sb2.append(str);
                khdVar.g(new Status(17, sb2.toString(), null, null));
                return true;
            case 6:
                if (context.getApplicationContext() instanceof Application) {
                    ze0.b((Application) context.getApplicationContext());
                    ze0 ze0Var = ze0.e;
                    ze0Var.a(new jhd(this));
                    AtomicBoolean atomicBoolean = ze0Var.a;
                    AtomicBoolean atomicBoolean2 = ze0Var.b;
                    if (!atomicBoolean2.get()) {
                        if (gp.H()) {
                            z = true;
                            if (!z) {
                                this.a = 300000;
                                return true;
                            }
                        } else {
                            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                            ActivityManager.getMyMemoryState(runningAppProcessInfo);
                            if (!atomicBoolean2.getAndSet(true) && runningAppProcessInfo.importance > 100) {
                                atomicBoolean.set(true);
                            }
                        }
                    }
                    z = atomicBoolean.get();
                    if (!z) {
                    }
                }
                return true;
            case 7:
                b((c65) message.obj);
                return true;
            case 9:
                if (concurrentHashMap.containsKey(message.obj)) {
                    khd khdVar4 = (khd) concurrentHashMap.get(message.obj);
                    j7f.d(khdVar4.o.y);
                    if (khdVar4.k) {
                        khdVar4.o();
                        return true;
                    }
                }
                return true;
            case 10:
                rt rtVar = this.x;
                rtVar.getClass();
                mt mtVar = new mt(rtVar);
                while (mtVar.hasNext()) {
                    khd khdVar5 = (khd) concurrentHashMap.remove((hp) mtVar.next());
                    if (khdVar5 != null) {
                        khdVar5.n();
                    }
                }
                rtVar.clear();
                return true;
            case 11:
                if (concurrentHashMap.containsKey(message.obj)) {
                    khd khdVar6 = (khd) concurrentHashMap.get(message.obj);
                    i65 i65Var = khdVar6.o;
                    j7f.d(i65Var.y);
                    boolean z2 = khdVar6.k;
                    if (z2) {
                        if (z2) {
                            i65 i65Var2 = khdVar6.o;
                            hp hpVar = khdVar6.c;
                            i65Var2.y.removeMessages(11, hpVar);
                            i65Var2.y.removeMessages(9, hpVar);
                            khdVar6.k = false;
                        }
                        khdVar6.g(i65Var.f.c(i65Var.e, e65.a) == 18 ? new Status(21, "Connection timed out waiting for Google Play services update to complete.", null, null) : new Status(22, "API failed to connect while resuming due to an unknown error.", null, null));
                        khdVar6.b.d("Timing out connection while resuming.");
                        return true;
                    }
                }
                return true;
            case 12:
                if (concurrentHashMap.containsKey(message.obj)) {
                    khd khdVar7 = (khd) concurrentHashMap.get(message.obj);
                    j7f.d(khdVar7.o.y);
                    y55 y55Var = khdVar7.b;
                    if (y55Var.q() && khdVar7.f.isEmpty()) {
                        qgc qgcVar = khdVar7.d;
                        if (((Map) qgcVar.b).isEmpty() && ((Map) qgcVar.c).isEmpty()) {
                            y55Var.d("Timing out service connection.");
                            return true;
                        }
                        khdVar7.h();
                    }
                    return true;
                }
                return true;
            case 14:
                message.obj.getClass();
                nfc.e();
                return false;
            case 15:
                lhd lhdVar = (lhd) message.obj;
                if (concurrentHashMap.containsKey(lhdVar.a)) {
                    khd khdVar8 = (khd) concurrentHashMap.get(lhdVar.a);
                    if (khdVar8.l.contains(lhdVar) && !khdVar8.k) {
                        if (khdVar8.b.q()) {
                            khdVar8.d();
                            return true;
                        }
                        khdVar8.o();
                        return true;
                    }
                }
                return true;
            case 16:
                lhd lhdVar2 = (lhd) message.obj;
                if (concurrentHashMap.containsKey(lhdVar2.a)) {
                    khd khdVar9 = (khd) concurrentHashMap.get(lhdVar2.a);
                    if (khdVar9.l.remove(lhdVar2)) {
                        i65 i65Var3 = khdVar9.o;
                        i65Var3.y.removeMessages(15, lhdVar2);
                        i65Var3.y.removeMessages(16, lhdVar2);
                        xb4 xb4Var = lhdVar2.b;
                        LinkedList<nid> linkedList = khdVar9.a;
                        ArrayList arrayList = new ArrayList(linkedList.size());
                        for (nid nidVar2 : linkedList) {
                            if ((nidVar2 instanceof shd) && (f = ((shd) nidVar2).f(khdVar9)) != null) {
                                int length = f.length;
                                int i5 = 0;
                                while (true) {
                                    if (i5 >= length) {
                                        break;
                                    }
                                    if (!h6f.a(f[i5], xb4Var)) {
                                        i5++;
                                    } else if (i5 >= 0) {
                                        arrayList.add(nidVar2);
                                    }
                                }
                            }
                        }
                        int size = arrayList.size();
                        for (int i6 = 0; i6 < size; i6++) {
                            nid nidVar3 = (nid) arrayList.get(i6);
                            linkedList.remove(nidVar3);
                            nidVar3.b(new kkc(xb4Var));
                        }
                    }
                }
                return true;
            case 17:
                mub mubVar = this.c;
                if (mubVar != null) {
                    if (mubVar.a > 0 || f()) {
                        pe4 pe4Var = this.d;
                        if (pe4Var == null) {
                            pe4Var = new pe4(context, apVar, nubVar, b65.c);
                            this.d = pe4Var;
                        }
                        pe4Var.i(mubVar);
                    }
                    this.c = null;
                    return true;
                }
                return true;
            case 18:
                rhd rhdVar = (rhd) message.obj;
                long j = rhdVar.c;
                rm7 rm7Var = rhdVar.a;
                int i7 = rhdVar.b;
                if (j == 0) {
                    mub mubVar2 = new mub(i7, Arrays.asList(rm7Var));
                    pe4 pe4Var2 = this.d;
                    if (pe4Var2 == null) {
                        pe4Var2 = new pe4(context, apVar, nubVar, b65.c);
                        this.d = pe4Var2;
                    }
                    pe4Var2.i(mubVar2);
                    return true;
                }
                mub mubVar3 = this.c;
                if (mubVar3 != null) {
                    List list = mubVar3.b;
                    if (mubVar3.a != i7 || (list != null && list.size() >= rhdVar.d)) {
                        ai9Var.removeMessages(17);
                        mub mubVar4 = this.c;
                        if (mubVar4 != null) {
                            if (mubVar4.a > 0 || f()) {
                                pe4 pe4Var3 = this.d;
                                if (pe4Var3 == null) {
                                    pe4Var3 = new pe4(context, apVar, nubVar, b65.c);
                                    this.d = pe4Var3;
                                }
                                pe4Var3.i(mubVar4);
                            }
                            this.c = null;
                        }
                    } else {
                        mub mubVar5 = this.c;
                        if (mubVar5.b == null) {
                            mubVar5.b = new ArrayList();
                        }
                        mubVar5.b.add(rm7Var);
                    }
                }
                if (this.c == null) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(rm7Var);
                    this.c = new mub(i7, arrayList2);
                    ai9Var.sendMessageDelayed(ai9Var.obtainMessage(17), j);
                    return true;
                }
                return true;
            case 19:
                this.b = false;
                return true;
            default:
                StringBuilder sb3 = new StringBuilder(String.valueOf(i).length() + 20);
                sb3.append("Unknown message id: ");
                sb3.append(i);
                Log.w("GoogleApiManager", sb3.toString());
                return false;
        }
    }
}
