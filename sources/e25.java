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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class e25 implements Handler.Callback {
    public static final Status F = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status G = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object H = new Object();
    public static e25 I;
    public volatile boolean E;
    public int a;
    public boolean b;
    public fob c;
    public sb4 d;
    public final Context e;
    public final z15 f;
    public final ylc h;
    public final AtomicInteger n;
    public final AtomicInteger r;
    public final ConcurrentHashMap s;
    public final rs w;
    public final rs x;
    public final qc9 y;

    public e25(Context context, Looper looper) {
        z15 z15Var = z15.e;
        this.a = 10000;
        this.b = false;
        this.n = new AtomicInteger(1);
        this.r = new AtomicInteger(0);
        this.s = new ConcurrentHashMap(5, 0.75f, 1);
        this.w = new rs(0);
        this.x = new rs(0);
        this.E = true;
        this.e = context;
        qc9 qc9Var = new qc9(looper, this);
        this.y = qc9Var;
        this.f = z15Var;
        this.h = new ylc(z15Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = xme.d;
        if (bool == null) {
            bool = Boolean.valueOf(m0f.a() && packageManager.hasSystemFeature("android.hardware.type.automotive"));
            xme.d = bool;
        }
        if (bool.booleanValue()) {
            this.E = false;
        }
        qc9Var.sendMessage(qc9Var.obtainMessage(6));
    }

    public static void a() {
        synchronized (H) {
            e25 e25Var = I;
            if (e25Var != null) {
                e25Var.r.incrementAndGet();
                qc9 qc9Var = e25Var.y;
                qc9Var.sendMessageAtFrontOfQueue(qc9Var.obtainMessage(10));
            }
        }
    }

    public static Status d(ho hoVar, gt2 gt2Var) {
        String str = hoVar.b.c;
        String valueOf = String.valueOf(gt2Var);
        StringBuilder sb = new StringBuilder(str.length() + 63 + valueOf.length());
        sb.append("API: ");
        sb.append(str);
        sb.append(" is not available on this device. Connection failed with: ");
        sb.append(valueOf);
        return new Status(17, sb.toString(), gt2Var.c, gt2Var);
    }

    public static e25 e(Context context) {
        e25 e25Var;
        synchronized (H) {
            e25Var = I;
            if (e25Var == null) {
                Looper looper = pif.a().getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = z15.d;
                e25 e25Var2 = new e25(applicationContext, looper);
                I = e25Var2;
                e25Var = e25Var2;
            }
        }
        return e25Var;
    }

    public final abd b(y15 y15Var) {
        ho hoVar = y15Var.f;
        ConcurrentHashMap concurrentHashMap = this.s;
        abd abdVar = (abd) concurrentHashMap.get(hoVar);
        if (abdVar == null) {
            abdVar = new abd(this, y15Var);
            concurrentHashMap.put(hoVar, abdVar);
        }
        if (abdVar.b.w()) {
            this.x.add(hoVar);
        }
        abdVar.o();
        return abdVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(TaskCompletionSource taskCompletionSource, int i, y15 y15Var) {
        gbd gbdVar;
        e25 e25Var;
        long j;
        long j2;
        if (i == 0) {
            return;
        }
        ho hoVar = y15Var.f;
        if (f()) {
            sq9 sq9Var = (sq9) rq9.E0().b;
            boolean z = true;
            if (sq9Var != null) {
                if (sq9Var.b) {
                    boolean z2 = sq9Var.c;
                    abd abdVar = (abd) this.s.get(hoVar);
                    if (abdVar != null) {
                        v15 v15Var = abdVar.b;
                        if (v15Var instanceof hg0) {
                            v15 v15Var2 = v15Var;
                            if (v15Var2.B != null && !v15Var2.r()) {
                                it2 a = gbd.a(abdVar, v15Var2, i);
                                if (a != null) {
                                    abdVar.n++;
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
            e25Var = this;
            gbdVar = new gbd(e25Var, i, hoVar, j, j2);
            if (gbdVar == null) {
                Task task = taskCompletionSource.getTask();
                qc9 qc9Var = e25Var.y;
                Objects.requireNonNull(qc9Var);
                task.addOnCompleteListener(new pg5(qc9Var, (byte) 2), gbdVar);
                return;
            }
            return;
        }
        gbdVar = null;
        e25Var = this;
        if (gbdVar == null) {
        }
    }

    public final boolean f() {
        if (this.b) {
            return false;
        }
        sq9 sq9Var = (sq9) rq9.E0().b;
        if (sq9Var != null && !sq9Var.b) {
            return false;
        }
        int g = this.h.g(203400000);
        return g == -1 || g == 0;
    }

    public final boolean g(gt2 gt2Var, int i) {
        PendingIntent pendingIntent;
        z15 z15Var = this.f;
        z15Var.getClass();
        Context context = this.e;
        if (!ss5.f(context)) {
            boolean b = gt2Var.b();
            int i2 = gt2Var.b;
            if (b) {
                pendingIntent = gt2Var.c;
            } else {
                pendingIntent = null;
                Intent a = z15Var.a(i2, context, null);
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
                z15Var.g(context, i2, PendingIntent.getActivity(context, 0, intent, hcd.a | TLObject.FLAG_27));
                Integer num = gt2Var.e;
                tad tadVar = new tad(num == null ? -1 : num.intValue(), gt2Var.b, System.currentTimeMillis(), context.getPackageName(), false);
                sb4 sb4Var = z15Var.c;
                if (sb4Var == null) {
                    sb4Var = new sb4(context, sb4.n, wn.g, x15.c);
                    z15Var.c = sb4Var;
                }
                tnb b2 = unb.b();
                b2.c = new l94[]{gnd.b};
                b2.b = false;
                b2.a = new du8((Object) tadVar, (byte) 26);
                sb4Var.e(2, b2.a());
                return true;
            }
        }
        return false;
    }

    public final void h(gt2 gt2Var, int i) {
        if (g(gt2Var, i)) {
            return;
        }
        qc9 qc9Var = this.y;
        qc9Var.sendMessage(qc9Var.obtainMessage(5, i, 0, gt2Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:161:0x02ef  */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean handleMessage(Message message) {
        abd abdVar;
        boolean z;
        l94[] f;
        zn znVar = sb4.o;
        int i = message.what;
        gob gobVar = gob.b;
        Context context = this.e;
        qc9 qc9Var = this.y;
        ConcurrentHashMap concurrentHashMap = this.s;
        switch (i) {
            case 1:
                this.a = (int) (true != ((Boolean) message.obj).booleanValue() ? 300000L : 10000L);
                qc9Var.removeMessages(12);
                Iterator it = concurrentHashMap.keySet().iterator();
                while (it.hasNext()) {
                    qc9Var.sendMessageDelayed(qc9Var.obtainMessage(12, (ho) it.next()), this.a);
                }
                return true;
            case 2:
                message.obj.getClass();
                fhc.d();
                return false;
            case 3:
                for (abd abdVar2 : concurrentHashMap.values()) {
                    r0f.d(abdVar2.o.y);
                    abdVar2.m = null;
                    abdVar2.o();
                }
                return true;
            case 4:
            case 8:
            case 13:
                lbd lbdVar = (lbd) message.obj;
                y15 y15Var = lbdVar.c;
                dcd dcdVar = lbdVar.a;
                abd abdVar3 = (abd) concurrentHashMap.get(y15Var.f);
                if (abdVar3 == null) {
                    abdVar3 = b(y15Var);
                }
                if (!abdVar3.b.w() || this.r.get() == lbdVar.b) {
                    abdVar3.m(dcdVar);
                    return true;
                }
                dcdVar.a(F);
                abdVar3.n();
                return true;
            case 5:
                int i2 = message.arg1;
                gt2 gt2Var = (gt2) message.obj;
                Iterator it2 = concurrentHashMap.values().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        abdVar = (abd) it2.next();
                        if (abdVar.i == i2) {
                        }
                    } else {
                        abdVar = null;
                    }
                }
                if (abdVar == null) {
                    StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 65);
                    sb.append("Could not find API instance ");
                    sb.append(i2);
                    sb.append(" while trying to fail enqueued calls.");
                    Log.wtf("GoogleApiManager", sb.toString(), new Exception());
                    return true;
                }
                int i3 = gt2Var.b;
                if (i3 != 13) {
                    abdVar.g(d(abdVar.c, gt2Var));
                    return true;
                }
                this.f.getClass();
                int i4 = u25.e;
                String d = gt2.d(i3);
                String str = gt2Var.d;
                StringBuilder sb2 = new StringBuilder(d.length() + 69 + String.valueOf(str).length());
                sb2.append("Error resolution was canceled by the user, original error message: ");
                sb2.append(d);
                sb2.append(": ");
                sb2.append(str);
                abdVar.g(new Status(17, sb2.toString(), null, null));
                return true;
            case 6:
                if (context.getApplicationContext() instanceof Application) {
                    qd0.b((Application) context.getApplicationContext());
                    qd0 qd0Var = qd0.e;
                    qd0Var.a(new zad(this));
                    AtomicBoolean atomicBoolean = qd0Var.a;
                    AtomicBoolean atomicBoolean2 = qd0Var.b;
                    if (!atomicBoolean2.get()) {
                        if (go.H()) {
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
                b((y15) message.obj);
                return true;
            case 9:
                if (concurrentHashMap.containsKey(message.obj)) {
                    abd abdVar4 = (abd) concurrentHashMap.get(message.obj);
                    r0f.d(abdVar4.o.y);
                    if (abdVar4.k) {
                        abdVar4.o();
                        return true;
                    }
                }
                return true;
            case 10:
                rs rsVar = this.x;
                rsVar.getClass();
                ms msVar = new ms(rsVar);
                while (msVar.hasNext()) {
                    abd abdVar5 = (abd) concurrentHashMap.remove((ho) msVar.next());
                    if (abdVar5 != null) {
                        abdVar5.n();
                    }
                }
                rsVar.clear();
                return true;
            case 11:
                if (concurrentHashMap.containsKey(message.obj)) {
                    abd abdVar6 = (abd) concurrentHashMap.get(message.obj);
                    e25 e25Var = abdVar6.o;
                    r0f.d(e25Var.y);
                    boolean z2 = abdVar6.k;
                    if (z2) {
                        if (z2) {
                            e25 e25Var2 = abdVar6.o;
                            ho hoVar = abdVar6.c;
                            e25Var2.y.removeMessages(11, hoVar);
                            e25Var2.y.removeMessages(9, hoVar);
                            abdVar6.k = false;
                        }
                        abdVar6.g(e25Var.f.c(e25Var.e, a25.a) == 18 ? new Status(21, "Connection timed out waiting for Google Play services update to complete.", null, null) : new Status(22, "API failed to connect while resuming due to an unknown error.", null, null));
                        abdVar6.b.d("Timing out connection while resuming.");
                        return true;
                    }
                }
                return true;
            case 12:
                if (concurrentHashMap.containsKey(message.obj)) {
                    abd abdVar7 = (abd) concurrentHashMap.get(message.obj);
                    r0f.d(abdVar7.o.y);
                    v15 v15Var = abdVar7.b;
                    if (v15Var.q() && abdVar7.f.isEmpty()) {
                        ylc ylcVar = abdVar7.d;
                        if (((Map) ylcVar.b).isEmpty() && ((Map) ylcVar.c).isEmpty()) {
                            v15Var.d("Timing out service connection.");
                            return true;
                        }
                        abdVar7.h();
                    }
                    return true;
                }
                return true;
            case 14:
                message.obj.getClass();
                fhc.d();
                return false;
            case 15:
                bbd bbdVar = (bbd) message.obj;
                if (concurrentHashMap.containsKey(bbdVar.a)) {
                    abd abdVar8 = (abd) concurrentHashMap.get(bbdVar.a);
                    if (abdVar8.l.contains(bbdVar) && !abdVar8.k) {
                        if (abdVar8.b.q()) {
                            abdVar8.d();
                            return true;
                        }
                        abdVar8.o();
                        return true;
                    }
                }
                return true;
            case 16:
                bbd bbdVar2 = (bbd) message.obj;
                if (concurrentHashMap.containsKey(bbdVar2.a)) {
                    abd abdVar9 = (abd) concurrentHashMap.get(bbdVar2.a);
                    if (abdVar9.l.remove(bbdVar2)) {
                        e25 e25Var3 = abdVar9.o;
                        e25Var3.y.removeMessages(15, bbdVar2);
                        e25Var3.y.removeMessages(16, bbdVar2);
                        l94 l94Var = bbdVar2.b;
                        LinkedList<dcd> linkedList = abdVar9.a;
                        ArrayList arrayList = new ArrayList(linkedList.size());
                        for (dcd dcdVar2 : linkedList) {
                            if ((dcdVar2 instanceof ibd) && (f = ((ibd) dcdVar2).f(abdVar9)) != null) {
                                int length = f.length;
                                int i5 = 0;
                                while (true) {
                                    if (i5 >= length) {
                                        break;
                                    }
                                    if (!nze.a(f[i5], l94Var)) {
                                        i5++;
                                    } else if (i5 >= 0) {
                                        arrayList.add(dcdVar2);
                                    }
                                }
                            }
                        }
                        int size = arrayList.size();
                        for (int i6 = 0; i6 < size; i6++) {
                            dcd dcdVar3 = (dcd) arrayList.get(i6);
                            linkedList.remove(dcdVar3);
                            dcdVar3.b(new cec(l94Var));
                        }
                    }
                }
                return true;
            case 17:
                fob fobVar = this.c;
                if (fobVar != null) {
                    if (fobVar.a > 0 || f()) {
                        sb4 sb4Var = this.d;
                        if (sb4Var == null) {
                            sb4Var = new sb4(context, znVar, gobVar, x15.c);
                            this.d = sb4Var;
                        }
                        sb4Var.i(fobVar);
                    }
                    this.c = null;
                    return true;
                }
                return true;
            case 18:
                hbd hbdVar = (hbd) message.obj;
                long j = hbdVar.c;
                mi7 mi7Var = hbdVar.a;
                int i7 = hbdVar.b;
                if (j == 0) {
                    fob fobVar2 = new fob(i7, Arrays.asList(mi7Var));
                    sb4 sb4Var2 = this.d;
                    if (sb4Var2 == null) {
                        sb4Var2 = new sb4(context, znVar, gobVar, x15.c);
                        this.d = sb4Var2;
                    }
                    sb4Var2.i(fobVar2);
                    return true;
                }
                fob fobVar3 = this.c;
                if (fobVar3 != null) {
                    List list = fobVar3.b;
                    if (fobVar3.a != i7 || (list != null && list.size() >= hbdVar.d)) {
                        qc9Var.removeMessages(17);
                        fob fobVar4 = this.c;
                        if (fobVar4 != null) {
                            if (fobVar4.a > 0 || f()) {
                                sb4 sb4Var3 = this.d;
                                if (sb4Var3 == null) {
                                    sb4Var3 = new sb4(context, znVar, gobVar, x15.c);
                                    this.d = sb4Var3;
                                }
                                sb4Var3.i(fobVar4);
                            }
                            this.c = null;
                        }
                    } else {
                        fob fobVar5 = this.c;
                        if (fobVar5.b == null) {
                            fobVar5.b = new ArrayList();
                        }
                        fobVar5.b.add(mi7Var);
                    }
                }
                if (this.c == null) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(mi7Var);
                    this.c = new fob(i7, arrayList2);
                    qc9Var.sendMessageDelayed(qc9Var.obtainMessage(17), j);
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
