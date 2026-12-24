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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class hc5 implements Handler.Callback {
    public static final Status I = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status J = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object K = new Object();
    public static hc5 L;
    public volatile boolean H;
    public int a;
    public boolean b;
    public q4c c;
    public hj4 d;
    public final Context e;
    public final cc5 f;
    public final s8b h;
    public final AtomicInteger n;
    public final AtomicInteger r;
    public final ConcurrentHashMap s;
    public final tu w;
    public final tu x;
    public final rq9 y;

    public hc5(Context context, Looper looper) {
        cc5 cc5Var = cc5.e;
        this.a = 10000;
        this.b = false;
        this.n = new AtomicInteger(1);
        this.r = new AtomicInteger(0);
        this.s = new ConcurrentHashMap(5, 0.75f, 1);
        this.w = new tu(0);
        this.x = new tu(0);
        this.H = true;
        this.e = context;
        rq9 rq9Var = new rq9(looper, this);
        this.y = rq9Var;
        this.f = cc5Var;
        this.h = new s8b(cc5Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = y6f.d;
        if (bool == null) {
            bool = Boolean.valueOf(vkf.a() && packageManager.hasSystemFeature("android.hardware.type.automotive"));
            y6f.d = bool;
        }
        if (bool.booleanValue()) {
            this.H = false;
        }
        rq9Var.sendMessage(rq9Var.obtainMessage(6));
    }

    public static void a() {
        synchronized (K) {
            hc5 hc5Var = L;
            if (hc5Var != null) {
                hc5Var.r.incrementAndGet();
                rq9 rq9Var = hc5Var.y;
                rq9Var.sendMessageAtFrontOfQueue(rq9Var.obtainMessage(10));
            }
        }
    }

    public static Status d(iq iqVar, vx2 vx2Var) {
        String str = iqVar.b.c;
        String valueOf = String.valueOf(vx2Var);
        StringBuilder sb = new StringBuilder(str.length() + 63 + valueOf.length());
        sb.append("API: ");
        sb.append(str);
        sb.append(" is not available on this device. Connection failed with: ");
        sb.append(valueOf);
        return new Status(17, sb.toString(), vx2Var.c, vx2Var);
    }

    public static hc5 e(Context context) {
        hc5 hc5Var;
        synchronized (K) {
            hc5Var = L;
            if (hc5Var == null) {
                Looper looper = w1g.a().getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = cc5.d;
                hc5 hc5Var2 = new hc5(applicationContext, looper);
                L = hc5Var2;
                hc5Var = hc5Var2;
            }
        }
        return hc5Var;
    }

    public final oud b(bc5 bc5Var) {
        iq iqVar = bc5Var.f;
        ConcurrentHashMap concurrentHashMap = this.s;
        oud oudVar = (oud) concurrentHashMap.get(iqVar);
        if (oudVar == null) {
            oudVar = new oud(this, bc5Var);
            concurrentHashMap.put(iqVar, oudVar);
        }
        if (oudVar.b.w()) {
            this.x.add(iqVar);
        }
        oudVar.o();
        return oudVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(TaskCompletionSource taskCompletionSource, int i, bc5 bc5Var) {
        uud uudVar;
        hc5 hc5Var;
        long j;
        long j2;
        if (i == 0) {
            return;
        }
        iq iqVar = bc5Var.f;
        if (f()) {
            o4a o4aVar = (o4a) n4a.V().b;
            boolean z = true;
            if (o4aVar != null) {
                if (o4aVar.b) {
                    boolean z2 = o4aVar.c;
                    oud oudVar = (oud) this.s.get(iqVar);
                    if (oudVar != null) {
                        yb5 yb5Var = oudVar.b;
                        if (yb5Var instanceof dj0) {
                            yb5 yb5Var2 = yb5Var;
                            if (yb5Var2.B != null && !yb5Var2.r()) {
                                xx2 a = uud.a(oudVar, yb5Var2, i);
                                if (a != null) {
                                    oudVar.n++;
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
            hc5Var = this;
            uudVar = new uud(hc5Var, i, iqVar, j, j2);
            if (uudVar == null) {
                Task task = taskCompletionSource.getTask();
                rq9 rq9Var = hc5Var.y;
                Objects.requireNonNull(rq9Var);
                task.addOnCompleteListener(new yq5(rq9Var, (byte) 2), uudVar);
                return;
            }
            return;
        }
        uudVar = null;
        hc5Var = this;
        if (uudVar == null) {
        }
    }

    public final boolean f() {
        if (this.b) {
            return false;
        }
        o4a o4aVar = (o4a) n4a.V().b;
        if (o4aVar != null && !o4aVar.b) {
            return false;
        }
        int H = this.h.H(203400000);
        return H == -1 || H == 0;
    }

    public final boolean g(vx2 vx2Var, int i) {
        PendingIntent pendingIntent;
        cc5 cc5Var = this.f;
        cc5Var.getClass();
        Context context = this.e;
        if (!f36.f(context)) {
            boolean b = vx2Var.b();
            int i2 = vx2Var.b;
            if (b) {
                pendingIntent = vx2Var.c;
            } else {
                pendingIntent = null;
                Intent a = cc5Var.a(i2, context, null);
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
                cc5Var.g(context, i2, PendingIntent.getActivity(context, 0, intent, vvd.a | TLObject.FLAG_27));
                Integer num = vx2Var.e;
                hud hudVar = new hud(num == null ? -1 : num.intValue(), vx2Var.b, System.currentTimeMillis(), context.getPackageName(), false);
                hj4 hj4Var = cc5Var.c;
                if (hj4Var == null) {
                    hj4Var = new hj4(context, hj4.n, yp.g, ac5.c);
                    cc5Var.c = hj4Var;
                }
                f4c b2 = g4c.b();
                b2.c = new pg4[]{s6e.b};
                b2.b = false;
                b2.a = new r39((Object) hudVar, (byte) 26);
                hj4Var.e(2, b2.a());
                return true;
            }
        }
        return false;
    }

    public final void h(vx2 vx2Var, int i) {
        if (g(vx2Var, i)) {
            return;
        }
        rq9 rq9Var = this.y;
        rq9Var.sendMessage(rq9Var.obtainMessage(5, i, 0, vx2Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:161:0x02ef  */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean handleMessage(Message message) {
        oud oudVar;
        boolean z;
        pg4[] f;
        bq bqVar = hj4.o;
        int i = message.what;
        r4c r4cVar = r4c.b;
        Context context = this.e;
        rq9 rq9Var = this.y;
        ConcurrentHashMap concurrentHashMap = this.s;
        switch (i) {
            case 1:
                this.a = (int) (true != ((Boolean) message.obj).booleanValue() ? 300000L : 10000L);
                rq9Var.removeMessages(12);
                Iterator it = concurrentHashMap.keySet().iterator();
                while (it.hasNext()) {
                    rq9Var.sendMessageDelayed(rq9Var.obtainMessage(12, (iq) it.next()), this.a);
                }
                return true;
            case 2:
                message.obj.getClass();
                w5c.o();
                return false;
            case 3:
                for (oud oudVar2 : concurrentHashMap.values()) {
                    zkf.d(oudVar2.o.y);
                    oudVar2.m = null;
                    oudVar2.o();
                }
                return true;
            case 4:
            case 8:
            case 13:
                zud zudVar = (zud) message.obj;
                bc5 bc5Var = zudVar.c;
                rvd rvdVar = zudVar.a;
                oud oudVar3 = (oud) concurrentHashMap.get(bc5Var.f);
                if (oudVar3 == null) {
                    oudVar3 = b(bc5Var);
                }
                if (!oudVar3.b.w() || this.r.get() == zudVar.b) {
                    oudVar3.m(rvdVar);
                    return true;
                }
                rvdVar.a(I);
                oudVar3.n();
                return true;
            case 5:
                int i2 = message.arg1;
                vx2 vx2Var = (vx2) message.obj;
                Iterator it2 = concurrentHashMap.values().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        oudVar = (oud) it2.next();
                        if (oudVar.i == i2) {
                        }
                    } else {
                        oudVar = null;
                    }
                }
                if (oudVar == null) {
                    StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 65);
                    sb.append("Could not find API instance ");
                    sb.append(i2);
                    sb.append(" while trying to fail enqueued calls.");
                    Log.wtf("GoogleApiManager", sb.toString(), new Exception());
                    return true;
                }
                int i3 = vx2Var.b;
                if (i3 != 13) {
                    oudVar.g(d(oudVar.c, vx2Var));
                    return true;
                }
                this.f.getClass();
                int i4 = xc5.e;
                String e = vx2.e(i3);
                String str = vx2Var.d;
                StringBuilder sb2 = new StringBuilder(e.length() + 69 + String.valueOf(str).length());
                sb2.append("Error resolution was canceled by the user, original error message: ");
                sb2.append(e);
                sb2.append(": ");
                sb2.append(str);
                oudVar.g(new Status(17, sb2.toString(), null, null));
                return true;
            case 6:
                if (context.getApplicationContext() instanceof Application) {
                    kg0.b((Application) context.getApplicationContext());
                    kg0 kg0Var = kg0.e;
                    kg0Var.a(new nud(this));
                    AtomicBoolean atomicBoolean = kg0Var.a;
                    AtomicBoolean atomicBoolean2 = kg0Var.b;
                    if (!atomicBoolean2.get()) {
                        if (hq.H()) {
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
                b((bc5) message.obj);
                return true;
            case 9:
                if (concurrentHashMap.containsKey(message.obj)) {
                    oud oudVar4 = (oud) concurrentHashMap.get(message.obj);
                    zkf.d(oudVar4.o.y);
                    if (oudVar4.k) {
                        oudVar4.o();
                        return true;
                    }
                }
                return true;
            case 10:
                tu tuVar = this.x;
                tuVar.getClass();
                ou ouVar = new ou(tuVar);
                while (ouVar.hasNext()) {
                    oud oudVar5 = (oud) concurrentHashMap.remove((iq) ouVar.next());
                    if (oudVar5 != null) {
                        oudVar5.n();
                    }
                }
                tuVar.clear();
                return true;
            case 11:
                if (concurrentHashMap.containsKey(message.obj)) {
                    oud oudVar6 = (oud) concurrentHashMap.get(message.obj);
                    hc5 hc5Var = oudVar6.o;
                    zkf.d(hc5Var.y);
                    boolean z2 = oudVar6.k;
                    if (z2) {
                        if (z2) {
                            hc5 hc5Var2 = oudVar6.o;
                            iq iqVar = oudVar6.c;
                            hc5Var2.y.removeMessages(11, iqVar);
                            hc5Var2.y.removeMessages(9, iqVar);
                            oudVar6.k = false;
                        }
                        oudVar6.g(hc5Var.f.c(hc5Var.e, dc5.a) == 18 ? new Status(21, "Connection timed out waiting for Google Play services update to complete.", null, null) : new Status(22, "API failed to connect while resuming due to an unknown error.", null, null));
                        oudVar6.b.d("Timing out connection while resuming.");
                        return true;
                    }
                }
                return true;
            case 12:
                if (concurrentHashMap.containsKey(message.obj)) {
                    oud oudVar7 = (oud) concurrentHashMap.get(message.obj);
                    zkf.d(oudVar7.o.y);
                    yb5 yb5Var = oudVar7.b;
                    if (yb5Var.q() && oudVar7.f.isEmpty()) {
                        s8b s8bVar = oudVar7.d;
                        if (((Map) s8bVar.b).isEmpty() && ((Map) s8bVar.c).isEmpty()) {
                            yb5Var.d("Timing out service connection.");
                            return true;
                        }
                        oudVar7.h();
                    }
                    return true;
                }
                return true;
            case 14:
                message.obj.getClass();
                w5c.o();
                return false;
            case 15:
                pud pudVar = (pud) message.obj;
                if (concurrentHashMap.containsKey(pudVar.a)) {
                    oud oudVar8 = (oud) concurrentHashMap.get(pudVar.a);
                    if (oudVar8.l.contains(pudVar) && !oudVar8.k) {
                        if (oudVar8.b.q()) {
                            oudVar8.d();
                            return true;
                        }
                        oudVar8.o();
                        return true;
                    }
                }
                return true;
            case 16:
                pud pudVar2 = (pud) message.obj;
                if (concurrentHashMap.containsKey(pudVar2.a)) {
                    oud oudVar9 = (oud) concurrentHashMap.get(pudVar2.a);
                    if (oudVar9.l.remove(pudVar2)) {
                        hc5 hc5Var3 = oudVar9.o;
                        hc5Var3.y.removeMessages(15, pudVar2);
                        hc5Var3.y.removeMessages(16, pudVar2);
                        pg4 pg4Var = pudVar2.b;
                        LinkedList<rvd> linkedList = oudVar9.a;
                        ArrayList arrayList = new ArrayList(linkedList.size());
                        for (rvd rvdVar2 : linkedList) {
                            if ((rvdVar2 instanceof wud) && (f = ((wud) rvdVar2).f(oudVar9)) != null) {
                                int length = f.length;
                                int i5 = 0;
                                while (true) {
                                    if (i5 >= length) {
                                        break;
                                    }
                                    if (!tjf.a(f[i5], pg4Var)) {
                                        i5++;
                                    } else if (i5 >= 0) {
                                        arrayList.add(rvdVar2);
                                    }
                                }
                            }
                        }
                        int size = arrayList.size();
                        for (int i6 = 0; i6 < size; i6++) {
                            rvd rvdVar3 = (rvd) arrayList.get(i6);
                            linkedList.remove(rvdVar3);
                            rvdVar3.b(new ovc(pg4Var));
                        }
                    }
                }
                return true;
            case 17:
                q4c q4cVar = this.c;
                if (q4cVar != null) {
                    if (q4cVar.a > 0 || f()) {
                        hj4 hj4Var = this.d;
                        if (hj4Var == null) {
                            hj4Var = new hj4(context, bqVar, r4cVar, ac5.c);
                            this.d = hj4Var;
                        }
                        hj4Var.i(q4cVar);
                    }
                    this.c = null;
                    return true;
                }
                return true;
            case 18:
                vud vudVar = (vud) message.obj;
                long j = vudVar.c;
                xt7 xt7Var = vudVar.a;
                int i7 = vudVar.b;
                if (j == 0) {
                    q4c q4cVar2 = new q4c(i7, Arrays.asList(xt7Var));
                    hj4 hj4Var2 = this.d;
                    if (hj4Var2 == null) {
                        hj4Var2 = new hj4(context, bqVar, r4cVar, ac5.c);
                        this.d = hj4Var2;
                    }
                    hj4Var2.i(q4cVar2);
                    return true;
                }
                q4c q4cVar3 = this.c;
                if (q4cVar3 != null) {
                    List list = q4cVar3.b;
                    if (q4cVar3.a != i7 || (list != null && list.size() >= vudVar.d)) {
                        rq9Var.removeMessages(17);
                        q4c q4cVar4 = this.c;
                        if (q4cVar4 != null) {
                            if (q4cVar4.a > 0 || f()) {
                                hj4 hj4Var3 = this.d;
                                if (hj4Var3 == null) {
                                    hj4Var3 = new hj4(context, bqVar, r4cVar, ac5.c);
                                    this.d = hj4Var3;
                                }
                                hj4Var3.i(q4cVar4);
                            }
                            this.c = null;
                        }
                    } else {
                        q4c q4cVar5 = this.c;
                        if (q4cVar5.b == null) {
                            q4cVar5.b = new ArrayList();
                        }
                        q4cVar5.b.add(xt7Var);
                    }
                }
                if (this.c == null) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(xt7Var);
                    this.c = new q4c(i7, arrayList2);
                    rq9Var.sendMessageDelayed(rq9Var.obtainMessage(17), j);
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
