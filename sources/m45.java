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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class m45 implements Handler.Callback {
    public static final Status F = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status G = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object H = new Object();
    public static m45 I;
    public volatile boolean E;
    public int a;
    public boolean b;
    public asb c;
    public wd4 d;
    public final Context e;
    public final h45 f;
    public final bec h;
    public final AtomicInteger n;
    public final AtomicInteger r;
    public final ConcurrentHashMap s;
    public final kt w;
    public final kt x;
    public final ag9 y;

    public m45(Context context, Looper looper) {
        h45 h45Var = h45.e;
        this.a = 10000;
        this.b = false;
        this.n = new AtomicInteger(1);
        this.r = new AtomicInteger(0);
        this.s = new ConcurrentHashMap(5, 0.75f, 1);
        this.w = new kt(0);
        this.x = new kt(0);
        this.E = true;
        this.e = context;
        ag9 ag9Var = new ag9(looper, this);
        this.y = ag9Var;
        this.f = h45Var;
        this.h = new bec(h45Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = uqe.d;
        if (bool == null) {
            bool = Boolean.valueOf(m4f.a() && packageManager.hasSystemFeature("android.hardware.type.automotive"));
            uqe.d = bool;
        }
        if (bool.booleanValue()) {
            this.E = false;
        }
        ag9Var.sendMessage(ag9Var.obtainMessage(6));
    }

    public static void a() {
        synchronized (H) {
            m45 m45Var = I;
            if (m45Var != null) {
                m45Var.r.incrementAndGet();
                ag9 ag9Var = m45Var.y;
                ag9Var.sendMessageAtFrontOfQueue(ag9Var.obtainMessage(10));
            }
        }
    }

    public static Status d(zo zoVar, wu2 wu2Var) {
        String str = zoVar.b.c;
        String valueOf = String.valueOf(wu2Var);
        StringBuilder sb = new StringBuilder(str.length() + 63 + valueOf.length());
        sb.append("API: ");
        sb.append(str);
        sb.append(" is not available on this device. Connection failed with: ");
        sb.append(valueOf);
        return new Status(17, sb.toString(), wu2Var.c, wu2Var);
    }

    public static m45 e(Context context) {
        m45 m45Var;
        synchronized (H) {
            m45Var = I;
            if (m45Var == null) {
                Looper looper = mmf.a().getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = h45.d;
                m45 m45Var2 = new m45(applicationContext, looper);
                I = m45Var2;
                m45Var = m45Var2;
            }
        }
        return m45Var;
    }

    public final xed b(g45 g45Var) {
        zo zoVar = g45Var.f;
        ConcurrentHashMap concurrentHashMap = this.s;
        xed xedVar = (xed) concurrentHashMap.get(zoVar);
        if (xedVar == null) {
            xedVar = new xed(this, g45Var);
            concurrentHashMap.put(zoVar, xedVar);
        }
        if (xedVar.b.w()) {
            this.x.add(zoVar);
        }
        xedVar.o();
        return xedVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(TaskCompletionSource taskCompletionSource, int i, g45 g45Var) {
        dfd dfdVar;
        m45 m45Var;
        long j;
        long j2;
        if (i == 0) {
            return;
        }
        zo zoVar = g45Var.f;
        if (f()) {
            cu9 cu9Var = (cu9) bu9.m().b;
            boolean z = true;
            if (cu9Var != null) {
                if (cu9Var.b) {
                    boolean z2 = cu9Var.c;
                    xed xedVar = (xed) this.s.get(zoVar);
                    if (xedVar != null) {
                        c45 c45Var = xedVar.b;
                        if (c45Var instanceof kh0) {
                            c45 c45Var2 = c45Var;
                            if (c45Var2.B != null && !c45Var2.r()) {
                                yu2 a = dfd.a(xedVar, c45Var2, i);
                                if (a != null) {
                                    xedVar.n++;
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
            m45Var = this;
            dfdVar = new dfd(m45Var, i, zoVar, j, j2);
            if (dfdVar == null) {
                Task task = taskCompletionSource.getTask();
                ag9 ag9Var = m45Var.y;
                Objects.requireNonNull(ag9Var);
                task.addOnCompleteListener(new wi5(ag9Var, (byte) 2), dfdVar);
                return;
            }
            return;
        }
        dfdVar = null;
        m45Var = this;
        if (dfdVar == null) {
        }
    }

    public final boolean f() {
        if (this.b) {
            return false;
        }
        cu9 cu9Var = (cu9) bu9.m().b;
        if (cu9Var != null && !cu9Var.b) {
            return false;
        }
        int x = this.h.x(203400000);
        return x == -1 || x == 0;
    }

    public final boolean g(wu2 wu2Var, int i) {
        PendingIntent pendingIntent;
        h45 h45Var = this.f;
        h45Var.getClass();
        Context context = this.e;
        if (!yu5.f(context)) {
            boolean b = wu2Var.b();
            int i2 = wu2Var.b;
            if (b) {
                pendingIntent = wu2Var.c;
            } else {
                pendingIntent = null;
                Intent a = h45Var.a(i2, context, null);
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
                h45Var.g(context, i2, PendingIntent.getActivity(context, 0, intent, egd.a | TLObject.FLAG_27));
                Integer num = wu2Var.e;
                qed qedVar = new qed(num == null ? -1 : num.intValue(), wu2Var.b, System.currentTimeMillis(), context.getPackageName(), false);
                wd4 wd4Var = h45Var.c;
                if (wd4Var == null) {
                    wd4Var = new wd4(context, wd4.n, po.g, f45.c);
                    h45Var.c = wd4Var;
                }
                nrb b2 = orb.b();
                b2.c = new eb4[]{frd.b};
                b2.b = false;
                b2.a = new sg9((Object) qedVar, (byte) 21);
                wd4Var.e(2, b2.a());
                return true;
            }
        }
        return false;
    }

    public final void h(wu2 wu2Var, int i) {
        if (g(wu2Var, i)) {
            return;
        }
        ag9 ag9Var = this.y;
        ag9Var.sendMessage(ag9Var.obtainMessage(5, i, 0, wu2Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:161:0x02ef  */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean handleMessage(Message message) {
        xed xedVar;
        boolean z;
        eb4[] f;
        so soVar = wd4.o;
        int i = message.what;
        bsb bsbVar = bsb.b;
        Context context = this.e;
        ag9 ag9Var = this.y;
        ConcurrentHashMap concurrentHashMap = this.s;
        switch (i) {
            case 1:
                this.a = (int) (true != ((Boolean) message.obj).booleanValue() ? 300000L : 10000L);
                ag9Var.removeMessages(12);
                Iterator it = concurrentHashMap.keySet().iterator();
                while (it.hasNext()) {
                    ag9Var.sendMessageDelayed(ag9Var.obtainMessage(12, (zo) it.next()), this.a);
                }
                return true;
            case 2:
                message.obj.getClass();
                lec.d();
                return false;
            case 3:
                for (xed xedVar2 : concurrentHashMap.values()) {
                    r4f.d(xedVar2.o.y);
                    xedVar2.m = null;
                    xedVar2.o();
                }
                return true;
            case 4:
            case 8:
            case 13:
                ifd ifdVar = (ifd) message.obj;
                g45 g45Var = ifdVar.c;
                agd agdVar = ifdVar.a;
                xed xedVar3 = (xed) concurrentHashMap.get(g45Var.f);
                if (xedVar3 == null) {
                    xedVar3 = b(g45Var);
                }
                if (!xedVar3.b.w() || this.r.get() == ifdVar.b) {
                    xedVar3.m(agdVar);
                    return true;
                }
                agdVar.a(F);
                xedVar3.n();
                return true;
            case 5:
                int i2 = message.arg1;
                wu2 wu2Var = (wu2) message.obj;
                Iterator it2 = concurrentHashMap.values().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        xedVar = (xed) it2.next();
                        if (xedVar.i == i2) {
                        }
                    } else {
                        xedVar = null;
                    }
                }
                if (xedVar == null) {
                    StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 65);
                    sb.append("Could not find API instance ");
                    sb.append(i2);
                    sb.append(" while trying to fail enqueued calls.");
                    Log.wtf("GoogleApiManager", sb.toString(), new Exception());
                    return true;
                }
                int i3 = wu2Var.b;
                if (i3 != 13) {
                    xedVar.g(d(xedVar.c, wu2Var));
                    return true;
                }
                this.f.getClass();
                int i4 = b55.e;
                String d = wu2.d(i3);
                String str = wu2Var.d;
                StringBuilder sb2 = new StringBuilder(d.length() + 69 + String.valueOf(str).length());
                sb2.append("Error resolution was canceled by the user, original error message: ");
                sb2.append(d);
                sb2.append(": ");
                sb2.append(str);
                xedVar.g(new Status(17, sb2.toString(), null, null));
                return true;
            case 6:
                if (context.getApplicationContext() instanceof Application) {
                    te0.b((Application) context.getApplicationContext());
                    te0 te0Var = te0.e;
                    te0Var.a(new wed(this));
                    AtomicBoolean atomicBoolean = te0Var.a;
                    AtomicBoolean atomicBoolean2 = te0Var.b;
                    if (!atomicBoolean2.get()) {
                        if (yo.H()) {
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
                b((g45) message.obj);
                return true;
            case 9:
                if (concurrentHashMap.containsKey(message.obj)) {
                    xed xedVar4 = (xed) concurrentHashMap.get(message.obj);
                    r4f.d(xedVar4.o.y);
                    if (xedVar4.k) {
                        xedVar4.o();
                        return true;
                    }
                }
                return true;
            case 10:
                kt ktVar = this.x;
                ktVar.getClass();
                et etVar = new et(ktVar);
                while (etVar.hasNext()) {
                    xed xedVar5 = (xed) concurrentHashMap.remove((zo) etVar.next());
                    if (xedVar5 != null) {
                        xedVar5.n();
                    }
                }
                ktVar.clear();
                return true;
            case 11:
                if (concurrentHashMap.containsKey(message.obj)) {
                    xed xedVar6 = (xed) concurrentHashMap.get(message.obj);
                    m45 m45Var = xedVar6.o;
                    r4f.d(m45Var.y);
                    boolean z2 = xedVar6.k;
                    if (z2) {
                        if (z2) {
                            m45 m45Var2 = xedVar6.o;
                            zo zoVar = xedVar6.c;
                            m45Var2.y.removeMessages(11, zoVar);
                            m45Var2.y.removeMessages(9, zoVar);
                            xedVar6.k = false;
                        }
                        xedVar6.g(m45Var.f.c(m45Var.e, i45.a) == 18 ? new Status(21, "Connection timed out waiting for Google Play services update to complete.", null, null) : new Status(22, "API failed to connect while resuming due to an unknown error.", null, null));
                        xedVar6.b.d("Timing out connection while resuming.");
                        return true;
                    }
                }
                return true;
            case 12:
                if (concurrentHashMap.containsKey(message.obj)) {
                    xed xedVar7 = (xed) concurrentHashMap.get(message.obj);
                    r4f.d(xedVar7.o.y);
                    c45 c45Var = xedVar7.b;
                    if (c45Var.q() && xedVar7.f.isEmpty()) {
                        bec becVar = xedVar7.d;
                        if (((Map) becVar.b).isEmpty() && ((Map) becVar.c).isEmpty()) {
                            c45Var.d("Timing out service connection.");
                            return true;
                        }
                        xedVar7.h();
                    }
                    return true;
                }
                return true;
            case 14:
                message.obj.getClass();
                lec.d();
                return false;
            case 15:
                yed yedVar = (yed) message.obj;
                if (concurrentHashMap.containsKey(yedVar.a)) {
                    xed xedVar8 = (xed) concurrentHashMap.get(yedVar.a);
                    if (xedVar8.l.contains(yedVar) && !xedVar8.k) {
                        if (xedVar8.b.q()) {
                            xedVar8.d();
                            return true;
                        }
                        xedVar8.o();
                        return true;
                    }
                }
                return true;
            case 16:
                yed yedVar2 = (yed) message.obj;
                if (concurrentHashMap.containsKey(yedVar2.a)) {
                    xed xedVar9 = (xed) concurrentHashMap.get(yedVar2.a);
                    if (xedVar9.l.remove(yedVar2)) {
                        m45 m45Var3 = xedVar9.o;
                        m45Var3.y.removeMessages(15, yedVar2);
                        m45Var3.y.removeMessages(16, yedVar2);
                        eb4 eb4Var = yedVar2.b;
                        LinkedList<agd> linkedList = xedVar9.a;
                        ArrayList arrayList = new ArrayList(linkedList.size());
                        for (agd agdVar2 : linkedList) {
                            if ((agdVar2 instanceof ffd) && (f = ((ffd) agdVar2).f(xedVar9)) != null) {
                                int length = f.length;
                                int i5 = 0;
                                while (true) {
                                    if (i5 >= length) {
                                        break;
                                    }
                                    if (!o3f.a(f[i5], eb4Var)) {
                                        i5++;
                                    } else if (i5 >= 0) {
                                        arrayList.add(agdVar2);
                                    }
                                }
                            }
                        }
                        int size = arrayList.size();
                        for (int i6 = 0; i6 < size; i6++) {
                            agd agdVar3 = (agd) arrayList.get(i6);
                            linkedList.remove(agdVar3);
                            agdVar3.b(new aic(eb4Var));
                        }
                    }
                }
                return true;
            case 17:
                asb asbVar = this.c;
                if (asbVar != null) {
                    if (asbVar.a > 0 || f()) {
                        wd4 wd4Var = this.d;
                        if (wd4Var == null) {
                            wd4Var = new wd4(context, soVar, bsbVar, f45.c);
                            this.d = wd4Var;
                        }
                        wd4Var.i(asbVar);
                    }
                    this.c = null;
                    return true;
                }
                return true;
            case 18:
                efd efdVar = (efd) message.obj;
                long j = efdVar.c;
                yk7 yk7Var = efdVar.a;
                int i7 = efdVar.b;
                if (j == 0) {
                    asb asbVar2 = new asb(i7, Arrays.asList(yk7Var));
                    wd4 wd4Var2 = this.d;
                    if (wd4Var2 == null) {
                        wd4Var2 = new wd4(context, soVar, bsbVar, f45.c);
                        this.d = wd4Var2;
                    }
                    wd4Var2.i(asbVar2);
                    return true;
                }
                asb asbVar3 = this.c;
                if (asbVar3 != null) {
                    List list = asbVar3.b;
                    if (asbVar3.a != i7 || (list != null && list.size() >= efdVar.d)) {
                        ag9Var.removeMessages(17);
                        asb asbVar4 = this.c;
                        if (asbVar4 != null) {
                            if (asbVar4.a > 0 || f()) {
                                wd4 wd4Var3 = this.d;
                                if (wd4Var3 == null) {
                                    wd4Var3 = new wd4(context, soVar, bsbVar, f45.c);
                                    this.d = wd4Var3;
                                }
                                wd4Var3.i(asbVar4);
                            }
                            this.c = null;
                        }
                    } else {
                        asb asbVar5 = this.c;
                        if (asbVar5.b == null) {
                            asbVar5.b = new ArrayList();
                        }
                        asbVar5.b.add(yk7Var);
                    }
                }
                if (this.c == null) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(yk7Var);
                    this.c = new asb(i7, arrayList2);
                    ag9Var.sendMessageDelayed(ag9Var.obtainMessage(17), j);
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
