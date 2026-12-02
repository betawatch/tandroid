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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class c35 implements Handler.Callback {
    public static final Status F = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status G = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object H = new Object();
    public static c35 I;
    public volatile boolean E;
    public int a;
    public boolean b;
    public npb c;
    public nc4 d;
    public final Context e;
    public final x25 f;
    public final qob h;
    public final AtomicInteger n;
    public final AtomicInteger r;
    public final ConcurrentHashMap s;
    public final qs w;
    public final qs x;
    public final vd9 y;

    public c35(Context context, Looper looper) {
        x25 x25Var = x25.e;
        this.a = 10000;
        this.b = false;
        this.n = new AtomicInteger(1);
        this.r = new AtomicInteger(0);
        this.s = new ConcurrentHashMap(5, 0.75f, 1);
        this.w = new qs(0);
        this.x = new qs(0);
        this.E = true;
        this.e = context;
        vd9 vd9Var = new vd9(looper, this);
        this.y = vd9Var;
        this.f = x25Var;
        this.h = new qob(x25Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = boe.d;
        if (bool == null) {
            bool = Boolean.valueOf(q1f.a() && packageManager.hasSystemFeature("android.hardware.type.automotive"));
            boe.d = bool;
        }
        if (bool.booleanValue()) {
            this.E = false;
        }
        vd9Var.sendMessage(vd9Var.obtainMessage(6));
    }

    public static void a() {
        synchronized (H) {
            c35 c35Var = I;
            if (c35Var != null) {
                c35Var.r.incrementAndGet();
                vd9 vd9Var = c35Var.y;
                vd9Var.sendMessageAtFrontOfQueue(vd9Var.obtainMessage(10));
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

    public static c35 e(Context context) {
        c35 c35Var;
        synchronized (H) {
            c35Var = I;
            if (c35Var == null) {
                Looper looper = sjf.a().getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = x25.d;
                c35 c35Var2 = new c35(applicationContext, looper);
                I = c35Var2;
                c35Var = c35Var2;
            }
        }
        return c35Var;
    }

    public final ecd b(w25 w25Var) {
        go goVar = w25Var.f;
        ConcurrentHashMap concurrentHashMap = this.s;
        ecd ecdVar = (ecd) concurrentHashMap.get(goVar);
        if (ecdVar == null) {
            ecdVar = new ecd(this, w25Var);
            concurrentHashMap.put(goVar, ecdVar);
        }
        if (ecdVar.b.w()) {
            this.x.add(goVar);
        }
        ecdVar.o();
        return ecdVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(TaskCompletionSource taskCompletionSource, int i, w25 w25Var) {
        kcd kcdVar;
        c35 c35Var;
        long j;
        long j2;
        if (i == 0) {
            return;
        }
        go goVar = w25Var.f;
        if (f()) {
            wr9 wr9Var = (wr9) vr9.z().b;
            boolean z = true;
            if (wr9Var != null) {
                if (wr9Var.b) {
                    boolean z2 = wr9Var.c;
                    ecd ecdVar = (ecd) this.s.get(goVar);
                    if (ecdVar != null) {
                        s25 s25Var = ecdVar.b;
                        if (s25Var instanceof sg0) {
                            s25 s25Var2 = s25Var;
                            if (s25Var2.B != null && !s25Var2.r()) {
                                bu2 a = kcd.a(ecdVar, s25Var2, i);
                                if (a != null) {
                                    ecdVar.n++;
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
            c35Var = this;
            kcdVar = new kcd(c35Var, i, goVar, j, j2);
            if (kcdVar == null) {
                Task task = taskCompletionSource.getTask();
                vd9 vd9Var = c35Var.y;
                Objects.requireNonNull(vd9Var);
                task.addOnCompleteListener(new mh5(vd9Var, (byte) 2), kcdVar);
                return;
            }
            return;
        }
        kcdVar = null;
        c35Var = this;
        if (kcdVar == null) {
        }
    }

    public final boolean f() {
        if (this.b) {
            return false;
        }
        wr9 wr9Var = (wr9) vr9.z().b;
        if (wr9Var != null && !wr9Var.b) {
            return false;
        }
        int n = this.h.n(203400000);
        return n == -1 || n == 0;
    }

    public final boolean g(zt2 zt2Var, int i) {
        PendingIntent pendingIntent;
        x25 x25Var = this.f;
        x25Var.getClass();
        Context context = this.e;
        if (!pt5.f(context)) {
            boolean b = zt2Var.b();
            int i2 = zt2Var.b;
            if (b) {
                pendingIntent = zt2Var.c;
            } else {
                pendingIntent = null;
                Intent a = x25Var.a(i2, context, null);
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
                x25Var.g(context, i2, PendingIntent.getActivity(context, 0, intent, ldd.a | TLObject.FLAG_27));
                Integer num = zt2Var.e;
                xbd xbdVar = new xbd(num == null ? -1 : num.intValue(), zt2Var.b, System.currentTimeMillis(), context.getPackageName(), false);
                nc4 nc4Var = x25Var.c;
                if (nc4Var == null) {
                    nc4Var = new nc4(context, nc4.n, vn.g, v25.c);
                    x25Var.c = nc4Var;
                }
                apb b2 = bpb.b();
                b2.c = new ga4[]{lod.b};
                b2.b = false;
                b2.a = new xm8((Object) xbdVar, (byte) 28);
                nc4Var.e(2, b2.a());
                return true;
            }
        }
        return false;
    }

    public final void h(zt2 zt2Var, int i) {
        if (g(zt2Var, i)) {
            return;
        }
        vd9 vd9Var = this.y;
        vd9Var.sendMessage(vd9Var.obtainMessage(5, i, 0, zt2Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:161:0x02ef  */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean handleMessage(Message message) {
        ecd ecdVar;
        boolean z;
        ga4[] f;
        yn ynVar = nc4.o;
        int i = message.what;
        opb opbVar = opb.b;
        Context context = this.e;
        vd9 vd9Var = this.y;
        ConcurrentHashMap concurrentHashMap = this.s;
        switch (i) {
            case 1:
                this.a = (int) (true != ((Boolean) message.obj).booleanValue() ? 300000L : 10000L);
                vd9Var.removeMessages(12);
                Iterator it = concurrentHashMap.keySet().iterator();
                while (it.hasNext()) {
                    vd9Var.sendMessageDelayed(vd9Var.obtainMessage(12, (go) it.next()), this.a);
                }
                return true;
            case 2:
                message.obj.getClass();
                nic.d();
                return false;
            case 3:
                for (ecd ecdVar2 : concurrentHashMap.values()) {
                    x1f.d(ecdVar2.o.y);
                    ecdVar2.m = null;
                    ecdVar2.o();
                }
                return true;
            case 4:
            case 8:
            case 13:
                pcd pcdVar = (pcd) message.obj;
                w25 w25Var = pcdVar.c;
                hdd hddVar = pcdVar.a;
                ecd ecdVar3 = (ecd) concurrentHashMap.get(w25Var.f);
                if (ecdVar3 == null) {
                    ecdVar3 = b(w25Var);
                }
                if (!ecdVar3.b.w() || this.r.get() == pcdVar.b) {
                    ecdVar3.m(hddVar);
                    return true;
                }
                hddVar.a(F);
                ecdVar3.n();
                return true;
            case 5:
                int i2 = message.arg1;
                zt2 zt2Var = (zt2) message.obj;
                Iterator it2 = concurrentHashMap.values().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        ecdVar = (ecd) it2.next();
                        if (ecdVar.i == i2) {
                        }
                    } else {
                        ecdVar = null;
                    }
                }
                if (ecdVar == null) {
                    StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 65);
                    sb.append("Could not find API instance ");
                    sb.append(i2);
                    sb.append(" while trying to fail enqueued calls.");
                    Log.wtf("GoogleApiManager", sb.toString(), new Exception());
                    return true;
                }
                int i3 = zt2Var.b;
                if (i3 != 13) {
                    ecdVar.g(d(ecdVar.c, zt2Var));
                    return true;
                }
                this.f.getClass();
                int i4 = r35.e;
                String d = zt2.d(i3);
                String str = zt2Var.d;
                StringBuilder sb2 = new StringBuilder(d.length() + 69 + String.valueOf(str).length());
                sb2.append("Error resolution was canceled by the user, original error message: ");
                sb2.append(d);
                sb2.append(": ");
                sb2.append(str);
                ecdVar.g(new Status(17, sb2.toString(), null, null));
                return true;
            case 6:
                if (context.getApplicationContext() instanceof Application) {
                    ae0.b((Application) context.getApplicationContext());
                    ae0 ae0Var = ae0.e;
                    ae0Var.a(new dcd(this));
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
                b((w25) message.obj);
                return true;
            case 9:
                if (concurrentHashMap.containsKey(message.obj)) {
                    ecd ecdVar4 = (ecd) concurrentHashMap.get(message.obj);
                    x1f.d(ecdVar4.o.y);
                    if (ecdVar4.k) {
                        ecdVar4.o();
                        return true;
                    }
                }
                return true;
            case 10:
                qs qsVar = this.x;
                qsVar.getClass();
                ls lsVar = new ls(qsVar);
                while (lsVar.hasNext()) {
                    ecd ecdVar5 = (ecd) concurrentHashMap.remove((go) lsVar.next());
                    if (ecdVar5 != null) {
                        ecdVar5.n();
                    }
                }
                qsVar.clear();
                return true;
            case 11:
                if (concurrentHashMap.containsKey(message.obj)) {
                    ecd ecdVar6 = (ecd) concurrentHashMap.get(message.obj);
                    c35 c35Var = ecdVar6.o;
                    x1f.d(c35Var.y);
                    boolean z2 = ecdVar6.k;
                    if (z2) {
                        if (z2) {
                            c35 c35Var2 = ecdVar6.o;
                            go goVar = ecdVar6.c;
                            c35Var2.y.removeMessages(11, goVar);
                            c35Var2.y.removeMessages(9, goVar);
                            ecdVar6.k = false;
                        }
                        ecdVar6.g(c35Var.f.c(c35Var.e, y25.a) == 18 ? new Status(21, "Connection timed out waiting for Google Play services update to complete.", null, null) : new Status(22, "API failed to connect while resuming due to an unknown error.", null, null));
                        ecdVar6.b.d("Timing out connection while resuming.");
                        return true;
                    }
                }
                return true;
            case 12:
                if (concurrentHashMap.containsKey(message.obj)) {
                    ecd ecdVar7 = (ecd) concurrentHashMap.get(message.obj);
                    x1f.d(ecdVar7.o.y);
                    s25 s25Var = ecdVar7.b;
                    if (s25Var.q() && ecdVar7.f.isEmpty()) {
                        qob qobVar = ecdVar7.d;
                        if (((Map) qobVar.b).isEmpty() && ((Map) qobVar.c).isEmpty()) {
                            s25Var.d("Timing out service connection.");
                            return true;
                        }
                        ecdVar7.h();
                    }
                    return true;
                }
                return true;
            case 14:
                message.obj.getClass();
                nic.d();
                return false;
            case 15:
                fcd fcdVar = (fcd) message.obj;
                if (concurrentHashMap.containsKey(fcdVar.a)) {
                    ecd ecdVar8 = (ecd) concurrentHashMap.get(fcdVar.a);
                    if (ecdVar8.l.contains(fcdVar) && !ecdVar8.k) {
                        if (ecdVar8.b.q()) {
                            ecdVar8.d();
                            return true;
                        }
                        ecdVar8.o();
                        return true;
                    }
                }
                return true;
            case 16:
                fcd fcdVar2 = (fcd) message.obj;
                if (concurrentHashMap.containsKey(fcdVar2.a)) {
                    ecd ecdVar9 = (ecd) concurrentHashMap.get(fcdVar2.a);
                    if (ecdVar9.l.remove(fcdVar2)) {
                        c35 c35Var3 = ecdVar9.o;
                        c35Var3.y.removeMessages(15, fcdVar2);
                        c35Var3.y.removeMessages(16, fcdVar2);
                        ga4 ga4Var = fcdVar2.b;
                        LinkedList<hdd> linkedList = ecdVar9.a;
                        ArrayList arrayList = new ArrayList(linkedList.size());
                        for (hdd hddVar2 : linkedList) {
                            if ((hddVar2 instanceof mcd) && (f = ((mcd) hddVar2).f(ecdVar9)) != null) {
                                int length = f.length;
                                int i5 = 0;
                                while (true) {
                                    if (i5 >= length) {
                                        break;
                                    }
                                    if (!s0f.a(f[i5], ga4Var)) {
                                        i5++;
                                    } else if (i5 >= 0) {
                                        arrayList.add(hddVar2);
                                    }
                                }
                            }
                        }
                        int size = arrayList.size();
                        for (int i6 = 0; i6 < size; i6++) {
                            hdd hddVar3 = (hdd) arrayList.get(i6);
                            linkedList.remove(hddVar3);
                            hddVar3.b(new jfc(ga4Var));
                        }
                    }
                }
                return true;
            case 17:
                npb npbVar = this.c;
                if (npbVar != null) {
                    if (npbVar.a > 0 || f()) {
                        nc4 nc4Var = this.d;
                        if (nc4Var == null) {
                            nc4Var = new nc4(context, ynVar, opbVar, v25.c);
                            this.d = nc4Var;
                        }
                        nc4Var.i(npbVar);
                    }
                    this.c = null;
                    return true;
                }
                return true;
            case 18:
                lcd lcdVar = (lcd) message.obj;
                long j = lcdVar.c;
                nj7 nj7Var = lcdVar.a;
                int i7 = lcdVar.b;
                if (j == 0) {
                    npb npbVar2 = new npb(i7, Arrays.asList(nj7Var));
                    nc4 nc4Var2 = this.d;
                    if (nc4Var2 == null) {
                        nc4Var2 = new nc4(context, ynVar, opbVar, v25.c);
                        this.d = nc4Var2;
                    }
                    nc4Var2.i(npbVar2);
                    return true;
                }
                npb npbVar3 = this.c;
                if (npbVar3 != null) {
                    List list = npbVar3.b;
                    if (npbVar3.a != i7 || (list != null && list.size() >= lcdVar.d)) {
                        vd9Var.removeMessages(17);
                        npb npbVar4 = this.c;
                        if (npbVar4 != null) {
                            if (npbVar4.a > 0 || f()) {
                                nc4 nc4Var3 = this.d;
                                if (nc4Var3 == null) {
                                    nc4Var3 = new nc4(context, ynVar, opbVar, v25.c);
                                    this.d = nc4Var3;
                                }
                                nc4Var3.i(npbVar4);
                            }
                            this.c = null;
                        }
                    } else {
                        npb npbVar5 = this.c;
                        if (npbVar5.b == null) {
                            npbVar5.b = new ArrayList();
                        }
                        npbVar5.b.add(nj7Var);
                    }
                }
                if (this.c == null) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(nj7Var);
                    this.c = new npb(i7, arrayList2);
                    vd9Var.sendMessageDelayed(vd9Var.obtainMessage(17), j);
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
