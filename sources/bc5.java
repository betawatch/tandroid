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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class bc5 implements Handler.Callback {
    public static final Status I = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status J = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object K = new Object();
    public static bc5 L;
    public volatile boolean H;
    public int a;
    public boolean b;
    public vnd c;
    public aj4 d;
    public final Context e;
    public final wb5 f;
    public final l8b h;
    public final AtomicInteger n;
    public final AtomicInteger r;
    public final ConcurrentHashMap s;
    public final ru w;
    public final ru x;
    public final lq9 y;

    public bc5(Context context, Looper looper) {
        wb5 wb5Var = wb5.e;
        this.a = 10000;
        this.b = false;
        this.n = new AtomicInteger(1);
        this.r = new AtomicInteger(0);
        this.s = new ConcurrentHashMap(5, 0.75f, 1);
        this.w = new ru(0);
        this.x = new ru(0);
        this.H = true;
        this.e = context;
        lq9 lq9Var = new lq9(looper, this);
        this.y = lq9Var;
        this.f = wb5Var;
        this.h = new l8b(wb5Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = fqg.d;
        if (bool == null) {
            bool = Boolean.valueOf(c4h.a() && packageManager.hasSystemFeature("android.hardware.type.automotive"));
            fqg.d = bool;
        }
        if (bool.booleanValue()) {
            this.H = false;
        }
        lq9Var.sendMessage(lq9Var.obtainMessage(6));
    }

    public static void a() {
        synchronized (K) {
            bc5 bc5Var = L;
            if (bc5Var != null) {
                bc5Var.r.incrementAndGet();
                lq9 lq9Var = bc5Var.y;
                lq9Var.sendMessageAtFrontOfQueue(lq9Var.obtainMessage(10));
            }
        }
    }

    public static Status d(gq gqVar, nx2 nx2Var) {
        String str = gqVar.b.c;
        String valueOf = String.valueOf(nx2Var);
        StringBuilder sb = new StringBuilder(str.length() + 63 + valueOf.length());
        sb.append("API: ");
        sb.append(str);
        sb.append(" is not available on this device. Connection failed with: ");
        sb.append(valueOf);
        return new Status(17, sb.toString(), nx2Var.c, nx2Var);
    }

    public static bc5 e(Context context) {
        bc5 bc5Var;
        synchronized (K) {
            bc5Var = L;
            if (bc5Var == null) {
                Looper looper = clh.a().getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = wb5.d;
                bc5 bc5Var2 = new bc5(applicationContext, looper);
                L = bc5Var2;
                bc5Var = bc5Var2;
            }
        }
        return bc5Var;
    }

    public final udf b(vb5 vb5Var) {
        gq gqVar = vb5Var.f;
        ConcurrentHashMap concurrentHashMap = this.s;
        udf udfVar = (udf) concurrentHashMap.get(gqVar);
        if (udfVar == null) {
            udfVar = new udf(this, vb5Var);
            concurrentHashMap.put(gqVar, udfVar);
        }
        if (udfVar.b.w()) {
            this.x.add(gqVar);
        }
        udfVar.o();
        return udfVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(TaskCompletionSource taskCompletionSource, int i, vb5 vb5Var) {
        aef aefVar;
        bc5 bc5Var;
        long j;
        long j2;
        if (i == 0) {
            return;
        }
        gq gqVar = vb5Var.f;
        if (f()) {
            h4a h4aVar = (h4a) g4a.C().b;
            boolean z = true;
            if (h4aVar != null) {
                if (h4aVar.b) {
                    boolean z2 = h4aVar.c;
                    udf udfVar = (udf) this.s.get(gqVar);
                    if (udfVar != null) {
                        sb5 sb5Var = udfVar.b;
                        if (sb5Var instanceof aj0) {
                            sb5 sb5Var2 = sb5Var;
                            if (sb5Var2.B != null && !sb5Var2.r()) {
                                px2 a = aef.a(udfVar, sb5Var2, i);
                                if (a != null) {
                                    udfVar.n++;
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
            bc5Var = this;
            aefVar = new aef(bc5Var, i, gqVar, j, j2);
            if (aefVar == null) {
                Task task = taskCompletionSource.getTask();
                lq9 lq9Var = bc5Var.y;
                Objects.requireNonNull(lq9Var);
                task.addOnCompleteListener(new pq5(lq9Var, (byte) 2), aefVar);
                return;
            }
            return;
        }
        aefVar = null;
        bc5Var = this;
        if (aefVar == null) {
        }
    }

    public final boolean f() {
        if (this.b) {
            return false;
        }
        h4a h4aVar = (h4a) g4a.C().b;
        if (h4aVar != null && !h4aVar.b) {
            return false;
        }
        int G = this.h.G(203400000);
        return G == -1 || G == 0;
    }

    public final boolean g(nx2 nx2Var, int i) {
        PendingIntent pendingIntent;
        wb5 wb5Var = this.f;
        wb5Var.getClass();
        Context context = this.e;
        if (!w26.f(context)) {
            boolean b = nx2Var.b();
            int i2 = nx2Var.b;
            if (b) {
                pendingIntent = nx2Var.c;
            } else {
                pendingIntent = null;
                Intent a = wb5Var.a(i2, context, null);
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
                wb5Var.g(context, i2, PendingIntent.getActivity(context, 0, intent, bff.a | TLObject.FLAG_27));
                Integer num = nx2Var.e;
                ndf ndfVar = new ndf(num == null ? -1 : num.intValue(), nx2Var.b, System.currentTimeMillis(), context.getPackageName(), false);
                aj4 aj4Var = wb5Var.c;
                if (aj4Var == null) {
                    aj4Var = new aj4(context, aj4.n, wp.g, ub5.c);
                    wb5Var.c = aj4Var;
                }
                knd b2 = lnd.b();
                b2.c = new ig4[]{cqf.b};
                b2.b = false;
                b2.a = new qs8((Object) ndfVar, (byte) 28);
                aj4Var.e(2, b2.a());
                return true;
            }
        }
        return false;
    }

    public final void h(nx2 nx2Var, int i) {
        if (g(nx2Var, i)) {
            return;
        }
        lq9 lq9Var = this.y;
        lq9Var.sendMessage(lq9Var.obtainMessage(5, i, 0, nx2Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:161:0x02ef  */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean handleMessage(Message message) {
        udf udfVar;
        boolean z;
        ig4[] f;
        zp zpVar = aj4.o;
        int i = message.what;
        wnd wndVar = wnd.b;
        Context context = this.e;
        lq9 lq9Var = this.y;
        ConcurrentHashMap concurrentHashMap = this.s;
        switch (i) {
            case 1:
                this.a = (int) (true != ((Boolean) message.obj).booleanValue() ? 300000L : 10000L);
                lq9Var.removeMessages(12);
                Iterator it = concurrentHashMap.keySet().iterator();
                while (it.hasNext()) {
                    lq9Var.sendMessageDelayed(lq9Var.obtainMessage(12, (gq) it.next()), this.a);
                }
                return true;
            case 2:
                message.obj.getClass();
                zwd.f();
                return false;
            case 3:
                for (udf udfVar2 : concurrentHashMap.values()) {
                    g4h.d(udfVar2.o.y);
                    udfVar2.m = null;
                    udfVar2.o();
                }
                return true;
            case 4:
            case 8:
            case 13:
                fef fefVar = (fef) message.obj;
                vb5 vb5Var = fefVar.c;
                xef xefVar = fefVar.a;
                udf udfVar3 = (udf) concurrentHashMap.get(vb5Var.f);
                if (udfVar3 == null) {
                    udfVar3 = b(vb5Var);
                }
                if (!udfVar3.b.w() || this.r.get() == fefVar.b) {
                    udfVar3.m(xefVar);
                    return true;
                }
                xefVar.a(I);
                udfVar3.n();
                return true;
            case 5:
                int i2 = message.arg1;
                nx2 nx2Var = (nx2) message.obj;
                Iterator it2 = concurrentHashMap.values().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        udfVar = (udf) it2.next();
                        if (udfVar.i == i2) {
                        }
                    } else {
                        udfVar = null;
                    }
                }
                if (udfVar == null) {
                    StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 65);
                    sb.append("Could not find API instance ");
                    sb.append(i2);
                    sb.append(" while trying to fail enqueued calls.");
                    Log.wtf("GoogleApiManager", sb.toString(), new Exception());
                    return true;
                }
                int i3 = nx2Var.b;
                if (i3 != 13) {
                    udfVar.g(d(udfVar.c, nx2Var));
                    return true;
                }
                this.f.getClass();
                int i4 = rc5.e;
                String e = nx2.e(i3);
                String str = nx2Var.d;
                StringBuilder sb2 = new StringBuilder(e.length() + 69 + String.valueOf(str).length());
                sb2.append("Error resolution was canceled by the user, original error message: ");
                sb2.append(e);
                sb2.append(": ");
                sb2.append(str);
                udfVar.g(new Status(17, sb2.toString(), null, null));
                return true;
            case 6:
                if (context.getApplicationContext() instanceof Application) {
                    hg0.b((Application) context.getApplicationContext());
                    hg0 hg0Var = hg0.e;
                    hg0Var.a(new tdf(this));
                    AtomicBoolean atomicBoolean = hg0Var.a;
                    AtomicBoolean atomicBoolean2 = hg0Var.b;
                    if (!atomicBoolean2.get()) {
                        if (fq.H()) {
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
                b((vb5) message.obj);
                return true;
            case 9:
                if (concurrentHashMap.containsKey(message.obj)) {
                    udf udfVar4 = (udf) concurrentHashMap.get(message.obj);
                    g4h.d(udfVar4.o.y);
                    if (udfVar4.k) {
                        udfVar4.o();
                        return true;
                    }
                }
                return true;
            case 10:
                ru ruVar = this.x;
                ruVar.getClass();
                mu muVar = new mu(ruVar);
                while (muVar.hasNext()) {
                    udf udfVar5 = (udf) concurrentHashMap.remove((gq) muVar.next());
                    if (udfVar5 != null) {
                        udfVar5.n();
                    }
                }
                ruVar.clear();
                return true;
            case 11:
                if (concurrentHashMap.containsKey(message.obj)) {
                    udf udfVar6 = (udf) concurrentHashMap.get(message.obj);
                    bc5 bc5Var = udfVar6.o;
                    g4h.d(bc5Var.y);
                    boolean z2 = udfVar6.k;
                    if (z2) {
                        if (z2) {
                            bc5 bc5Var2 = udfVar6.o;
                            gq gqVar = udfVar6.c;
                            bc5Var2.y.removeMessages(11, gqVar);
                            bc5Var2.y.removeMessages(9, gqVar);
                            udfVar6.k = false;
                        }
                        udfVar6.g(bc5Var.f.c(bc5Var.e, xb5.a) == 18 ? new Status(21, "Connection timed out waiting for Google Play services update to complete.", null, null) : new Status(22, "API failed to connect while resuming due to an unknown error.", null, null));
                        udfVar6.b.d("Timing out connection while resuming.");
                        return true;
                    }
                }
                return true;
            case 12:
                if (concurrentHashMap.containsKey(message.obj)) {
                    udf udfVar7 = (udf) concurrentHashMap.get(message.obj);
                    g4h.d(udfVar7.o.y);
                    sb5 sb5Var = udfVar7.b;
                    if (sb5Var.q() && udfVar7.f.isEmpty()) {
                        l8b l8bVar = udfVar7.d;
                        if (((Map) l8bVar.b).isEmpty() && ((Map) l8bVar.c).isEmpty()) {
                            sb5Var.d("Timing out service connection.");
                            return true;
                        }
                        udfVar7.h();
                    }
                    return true;
                }
                return true;
            case 14:
                message.obj.getClass();
                zwd.f();
                return false;
            case 15:
                vdf vdfVar = (vdf) message.obj;
                if (concurrentHashMap.containsKey(vdfVar.a)) {
                    udf udfVar8 = (udf) concurrentHashMap.get(vdfVar.a);
                    if (udfVar8.l.contains(vdfVar) && !udfVar8.k) {
                        if (udfVar8.b.q()) {
                            udfVar8.d();
                            return true;
                        }
                        udfVar8.o();
                        return true;
                    }
                }
                return true;
            case 16:
                vdf vdfVar2 = (vdf) message.obj;
                if (concurrentHashMap.containsKey(vdfVar2.a)) {
                    udf udfVar9 = (udf) concurrentHashMap.get(vdfVar2.a);
                    if (udfVar9.l.remove(vdfVar2)) {
                        bc5 bc5Var3 = udfVar9.o;
                        bc5Var3.y.removeMessages(15, vdfVar2);
                        bc5Var3.y.removeMessages(16, vdfVar2);
                        ig4 ig4Var = vdfVar2.b;
                        LinkedList<xef> linkedList = udfVar9.a;
                        ArrayList arrayList = new ArrayList(linkedList.size());
                        for (xef xefVar2 : linkedList) {
                            if ((xefVar2 instanceof cef) && (f = ((cef) xefVar2).f(udfVar9)) != null) {
                                int length = f.length;
                                int i5 = 0;
                                while (true) {
                                    if (i5 >= length) {
                                        break;
                                    }
                                    if (!a3h.a(f[i5], ig4Var)) {
                                        i5++;
                                    } else if (i5 >= 0) {
                                        arrayList.add(xefVar2);
                                    }
                                }
                            }
                        }
                        int size = arrayList.size();
                        for (int i6 = 0; i6 < size; i6++) {
                            xef xefVar3 = (xef) arrayList.get(i6);
                            linkedList.remove(xefVar3);
                            xefVar3.b(new see(ig4Var));
                        }
                    }
                }
                return true;
            case 17:
                vnd vndVar = this.c;
                if (vndVar != null) {
                    if (vndVar.a > 0 || f()) {
                        aj4 aj4Var = this.d;
                        if (aj4Var == null) {
                            aj4Var = new aj4(context, zpVar, wndVar, ub5.c);
                            this.d = aj4Var;
                        }
                        aj4Var.i(vndVar);
                    }
                    this.c = null;
                    return true;
                }
                return true;
            case 18:
                bef befVar = (bef) message.obj;
                long j = befVar.c;
                tt7 tt7Var = befVar.a;
                int i7 = befVar.b;
                if (j == 0) {
                    vnd vndVar2 = new vnd(i7, Arrays.asList(tt7Var));
                    aj4 aj4Var2 = this.d;
                    if (aj4Var2 == null) {
                        aj4Var2 = new aj4(context, zpVar, wndVar, ub5.c);
                        this.d = aj4Var2;
                    }
                    aj4Var2.i(vndVar2);
                    return true;
                }
                vnd vndVar3 = this.c;
                if (vndVar3 != null) {
                    List list = vndVar3.b;
                    if (vndVar3.a != i7 || (list != null && list.size() >= befVar.d)) {
                        lq9Var.removeMessages(17);
                        vnd vndVar4 = this.c;
                        if (vndVar4 != null) {
                            if (vndVar4.a > 0 || f()) {
                                aj4 aj4Var3 = this.d;
                                if (aj4Var3 == null) {
                                    aj4Var3 = new aj4(context, zpVar, wndVar, ub5.c);
                                    this.d = aj4Var3;
                                }
                                aj4Var3.i(vndVar4);
                            }
                            this.c = null;
                        }
                    } else {
                        vnd vndVar5 = this.c;
                        if (vndVar5.b == null) {
                            vndVar5.b = new ArrayList();
                        }
                        vndVar5.b.add(tt7Var);
                    }
                }
                if (this.c == null) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(tt7Var);
                    this.c = new vnd(i7, arrayList2);
                    lq9Var.sendMessageDelayed(lq9Var.obtainMessage(17), j);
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
