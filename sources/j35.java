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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class j35 implements Handler.Callback {
    public static final Status I = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status J = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object K = new Object();
    public static j35 L;
    public volatile boolean H;
    public int a;
    public boolean b;
    public kre c;
    public mb4 d;
    public final Context e;
    public final e35 f;
    public final ubg h;
    public final AtomicInteger n;
    public final AtomicInteger r;
    public final ConcurrentHashMap s;
    public final eu w;
    public final eu x;
    public final v99 y;

    public j35(Context context, Looper looper) {
        e35 e35Var = e35.e;
        this.a = 10000;
        this.b = false;
        this.n = new AtomicInteger(1);
        this.r = new AtomicInteger(0);
        this.s = new ConcurrentHashMap(5, 0.75f, 1);
        this.w = new eu(0);
        this.x = new eu(0);
        this.H = true;
        this.e = context;
        v99 v99Var = new v99(looper, this);
        this.y = v99Var;
        this.f = e35Var;
        this.h = new ubg(e35Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = bth.d;
        if (bool == null) {
            bool = Boolean.valueOf(x6i.a() && packageManager.hasSystemFeature("android.hardware.type.automotive"));
            bth.d = bool;
        }
        if (bool.booleanValue()) {
            this.H = false;
        }
        v99Var.sendMessage(v99Var.obtainMessage(6));
    }

    public static void a() {
        synchronized (K) {
            j35 j35Var = L;
            if (j35Var != null) {
                j35Var.r.incrementAndGet();
                v99 v99Var = j35Var.y;
                v99Var.sendMessageAtFrontOfQueue(v99Var.obtainMessage(10));
            }
        }
    }

    public static Status d(vp vpVar, ks2 ks2Var) {
        String str = vpVar.b.c;
        String valueOf = String.valueOf(ks2Var);
        StringBuilder sb = new StringBuilder(str.length() + 63 + valueOf.length());
        sb.append("API: ");
        sb.append(str);
        sb.append(" is not available on this device. Connection failed with: ");
        sb.append(valueOf);
        return new Status(17, sb.toString(), ks2Var.c, ks2Var);
    }

    public static j35 e(Context context) {
        j35 j35Var;
        synchronized (K) {
            j35Var = L;
            if (j35Var == null) {
                Looper looper = jmi.a().getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = e35.d;
                j35 j35Var2 = new j35(applicationContext, looper);
                L = j35Var2;
                j35Var = j35Var2;
            }
        }
        return j35Var;
    }

    public final kfg b(d35 d35Var) {
        vp vpVar = d35Var.f;
        ConcurrentHashMap concurrentHashMap = this.s;
        kfg kfgVar = (kfg) concurrentHashMap.get(vpVar);
        if (kfgVar == null) {
            kfgVar = new kfg(this, d35Var);
            concurrentHashMap.put(vpVar, kfgVar);
        }
        if (kfgVar.b.w()) {
            this.x.add(vpVar);
        }
        kfgVar.o();
        return kfgVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(TaskCompletionSource taskCompletionSource, int i, d35 d35Var) {
        qfg qfgVar;
        j35 j35Var;
        long j;
        long j2;
        if (i == 0) {
            return;
        }
        vp vpVar = d35Var.f;
        if (f()) {
            nm9 nm9Var = (nm9) mm9.E1().b;
            boolean z = true;
            if (nm9Var != null) {
                if (nm9Var.b) {
                    boolean z2 = nm9Var.c;
                    kfg kfgVar = (kfg) this.s.get(vpVar);
                    if (kfgVar != null) {
                        a35 a35Var = kfgVar.b;
                        if (a35Var instanceof ai0) {
                            a35 a35Var2 = a35Var;
                            if (a35Var2.B != null && !a35Var2.r()) {
                                ms2 a = qfg.a(kfgVar, a35Var2, i);
                                if (a != null) {
                                    kfgVar.n++;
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
            j35Var = this;
            qfgVar = new qfg(j35Var, i, vpVar, j, j2);
            if (qfgVar == null) {
                Task task = taskCompletionSource.getTask();
                v99 v99Var = j35Var.y;
                Objects.requireNonNull(v99Var);
                task.addOnCompleteListener(new fg5(v99Var, (byte) 2), qfgVar);
                return;
            }
            return;
        }
        qfgVar = null;
        j35Var = this;
        if (qfgVar == null) {
        }
    }

    public final boolean f() {
        if (this.b) {
            return false;
        }
        nm9 nm9Var = (nm9) mm9.E1().b;
        if (nm9Var != null && !nm9Var.b) {
            return false;
        }
        int d = this.h.d(203400000);
        return d == -1 || d == 0;
    }

    public final boolean g(ks2 ks2Var, int i) {
        PendingIntent pendingIntent;
        e35 e35Var = this.f;
        e35Var.getClass();
        Context context = this.e;
        if (!zr5.f(context)) {
            boolean b = ks2Var.b();
            int i2 = ks2Var.b;
            if (b) {
                pendingIntent = ks2Var.c;
            } else {
                pendingIntent = null;
                Intent a = e35Var.a(i2, context, null);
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
                e35Var.g(context, i2, PendingIntent.getActivity(context, 0, intent, rgg.a | TLObject.FLAG_27));
                Integer num = ks2Var.e;
                dfg dfgVar = new dfg(num == null ? -1 : num.intValue(), ks2Var.b, System.currentTimeMillis(), context.getPackageName(), false);
                mb4 mb4Var = e35Var.c;
                if (mb4Var == null) {
                    mb4Var = new mb4(context, mb4.n, lp.g, c35.c);
                    e35Var.c = mb4Var;
                }
                bre b2 = cre.b();
                b2.c = new a94[]{nrg.b};
                b2.b = false;
                b2.a = new cla(dfgVar, (byte) 15);
                mb4Var.e(2, b2.a());
                return true;
            }
        }
        return false;
    }

    public final void h(ks2 ks2Var, int i) {
        if (g(ks2Var, i)) {
            return;
        }
        v99 v99Var = this.y;
        v99Var.sendMessage(v99Var.obtainMessage(5, i, 0, ks2Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:161:0x02ef  */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean handleMessage(Message message) {
        kfg kfgVar;
        boolean z;
        a94[] f;
        op opVar = mb4.o;
        int i = message.what;
        lre lreVar = lre.b;
        Context context = this.e;
        v99 v99Var = this.y;
        ConcurrentHashMap concurrentHashMap = this.s;
        switch (i) {
            case 1:
                this.a = (int) (true != ((Boolean) message.obj).booleanValue() ? 300000L : 10000L);
                v99Var.removeMessages(12);
                Iterator it = concurrentHashMap.keySet().iterator();
                while (it.hasNext()) {
                    v99Var.sendMessageDelayed(v99Var.obtainMessage(12, (vp) it.next()), this.a);
                }
                return true;
            case 2:
                message.obj.getClass();
                o7f.e();
                return false;
            case 3:
                for (kfg kfgVar2 : concurrentHashMap.values()) {
                    c7i.d(kfgVar2.o.y);
                    kfgVar2.m = null;
                    kfgVar2.o();
                }
                return true;
            case 4:
            case 8:
            case 13:
                vfg vfgVar = (vfg) message.obj;
                d35 d35Var = vfgVar.c;
                ngg nggVar = vfgVar.a;
                kfg kfgVar3 = (kfg) concurrentHashMap.get(d35Var.f);
                if (kfgVar3 == null) {
                    kfgVar3 = b(d35Var);
                }
                if (!kfgVar3.b.w() || this.r.get() == vfgVar.b) {
                    kfgVar3.m(nggVar);
                    return true;
                }
                nggVar.a(I);
                kfgVar3.n();
                return true;
            case 5:
                int i2 = message.arg1;
                ks2 ks2Var = (ks2) message.obj;
                Iterator it2 = concurrentHashMap.values().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        kfgVar = (kfg) it2.next();
                        if (kfgVar.i == i2) {
                        }
                    } else {
                        kfgVar = null;
                    }
                }
                if (kfgVar == null) {
                    StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 65);
                    sb.append("Could not find API instance ");
                    sb.append(i2);
                    sb.append(" while trying to fail enqueued calls.");
                    Log.wtf("GoogleApiManager", sb.toString(), new Exception());
                    return true;
                }
                int i3 = ks2Var.b;
                if (i3 != 13) {
                    kfgVar.g(d(kfgVar.c, ks2Var));
                    return true;
                }
                this.f.getClass();
                int i4 = y35.e;
                String e = ks2.e(i3);
                String str = ks2Var.d;
                StringBuilder sb2 = new StringBuilder(e.length() + 69 + String.valueOf(str).length());
                sb2.append("Error resolution was canceled by the user, original error message: ");
                sb2.append(e);
                sb2.append(": ");
                sb2.append(str);
                kfgVar.g(new Status(17, sb2.toString(), null, null));
                return true;
            case 6:
                if (context.getApplicationContext() instanceof Application) {
                    hf0.b((Application) context.getApplicationContext());
                    hf0 hf0Var = hf0.e;
                    hf0Var.a(new jfg(this));
                    AtomicBoolean atomicBoolean = hf0Var.a;
                    AtomicBoolean atomicBoolean2 = hf0Var.b;
                    if (!atomicBoolean2.get()) {
                        if (up.J()) {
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
                b((d35) message.obj);
                return true;
            case 9:
                if (concurrentHashMap.containsKey(message.obj)) {
                    kfg kfgVar4 = (kfg) concurrentHashMap.get(message.obj);
                    c7i.d(kfgVar4.o.y);
                    if (kfgVar4.k) {
                        kfgVar4.o();
                        return true;
                    }
                }
                return true;
            case 10:
                eu euVar = this.x;
                euVar.getClass();
                zt ztVar = new zt(euVar);
                while (ztVar.hasNext()) {
                    kfg kfgVar5 = (kfg) concurrentHashMap.remove((vp) ztVar.next());
                    if (kfgVar5 != null) {
                        kfgVar5.n();
                    }
                }
                euVar.clear();
                return true;
            case 11:
                if (concurrentHashMap.containsKey(message.obj)) {
                    kfg kfgVar6 = (kfg) concurrentHashMap.get(message.obj);
                    j35 j35Var = kfgVar6.o;
                    c7i.d(j35Var.y);
                    boolean z2 = kfgVar6.k;
                    if (z2) {
                        if (z2) {
                            j35 j35Var2 = kfgVar6.o;
                            vp vpVar = kfgVar6.c;
                            j35Var2.y.removeMessages(11, vpVar);
                            j35Var2.y.removeMessages(9, vpVar);
                            kfgVar6.k = false;
                        }
                        kfgVar6.g(j35Var.f.c(j35Var.e, f35.a) == 18 ? new Status(21, "Connection timed out waiting for Google Play services update to complete.", null, null) : new Status(22, "API failed to connect while resuming due to an unknown error.", null, null));
                        kfgVar6.b.d("Timing out connection while resuming.");
                        return true;
                    }
                }
                return true;
            case 12:
                if (concurrentHashMap.containsKey(message.obj)) {
                    kfg kfgVar7 = (kfg) concurrentHashMap.get(message.obj);
                    c7i.d(kfgVar7.o.y);
                    a35 a35Var = kfgVar7.b;
                    if (a35Var.q() && kfgVar7.f.isEmpty()) {
                        ubg ubgVar = kfgVar7.d;
                        if (((Map) ubgVar.b).isEmpty() && ((Map) ubgVar.c).isEmpty()) {
                            a35Var.d("Timing out service connection.");
                            return true;
                        }
                        kfgVar7.h();
                    }
                    return true;
                }
                return true;
            case 14:
                message.obj.getClass();
                o7f.e();
                return false;
            case 15:
                lfg lfgVar = (lfg) message.obj;
                if (concurrentHashMap.containsKey(lfgVar.a)) {
                    kfg kfgVar8 = (kfg) concurrentHashMap.get(lfgVar.a);
                    if (kfgVar8.l.contains(lfgVar) && !kfgVar8.k) {
                        if (kfgVar8.b.q()) {
                            kfgVar8.d();
                            return true;
                        }
                        kfgVar8.o();
                        return true;
                    }
                }
                return true;
            case 16:
                lfg lfgVar2 = (lfg) message.obj;
                if (concurrentHashMap.containsKey(lfgVar2.a)) {
                    kfg kfgVar9 = (kfg) concurrentHashMap.get(lfgVar2.a);
                    if (kfgVar9.l.remove(lfgVar2)) {
                        j35 j35Var3 = kfgVar9.o;
                        j35Var3.y.removeMessages(15, lfgVar2);
                        j35Var3.y.removeMessages(16, lfgVar2);
                        a94 a94Var = lfgVar2.b;
                        LinkedList<ngg> linkedList = kfgVar9.a;
                        ArrayList arrayList = new ArrayList(linkedList.size());
                        for (ngg nggVar2 : linkedList) {
                            if ((nggVar2 instanceof sfg) && (f = ((sfg) nggVar2).f(kfgVar9)) != null) {
                                int length = f.length;
                                int i5 = 0;
                                while (true) {
                                    if (i5 >= length) {
                                        break;
                                    }
                                    if (!y5i.a(f[i5], a94Var)) {
                                        i5++;
                                    } else if (i5 >= 0) {
                                        arrayList.add(nggVar2);
                                    }
                                }
                            }
                        }
                        int size = arrayList.size();
                        for (int i6 = 0; i6 < size; i6++) {
                            ngg nggVar3 = (ngg) arrayList.get(i6);
                            linkedList.remove(nggVar3);
                            nggVar3.b(new ehf(a94Var));
                        }
                    }
                }
                return true;
            case 17:
                kre kreVar = this.c;
                if (kreVar != null) {
                    if (kreVar.a > 0 || f()) {
                        mb4 mb4Var = this.d;
                        if (mb4Var == null) {
                            mb4Var = new mb4(context, opVar, lreVar, c35.c);
                            this.d = mb4Var;
                        }
                        mb4Var.i(kreVar);
                    }
                    this.c = null;
                    return true;
                }
                return true;
            case 18:
                rfg rfgVar = (rfg) message.obj;
                long j = rfgVar.c;
                ah7 ah7Var = rfgVar.a;
                int i7 = rfgVar.b;
                if (j == 0) {
                    kre kreVar2 = new kre(i7, Arrays.asList(ah7Var));
                    mb4 mb4Var2 = this.d;
                    if (mb4Var2 == null) {
                        mb4Var2 = new mb4(context, opVar, lreVar, c35.c);
                        this.d = mb4Var2;
                    }
                    mb4Var2.i(kreVar2);
                    return true;
                }
                kre kreVar3 = this.c;
                if (kreVar3 != null) {
                    List list = kreVar3.b;
                    if (kreVar3.a != i7 || (list != null && list.size() >= rfgVar.d)) {
                        v99Var.removeMessages(17);
                        kre kreVar4 = this.c;
                        if (kreVar4 != null) {
                            if (kreVar4.a > 0 || f()) {
                                mb4 mb4Var3 = this.d;
                                if (mb4Var3 == null) {
                                    mb4Var3 = new mb4(context, opVar, lreVar, c35.c);
                                    this.d = mb4Var3;
                                }
                                mb4Var3.i(kreVar4);
                            }
                            this.c = null;
                        }
                    } else {
                        kre kreVar5 = this.c;
                        if (kreVar5.b == null) {
                            kreVar5.b = new ArrayList();
                        }
                        kreVar5.b.add(ah7Var);
                    }
                }
                if (this.c == null) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(ah7Var);
                    this.c = new kre(i7, arrayList2);
                    v99Var.sendMessageDelayed(v99Var.obtainMessage(17), j);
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
