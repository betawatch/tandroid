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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class f25 implements Handler.Callback {
    public static final Status F = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status G = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object H = new Object();
    public static f25 I;
    public volatile boolean E;
    public int a;
    public boolean b;
    public jnb c;
    public tb4 d;
    public final Context e;
    public final a25 f;
    public final nmb h;
    public final AtomicInteger n;
    public final AtomicInteger r;
    public final ConcurrentHashMap s;
    public final st w;
    public final st x;
    public final tb9 y;

    public f25(Context context, Looper looper) {
        a25 a25Var = a25.e;
        this.a = 10000;
        this.b = false;
        this.n = new AtomicInteger(1);
        this.r = new AtomicInteger(0);
        this.s = new ConcurrentHashMap(5, 0.75f, 1);
        this.w = new st(0);
        this.x = new st(0);
        this.E = true;
        this.e = context;
        tb9 tb9Var = new tb9(looper, this);
        this.y = tb9Var;
        this.f = a25Var;
        this.h = new nmb(a25Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = nle.d;
        if (bool == null) {
            bool = Boolean.valueOf(bze.a() && packageManager.hasSystemFeature("android.hardware.type.automotive"));
            nle.d = bool;
        }
        if (bool.booleanValue()) {
            this.E = false;
        }
        tb9Var.sendMessage(tb9Var.obtainMessage(6));
    }

    public static void a() {
        synchronized (H) {
            f25 f25Var = I;
            if (f25Var != null) {
                f25Var.r.incrementAndGet();
                tb9 tb9Var = f25Var.y;
                tb9Var.sendMessageAtFrontOfQueue(tb9Var.obtainMessage(10));
            }
        }
    }

    public static Status d(hp hpVar, cu2 cu2Var) {
        String str = hpVar.b.c;
        String valueOf = String.valueOf(cu2Var);
        StringBuilder sb = new StringBuilder(str.length() + 63 + valueOf.length());
        sb.append("API: ");
        sb.append(str);
        sb.append(" is not available on this device. Connection failed with: ");
        sb.append(valueOf);
        return new Status(17, sb.toString(), cu2Var.c, cu2Var);
    }

    public static f25 e(Context context) {
        f25 f25Var;
        synchronized (H) {
            f25Var = I;
            if (f25Var == null) {
                Looper looper = jhf.a().getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = a25.d;
                f25 f25Var2 = new f25(applicationContext, looper);
                I = f25Var2;
                f25Var = f25Var2;
            }
        }
        return f25Var;
    }

    public final u9d b(z15 z15Var) {
        hp hpVar = z15Var.f;
        ConcurrentHashMap concurrentHashMap = this.s;
        u9d u9dVar = (u9d) concurrentHashMap.get(hpVar);
        if (u9dVar == null) {
            u9dVar = new u9d(this, z15Var);
            concurrentHashMap.put(hpVar, u9dVar);
        }
        if (u9dVar.b.w()) {
            this.x.add(hpVar);
        }
        u9dVar.o();
        return u9dVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(TaskCompletionSource taskCompletionSource, int i, z15 z15Var) {
        aad aadVar;
        f25 f25Var;
        long j;
        long j2;
        if (i == 0) {
            return;
        }
        hp hpVar = z15Var.f;
        if (f()) {
            up9 up9Var = (up9) tp9.E0().b;
            boolean z = true;
            if (up9Var != null) {
                if (up9Var.b) {
                    boolean z2 = up9Var.c;
                    u9d u9dVar = (u9d) this.s.get(hpVar);
                    if (u9dVar != null) {
                        w15 w15Var = u9dVar.b;
                        if (w15Var instanceof ih0) {
                            w15 w15Var2 = w15Var;
                            if (w15Var2.B != null && !w15Var2.r()) {
                                eu2 a = aad.a(u9dVar, w15Var2, i);
                                if (a != null) {
                                    u9dVar.n++;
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
            f25Var = this;
            aadVar = new aad(f25Var, i, hpVar, j, j2);
            if (aadVar == null) {
                Task task = taskCompletionSource.getTask();
                tb9 tb9Var = f25Var.y;
                Objects.requireNonNull(tb9Var);
                task.addOnCompleteListener(new gg5(tb9Var, (byte) 2), aadVar);
                return;
            }
            return;
        }
        aadVar = null;
        f25Var = this;
        if (aadVar == null) {
        }
    }

    public final boolean f() {
        if (this.b) {
            return false;
        }
        up9 up9Var = (up9) tp9.E0().b;
        if (up9Var != null && !up9Var.b) {
            return false;
        }
        int o = this.h.o(203400000);
        return o == -1 || o == 0;
    }

    public final boolean g(cu2 cu2Var, int i) {
        PendingIntent pendingIntent;
        a25 a25Var = this.f;
        a25Var.getClass();
        Context context = this.e;
        if (!ks5.f(context)) {
            boolean b = cu2Var.b();
            int i2 = cu2Var.b;
            if (b) {
                pendingIntent = cu2Var.c;
            } else {
                pendingIntent = null;
                Intent a = a25Var.a(i2, context, null);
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
                a25Var.g(context, i2, PendingIntent.getActivity(context, 0, intent, bbd.a | TLObject.FLAG_27));
                Integer num = cu2Var.e;
                n9d n9dVar = new n9d(num == null ? -1 : num.intValue(), cu2Var.b, System.currentTimeMillis(), context.getPackageName(), false);
                tb4 tb4Var = a25Var.c;
                if (tb4Var == null) {
                    tb4Var = new tb4(context, tb4.n, xo.g, y15.c);
                    a25Var.c = tb4Var;
                }
                xmb b2 = ymb.b();
                b2.c = new da4[]{wld.b};
                b2.b = false;
                b2.a = new et8((Object) n9dVar, (byte) 26);
                tb4Var.e(2, b2.a());
                return true;
            }
        }
        return false;
    }

    public final void h(cu2 cu2Var, int i) {
        if (g(cu2Var, i)) {
            return;
        }
        tb9 tb9Var = this.y;
        tb9Var.sendMessage(tb9Var.obtainMessage(5, i, 0, cu2Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:161:0x02ef  */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean handleMessage(Message message) {
        u9d u9dVar;
        boolean z;
        da4[] f;
        ap apVar = tb4.o;
        int i = message.what;
        knb knbVar = knb.b;
        Context context = this.e;
        tb9 tb9Var = this.y;
        ConcurrentHashMap concurrentHashMap = this.s;
        switch (i) {
            case 1:
                this.a = (int) (true != ((Boolean) message.obj).booleanValue() ? 300000L : 10000L);
                tb9Var.removeMessages(12);
                Iterator it = concurrentHashMap.keySet().iterator();
                while (it.hasNext()) {
                    tb9Var.sendMessageDelayed(tb9Var.obtainMessage(12, (hp) it.next()), this.a);
                }
                return true;
            case 2:
                message.obj.getClass();
                xjc.d();
                return false;
            case 3:
                for (u9d u9dVar2 : concurrentHashMap.values()) {
                    hze.d(u9dVar2.o.y);
                    u9dVar2.m = null;
                    u9dVar2.o();
                }
                return true;
            case 4:
            case 8:
            case 13:
                fad fadVar = (fad) message.obj;
                z15 z15Var = fadVar.c;
                xad xadVar = fadVar.a;
                u9d u9dVar3 = (u9d) concurrentHashMap.get(z15Var.f);
                if (u9dVar3 == null) {
                    u9dVar3 = b(z15Var);
                }
                if (!u9dVar3.b.w() || this.r.get() == fadVar.b) {
                    u9dVar3.m(xadVar);
                    return true;
                }
                xadVar.a(F);
                u9dVar3.n();
                return true;
            case 5:
                int i2 = message.arg1;
                cu2 cu2Var = (cu2) message.obj;
                Iterator it2 = concurrentHashMap.values().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        u9dVar = (u9d) it2.next();
                        if (u9dVar.i == i2) {
                        }
                    } else {
                        u9dVar = null;
                    }
                }
                if (u9dVar == null) {
                    StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 65);
                    sb.append("Could not find API instance ");
                    sb.append(i2);
                    sb.append(" while trying to fail enqueued calls.");
                    Log.wtf("GoogleApiManager", sb.toString(), new Exception());
                    return true;
                }
                int i3 = cu2Var.b;
                if (i3 != 13) {
                    u9dVar.g(d(u9dVar.c, cu2Var));
                    return true;
                }
                this.f.getClass();
                int i4 = u25.e;
                String d = cu2.d(i3);
                String str = cu2Var.d;
                StringBuilder sb2 = new StringBuilder(d.length() + 69 + String.valueOf(str).length());
                sb2.append("Error resolution was canceled by the user, original error message: ");
                sb2.append(d);
                sb2.append(": ");
                sb2.append(str);
                u9dVar.g(new Status(17, sb2.toString(), null, null));
                return true;
            case 6:
                if (context.getApplicationContext() instanceof Application) {
                    qe0.b((Application) context.getApplicationContext());
                    qe0 qe0Var = qe0.e;
                    qe0Var.a(new t9d(this));
                    AtomicBoolean atomicBoolean = qe0Var.a;
                    AtomicBoolean atomicBoolean2 = qe0Var.b;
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
                b((z15) message.obj);
                return true;
            case 9:
                if (concurrentHashMap.containsKey(message.obj)) {
                    u9d u9dVar4 = (u9d) concurrentHashMap.get(message.obj);
                    hze.d(u9dVar4.o.y);
                    if (u9dVar4.k) {
                        u9dVar4.o();
                        return true;
                    }
                }
                return true;
            case 10:
                st stVar = this.x;
                stVar.getClass();
                nt ntVar = new nt(stVar);
                while (ntVar.hasNext()) {
                    u9d u9dVar5 = (u9d) concurrentHashMap.remove((hp) ntVar.next());
                    if (u9dVar5 != null) {
                        u9dVar5.n();
                    }
                }
                stVar.clear();
                return true;
            case 11:
                if (concurrentHashMap.containsKey(message.obj)) {
                    u9d u9dVar6 = (u9d) concurrentHashMap.get(message.obj);
                    f25 f25Var = u9dVar6.o;
                    hze.d(f25Var.y);
                    boolean z2 = u9dVar6.k;
                    if (z2) {
                        if (z2) {
                            f25 f25Var2 = u9dVar6.o;
                            hp hpVar = u9dVar6.c;
                            f25Var2.y.removeMessages(11, hpVar);
                            f25Var2.y.removeMessages(9, hpVar);
                            u9dVar6.k = false;
                        }
                        u9dVar6.g(f25Var.f.c(f25Var.e, b25.a) == 18 ? new Status(21, "Connection timed out waiting for Google Play services update to complete.", null, null) : new Status(22, "API failed to connect while resuming due to an unknown error.", null, null));
                        u9dVar6.b.d("Timing out connection while resuming.");
                        return true;
                    }
                }
                return true;
            case 12:
                if (concurrentHashMap.containsKey(message.obj)) {
                    u9d u9dVar7 = (u9d) concurrentHashMap.get(message.obj);
                    hze.d(u9dVar7.o.y);
                    w15 w15Var = u9dVar7.b;
                    if (w15Var.q() && u9dVar7.f.isEmpty()) {
                        nmb nmbVar = u9dVar7.d;
                        if (((Map) nmbVar.b).isEmpty() && ((Map) nmbVar.c).isEmpty()) {
                            w15Var.d("Timing out service connection.");
                            return true;
                        }
                        u9dVar7.h();
                    }
                    return true;
                }
                return true;
            case 14:
                message.obj.getClass();
                xjc.d();
                return false;
            case 15:
                v9d v9dVar = (v9d) message.obj;
                if (concurrentHashMap.containsKey(v9dVar.a)) {
                    u9d u9dVar8 = (u9d) concurrentHashMap.get(v9dVar.a);
                    if (u9dVar8.l.contains(v9dVar) && !u9dVar8.k) {
                        if (u9dVar8.b.q()) {
                            u9dVar8.d();
                            return true;
                        }
                        u9dVar8.o();
                        return true;
                    }
                }
                return true;
            case 16:
                v9d v9dVar2 = (v9d) message.obj;
                if (concurrentHashMap.containsKey(v9dVar2.a)) {
                    u9d u9dVar9 = (u9d) concurrentHashMap.get(v9dVar2.a);
                    if (u9dVar9.l.remove(v9dVar2)) {
                        f25 f25Var3 = u9dVar9.o;
                        f25Var3.y.removeMessages(15, v9dVar2);
                        f25Var3.y.removeMessages(16, v9dVar2);
                        da4 da4Var = v9dVar2.b;
                        LinkedList<xad> linkedList = u9dVar9.a;
                        ArrayList arrayList = new ArrayList(linkedList.size());
                        for (xad xadVar2 : linkedList) {
                            if ((xadVar2 instanceof cad) && (f = ((cad) xadVar2).f(u9dVar9)) != null) {
                                int length = f.length;
                                int i5 = 0;
                                while (true) {
                                    if (i5 >= length) {
                                        break;
                                    }
                                    if (!fye.a(f[i5], da4Var)) {
                                        i5++;
                                    } else if (i5 >= 0) {
                                        arrayList.add(xadVar2);
                                    }
                                }
                            }
                        }
                        int size = arrayList.size();
                        for (int i6 = 0; i6 < size; i6++) {
                            xad xadVar3 = (xad) arrayList.get(i6);
                            linkedList.remove(xadVar3);
                            xadVar3.b(new gdc(da4Var));
                        }
                    }
                }
                return true;
            case 17:
                jnb jnbVar = this.c;
                if (jnbVar != null) {
                    if (jnbVar.a > 0 || f()) {
                        tb4 tb4Var = this.d;
                        if (tb4Var == null) {
                            tb4Var = new tb4(context, apVar, knbVar, y15.c);
                            this.d = tb4Var;
                        }
                        tb4Var.i(jnbVar);
                    }
                    this.c = null;
                    return true;
                }
                return true;
            case 18:
                bad badVar = (bad) message.obj;
                long j = badVar.c;
                fi7 fi7Var = badVar.a;
                int i7 = badVar.b;
                if (j == 0) {
                    jnb jnbVar2 = new jnb(i7, Arrays.asList(fi7Var));
                    tb4 tb4Var2 = this.d;
                    if (tb4Var2 == null) {
                        tb4Var2 = new tb4(context, apVar, knbVar, y15.c);
                        this.d = tb4Var2;
                    }
                    tb4Var2.i(jnbVar2);
                    return true;
                }
                jnb jnbVar3 = this.c;
                if (jnbVar3 != null) {
                    List list = jnbVar3.b;
                    if (jnbVar3.a != i7 || (list != null && list.size() >= badVar.d)) {
                        tb9Var.removeMessages(17);
                        jnb jnbVar4 = this.c;
                        if (jnbVar4 != null) {
                            if (jnbVar4.a > 0 || f()) {
                                tb4 tb4Var3 = this.d;
                                if (tb4Var3 == null) {
                                    tb4Var3 = new tb4(context, apVar, knbVar, y15.c);
                                    this.d = tb4Var3;
                                }
                                tb4Var3.i(jnbVar4);
                            }
                            this.c = null;
                        }
                    } else {
                        jnb jnbVar5 = this.c;
                        if (jnbVar5.b == null) {
                            jnbVar5.b = new ArrayList();
                        }
                        jnbVar5.b.add(fi7Var);
                    }
                }
                if (this.c == null) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(fi7Var);
                    this.c = new jnb(i7, arrayList2);
                    tb9Var.sendMessageDelayed(tb9Var.obtainMessage(17), j);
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
