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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class q55 implements Handler.Callback {
    public static final Status F = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status G = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object H = new Object();
    public static q55 I;
    public volatile boolean E;
    public int a;
    public boolean b;
    public wsb c;
    public ae4 d;
    public final Context e;
    public final l55 f;
    public final vec h;
    public final AtomicInteger n;
    public final AtomicInteger r;
    public final ConcurrentHashMap s;
    public final qt w;
    public final qt x;
    public final eh9 y;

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
        eh9 eh9Var = new eh9(looper, this);
        this.y = eh9Var;
        this.f = l55Var;
        this.h = new vec(l55Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = nre.d;
        if (bool == null) {
            bool = Boolean.valueOf(j5f.a() && packageManager.hasSystemFeature("android.hardware.type.automotive"));
            nre.d = bool;
        }
        if (bool.booleanValue()) {
            this.E = false;
        }
        eh9Var.sendMessage(eh9Var.obtainMessage(6));
    }

    public static void a() {
        synchronized (H) {
            q55 q55Var = I;
            if (q55Var != null) {
                q55Var.r.incrementAndGet();
                eh9 eh9Var = q55Var.y;
                eh9Var.sendMessageAtFrontOfQueue(eh9Var.obtainMessage(10));
            }
        }
    }

    public static Status d(gp gpVar, bv2 bv2Var) {
        String str = gpVar.b.c;
        String valueOf = String.valueOf(bv2Var);
        StringBuilder sb = new StringBuilder(str.length() + 63 + valueOf.length());
        sb.append("API: ");
        sb.append(str);
        sb.append(" is not available on this device. Connection failed with: ");
        sb.append(valueOf);
        return new Status(17, sb.toString(), bv2Var.c, bv2Var);
    }

    public static q55 e(Context context) {
        q55 q55Var;
        synchronized (H) {
            q55Var = I;
            if (q55Var == null) {
                Looper looper = fnf.a().getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = l55.d;
                q55 q55Var2 = new q55(applicationContext, looper);
                I = q55Var2;
                q55Var = q55Var2;
            }
        }
        return q55Var;
    }

    public final qfd b(k55 k55Var) {
        gp gpVar = k55Var.f;
        ConcurrentHashMap concurrentHashMap = this.s;
        qfd qfdVar = (qfd) concurrentHashMap.get(gpVar);
        if (qfdVar == null) {
            qfdVar = new qfd(this, k55Var);
            concurrentHashMap.put(gpVar, qfdVar);
        }
        if (qfdVar.b.w()) {
            this.x.add(gpVar);
        }
        qfdVar.o();
        return qfdVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(TaskCompletionSource taskCompletionSource, int i, k55 k55Var) {
        wfd wfdVar;
        q55 q55Var;
        long j;
        long j2;
        if (i == 0) {
            return;
        }
        gp gpVar = k55Var.f;
        if (f()) {
            yu9 yu9Var = (yu9) xu9.I().b;
            boolean z = true;
            if (yu9Var != null) {
                if (yu9Var.b) {
                    boolean z2 = yu9Var.c;
                    qfd qfdVar = (qfd) this.s.get(gpVar);
                    if (qfdVar != null) {
                        h55 h55Var = qfdVar.b;
                        if (h55Var instanceof qh0) {
                            h55 h55Var2 = h55Var;
                            if (h55Var2.B != null && !h55Var2.r()) {
                                dv2 a = wfd.a(qfdVar, h55Var2, i);
                                if (a != null) {
                                    qfdVar.n++;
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
            wfdVar = new wfd(q55Var, i, gpVar, j, j2);
            if (wfdVar == null) {
                Task task = taskCompletionSource.getTask();
                eh9 eh9Var = q55Var.y;
                Objects.requireNonNull(eh9Var);
                task.addOnCompleteListener(new ak5(eh9Var, (byte) 2), wfdVar);
                return;
            }
            return;
        }
        wfdVar = null;
        q55Var = this;
        if (wfdVar == null) {
        }
    }

    public final boolean f() {
        if (this.b) {
            return false;
        }
        yu9 yu9Var = (yu9) xu9.I().b;
        if (yu9Var != null && !yu9Var.b) {
            return false;
        }
        int x = this.h.x(203400000);
        return x == -1 || x == 0;
    }

    public final boolean g(bv2 bv2Var, int i) {
        PendingIntent pendingIntent;
        l55 l55Var = this.f;
        l55Var.getClass();
        Context context = this.e;
        if (!cw5.f(context)) {
            boolean b = bv2Var.b();
            int i2 = bv2Var.b;
            if (b) {
                pendingIntent = bv2Var.c;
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
                l55Var.g(context, i2, PendingIntent.getActivity(context, 0, intent, xgd.a | TLObject.FLAG_27));
                Integer num = bv2Var.e;
                jfd jfdVar = new jfd(num == null ? -1 : num.intValue(), bv2Var.b, System.currentTimeMillis(), context.getPackageName(), false);
                ae4 ae4Var = l55Var.c;
                if (ae4Var == null) {
                    ae4Var = new ae4(context, ae4.n, wo.g, j55.c);
                    l55Var.c = ae4Var;
                }
                isb b2 = jsb.b();
                b2.c = new ib4[]{xrd.b};
                b2.b = false;
                b2.a = new dk9((Object) jfdVar, (byte) 21);
                ae4Var.e(2, b2.a());
                return true;
            }
        }
        return false;
    }

    public final void h(bv2 bv2Var, int i) {
        if (g(bv2Var, i)) {
            return;
        }
        eh9 eh9Var = this.y;
        eh9Var.sendMessage(eh9Var.obtainMessage(5, i, 0, bv2Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:161:0x02ef  */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean handleMessage(Message message) {
        qfd qfdVar;
        boolean z;
        ib4[] f;
        zo zoVar = ae4.o;
        int i = message.what;
        xsb xsbVar = xsb.b;
        Context context = this.e;
        eh9 eh9Var = this.y;
        ConcurrentHashMap concurrentHashMap = this.s;
        switch (i) {
            case 1:
                this.a = (int) (true != ((Boolean) message.obj).booleanValue() ? 300000L : 10000L);
                eh9Var.removeMessages(12);
                Iterator it = concurrentHashMap.keySet().iterator();
                while (it.hasNext()) {
                    eh9Var.sendMessageDelayed(eh9Var.obtainMessage(12, (gp) it.next()), this.a);
                }
                return true;
            case 2:
                message.obj.getClass();
                ffc.d();
                return false;
            case 3:
                for (qfd qfdVar2 : concurrentHashMap.values()) {
                    o5f.d(qfdVar2.o.y);
                    qfdVar2.m = null;
                    qfdVar2.o();
                }
                return true;
            case 4:
            case 8:
            case 13:
                bgd bgdVar = (bgd) message.obj;
                k55 k55Var = bgdVar.c;
                tgd tgdVar = bgdVar.a;
                qfd qfdVar3 = (qfd) concurrentHashMap.get(k55Var.f);
                if (qfdVar3 == null) {
                    qfdVar3 = b(k55Var);
                }
                if (!qfdVar3.b.w() || this.r.get() == bgdVar.b) {
                    qfdVar3.m(tgdVar);
                    return true;
                }
                tgdVar.a(F);
                qfdVar3.n();
                return true;
            case 5:
                int i2 = message.arg1;
                bv2 bv2Var = (bv2) message.obj;
                Iterator it2 = concurrentHashMap.values().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        qfdVar = (qfd) it2.next();
                        if (qfdVar.i == i2) {
                        }
                    } else {
                        qfdVar = null;
                    }
                }
                if (qfdVar == null) {
                    StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 65);
                    sb.append("Could not find API instance ");
                    sb.append(i2);
                    sb.append(" while trying to fail enqueued calls.");
                    Log.wtf("GoogleApiManager", sb.toString(), new Exception());
                    return true;
                }
                int i3 = bv2Var.b;
                if (i3 != 13) {
                    qfdVar.g(d(qfdVar.c, bv2Var));
                    return true;
                }
                this.f.getClass();
                int i4 = f65.e;
                String d = bv2.d(i3);
                String str = bv2Var.d;
                StringBuilder sb2 = new StringBuilder(d.length() + 69 + String.valueOf(str).length());
                sb2.append("Error resolution was canceled by the user, original error message: ");
                sb2.append(d);
                sb2.append(": ");
                sb2.append(str);
                qfdVar.g(new Status(17, sb2.toString(), null, null));
                return true;
            case 6:
                if (context.getApplicationContext() instanceof Application) {
                    ye0.b((Application) context.getApplicationContext());
                    ye0 ye0Var = ye0.e;
                    ye0Var.a(new pfd(this));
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
                    qfd qfdVar4 = (qfd) concurrentHashMap.get(message.obj);
                    o5f.d(qfdVar4.o.y);
                    if (qfdVar4.k) {
                        qfdVar4.o();
                        return true;
                    }
                }
                return true;
            case 10:
                qt qtVar = this.x;
                qtVar.getClass();
                lt ltVar = new lt(qtVar);
                while (ltVar.hasNext()) {
                    qfd qfdVar5 = (qfd) concurrentHashMap.remove((gp) ltVar.next());
                    if (qfdVar5 != null) {
                        qfdVar5.n();
                    }
                }
                qtVar.clear();
                return true;
            case 11:
                if (concurrentHashMap.containsKey(message.obj)) {
                    qfd qfdVar6 = (qfd) concurrentHashMap.get(message.obj);
                    q55 q55Var = qfdVar6.o;
                    o5f.d(q55Var.y);
                    boolean z2 = qfdVar6.k;
                    if (z2) {
                        if (z2) {
                            q55 q55Var2 = qfdVar6.o;
                            gp gpVar = qfdVar6.c;
                            q55Var2.y.removeMessages(11, gpVar);
                            q55Var2.y.removeMessages(9, gpVar);
                            qfdVar6.k = false;
                        }
                        qfdVar6.g(q55Var.f.c(q55Var.e, m55.a) == 18 ? new Status(21, "Connection timed out waiting for Google Play services update to complete.", null, null) : new Status(22, "API failed to connect while resuming due to an unknown error.", null, null));
                        qfdVar6.b.d("Timing out connection while resuming.");
                        return true;
                    }
                }
                return true;
            case 12:
                if (concurrentHashMap.containsKey(message.obj)) {
                    qfd qfdVar7 = (qfd) concurrentHashMap.get(message.obj);
                    o5f.d(qfdVar7.o.y);
                    h55 h55Var = qfdVar7.b;
                    if (h55Var.q() && qfdVar7.f.isEmpty()) {
                        vec vecVar = qfdVar7.d;
                        if (((Map) vecVar.b).isEmpty() && ((Map) vecVar.c).isEmpty()) {
                            h55Var.d("Timing out service connection.");
                            return true;
                        }
                        qfdVar7.h();
                    }
                    return true;
                }
                return true;
            case 14:
                message.obj.getClass();
                ffc.d();
                return false;
            case 15:
                rfd rfdVar = (rfd) message.obj;
                if (concurrentHashMap.containsKey(rfdVar.a)) {
                    qfd qfdVar8 = (qfd) concurrentHashMap.get(rfdVar.a);
                    if (qfdVar8.l.contains(rfdVar) && !qfdVar8.k) {
                        if (qfdVar8.b.q()) {
                            qfdVar8.d();
                            return true;
                        }
                        qfdVar8.o();
                        return true;
                    }
                }
                return true;
            case 16:
                rfd rfdVar2 = (rfd) message.obj;
                if (concurrentHashMap.containsKey(rfdVar2.a)) {
                    qfd qfdVar9 = (qfd) concurrentHashMap.get(rfdVar2.a);
                    if (qfdVar9.l.remove(rfdVar2)) {
                        q55 q55Var3 = qfdVar9.o;
                        q55Var3.y.removeMessages(15, rfdVar2);
                        q55Var3.y.removeMessages(16, rfdVar2);
                        ib4 ib4Var = rfdVar2.b;
                        LinkedList<tgd> linkedList = qfdVar9.a;
                        ArrayList arrayList = new ArrayList(linkedList.size());
                        for (tgd tgdVar2 : linkedList) {
                            if ((tgdVar2 instanceof yfd) && (f = ((yfd) tgdVar2).f(qfdVar9)) != null) {
                                int length = f.length;
                                int i5 = 0;
                                while (true) {
                                    if (i5 >= length) {
                                        break;
                                    }
                                    if (!m4f.a(f[i5], ib4Var)) {
                                        i5++;
                                    } else if (i5 >= 0) {
                                        arrayList.add(tgdVar2);
                                    }
                                }
                            }
                        }
                        int size = arrayList.size();
                        for (int i6 = 0; i6 < size; i6++) {
                            tgd tgdVar3 = (tgd) arrayList.get(i6);
                            linkedList.remove(tgdVar3);
                            tgdVar3.b(new uic(ib4Var));
                        }
                    }
                }
                return true;
            case 17:
                wsb wsbVar = this.c;
                if (wsbVar != null) {
                    if (wsbVar.a > 0 || f()) {
                        ae4 ae4Var = this.d;
                        if (ae4Var == null) {
                            ae4Var = new ae4(context, zoVar, xsbVar, j55.c);
                            this.d = ae4Var;
                        }
                        ae4Var.i(wsbVar);
                    }
                    this.c = null;
                    return true;
                }
                return true;
            case 18:
                xfd xfdVar = (xfd) message.obj;
                long j = xfdVar.c;
                em7 em7Var = xfdVar.a;
                int i7 = xfdVar.b;
                if (j == 0) {
                    wsb wsbVar2 = new wsb(i7, Arrays.asList(em7Var));
                    ae4 ae4Var2 = this.d;
                    if (ae4Var2 == null) {
                        ae4Var2 = new ae4(context, zoVar, xsbVar, j55.c);
                        this.d = ae4Var2;
                    }
                    ae4Var2.i(wsbVar2);
                    return true;
                }
                wsb wsbVar3 = this.c;
                if (wsbVar3 != null) {
                    List list = wsbVar3.b;
                    if (wsbVar3.a != i7 || (list != null && list.size() >= xfdVar.d)) {
                        eh9Var.removeMessages(17);
                        wsb wsbVar4 = this.c;
                        if (wsbVar4 != null) {
                            if (wsbVar4.a > 0 || f()) {
                                ae4 ae4Var3 = this.d;
                                if (ae4Var3 == null) {
                                    ae4Var3 = new ae4(context, zoVar, xsbVar, j55.c);
                                    this.d = ae4Var3;
                                }
                                ae4Var3.i(wsbVar4);
                            }
                            this.c = null;
                        }
                    } else {
                        wsb wsbVar5 = this.c;
                        if (wsbVar5.b == null) {
                            wsbVar5.b = new ArrayList();
                        }
                        wsbVar5.b.add(em7Var);
                    }
                }
                if (this.c == null) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(em7Var);
                    this.c = new wsb(i7, arrayList2);
                    eh9Var.sendMessageDelayed(eh9Var.obtainMessage(17), j);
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
