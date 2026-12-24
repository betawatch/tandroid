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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class t65 implements Handler.Callback {
    public static final Status F = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status G = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object H = new Object();
    public static t65 I;
    public volatile boolean E;
    public int a;
    public boolean b;
    public wwb c;
    public ne4 d;
    public final Context e;
    public final o65 f;
    public final zob h;
    public final AtomicInteger n;
    public final AtomicInteger r;
    public final ConcurrentHashMap s;
    public final rt w;
    public final rt x;
    public final yj9 y;

    public t65(Context context, Looper looper) {
        o65 o65Var = o65.e;
        this.a = 10000;
        this.b = false;
        this.n = new AtomicInteger(1);
        this.r = new AtomicInteger(0);
        this.s = new ConcurrentHashMap(5, 0.75f, 1);
        this.w = new rt(0);
        this.x = new rt(0);
        this.E = true;
        this.e = context;
        yj9 yj9Var = new yj9(looper, this);
        this.y = yj9Var;
        this.f = o65Var;
        this.h = new zob(o65Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = twe.d;
        if (bool == null) {
            bool = Boolean.valueOf(naf.a() && packageManager.hasSystemFeature("android.hardware.type.automotive"));
            twe.d = bool;
        }
        if (bool.booleanValue()) {
            this.E = false;
        }
        yj9Var.sendMessage(yj9Var.obtainMessage(6));
    }

    public static void a() {
        synchronized (H) {
            t65 t65Var = I;
            if (t65Var != null) {
                t65Var.r.incrementAndGet();
                yj9 yj9Var = t65Var.y;
                yj9Var.sendMessageAtFrontOfQueue(yj9Var.obtainMessage(10));
            }
        }
    }

    public static Status d(hp hpVar, kv2 kv2Var) {
        String str = hpVar.b.c;
        String valueOf = String.valueOf(kv2Var);
        StringBuilder sb = new StringBuilder(str.length() + 63 + valueOf.length());
        sb.append("API: ");
        sb.append(str);
        sb.append(" is not available on this device. Connection failed with: ");
        sb.append(valueOf);
        return new Status(17, sb.toString(), kv2Var.c, kv2Var);
    }

    public static t65 e(Context context) {
        t65 t65Var;
        synchronized (H) {
            t65Var = I;
            if (t65Var == null) {
                Looper looper = msf.a().getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = o65.d;
                t65 t65Var2 = new t65(applicationContext, looper);
                I = t65Var2;
                t65Var = t65Var2;
            }
        }
        return t65Var;
    }

    public final ykd b(n65 n65Var) {
        hp hpVar = n65Var.f;
        ConcurrentHashMap concurrentHashMap = this.s;
        ykd ykdVar = (ykd) concurrentHashMap.get(hpVar);
        if (ykdVar == null) {
            ykdVar = new ykd(this, n65Var);
            concurrentHashMap.put(hpVar, ykdVar);
        }
        if (ykdVar.b.w()) {
            this.x.add(hpVar);
        }
        ykdVar.o();
        return ykdVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(TaskCompletionSource taskCompletionSource, int i, n65 n65Var) {
        eld eldVar;
        t65 t65Var;
        long j;
        long j2;
        if (i == 0) {
            return;
        }
        hp hpVar = n65Var.f;
        if (f()) {
            wx9 wx9Var = (wx9) vx9.a0().b;
            boolean z = true;
            if (wx9Var != null) {
                if (wx9Var.b) {
                    boolean z2 = wx9Var.c;
                    ykd ykdVar = (ykd) this.s.get(hpVar);
                    if (ykdVar != null) {
                        k65 k65Var = ykdVar.b;
                        if (k65Var instanceof rh0) {
                            k65 k65Var2 = k65Var;
                            if (k65Var2.B != null && !k65Var2.r()) {
                                mv2 a = eld.a(ykdVar, k65Var2, i);
                                if (a != null) {
                                    ykdVar.n++;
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
            t65Var = this;
            eldVar = new eld(t65Var, i, hpVar, j, j2);
            if (eldVar == null) {
                Task task = taskCompletionSource.getTask();
                yj9 yj9Var = t65Var.y;
                Objects.requireNonNull(yj9Var);
                task.addOnCompleteListener(new kl5(yj9Var, (byte) 2), eldVar);
                return;
            }
            return;
        }
        eldVar = null;
        t65Var = this;
        if (eldVar == null) {
        }
    }

    public final boolean f() {
        if (this.b) {
            return false;
        }
        wx9 wx9Var = (wx9) vx9.a0().b;
        if (wx9Var != null && !wx9Var.b) {
            return false;
        }
        int B = this.h.B(203400000);
        return B == -1 || B == 0;
    }

    public final boolean g(kv2 kv2Var, int i) {
        PendingIntent pendingIntent;
        o65 o65Var = this.f;
        o65Var.getClass();
        Context context = this.e;
        if (!mx5.f(context)) {
            boolean b = kv2Var.b();
            int i2 = kv2Var.b;
            if (b) {
                pendingIntent = kv2Var.c;
            } else {
                pendingIntent = null;
                Intent a = o65Var.a(i2, context, null);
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
                o65Var.g(context, i2, PendingIntent.getActivity(context, 0, intent, fmd.a | TLObject.FLAG_27));
                Integer num = kv2Var.e;
                rkd rkdVar = new rkd(num == null ? -1 : num.intValue(), kv2Var.b, System.currentTimeMillis(), context.getPackageName(), false);
                ne4 ne4Var = o65Var.c;
                if (ne4Var == null) {
                    ne4Var = new ne4(context, ne4.n, xo.g, m65.c);
                    o65Var.c = ne4Var;
                }
                kwb b2 = lwb.b();
                b2.c = new vb4[]{bxd.b};
                b2.b = false;
                b2.a = new dgd(rkdVar, (byte) 2);
                ne4Var.e(2, b2.a());
                return true;
            }
        }
        return false;
    }

    public final void h(kv2 kv2Var, int i) {
        if (g(kv2Var, i)) {
            return;
        }
        yj9 yj9Var = this.y;
        yj9Var.sendMessage(yj9Var.obtainMessage(5, i, 0, kv2Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:161:0x02ef  */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean handleMessage(Message message) {
        ykd ykdVar;
        boolean z;
        vb4[] f;
        ap apVar = ne4.o;
        int i = message.what;
        xwb xwbVar = xwb.b;
        Context context = this.e;
        yj9 yj9Var = this.y;
        ConcurrentHashMap concurrentHashMap = this.s;
        switch (i) {
            case 1:
                this.a = (int) (true != ((Boolean) message.obj).booleanValue() ? 300000L : 10000L);
                yj9Var.removeMessages(12);
                Iterator it = concurrentHashMap.keySet().iterator();
                while (it.hasNext()) {
                    yj9Var.sendMessageDelayed(yj9Var.obtainMessage(12, (hp) it.next()), this.a);
                }
                return true;
            case 2:
                message.obj.getClass();
                xhc.e();
                return false;
            case 3:
                for (ykd ykdVar2 : concurrentHashMap.values()) {
                    saf.d(ykdVar2.o.y);
                    ykdVar2.m = null;
                    ykdVar2.o();
                }
                return true;
            case 4:
            case 8:
            case 13:
                jld jldVar = (jld) message.obj;
                n65 n65Var = jldVar.c;
                bmd bmdVar = jldVar.a;
                ykd ykdVar3 = (ykd) concurrentHashMap.get(n65Var.f);
                if (ykdVar3 == null) {
                    ykdVar3 = b(n65Var);
                }
                if (!ykdVar3.b.w() || this.r.get() == jldVar.b) {
                    ykdVar3.m(bmdVar);
                    return true;
                }
                bmdVar.a(F);
                ykdVar3.n();
                return true;
            case 5:
                int i2 = message.arg1;
                kv2 kv2Var = (kv2) message.obj;
                Iterator it2 = concurrentHashMap.values().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        ykdVar = (ykd) it2.next();
                        if (ykdVar.i == i2) {
                        }
                    } else {
                        ykdVar = null;
                    }
                }
                if (ykdVar == null) {
                    StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 65);
                    sb.append("Could not find API instance ");
                    sb.append(i2);
                    sb.append(" while trying to fail enqueued calls.");
                    Log.wtf("GoogleApiManager", sb.toString(), new Exception());
                    return true;
                }
                int i3 = kv2Var.b;
                if (i3 != 13) {
                    ykdVar.g(d(ykdVar.c, kv2Var));
                    return true;
                }
                this.f.getClass();
                int i4 = i75.e;
                String e = kv2.e(i3);
                String str = kv2Var.d;
                StringBuilder sb2 = new StringBuilder(e.length() + 69 + String.valueOf(str).length());
                sb2.append("Error resolution was canceled by the user, original error message: ");
                sb2.append(e);
                sb2.append(": ");
                sb2.append(str);
                ykdVar.g(new Status(17, sb2.toString(), null, null));
                return true;
            case 6:
                if (context.getApplicationContext() instanceof Application) {
                    ze0.b((Application) context.getApplicationContext());
                    ze0 ze0Var = ze0.e;
                    ze0Var.a(new xkd(this));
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
                b((n65) message.obj);
                return true;
            case 9:
                if (concurrentHashMap.containsKey(message.obj)) {
                    ykd ykdVar4 = (ykd) concurrentHashMap.get(message.obj);
                    saf.d(ykdVar4.o.y);
                    if (ykdVar4.k) {
                        ykdVar4.o();
                        return true;
                    }
                }
                return true;
            case 10:
                rt rtVar = this.x;
                rtVar.getClass();
                mt mtVar = new mt(rtVar);
                while (mtVar.hasNext()) {
                    ykd ykdVar5 = (ykd) concurrentHashMap.remove((hp) mtVar.next());
                    if (ykdVar5 != null) {
                        ykdVar5.n();
                    }
                }
                rtVar.clear();
                return true;
            case 11:
                if (concurrentHashMap.containsKey(message.obj)) {
                    ykd ykdVar6 = (ykd) concurrentHashMap.get(message.obj);
                    t65 t65Var = ykdVar6.o;
                    saf.d(t65Var.y);
                    boolean z2 = ykdVar6.k;
                    if (z2) {
                        if (z2) {
                            t65 t65Var2 = ykdVar6.o;
                            hp hpVar = ykdVar6.c;
                            t65Var2.y.removeMessages(11, hpVar);
                            t65Var2.y.removeMessages(9, hpVar);
                            ykdVar6.k = false;
                        }
                        ykdVar6.g(t65Var.f.c(t65Var.e, p65.a) == 18 ? new Status(21, "Connection timed out waiting for Google Play services update to complete.", null, null) : new Status(22, "API failed to connect while resuming due to an unknown error.", null, null));
                        ykdVar6.b.d("Timing out connection while resuming.");
                        return true;
                    }
                }
                return true;
            case 12:
                if (concurrentHashMap.containsKey(message.obj)) {
                    ykd ykdVar7 = (ykd) concurrentHashMap.get(message.obj);
                    saf.d(ykdVar7.o.y);
                    k65 k65Var = ykdVar7.b;
                    if (k65Var.q() && ykdVar7.f.isEmpty()) {
                        zob zobVar = ykdVar7.d;
                        if (((Map) zobVar.b).isEmpty() && ((Map) zobVar.c).isEmpty()) {
                            k65Var.d("Timing out service connection.");
                            return true;
                        }
                        ykdVar7.h();
                    }
                    return true;
                }
                return true;
            case 14:
                message.obj.getClass();
                xhc.e();
                return false;
            case 15:
                zkd zkdVar = (zkd) message.obj;
                if (concurrentHashMap.containsKey(zkdVar.a)) {
                    ykd ykdVar8 = (ykd) concurrentHashMap.get(zkdVar.a);
                    if (ykdVar8.l.contains(zkdVar) && !ykdVar8.k) {
                        if (ykdVar8.b.q()) {
                            ykdVar8.d();
                            return true;
                        }
                        ykdVar8.o();
                        return true;
                    }
                }
                return true;
            case 16:
                zkd zkdVar2 = (zkd) message.obj;
                if (concurrentHashMap.containsKey(zkdVar2.a)) {
                    ykd ykdVar9 = (ykd) concurrentHashMap.get(zkdVar2.a);
                    if (ykdVar9.l.remove(zkdVar2)) {
                        t65 t65Var3 = ykdVar9.o;
                        t65Var3.y.removeMessages(15, zkdVar2);
                        t65Var3.y.removeMessages(16, zkdVar2);
                        vb4 vb4Var = zkdVar2.b;
                        LinkedList<bmd> linkedList = ykdVar9.a;
                        ArrayList arrayList = new ArrayList(linkedList.size());
                        for (bmd bmdVar2 : linkedList) {
                            if ((bmdVar2 instanceof gld) && (f = ((gld) bmdVar2).f(ykdVar9)) != null) {
                                int length = f.length;
                                int i5 = 0;
                                while (true) {
                                    if (i5 >= length) {
                                        break;
                                    }
                                    if (!p9f.a(f[i5], vb4Var)) {
                                        i5++;
                                    } else if (i5 >= 0) {
                                        arrayList.add(bmdVar2);
                                    }
                                }
                            }
                        }
                        int size = arrayList.size();
                        for (int i6 = 0; i6 < size; i6++) {
                            bmd bmdVar3 = (bmd) arrayList.get(i6);
                            linkedList.remove(bmdVar3);
                            bmdVar3.b(new gnc(vb4Var));
                        }
                    }
                }
                return true;
            case 17:
                wwb wwbVar = this.c;
                if (wwbVar != null) {
                    if (wwbVar.a > 0 || f()) {
                        ne4 ne4Var = this.d;
                        if (ne4Var == null) {
                            ne4Var = new ne4(context, apVar, xwbVar, m65.c);
                            this.d = ne4Var;
                        }
                        ne4Var.i(wwbVar);
                    }
                    this.c = null;
                    return true;
                }
                return true;
            case 18:
                fld fldVar = (fld) message.obj;
                long j = fldVar.c;
                wn7 wn7Var = fldVar.a;
                int i7 = fldVar.b;
                if (j == 0) {
                    wwb wwbVar2 = new wwb(i7, Arrays.asList(wn7Var));
                    ne4 ne4Var2 = this.d;
                    if (ne4Var2 == null) {
                        ne4Var2 = new ne4(context, apVar, xwbVar, m65.c);
                        this.d = ne4Var2;
                    }
                    ne4Var2.i(wwbVar2);
                    return true;
                }
                wwb wwbVar3 = this.c;
                if (wwbVar3 != null) {
                    List list = wwbVar3.b;
                    if (wwbVar3.a != i7 || (list != null && list.size() >= fldVar.d)) {
                        yj9Var.removeMessages(17);
                        wwb wwbVar4 = this.c;
                        if (wwbVar4 != null) {
                            if (wwbVar4.a > 0 || f()) {
                                ne4 ne4Var3 = this.d;
                                if (ne4Var3 == null) {
                                    ne4Var3 = new ne4(context, apVar, xwbVar, m65.c);
                                    this.d = ne4Var3;
                                }
                                ne4Var3.i(wwbVar4);
                            }
                            this.c = null;
                        }
                    } else {
                        wwb wwbVar5 = this.c;
                        if (wwbVar5.b == null) {
                            wwbVar5.b = new ArrayList();
                        }
                        wwbVar5.b.add(wn7Var);
                    }
                }
                if (this.c == null) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(wn7Var);
                    this.c = new wwb(i7, arrayList2);
                    yj9Var.sendMessageDelayed(yj9Var.obtainMessage(17), j);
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
