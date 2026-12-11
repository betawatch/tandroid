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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class q55 implements Handler.Callback {
    public static final Status F = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status G = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object H = new Object();
    public static q55 I;
    public volatile boolean E;
    public int a;
    public boolean b;
    public rsb c;
    public zd4 d;
    public final Context e;
    public final l55 f;
    public final qec h;
    public final AtomicInteger n;
    public final AtomicInteger r;
    public final ConcurrentHashMap s;
    public final qt w;
    public final qt x;
    public final vg9 y;

    public q55(Context context, Looper looper) {
        l55 l55Var = l55.e;
        this.a = 10000;
        this.b = false;
        this.n = new AtomicInteger(1);
        this.r = new AtomicInteger(0);
        this.s = new ConcurrentHashMap(5, 0.75f, 1);
        this.w = new qt(0);
        this.x = new qt(0);
        this.E = true;
        this.e = context;
        vg9 vg9Var = new vg9(looper, this);
        this.y = vg9Var;
        this.f = l55Var;
        this.h = new qec(l55Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = fre.d;
        if (bool == null) {
            bool = Boolean.valueOf(a5f.a() && packageManager.hasSystemFeature("android.hardware.type.automotive"));
            fre.d = bool;
        }
        if (bool.booleanValue()) {
            this.E = false;
        }
        vg9Var.sendMessage(vg9Var.obtainMessage(6));
    }

    public static void a() {
        synchronized (H) {
            q55 q55Var = I;
            if (q55Var != null) {
                q55Var.r.incrementAndGet();
                vg9 vg9Var = q55Var.y;
                vg9Var.sendMessageAtFrontOfQueue(vg9Var.obtainMessage(10));
            }
        }
    }

    public static Status d(gp gpVar, av2 av2Var) {
        String str = gpVar.b.c;
        String valueOf = String.valueOf(av2Var);
        StringBuilder sb = new StringBuilder(str.length() + 63 + valueOf.length());
        sb.append("API: ");
        sb.append(str);
        sb.append(" is not available on this device. Connection failed with: ");
        sb.append(valueOf);
        return new Status(17, sb.toString(), av2Var.c, av2Var);
    }

    public static q55 e(Context context) {
        q55 q55Var;
        synchronized (H) {
            q55Var = I;
            if (q55Var == null) {
                Looper looper = xmf.a().getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = l55.d;
                q55 q55Var2 = new q55(applicationContext, looper);
                I = q55Var2;
                q55Var = q55Var2;
            }
        }
        return q55Var;
    }

    public final jfd b(k55 k55Var) {
        gp gpVar = k55Var.f;
        ConcurrentHashMap concurrentHashMap = this.s;
        jfd jfdVar = (jfd) concurrentHashMap.get(gpVar);
        if (jfdVar == null) {
            jfdVar = new jfd(this, k55Var);
            concurrentHashMap.put(gpVar, jfdVar);
        }
        if (jfdVar.b.w()) {
            this.x.add(gpVar);
        }
        jfdVar.o();
        return jfdVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(TaskCompletionSource taskCompletionSource, int i, k55 k55Var) {
        pfd pfdVar;
        q55 q55Var;
        long j;
        long j2;
        if (i == 0) {
            return;
        }
        gp gpVar = k55Var.f;
        if (f()) {
            pu9 pu9Var = (pu9) ou9.B().b;
            boolean z = true;
            if (pu9Var != null) {
                if (pu9Var.b) {
                    boolean z2 = pu9Var.c;
                    jfd jfdVar = (jfd) this.s.get(gpVar);
                    if (jfdVar != null) {
                        h55 h55Var = jfdVar.b;
                        if (h55Var instanceof rh0) {
                            h55 h55Var2 = h55Var;
                            if (h55Var2.B != null && !h55Var2.r()) {
                                cv2 a = pfd.a(jfdVar, h55Var2, i);
                                if (a != null) {
                                    jfdVar.n++;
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
            q55Var = this;
            pfdVar = new pfd(q55Var, i, gpVar, j, j2);
            if (pfdVar == null) {
                Task task = taskCompletionSource.getTask();
                vg9 vg9Var = q55Var.y;
                Objects.requireNonNull(vg9Var);
                task.addOnCompleteListener(new zj5(vg9Var, (byte) 2), pfdVar);
                return;
            }
            return;
        }
        pfdVar = null;
        q55Var = this;
        if (pfdVar == null) {
        }
    }

    public final boolean f() {
        if (this.b) {
            return false;
        }
        pu9 pu9Var = (pu9) ou9.B().b;
        if (pu9Var != null && !pu9Var.b) {
            return false;
        }
        int z = this.h.z(203400000);
        return z == -1 || z == 0;
    }

    public final boolean g(av2 av2Var, int i) {
        PendingIntent pendingIntent;
        l55 l55Var = this.f;
        l55Var.getClass();
        Context context = this.e;
        if (!aw5.f(context)) {
            boolean b = av2Var.b();
            int i2 = av2Var.b;
            if (b) {
                pendingIntent = av2Var.c;
            } else {
                pendingIntent = null;
                Intent a = l55Var.a(i2, context, null);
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
                l55Var.g(context, i2, PendingIntent.getActivity(context, 0, intent, qgd.a | TLObject.FLAG_27));
                Integer num = av2Var.e;
                cfd cfdVar = new cfd(num == null ? -1 : num.intValue(), av2Var.b, System.currentTimeMillis(), context.getPackageName(), false);
                zd4 zd4Var = l55Var.c;
                if (zd4Var == null) {
                    zd4Var = new zd4(context, zd4.n, wo.g, j55.c);
                    l55Var.c = zd4Var;
                }
                esb b2 = fsb.b();
                b2.c = new hb4[]{rrd.b};
                b2.b = false;
                b2.a = new uj9((Object) cfdVar, (byte) 21);
                zd4Var.e(2, b2.a());
                return true;
            }
        }
        return false;
    }

    public final void h(av2 av2Var, int i) {
        if (g(av2Var, i)) {
            return;
        }
        vg9 vg9Var = this.y;
        vg9Var.sendMessage(vg9Var.obtainMessage(5, i, 0, av2Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:161:0x02ef  */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean handleMessage(Message message) {
        jfd jfdVar;
        boolean z;
        hb4[] f;
        zo zoVar = zd4.o;
        int i = message.what;
        ssb ssbVar = ssb.b;
        Context context = this.e;
        vg9 vg9Var = this.y;
        ConcurrentHashMap concurrentHashMap = this.s;
        switch (i) {
            case 1:
                this.a = (int) (true != ((Boolean) message.obj).booleanValue() ? 300000L : 10000L);
                vg9Var.removeMessages(12);
                Iterator it = concurrentHashMap.keySet().iterator();
                while (it.hasNext()) {
                    vg9Var.sendMessageDelayed(vg9Var.obtainMessage(12, (gp) it.next()), this.a);
                }
                return true;
            case 2:
                message.obj.getClass();
                odc.d();
                return false;
            case 3:
                for (jfd jfdVar2 : concurrentHashMap.values()) {
                    f5f.d(jfdVar2.o.y);
                    jfdVar2.m = null;
                    jfdVar2.o();
                }
                return true;
            case 4:
            case 8:
            case 13:
                ufd ufdVar = (ufd) message.obj;
                k55 k55Var = ufdVar.c;
                mgd mgdVar = ufdVar.a;
                jfd jfdVar3 = (jfd) concurrentHashMap.get(k55Var.f);
                if (jfdVar3 == null) {
                    jfdVar3 = b(k55Var);
                }
                if (!jfdVar3.b.w() || this.r.get() == ufdVar.b) {
                    jfdVar3.m(mgdVar);
                    return true;
                }
                mgdVar.a(F);
                jfdVar3.n();
                return true;
            case 5:
                int i2 = message.arg1;
                av2 av2Var = (av2) message.obj;
                Iterator it2 = concurrentHashMap.values().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        jfdVar = (jfd) it2.next();
                        if (jfdVar.i == i2) {
                        }
                    } else {
                        jfdVar = null;
                    }
                }
                if (jfdVar == null) {
                    StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 65);
                    sb.append("Could not find API instance ");
                    sb.append(i2);
                    sb.append(" while trying to fail enqueued calls.");
                    Log.wtf("GoogleApiManager", sb.toString(), new Exception());
                    return true;
                }
                int i3 = av2Var.b;
                if (i3 != 13) {
                    jfdVar.g(d(jfdVar.c, av2Var));
                    return true;
                }
                this.f.getClass();
                int i4 = f65.e;
                String d = av2.d(i3);
                String str = av2Var.d;
                StringBuilder sb2 = new StringBuilder(d.length() + 69 + String.valueOf(str).length());
                sb2.append("Error resolution was canceled by the user, original error message: ");
                sb2.append(d);
                sb2.append(": ");
                sb2.append(str);
                jfdVar.g(new Status(17, sb2.toString(), null, null));
                return true;
            case 6:
                if (context.getApplicationContext() instanceof Application) {
                    ye0.b((Application) context.getApplicationContext());
                    ye0 ye0Var = ye0.e;
                    ye0Var.a(new ifd(this));
                    AtomicBoolean atomicBoolean = ye0Var.a;
                    AtomicBoolean atomicBoolean2 = ye0Var.b;
                    if (!atomicBoolean2.get()) {
                        if (fp.H()) {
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
                b((k55) message.obj);
                return true;
            case 9:
                if (concurrentHashMap.containsKey(message.obj)) {
                    jfd jfdVar4 = (jfd) concurrentHashMap.get(message.obj);
                    f5f.d(jfdVar4.o.y);
                    if (jfdVar4.k) {
                        jfdVar4.o();
                        return true;
                    }
                }
                return true;
            case 10:
                qt qtVar = this.x;
                qtVar.getClass();
                lt ltVar = new lt(qtVar);
                while (ltVar.hasNext()) {
                    jfd jfdVar5 = (jfd) concurrentHashMap.remove((gp) ltVar.next());
                    if (jfdVar5 != null) {
                        jfdVar5.n();
                    }
                }
                qtVar.clear();
                return true;
            case 11:
                if (concurrentHashMap.containsKey(message.obj)) {
                    jfd jfdVar6 = (jfd) concurrentHashMap.get(message.obj);
                    q55 q55Var = jfdVar6.o;
                    f5f.d(q55Var.y);
                    boolean z2 = jfdVar6.k;
                    if (z2) {
                        if (z2) {
                            q55 q55Var2 = jfdVar6.o;
                            gp gpVar = jfdVar6.c;
                            q55Var2.y.removeMessages(11, gpVar);
                            q55Var2.y.removeMessages(9, gpVar);
                            jfdVar6.k = false;
                        }
                        jfdVar6.g(q55Var.f.c(q55Var.e, m55.a) == 18 ? new Status(21, "Connection timed out waiting for Google Play services update to complete.", null, null) : new Status(22, "API failed to connect while resuming due to an unknown error.", null, null));
                        jfdVar6.b.d("Timing out connection while resuming.");
                        return true;
                    }
                }
                return true;
            case 12:
                if (concurrentHashMap.containsKey(message.obj)) {
                    jfd jfdVar7 = (jfd) concurrentHashMap.get(message.obj);
                    f5f.d(jfdVar7.o.y);
                    h55 h55Var = jfdVar7.b;
                    if (h55Var.q() && jfdVar7.f.isEmpty()) {
                        qec qecVar = jfdVar7.d;
                        if (((Map) qecVar.b).isEmpty() && ((Map) qecVar.c).isEmpty()) {
                            h55Var.d("Timing out service connection.");
                            return true;
                        }
                        jfdVar7.h();
                    }
                    return true;
                }
                return true;
            case 14:
                message.obj.getClass();
                odc.d();
                return false;
            case 15:
                kfd kfdVar = (kfd) message.obj;
                if (concurrentHashMap.containsKey(kfdVar.a)) {
                    jfd jfdVar8 = (jfd) concurrentHashMap.get(kfdVar.a);
                    if (jfdVar8.l.contains(kfdVar) && !jfdVar8.k) {
                        if (jfdVar8.b.q()) {
                            jfdVar8.d();
                            return true;
                        }
                        jfdVar8.o();
                        return true;
                    }
                }
                return true;
            case 16:
                kfd kfdVar2 = (kfd) message.obj;
                if (concurrentHashMap.containsKey(kfdVar2.a)) {
                    jfd jfdVar9 = (jfd) concurrentHashMap.get(kfdVar2.a);
                    if (jfdVar9.l.remove(kfdVar2)) {
                        q55 q55Var3 = jfdVar9.o;
                        q55Var3.y.removeMessages(15, kfdVar2);
                        q55Var3.y.removeMessages(16, kfdVar2);
                        hb4 hb4Var = kfdVar2.b;
                        LinkedList<mgd> linkedList = jfdVar9.a;
                        ArrayList arrayList = new ArrayList(linkedList.size());
                        for (mgd mgdVar2 : linkedList) {
                            if ((mgdVar2 instanceof rfd) && (f = ((rfd) mgdVar2).f(jfdVar9)) != null) {
                                int length = f.length;
                                int i5 = 0;
                                while (true) {
                                    if (i5 >= length) {
                                        break;
                                    }
                                    if (!d4f.a(f[i5], hb4Var)) {
                                        i5++;
                                    } else if (i5 >= 0) {
                                        arrayList.add(mgdVar2);
                                    }
                                }
                            }
                        }
                        int size = arrayList.size();
                        for (int i6 = 0; i6 < size; i6++) {
                            mgd mgdVar3 = (mgd) arrayList.get(i6);
                            linkedList.remove(mgdVar3);
                            mgdVar3.b(new kic(hb4Var));
                        }
                    }
                }
                return true;
            case 17:
                rsb rsbVar = this.c;
                if (rsbVar != null) {
                    if (rsbVar.a > 0 || f()) {
                        zd4 zd4Var = this.d;
                        if (zd4Var == null) {
                            zd4Var = new zd4(context, zoVar, ssbVar, j55.c);
                            this.d = zd4Var;
                        }
                        zd4Var.i(rsbVar);
                    }
                    this.c = null;
                    return true;
                }
                return true;
            case 18:
                qfd qfdVar = (qfd) message.obj;
                long j = qfdVar.c;
                rl7 rl7Var = qfdVar.a;
                int i7 = qfdVar.b;
                if (j == 0) {
                    rsb rsbVar2 = new rsb(i7, Arrays.asList(rl7Var));
                    zd4 zd4Var2 = this.d;
                    if (zd4Var2 == null) {
                        zd4Var2 = new zd4(context, zoVar, ssbVar, j55.c);
                        this.d = zd4Var2;
                    }
                    zd4Var2.i(rsbVar2);
                    return true;
                }
                rsb rsbVar3 = this.c;
                if (rsbVar3 != null) {
                    List list = rsbVar3.b;
                    if (rsbVar3.a != i7 || (list != null && list.size() >= qfdVar.d)) {
                        vg9Var.removeMessages(17);
                        rsb rsbVar4 = this.c;
                        if (rsbVar4 != null) {
                            if (rsbVar4.a > 0 || f()) {
                                zd4 zd4Var3 = this.d;
                                if (zd4Var3 == null) {
                                    zd4Var3 = new zd4(context, zoVar, ssbVar, j55.c);
                                    this.d = zd4Var3;
                                }
                                zd4Var3.i(rsbVar4);
                            }
                            this.c = null;
                        }
                    } else {
                        rsb rsbVar5 = this.c;
                        if (rsbVar5.b == null) {
                            rsbVar5.b = new ArrayList();
                        }
                        rsbVar5.b.add(rl7Var);
                    }
                }
                if (this.c == null) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(rl7Var);
                    this.c = new rsb(i7, arrayList2);
                    vg9Var.sendMessageDelayed(vg9Var.obtainMessage(17), j);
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
