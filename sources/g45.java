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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class g45 implements Handler.Callback {
    public static final Status F = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status G = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object H = new Object();
    public static g45 I;
    public volatile boolean E;
    public int a;
    public boolean b;
    public trb c;
    public sd4 d;
    public final Context e;
    public final b45 f;
    public final dkb h;
    public final AtomicInteger n;
    public final AtomicInteger r;
    public final ConcurrentHashMap s;
    public final et w;
    public final et x;
    public final qf9 y;

    public g45(Context context, Looper looper) {
        b45 b45Var = b45.e;
        this.a = 10000;
        this.b = false;
        this.n = new AtomicInteger(1);
        this.r = new AtomicInteger(0);
        this.s = new ConcurrentHashMap(5, 0.75f, 1);
        this.w = new et(0);
        this.x = new et(0);
        this.E = true;
        this.e = context;
        qf9 qf9Var = new qf9(looper, this);
        this.y = qf9Var;
        this.f = b45Var;
        this.h = new dkb(b45Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = pqe.d;
        if (bool == null) {
            bool = Boolean.valueOf(i4f.a() && packageManager.hasSystemFeature("android.hardware.type.automotive"));
            pqe.d = bool;
        }
        if (bool.booleanValue()) {
            this.E = false;
        }
        qf9Var.sendMessage(qf9Var.obtainMessage(6));
    }

    public static void a() {
        synchronized (H) {
            g45 g45Var = I;
            if (g45Var != null) {
                g45Var.r.incrementAndGet();
                qf9 qf9Var = g45Var.y;
                qf9Var.sendMessageAtFrontOfQueue(qf9Var.obtainMessage(10));
            }
        }
    }

    public static Status d(uo uoVar, su2 su2Var) {
        String str = uoVar.b.c;
        String valueOf = String.valueOf(su2Var);
        StringBuilder sb = new StringBuilder(str.length() + 63 + valueOf.length());
        sb.append("API: ");
        sb.append(str);
        sb.append(" is not available on this device. Connection failed with: ");
        sb.append(valueOf);
        return new Status(17, sb.toString(), su2Var.c, su2Var);
    }

    public static g45 e(Context context) {
        g45 g45Var;
        synchronized (H) {
            g45Var = I;
            if (g45Var == null) {
                Looper looper = gmf.a().getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = b45.d;
                g45 g45Var2 = new g45(applicationContext, looper);
                I = g45Var2;
                g45Var = g45Var2;
            }
        }
        return g45Var;
    }

    public final red b(a45 a45Var) {
        uo uoVar = a45Var.f;
        ConcurrentHashMap concurrentHashMap = this.s;
        red redVar = (red) concurrentHashMap.get(uoVar);
        if (redVar == null) {
            redVar = new red(this, a45Var);
            concurrentHashMap.put(uoVar, redVar);
        }
        if (redVar.b.w()) {
            this.x.add(uoVar);
        }
        redVar.o();
        return redVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(TaskCompletionSource taskCompletionSource, int i, a45 a45Var) {
        xed xedVar;
        g45 g45Var;
        long j;
        long j2;
        if (i == 0) {
            return;
        }
        uo uoVar = a45Var.f;
        if (f()) {
            rt9 rt9Var = (rt9) qt9.z().b;
            boolean z = true;
            if (rt9Var != null) {
                if (rt9Var.b) {
                    boolean z2 = rt9Var.c;
                    red redVar = (red) this.s.get(uoVar);
                    if (redVar != null) {
                        w35 w35Var = redVar.b;
                        if (w35Var instanceof gh0) {
                            w35 w35Var2 = w35Var;
                            if (w35Var2.B != null && !w35Var2.r()) {
                                uu2 a = xed.a(redVar, w35Var2, i);
                                if (a != null) {
                                    redVar.n++;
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
            g45Var = this;
            xedVar = new xed(g45Var, i, uoVar, j, j2);
            if (xedVar == null) {
                Task task = taskCompletionSource.getTask();
                qf9 qf9Var = g45Var.y;
                Objects.requireNonNull(qf9Var);
                task.addOnCompleteListener(new qi5(qf9Var, (byte) 2), xedVar);
                return;
            }
            return;
        }
        xedVar = null;
        g45Var = this;
        if (xedVar == null) {
        }
    }

    public final boolean f() {
        if (this.b) {
            return false;
        }
        rt9 rt9Var = (rt9) qt9.z().b;
        if (rt9Var != null && !rt9Var.b) {
            return false;
        }
        int B = this.h.B(203400000);
        return B == -1 || B == 0;
    }

    public final boolean g(su2 su2Var, int i) {
        PendingIntent pendingIntent;
        b45 b45Var = this.f;
        b45Var.getClass();
        Context context = this.e;
        if (!tu5.f(context)) {
            boolean b = su2Var.b();
            int i2 = su2Var.b;
            if (b) {
                pendingIntent = su2Var.c;
            } else {
                pendingIntent = null;
                Intent a = b45Var.a(i2, context, null);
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
                b45Var.g(context, i2, PendingIntent.getActivity(context, 0, intent, yfd.a | TLObject.FLAG_27));
                Integer num = su2Var.e;
                ked kedVar = new ked(num == null ? -1 : num.intValue(), su2Var.b, System.currentTimeMillis(), context.getPackageName(), false);
                sd4 sd4Var = b45Var.c;
                if (sd4Var == null) {
                    sd4Var = new sd4(context, sd4.n, ko.g, z35.c);
                    b45Var.c = sd4Var;
                }
                grb b2 = hrb.b();
                b2.c = new ab4[]{ard.b};
                b2.b = false;
                b2.a = new mc9((Object) kedVar, (byte) 23);
                sd4Var.e(2, b2.a());
                return true;
            }
        }
        return false;
    }

    public final void h(su2 su2Var, int i) {
        if (g(su2Var, i)) {
            return;
        }
        qf9 qf9Var = this.y;
        qf9Var.sendMessage(qf9Var.obtainMessage(5, i, 0, su2Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:161:0x02ef  */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean handleMessage(Message message) {
        red redVar;
        boolean z;
        ab4[] f;
        no noVar = sd4.o;
        int i = message.what;
        urb urbVar = urb.b;
        Context context = this.e;
        qf9 qf9Var = this.y;
        ConcurrentHashMap concurrentHashMap = this.s;
        switch (i) {
            case 1:
                this.a = (int) (true != ((Boolean) message.obj).booleanValue() ? 300000L : 10000L);
                qf9Var.removeMessages(12);
                Iterator it = concurrentHashMap.keySet().iterator();
                while (it.hasNext()) {
                    qf9Var.sendMessageDelayed(qf9Var.obtainMessage(12, (uo) it.next()), this.a);
                }
                return true;
            case 2:
                message.obj.getClass();
                ucc.d();
                return false;
            case 3:
                for (red redVar2 : concurrentHashMap.values()) {
                    n4f.d(redVar2.o.y);
                    redVar2.m = null;
                    redVar2.o();
                }
                return true;
            case 4:
            case 8:
            case 13:
                cfd cfdVar = (cfd) message.obj;
                a45 a45Var = cfdVar.c;
                ufd ufdVar = cfdVar.a;
                red redVar3 = (red) concurrentHashMap.get(a45Var.f);
                if (redVar3 == null) {
                    redVar3 = b(a45Var);
                }
                if (!redVar3.b.w() || this.r.get() == cfdVar.b) {
                    redVar3.m(ufdVar);
                    return true;
                }
                ufdVar.a(F);
                redVar3.n();
                return true;
            case 5:
                int i2 = message.arg1;
                su2 su2Var = (su2) message.obj;
                Iterator it2 = concurrentHashMap.values().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        redVar = (red) it2.next();
                        if (redVar.i == i2) {
                        }
                    } else {
                        redVar = null;
                    }
                }
                if (redVar == null) {
                    StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 65);
                    sb.append("Could not find API instance ");
                    sb.append(i2);
                    sb.append(" while trying to fail enqueued calls.");
                    Log.wtf("GoogleApiManager", sb.toString(), new Exception());
                    return true;
                }
                int i3 = su2Var.b;
                if (i3 != 13) {
                    redVar.g(d(redVar.c, su2Var));
                    return true;
                }
                this.f.getClass();
                int i4 = v45.e;
                String d = su2.d(i3);
                String str = su2Var.d;
                StringBuilder sb2 = new StringBuilder(d.length() + 69 + String.valueOf(str).length());
                sb2.append("Error resolution was canceled by the user, original error message: ");
                sb2.append(d);
                sb2.append(": ");
                sb2.append(str);
                redVar.g(new Status(17, sb2.toString(), null, null));
                return true;
            case 6:
                if (context.getApplicationContext() instanceof Application) {
                    oe0.b((Application) context.getApplicationContext());
                    oe0 oe0Var = oe0.e;
                    oe0Var.a(new qed(this));
                    AtomicBoolean atomicBoolean = oe0Var.a;
                    AtomicBoolean atomicBoolean2 = oe0Var.b;
                    if (!atomicBoolean2.get()) {
                        if (to.H()) {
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
                b((a45) message.obj);
                return true;
            case 9:
                if (concurrentHashMap.containsKey(message.obj)) {
                    red redVar4 = (red) concurrentHashMap.get(message.obj);
                    n4f.d(redVar4.o.y);
                    if (redVar4.k) {
                        redVar4.o();
                        return true;
                    }
                }
                return true;
            case 10:
                et etVar = this.x;
                etVar.getClass();
                zs zsVar = new zs(etVar);
                while (zsVar.hasNext()) {
                    red redVar5 = (red) concurrentHashMap.remove((uo) zsVar.next());
                    if (redVar5 != null) {
                        redVar5.n();
                    }
                }
                etVar.clear();
                return true;
            case 11:
                if (concurrentHashMap.containsKey(message.obj)) {
                    red redVar6 = (red) concurrentHashMap.get(message.obj);
                    g45 g45Var = redVar6.o;
                    n4f.d(g45Var.y);
                    boolean z2 = redVar6.k;
                    if (z2) {
                        if (z2) {
                            g45 g45Var2 = redVar6.o;
                            uo uoVar = redVar6.c;
                            g45Var2.y.removeMessages(11, uoVar);
                            g45Var2.y.removeMessages(9, uoVar);
                            redVar6.k = false;
                        }
                        redVar6.g(g45Var.f.c(g45Var.e, c45.a) == 18 ? new Status(21, "Connection timed out waiting for Google Play services update to complete.", null, null) : new Status(22, "API failed to connect while resuming due to an unknown error.", null, null));
                        redVar6.b.d("Timing out connection while resuming.");
                        return true;
                    }
                }
                return true;
            case 12:
                if (concurrentHashMap.containsKey(message.obj)) {
                    red redVar7 = (red) concurrentHashMap.get(message.obj);
                    n4f.d(redVar7.o.y);
                    w35 w35Var = redVar7.b;
                    if (w35Var.q() && redVar7.f.isEmpty()) {
                        dkb dkbVar = redVar7.d;
                        if (((Map) dkbVar.b).isEmpty() && ((Map) dkbVar.c).isEmpty()) {
                            w35Var.d("Timing out service connection.");
                            return true;
                        }
                        redVar7.h();
                    }
                    return true;
                }
                return true;
            case 14:
                message.obj.getClass();
                ucc.d();
                return false;
            case 15:
                sed sedVar = (sed) message.obj;
                if (concurrentHashMap.containsKey(sedVar.a)) {
                    red redVar8 = (red) concurrentHashMap.get(sedVar.a);
                    if (redVar8.l.contains(sedVar) && !redVar8.k) {
                        if (redVar8.b.q()) {
                            redVar8.d();
                            return true;
                        }
                        redVar8.o();
                        return true;
                    }
                }
                return true;
            case 16:
                sed sedVar2 = (sed) message.obj;
                if (concurrentHashMap.containsKey(sedVar2.a)) {
                    red redVar9 = (red) concurrentHashMap.get(sedVar2.a);
                    if (redVar9.l.remove(sedVar2)) {
                        g45 g45Var3 = redVar9.o;
                        g45Var3.y.removeMessages(15, sedVar2);
                        g45Var3.y.removeMessages(16, sedVar2);
                        ab4 ab4Var = sedVar2.b;
                        LinkedList<ufd> linkedList = redVar9.a;
                        ArrayList arrayList = new ArrayList(linkedList.size());
                        for (ufd ufdVar2 : linkedList) {
                            if ((ufdVar2 instanceof zed) && (f = ((zed) ufdVar2).f(redVar9)) != null) {
                                int length = f.length;
                                int i5 = 0;
                                while (true) {
                                    if (i5 >= length) {
                                        break;
                                    }
                                    if (!k3f.a(f[i5], ab4Var)) {
                                        i5++;
                                    } else if (i5 >= 0) {
                                        arrayList.add(ufdVar2);
                                    }
                                }
                            }
                        }
                        int size = arrayList.size();
                        for (int i6 = 0; i6 < size; i6++) {
                            ufd ufdVar3 = (ufd) arrayList.get(i6);
                            linkedList.remove(ufdVar3);
                            ufdVar3.b(new thc(ab4Var));
                        }
                    }
                }
                return true;
            case 17:
                trb trbVar = this.c;
                if (trbVar != null) {
                    if (trbVar.a > 0 || f()) {
                        sd4 sd4Var = this.d;
                        if (sd4Var == null) {
                            sd4Var = new sd4(context, noVar, urbVar, z35.c);
                            this.d = sd4Var;
                        }
                        sd4Var.i(trbVar);
                    }
                    this.c = null;
                    return true;
                }
                return true;
            case 18:
                yed yedVar = (yed) message.obj;
                long j = yedVar.c;
                sk7 sk7Var = yedVar.a;
                int i7 = yedVar.b;
                if (j == 0) {
                    trb trbVar2 = new trb(i7, Arrays.asList(sk7Var));
                    sd4 sd4Var2 = this.d;
                    if (sd4Var2 == null) {
                        sd4Var2 = new sd4(context, noVar, urbVar, z35.c);
                        this.d = sd4Var2;
                    }
                    sd4Var2.i(trbVar2);
                    return true;
                }
                trb trbVar3 = this.c;
                if (trbVar3 != null) {
                    List list = trbVar3.b;
                    if (trbVar3.a != i7 || (list != null && list.size() >= yedVar.d)) {
                        qf9Var.removeMessages(17);
                        trb trbVar4 = this.c;
                        if (trbVar4 != null) {
                            if (trbVar4.a > 0 || f()) {
                                sd4 sd4Var3 = this.d;
                                if (sd4Var3 == null) {
                                    sd4Var3 = new sd4(context, noVar, urbVar, z35.c);
                                    this.d = sd4Var3;
                                }
                                sd4Var3.i(trbVar4);
                            }
                            this.c = null;
                        }
                    } else {
                        trb trbVar5 = this.c;
                        if (trbVar5.b == null) {
                            trbVar5.b = new ArrayList();
                        }
                        trbVar5.b.add(sk7Var);
                    }
                }
                if (this.c == null) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(sk7Var);
                    this.c = new trb(i7, arrayList2);
                    qf9Var.sendMessageDelayed(qf9Var.obtainMessage(17), j);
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
