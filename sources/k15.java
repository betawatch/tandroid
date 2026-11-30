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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class k15 implements Handler.Callback {
    public static final Status F = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status G = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object H = new Object();
    public static k15 I;
    public volatile boolean E;
    public int a;
    public boolean b;
    public xmb c;
    public mb4 d;
    public final Context e;
    public final f15 f;
    public final qkc h;
    public final AtomicInteger n;
    public final AtomicInteger r;
    public final ConcurrentHashMap s;
    public final rs w;
    public final rs x;
    public final jb9 y;

    public k15(Context context, Looper looper) {
        f15 f15Var = f15.e;
        this.a = 10000;
        this.b = false;
        this.n = new AtomicInteger(1);
        this.r = new AtomicInteger(0);
        this.s = new ConcurrentHashMap(5, 0.75f, 1);
        this.w = new rs(0);
        this.x = new rs(0);
        this.E = true;
        this.e = context;
        jb9 jb9Var = new jb9(looper, this);
        this.y = jb9Var;
        this.f = f15Var;
        this.h = new qkc(f15Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = ale.d;
        if (bool == null) {
            bool = Boolean.valueOf(pye.a() && packageManager.hasSystemFeature("android.hardware.type.automotive"));
            ale.d = bool;
        }
        if (bool.booleanValue()) {
            this.E = false;
        }
        jb9Var.sendMessage(jb9Var.obtainMessage(6));
    }

    public static void a() {
        synchronized (H) {
            k15 k15Var = I;
            if (k15Var != null) {
                k15Var.r.incrementAndGet();
                jb9 jb9Var = k15Var.y;
                jb9Var.sendMessageAtFrontOfQueue(jb9Var.obtainMessage(10));
            }
        }
    }

    public static Status d(go goVar, ft2 ft2Var) {
        String str = goVar.b.c;
        String valueOf = String.valueOf(ft2Var);
        StringBuilder sb = new StringBuilder(str.length() + 63 + valueOf.length());
        sb.append("API: ");
        sb.append(str);
        sb.append(" is not available on this device. Connection failed with: ");
        sb.append(valueOf);
        return new Status(17, sb.toString(), ft2Var.c, ft2Var);
    }

    public static k15 e(Context context) {
        k15 k15Var;
        synchronized (H) {
            k15Var = I;
            if (k15Var == null) {
                Looper looper = xgf.a().getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = f15.d;
                k15 k15Var2 = new k15(applicationContext, looper);
                I = k15Var2;
                k15Var = k15Var2;
            }
        }
        return k15Var;
    }

    public final i9d b(e15 e15Var) {
        go goVar = e15Var.f;
        ConcurrentHashMap concurrentHashMap = this.s;
        i9d i9dVar = (i9d) concurrentHashMap.get(goVar);
        if (i9dVar == null) {
            i9dVar = new i9d(this, e15Var);
            concurrentHashMap.put(goVar, i9dVar);
        }
        if (i9dVar.b.w()) {
            this.x.add(goVar);
        }
        i9dVar.o();
        return i9dVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(TaskCompletionSource taskCompletionSource, int i, e15 e15Var) {
        o9d o9dVar;
        k15 k15Var;
        long j;
        long j2;
        if (i == 0) {
            return;
        }
        go goVar = e15Var.f;
        if (f()) {
            lp9 lp9Var = (lp9) kp9.I0().b;
            boolean z = true;
            if (lp9Var != null) {
                if (lp9Var.b) {
                    boolean z2 = lp9Var.c;
                    i9d i9dVar = (i9d) this.s.get(goVar);
                    if (i9dVar != null) {
                        a15 a15Var = i9dVar.b;
                        if (a15Var instanceof hg0) {
                            a15 a15Var2 = a15Var;
                            if (a15Var2.B != null && !a15Var2.r()) {
                                ht2 a = o9d.a(i9dVar, a15Var2, i);
                                if (a != null) {
                                    i9dVar.n++;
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
            k15Var = this;
            o9dVar = new o9d(k15Var, i, goVar, j, j2);
            if (o9dVar == null) {
                Task task = taskCompletionSource.getTask();
                jb9 jb9Var = k15Var.y;
                Objects.requireNonNull(jb9Var);
                task.addOnCompleteListener(new lf5(jb9Var, (byte) 2), o9dVar);
                return;
            }
            return;
        }
        o9dVar = null;
        k15Var = this;
        if (o9dVar == null) {
        }
    }

    public final boolean f() {
        if (this.b) {
            return false;
        }
        lp9 lp9Var = (lp9) kp9.I0().b;
        if (lp9Var != null && !lp9Var.b) {
            return false;
        }
        int f = this.h.f(203400000);
        return f == -1 || f == 0;
    }

    public final boolean g(ft2 ft2Var, int i) {
        PendingIntent pendingIntent;
        f15 f15Var = this.f;
        f15Var.getClass();
        Context context = this.e;
        if (!pr5.f(context)) {
            boolean b = ft2Var.b();
            int i2 = ft2Var.b;
            if (b) {
                pendingIntent = ft2Var.c;
            } else {
                pendingIntent = null;
                Intent a = f15Var.a(i2, context, null);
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
                f15Var.g(context, i2, PendingIntent.getActivity(context, 0, intent, pad.a | TLObject.FLAG_27));
                Integer num = ft2Var.e;
                b9d b9dVar = new b9d(num == null ? -1 : num.intValue(), ft2Var.b, System.currentTimeMillis(), context.getPackageName(), false);
                mb4 mb4Var = f15Var.c;
                if (mb4Var == null) {
                    mb4Var = new mb4(context, mb4.n, vn.g, d15.c);
                    f15Var.c = mb4Var;
                }
                lmb b2 = mmb.b();
                b2.c = new j94[]{jld.b};
                b2.b = false;
                b2.a = new us8((Object) b9dVar, (byte) 28);
                mb4Var.e(2, b2.a());
                return true;
            }
        }
        return false;
    }

    public final void h(ft2 ft2Var, int i) {
        if (g(ft2Var, i)) {
            return;
        }
        jb9 jb9Var = this.y;
        jb9Var.sendMessage(jb9Var.obtainMessage(5, i, 0, ft2Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:161:0x02ef  */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean handleMessage(Message message) {
        i9d i9dVar;
        boolean z;
        j94[] f;
        yn ynVar = mb4.o;
        int i = message.what;
        ymb ymbVar = ymb.b;
        Context context = this.e;
        jb9 jb9Var = this.y;
        ConcurrentHashMap concurrentHashMap = this.s;
        switch (i) {
            case 1:
                this.a = (int) (true != ((Boolean) message.obj).booleanValue() ? 300000L : 10000L);
                jb9Var.removeMessages(12);
                Iterator it = concurrentHashMap.keySet().iterator();
                while (it.hasNext()) {
                    jb9Var.sendMessageDelayed(jb9Var.obtainMessage(12, (go) it.next()), this.a);
                }
                return true;
            case 2:
                message.obj.getClass();
                wtb.o();
                return false;
            case 3:
                for (i9d i9dVar2 : concurrentHashMap.values()) {
                    vye.d(i9dVar2.o.y);
                    i9dVar2.m = null;
                    i9dVar2.o();
                }
                return true;
            case 4:
            case 8:
            case 13:
                t9d t9dVar = (t9d) message.obj;
                e15 e15Var = t9dVar.c;
                lad ladVar = t9dVar.a;
                i9d i9dVar3 = (i9d) concurrentHashMap.get(e15Var.f);
                if (i9dVar3 == null) {
                    i9dVar3 = b(e15Var);
                }
                if (!i9dVar3.b.w() || this.r.get() == t9dVar.b) {
                    i9dVar3.m(ladVar);
                    return true;
                }
                ladVar.a(F);
                i9dVar3.n();
                return true;
            case 5:
                int i2 = message.arg1;
                ft2 ft2Var = (ft2) message.obj;
                Iterator it2 = concurrentHashMap.values().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        i9dVar = (i9d) it2.next();
                        if (i9dVar.i == i2) {
                        }
                    } else {
                        i9dVar = null;
                    }
                }
                if (i9dVar == null) {
                    StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 65);
                    sb.append("Could not find API instance ");
                    sb.append(i2);
                    sb.append(" while trying to fail enqueued calls.");
                    Log.wtf("GoogleApiManager", sb.toString(), new Exception());
                    return true;
                }
                int i3 = ft2Var.b;
                if (i3 != 13) {
                    i9dVar.g(d(i9dVar.c, ft2Var));
                    return true;
                }
                this.f.getClass();
                int i4 = z15.e;
                String d = ft2.d(i3);
                String str = ft2Var.d;
                StringBuilder sb2 = new StringBuilder(d.length() + 69 + String.valueOf(str).length());
                sb2.append("Error resolution was canceled by the user, original error message: ");
                sb2.append(d);
                sb2.append(": ");
                sb2.append(str);
                i9dVar.g(new Status(17, sb2.toString(), null, null));
                return true;
            case 6:
                if (context.getApplicationContext() instanceof Application) {
                    qd0.b((Application) context.getApplicationContext());
                    qd0 qd0Var = qd0.e;
                    qd0Var.a(new h9d(this));
                    AtomicBoolean atomicBoolean = qd0Var.a;
                    AtomicBoolean atomicBoolean2 = qd0Var.b;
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
                b((e15) message.obj);
                return true;
            case 9:
                if (concurrentHashMap.containsKey(message.obj)) {
                    i9d i9dVar4 = (i9d) concurrentHashMap.get(message.obj);
                    vye.d(i9dVar4.o.y);
                    if (i9dVar4.k) {
                        i9dVar4.o();
                        return true;
                    }
                }
                return true;
            case 10:
                rs rsVar = this.x;
                rsVar.getClass();
                ms msVar = new ms(rsVar);
                while (msVar.hasNext()) {
                    i9d i9dVar5 = (i9d) concurrentHashMap.remove((go) msVar.next());
                    if (i9dVar5 != null) {
                        i9dVar5.n();
                    }
                }
                rsVar.clear();
                return true;
            case 11:
                if (concurrentHashMap.containsKey(message.obj)) {
                    i9d i9dVar6 = (i9d) concurrentHashMap.get(message.obj);
                    k15 k15Var = i9dVar6.o;
                    vye.d(k15Var.y);
                    boolean z2 = i9dVar6.k;
                    if (z2) {
                        if (z2) {
                            k15 k15Var2 = i9dVar6.o;
                            go goVar = i9dVar6.c;
                            k15Var2.y.removeMessages(11, goVar);
                            k15Var2.y.removeMessages(9, goVar);
                            i9dVar6.k = false;
                        }
                        i9dVar6.g(k15Var.f.c(k15Var.e, g15.a) == 18 ? new Status(21, "Connection timed out waiting for Google Play services update to complete.", null, null) : new Status(22, "API failed to connect while resuming due to an unknown error.", null, null));
                        i9dVar6.b.d("Timing out connection while resuming.");
                        return true;
                    }
                }
                return true;
            case 12:
                if (concurrentHashMap.containsKey(message.obj)) {
                    i9d i9dVar7 = (i9d) concurrentHashMap.get(message.obj);
                    vye.d(i9dVar7.o.y);
                    a15 a15Var = i9dVar7.b;
                    if (a15Var.q() && i9dVar7.f.isEmpty()) {
                        qkc qkcVar = i9dVar7.d;
                        if (((Map) qkcVar.b).isEmpty() && ((Map) qkcVar.c).isEmpty()) {
                            a15Var.d("Timing out service connection.");
                            return true;
                        }
                        i9dVar7.h();
                    }
                    return true;
                }
                return true;
            case 14:
                message.obj.getClass();
                wtb.o();
                return false;
            case 15:
                j9d j9dVar = (j9d) message.obj;
                if (concurrentHashMap.containsKey(j9dVar.a)) {
                    i9d i9dVar8 = (i9d) concurrentHashMap.get(j9dVar.a);
                    if (i9dVar8.l.contains(j9dVar) && !i9dVar8.k) {
                        if (i9dVar8.b.q()) {
                            i9dVar8.d();
                            return true;
                        }
                        i9dVar8.o();
                        return true;
                    }
                }
                return true;
            case 16:
                j9d j9dVar2 = (j9d) message.obj;
                if (concurrentHashMap.containsKey(j9dVar2.a)) {
                    i9d i9dVar9 = (i9d) concurrentHashMap.get(j9dVar2.a);
                    if (i9dVar9.l.remove(j9dVar2)) {
                        k15 k15Var3 = i9dVar9.o;
                        k15Var3.y.removeMessages(15, j9dVar2);
                        k15Var3.y.removeMessages(16, j9dVar2);
                        j94 j94Var = j9dVar2.b;
                        LinkedList<lad> linkedList = i9dVar9.a;
                        ArrayList arrayList = new ArrayList(linkedList.size());
                        for (lad ladVar2 : linkedList) {
                            if ((ladVar2 instanceof q9d) && (f = ((q9d) ladVar2).f(i9dVar9)) != null) {
                                int length = f.length;
                                int i5 = 0;
                                while (true) {
                                    if (i5 >= length) {
                                        break;
                                    }
                                    if (!txe.a(f[i5], j94Var)) {
                                        i5++;
                                    } else if (i5 >= 0) {
                                        arrayList.add(ladVar2);
                                    }
                                }
                            }
                        }
                        int size = arrayList.size();
                        for (int i6 = 0; i6 < size; i6++) {
                            lad ladVar3 = (lad) arrayList.get(i6);
                            linkedList.remove(ladVar3);
                            ladVar3.b(new vcc(j94Var));
                        }
                    }
                }
                return true;
            case 17:
                xmb xmbVar = this.c;
                if (xmbVar != null) {
                    if (xmbVar.a > 0 || f()) {
                        mb4 mb4Var = this.d;
                        if (mb4Var == null) {
                            mb4Var = new mb4(context, ynVar, ymbVar, d15.c);
                            this.d = mb4Var;
                        }
                        mb4Var.i(xmbVar);
                    }
                    this.c = null;
                    return true;
                }
                return true;
            case 18:
                p9d p9dVar = (p9d) message.obj;
                long j = p9dVar.c;
                jh7 jh7Var = p9dVar.a;
                int i7 = p9dVar.b;
                if (j == 0) {
                    xmb xmbVar2 = new xmb(i7, Arrays.asList(jh7Var));
                    mb4 mb4Var2 = this.d;
                    if (mb4Var2 == null) {
                        mb4Var2 = new mb4(context, ynVar, ymbVar, d15.c);
                        this.d = mb4Var2;
                    }
                    mb4Var2.i(xmbVar2);
                    return true;
                }
                xmb xmbVar3 = this.c;
                if (xmbVar3 != null) {
                    List list = xmbVar3.b;
                    if (xmbVar3.a != i7 || (list != null && list.size() >= p9dVar.d)) {
                        jb9Var.removeMessages(17);
                        xmb xmbVar4 = this.c;
                        if (xmbVar4 != null) {
                            if (xmbVar4.a > 0 || f()) {
                                mb4 mb4Var3 = this.d;
                                if (mb4Var3 == null) {
                                    mb4Var3 = new mb4(context, ynVar, ymbVar, d15.c);
                                    this.d = mb4Var3;
                                }
                                mb4Var3.i(xmbVar4);
                            }
                            this.c = null;
                        }
                    } else {
                        xmb xmbVar5 = this.c;
                        if (xmbVar5.b == null) {
                            xmbVar5.b = new ArrayList();
                        }
                        xmbVar5.b.add(jh7Var);
                    }
                }
                if (this.c == null) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(jh7Var);
                    this.c = new xmb(i7, arrayList2);
                    jb9Var.sendMessageDelayed(jb9Var.obtainMessage(17), j);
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
