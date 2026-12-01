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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class d35 implements Handler.Callback {
    public static final Status F = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status G = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object H = new Object();
    public static d35 I;
    public volatile boolean E;
    public int a;
    public boolean b;
    public lpb c;
    public oc4 d;
    public final Context e;
    public final y25 f;
    public final pob h;
    public final AtomicInteger n;
    public final AtomicInteger r;
    public final ConcurrentHashMap s;
    public final qs w;
    public final qs x;
    public final ud9 y;

    public d35(Context context, Looper looper) {
        y25 y25Var = y25.e;
        this.a = 10000;
        this.b = false;
        this.n = new AtomicInteger(1);
        this.r = new AtomicInteger(0);
        this.s = new ConcurrentHashMap(5, 0.75f, 1);
        this.w = new qs(0);
        this.x = new qs(0);
        this.E = true;
        this.e = context;
        ud9 ud9Var = new ud9(looper, this);
        this.y = ud9Var;
        this.f = y25Var;
        this.h = new pob(y25Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = aoe.d;
        if (bool == null) {
            bool = Boolean.valueOf(p1f.a() && packageManager.hasSystemFeature("android.hardware.type.automotive"));
            aoe.d = bool;
        }
        if (bool.booleanValue()) {
            this.E = false;
        }
        ud9Var.sendMessage(ud9Var.obtainMessage(6));
    }

    public static void a() {
        synchronized (H) {
            d35 d35Var = I;
            if (d35Var != null) {
                d35Var.r.incrementAndGet();
                ud9 ud9Var = d35Var.y;
                ud9Var.sendMessageAtFrontOfQueue(ud9Var.obtainMessage(10));
            }
        }
    }

    public static Status d(go goVar, zt2 zt2Var) {
        String str = goVar.b.c;
        String valueOf = String.valueOf(zt2Var);
        StringBuilder sb = new StringBuilder(str.length() + 63 + valueOf.length());
        sb.append("API: ");
        sb.append(str);
        sb.append(" is not available on this device. Connection failed with: ");
        sb.append(valueOf);
        return new Status(17, sb.toString(), zt2Var.c, zt2Var);
    }

    public static d35 e(Context context) {
        d35 d35Var;
        synchronized (H) {
            d35Var = I;
            if (d35Var == null) {
                Looper looper = rjf.a().getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = y25.d;
                d35 d35Var2 = new d35(applicationContext, looper);
                I = d35Var2;
                d35Var = d35Var2;
            }
        }
        return d35Var;
    }

    public final dcd b(x25 x25Var) {
        go goVar = x25Var.f;
        ConcurrentHashMap concurrentHashMap = this.s;
        dcd dcdVar = (dcd) concurrentHashMap.get(goVar);
        if (dcdVar == null) {
            dcdVar = new dcd(this, x25Var);
            concurrentHashMap.put(goVar, dcdVar);
        }
        if (dcdVar.b.w()) {
            this.x.add(goVar);
        }
        dcdVar.o();
        return dcdVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(TaskCompletionSource taskCompletionSource, int i, x25 x25Var) {
        jcd jcdVar;
        d35 d35Var;
        long j;
        long j2;
        if (i == 0) {
            return;
        }
        go goVar = x25Var.f;
        if (f()) {
            ur9 ur9Var = (ur9) tr9.z().b;
            boolean z = true;
            if (ur9Var != null) {
                if (ur9Var.b) {
                    boolean z2 = ur9Var.c;
                    dcd dcdVar = (dcd) this.s.get(goVar);
                    if (dcdVar != null) {
                        t25 t25Var = dcdVar.b;
                        if (t25Var instanceof sg0) {
                            t25 t25Var2 = t25Var;
                            if (t25Var2.B != null && !t25Var2.r()) {
                                bu2 a = jcd.a(dcdVar, t25Var2, i);
                                if (a != null) {
                                    dcdVar.n++;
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
            d35Var = this;
            jcdVar = new jcd(d35Var, i, goVar, j, j2);
            if (jcdVar == null) {
                Task task = taskCompletionSource.getTask();
                ud9 ud9Var = d35Var.y;
                Objects.requireNonNull(ud9Var);
                task.addOnCompleteListener(new nh5(ud9Var, (byte) 2), jcdVar);
                return;
            }
            return;
        }
        jcdVar = null;
        d35Var = this;
        if (jcdVar == null) {
        }
    }

    public final boolean f() {
        if (this.b) {
            return false;
        }
        ur9 ur9Var = (ur9) tr9.z().b;
        if (ur9Var != null && !ur9Var.b) {
            return false;
        }
        int n = this.h.n(203400000);
        return n == -1 || n == 0;
    }

    public final boolean g(zt2 zt2Var, int i) {
        PendingIntent pendingIntent;
        y25 y25Var = this.f;
        y25Var.getClass();
        Context context = this.e;
        if (!qt5.f(context)) {
            boolean b = zt2Var.b();
            int i2 = zt2Var.b;
            if (b) {
                pendingIntent = zt2Var.c;
            } else {
                pendingIntent = null;
                Intent a = y25Var.a(i2, context, null);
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
                y25Var.g(context, i2, PendingIntent.getActivity(context, 0, intent, kdd.a | TLObject.FLAG_27));
                Integer num = zt2Var.e;
                wbd wbdVar = new wbd(num == null ? -1 : num.intValue(), zt2Var.b, System.currentTimeMillis(), context.getPackageName(), false);
                oc4 oc4Var = y25Var.c;
                if (oc4Var == null) {
                    oc4Var = new oc4(context, oc4.n, vn.g, w25.c);
                    y25Var.c = oc4Var;
                }
                zob b2 = apb.b();
                b2.c = new ha4[]{kod.b};
                b2.b = false;
                b2.a = new wm8((Object) wbdVar, (byte) 28);
                oc4Var.e(2, b2.a());
                return true;
            }
        }
        return false;
    }

    public final void h(zt2 zt2Var, int i) {
        if (g(zt2Var, i)) {
            return;
        }
        ud9 ud9Var = this.y;
        ud9Var.sendMessage(ud9Var.obtainMessage(5, i, 0, zt2Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:161:0x02ef  */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean handleMessage(Message message) {
        dcd dcdVar;
        boolean z;
        ha4[] f;
        yn ynVar = oc4.o;
        int i = message.what;
        mpb mpbVar = mpb.b;
        Context context = this.e;
        ud9 ud9Var = this.y;
        ConcurrentHashMap concurrentHashMap = this.s;
        switch (i) {
            case 1:
                this.a = (int) (true != ((Boolean) message.obj).booleanValue() ? 300000L : 10000L);
                ud9Var.removeMessages(12);
                Iterator it = concurrentHashMap.keySet().iterator();
                while (it.hasNext()) {
                    ud9Var.sendMessageDelayed(ud9Var.obtainMessage(12, (go) it.next()), this.a);
                }
                return true;
            case 2:
                message.obj.getClass();
                kic.d();
                return false;
            case 3:
                for (dcd dcdVar2 : concurrentHashMap.values()) {
                    w1f.d(dcdVar2.o.y);
                    dcdVar2.m = null;
                    dcdVar2.o();
                }
                return true;
            case 4:
            case 8:
            case 13:
                ocd ocdVar = (ocd) message.obj;
                x25 x25Var = ocdVar.c;
                gdd gddVar = ocdVar.a;
                dcd dcdVar3 = (dcd) concurrentHashMap.get(x25Var.f);
                if (dcdVar3 == null) {
                    dcdVar3 = b(x25Var);
                }
                if (!dcdVar3.b.w() || this.r.get() == ocdVar.b) {
                    dcdVar3.m(gddVar);
                    return true;
                }
                gddVar.a(F);
                dcdVar3.n();
                return true;
            case 5:
                int i2 = message.arg1;
                zt2 zt2Var = (zt2) message.obj;
                Iterator it2 = concurrentHashMap.values().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        dcdVar = (dcd) it2.next();
                        if (dcdVar.i == i2) {
                        }
                    } else {
                        dcdVar = null;
                    }
                }
                if (dcdVar == null) {
                    StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 65);
                    sb.append("Could not find API instance ");
                    sb.append(i2);
                    sb.append(" while trying to fail enqueued calls.");
                    Log.wtf("GoogleApiManager", sb.toString(), new Exception());
                    return true;
                }
                int i3 = zt2Var.b;
                if (i3 != 13) {
                    dcdVar.g(d(dcdVar.c, zt2Var));
                    return true;
                }
                this.f.getClass();
                int i4 = s35.e;
                String d = zt2.d(i3);
                String str = zt2Var.d;
                StringBuilder sb2 = new StringBuilder(d.length() + 69 + String.valueOf(str).length());
                sb2.append("Error resolution was canceled by the user, original error message: ");
                sb2.append(d);
                sb2.append(": ");
                sb2.append(str);
                dcdVar.g(new Status(17, sb2.toString(), null, null));
                return true;
            case 6:
                if (context.getApplicationContext() instanceof Application) {
                    ae0.b((Application) context.getApplicationContext());
                    ae0 ae0Var = ae0.e;
                    ae0Var.a(new ccd(this));
                    AtomicBoolean atomicBoolean = ae0Var.a;
                    AtomicBoolean atomicBoolean2 = ae0Var.b;
                    if (!atomicBoolean2.get()) {
                        if (fo.H()) {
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
                b((x25) message.obj);
                return true;
            case 9:
                if (concurrentHashMap.containsKey(message.obj)) {
                    dcd dcdVar4 = (dcd) concurrentHashMap.get(message.obj);
                    w1f.d(dcdVar4.o.y);
                    if (dcdVar4.k) {
                        dcdVar4.o();
                        return true;
                    }
                }
                return true;
            case 10:
                qs qsVar = this.x;
                qsVar.getClass();
                ls lsVar = new ls(qsVar);
                while (lsVar.hasNext()) {
                    dcd dcdVar5 = (dcd) concurrentHashMap.remove((go) lsVar.next());
                    if (dcdVar5 != null) {
                        dcdVar5.n();
                    }
                }
                qsVar.clear();
                return true;
            case 11:
                if (concurrentHashMap.containsKey(message.obj)) {
                    dcd dcdVar6 = (dcd) concurrentHashMap.get(message.obj);
                    d35 d35Var = dcdVar6.o;
                    w1f.d(d35Var.y);
                    boolean z2 = dcdVar6.k;
                    if (z2) {
                        if (z2) {
                            d35 d35Var2 = dcdVar6.o;
                            go goVar = dcdVar6.c;
                            d35Var2.y.removeMessages(11, goVar);
                            d35Var2.y.removeMessages(9, goVar);
                            dcdVar6.k = false;
                        }
                        dcdVar6.g(d35Var.f.c(d35Var.e, z25.a) == 18 ? new Status(21, "Connection timed out waiting for Google Play services update to complete.", null, null) : new Status(22, "API failed to connect while resuming due to an unknown error.", null, null));
                        dcdVar6.b.d("Timing out connection while resuming.");
                        return true;
                    }
                }
                return true;
            case 12:
                if (concurrentHashMap.containsKey(message.obj)) {
                    dcd dcdVar7 = (dcd) concurrentHashMap.get(message.obj);
                    w1f.d(dcdVar7.o.y);
                    t25 t25Var = dcdVar7.b;
                    if (t25Var.q() && dcdVar7.f.isEmpty()) {
                        pob pobVar = dcdVar7.d;
                        if (((Map) pobVar.b).isEmpty() && ((Map) pobVar.c).isEmpty()) {
                            t25Var.d("Timing out service connection.");
                            return true;
                        }
                        dcdVar7.h();
                    }
                    return true;
                }
                return true;
            case 14:
                message.obj.getClass();
                kic.d();
                return false;
            case 15:
                ecd ecdVar = (ecd) message.obj;
                if (concurrentHashMap.containsKey(ecdVar.a)) {
                    dcd dcdVar8 = (dcd) concurrentHashMap.get(ecdVar.a);
                    if (dcdVar8.l.contains(ecdVar) && !dcdVar8.k) {
                        if (dcdVar8.b.q()) {
                            dcdVar8.d();
                            return true;
                        }
                        dcdVar8.o();
                        return true;
                    }
                }
                return true;
            case 16:
                ecd ecdVar2 = (ecd) message.obj;
                if (concurrentHashMap.containsKey(ecdVar2.a)) {
                    dcd dcdVar9 = (dcd) concurrentHashMap.get(ecdVar2.a);
                    if (dcdVar9.l.remove(ecdVar2)) {
                        d35 d35Var3 = dcdVar9.o;
                        d35Var3.y.removeMessages(15, ecdVar2);
                        d35Var3.y.removeMessages(16, ecdVar2);
                        ha4 ha4Var = ecdVar2.b;
                        LinkedList<gdd> linkedList = dcdVar9.a;
                        ArrayList arrayList = new ArrayList(linkedList.size());
                        for (gdd gddVar2 : linkedList) {
                            if ((gddVar2 instanceof lcd) && (f = ((lcd) gddVar2).f(dcdVar9)) != null) {
                                int length = f.length;
                                int i5 = 0;
                                while (true) {
                                    if (i5 >= length) {
                                        break;
                                    }
                                    if (!r0f.a(f[i5], ha4Var)) {
                                        i5++;
                                    } else if (i5 >= 0) {
                                        arrayList.add(gddVar2);
                                    }
                                }
                            }
                        }
                        int size = arrayList.size();
                        for (int i6 = 0; i6 < size; i6++) {
                            gdd gddVar3 = (gdd) arrayList.get(i6);
                            linkedList.remove(gddVar3);
                            gddVar3.b(new hfc(ha4Var));
                        }
                    }
                }
                return true;
            case 17:
                lpb lpbVar = this.c;
                if (lpbVar != null) {
                    if (lpbVar.a > 0 || f()) {
                        oc4 oc4Var = this.d;
                        if (oc4Var == null) {
                            oc4Var = new oc4(context, ynVar, mpbVar, w25.c);
                            this.d = oc4Var;
                        }
                        oc4Var.i(lpbVar);
                    }
                    this.c = null;
                    return true;
                }
                return true;
            case 18:
                kcd kcdVar = (kcd) message.obj;
                long j = kcdVar.c;
                nj7 nj7Var = kcdVar.a;
                int i7 = kcdVar.b;
                if (j == 0) {
                    lpb lpbVar2 = new lpb(i7, Arrays.asList(nj7Var));
                    oc4 oc4Var2 = this.d;
                    if (oc4Var2 == null) {
                        oc4Var2 = new oc4(context, ynVar, mpbVar, w25.c);
                        this.d = oc4Var2;
                    }
                    oc4Var2.i(lpbVar2);
                    return true;
                }
                lpb lpbVar3 = this.c;
                if (lpbVar3 != null) {
                    List list = lpbVar3.b;
                    if (lpbVar3.a != i7 || (list != null && list.size() >= kcdVar.d)) {
                        ud9Var.removeMessages(17);
                        lpb lpbVar4 = this.c;
                        if (lpbVar4 != null) {
                            if (lpbVar4.a > 0 || f()) {
                                oc4 oc4Var3 = this.d;
                                if (oc4Var3 == null) {
                                    oc4Var3 = new oc4(context, ynVar, mpbVar, w25.c);
                                    this.d = oc4Var3;
                                }
                                oc4Var3.i(lpbVar4);
                            }
                            this.c = null;
                        }
                    } else {
                        lpb lpbVar5 = this.c;
                        if (lpbVar5.b == null) {
                            lpbVar5.b = new ArrayList();
                        }
                        lpbVar5.b.add(nj7Var);
                    }
                }
                if (this.c == null) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(nj7Var);
                    this.c = new lpb(i7, arrayList2);
                    ud9Var.sendMessageDelayed(ud9Var.obtainMessage(17), j);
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
