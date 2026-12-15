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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class l65 implements Handler.Callback {
    public static final Status F = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status G = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object H = new Object();
    public static l65 I;
    public volatile boolean E;
    public int a;
    public boolean b;
    public qub c;
    public qe4 d;
    public final Context e;
    public final g65 f;
    public final ugc h;
    public final AtomicInteger n;
    public final AtomicInteger r;
    public final ConcurrentHashMap s;
    public final rt w;
    public final rt x;
    public final di9 y;

    public l65(Context context, Looper looper) {
        g65 g65Var = g65.e;
        this.a = 10000;
        this.b = false;
        this.n = new AtomicInteger(1);
        this.r = new AtomicInteger(0);
        this.s = new ConcurrentHashMap(5, 0.75f, 1);
        this.w = new rt(0);
        this.x = new rt(0);
        this.E = true;
        this.e = context;
        di9 di9Var = new di9(looper, this);
        this.y = di9Var;
        this.f = g65Var;
        this.h = new ugc(g65Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = ste.d;
        if (bool == null) {
            bool = Boolean.valueOf(i7f.a() && packageManager.hasSystemFeature("android.hardware.type.automotive"));
            ste.d = bool;
        }
        if (bool.booleanValue()) {
            this.E = false;
        }
        di9Var.sendMessage(di9Var.obtainMessage(6));
    }

    public static void a() {
        synchronized (H) {
            l65 l65Var = I;
            if (l65Var != null) {
                l65Var.r.incrementAndGet();
                di9 di9Var = l65Var.y;
                di9Var.sendMessageAtFrontOfQueue(di9Var.obtainMessage(10));
            }
        }
    }

    public static Status d(hp hpVar, mv2 mv2Var) {
        String str = hpVar.b.c;
        String valueOf = String.valueOf(mv2Var);
        StringBuilder sb = new StringBuilder(str.length() + 63 + valueOf.length());
        sb.append("API: ");
        sb.append(str);
        sb.append(" is not available on this device. Connection failed with: ");
        sb.append(valueOf);
        return new Status(17, sb.toString(), mv2Var.c, mv2Var);
    }

    public static l65 e(Context context) {
        l65 l65Var;
        synchronized (H) {
            l65Var = I;
            if (l65Var == null) {
                Looper looper = dpf.a().getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = g65.d;
                l65 l65Var2 = new l65(applicationContext, looper);
                I = l65Var2;
                l65Var = l65Var2;
            }
        }
        return l65Var;
    }

    public final ohd b(f65 f65Var) {
        hp hpVar = f65Var.f;
        ConcurrentHashMap concurrentHashMap = this.s;
        ohd ohdVar = (ohd) concurrentHashMap.get(hpVar);
        if (ohdVar == null) {
            ohdVar = new ohd(this, f65Var);
            concurrentHashMap.put(hpVar, ohdVar);
        }
        if (ohdVar.b.w()) {
            this.x.add(hpVar);
        }
        ohdVar.o();
        return ohdVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(TaskCompletionSource taskCompletionSource, int i, f65 f65Var) {
        uhd uhdVar;
        l65 l65Var;
        long j;
        long j2;
        if (i == 0) {
            return;
        }
        hp hpVar = f65Var.f;
        if (f()) {
            cw9 cw9Var = (cw9) bw9.z().b;
            boolean z = true;
            if (cw9Var != null) {
                if (cw9Var.b) {
                    boolean z2 = cw9Var.c;
                    ohd ohdVar = (ohd) this.s.get(hpVar);
                    if (ohdVar != null) {
                        b65 b65Var = ohdVar.b;
                        if (b65Var instanceof rh0) {
                            b65 b65Var2 = b65Var;
                            if (b65Var2.B != null && !b65Var2.r()) {
                                ov2 a = uhd.a(ohdVar, b65Var2, i);
                                if (a != null) {
                                    ohdVar.n++;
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
            l65Var = this;
            uhdVar = new uhd(l65Var, i, hpVar, j, j2);
            if (uhdVar == null) {
                Task task = taskCompletionSource.getTask();
                di9 di9Var = l65Var.y;
                Objects.requireNonNull(di9Var);
                task.addOnCompleteListener(new zk5(di9Var, (byte) 2), uhdVar);
                return;
            }
            return;
        }
        uhdVar = null;
        l65Var = this;
        if (uhdVar == null) {
        }
    }

    public final boolean f() {
        if (this.b) {
            return false;
        }
        cw9 cw9Var = (cw9) bw9.z().b;
        if (cw9Var != null && !cw9Var.b) {
            return false;
        }
        int z = this.h.z(203400000);
        return z == -1 || z == 0;
    }

    public final boolean g(mv2 mv2Var, int i) {
        PendingIntent pendingIntent;
        g65 g65Var = this.f;
        g65Var.getClass();
        Context context = this.e;
        if (!bx5.f(context)) {
            boolean b = mv2Var.b();
            int i2 = mv2Var.b;
            if (b) {
                pendingIntent = mv2Var.c;
            } else {
                pendingIntent = null;
                Intent a = g65Var.a(i2, context, null);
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
                g65Var.g(context, i2, PendingIntent.getActivity(context, 0, intent, vid.a | TLObject.FLAG_27));
                Integer num = mv2Var.e;
                hhd hhdVar = new hhd(num == null ? -1 : num.intValue(), mv2Var.b, System.currentTimeMillis(), context.getPackageName(), false);
                qe4 qe4Var = g65Var.c;
                if (qe4Var == null) {
                    qe4Var = new qe4(context, qe4.n, xo.g, e65.c);
                    g65Var.c = qe4Var;
                }
                dub b2 = eub.b();
                b2.c = new yb4[]{wtd.b};
                b2.b = false;
                b2.a = new zid(hhdVar, (byte) 0);
                qe4Var.e(2, b2.a());
                return true;
            }
        }
        return false;
    }

    public final void h(mv2 mv2Var, int i) {
        if (g(mv2Var, i)) {
            return;
        }
        di9 di9Var = this.y;
        di9Var.sendMessage(di9Var.obtainMessage(5, i, 0, mv2Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:161:0x02ef  */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean handleMessage(Message message) {
        ohd ohdVar;
        boolean z;
        yb4[] f;
        ap apVar = qe4.o;
        int i = message.what;
        rub rubVar = rub.b;
        Context context = this.e;
        di9 di9Var = this.y;
        ConcurrentHashMap concurrentHashMap = this.s;
        switch (i) {
            case 1:
                this.a = (int) (true != ((Boolean) message.obj).booleanValue() ? 300000L : 10000L);
                di9Var.removeMessages(12);
                Iterator it = concurrentHashMap.keySet().iterator();
                while (it.hasNext()) {
                    di9Var.sendMessageDelayed(di9Var.obtainMessage(12, (hp) it.next()), this.a);
                }
                return true;
            case 2:
                message.obj.getClass();
                rfc.e();
                return false;
            case 3:
                for (ohd ohdVar2 : concurrentHashMap.values()) {
                    n7f.d(ohdVar2.o.y);
                    ohdVar2.m = null;
                    ohdVar2.o();
                }
                return true;
            case 4:
            case 8:
            case 13:
                zhd zhdVar = (zhd) message.obj;
                f65 f65Var = zhdVar.c;
                rid ridVar = zhdVar.a;
                ohd ohdVar3 = (ohd) concurrentHashMap.get(f65Var.f);
                if (ohdVar3 == null) {
                    ohdVar3 = b(f65Var);
                }
                if (!ohdVar3.b.w() || this.r.get() == zhdVar.b) {
                    ohdVar3.m(ridVar);
                    return true;
                }
                ridVar.a(F);
                ohdVar3.n();
                return true;
            case 5:
                int i2 = message.arg1;
                mv2 mv2Var = (mv2) message.obj;
                Iterator it2 = concurrentHashMap.values().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        ohdVar = (ohd) it2.next();
                        if (ohdVar.i == i2) {
                        }
                    } else {
                        ohdVar = null;
                    }
                }
                if (ohdVar == null) {
                    StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 65);
                    sb.append("Could not find API instance ");
                    sb.append(i2);
                    sb.append(" while trying to fail enqueued calls.");
                    Log.wtf("GoogleApiManager", sb.toString(), new Exception());
                    return true;
                }
                int i3 = mv2Var.b;
                if (i3 != 13) {
                    ohdVar.g(d(ohdVar.c, mv2Var));
                    return true;
                }
                this.f.getClass();
                int i4 = a75.e;
                String d = mv2.d(i3);
                String str = mv2Var.d;
                StringBuilder sb2 = new StringBuilder(d.length() + 69 + String.valueOf(str).length());
                sb2.append("Error resolution was canceled by the user, original error message: ");
                sb2.append(d);
                sb2.append(": ");
                sb2.append(str);
                ohdVar.g(new Status(17, sb2.toString(), null, null));
                return true;
            case 6:
                if (context.getApplicationContext() instanceof Application) {
                    ze0.b((Application) context.getApplicationContext());
                    ze0 ze0Var = ze0.e;
                    ze0Var.a(new nhd(this));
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
                b((f65) message.obj);
                return true;
            case 9:
                if (concurrentHashMap.containsKey(message.obj)) {
                    ohd ohdVar4 = (ohd) concurrentHashMap.get(message.obj);
                    n7f.d(ohdVar4.o.y);
                    if (ohdVar4.k) {
                        ohdVar4.o();
                        return true;
                    }
                }
                return true;
            case 10:
                rt rtVar = this.x;
                rtVar.getClass();
                mt mtVar = new mt(rtVar);
                while (mtVar.hasNext()) {
                    ohd ohdVar5 = (ohd) concurrentHashMap.remove((hp) mtVar.next());
                    if (ohdVar5 != null) {
                        ohdVar5.n();
                    }
                }
                rtVar.clear();
                return true;
            case 11:
                if (concurrentHashMap.containsKey(message.obj)) {
                    ohd ohdVar6 = (ohd) concurrentHashMap.get(message.obj);
                    l65 l65Var = ohdVar6.o;
                    n7f.d(l65Var.y);
                    boolean z2 = ohdVar6.k;
                    if (z2) {
                        if (z2) {
                            l65 l65Var2 = ohdVar6.o;
                            hp hpVar = ohdVar6.c;
                            l65Var2.y.removeMessages(11, hpVar);
                            l65Var2.y.removeMessages(9, hpVar);
                            ohdVar6.k = false;
                        }
                        ohdVar6.g(l65Var.f.c(l65Var.e, h65.a) == 18 ? new Status(21, "Connection timed out waiting for Google Play services update to complete.", null, null) : new Status(22, "API failed to connect while resuming due to an unknown error.", null, null));
                        ohdVar6.b.d("Timing out connection while resuming.");
                        return true;
                    }
                }
                return true;
            case 12:
                if (concurrentHashMap.containsKey(message.obj)) {
                    ohd ohdVar7 = (ohd) concurrentHashMap.get(message.obj);
                    n7f.d(ohdVar7.o.y);
                    b65 b65Var = ohdVar7.b;
                    if (b65Var.q() && ohdVar7.f.isEmpty()) {
                        ugc ugcVar = ohdVar7.d;
                        if (((Map) ugcVar.b).isEmpty() && ((Map) ugcVar.c).isEmpty()) {
                            b65Var.d("Timing out service connection.");
                            return true;
                        }
                        ohdVar7.h();
                    }
                    return true;
                }
                return true;
            case 14:
                message.obj.getClass();
                rfc.e();
                return false;
            case 15:
                phd phdVar = (phd) message.obj;
                if (concurrentHashMap.containsKey(phdVar.a)) {
                    ohd ohdVar8 = (ohd) concurrentHashMap.get(phdVar.a);
                    if (ohdVar8.l.contains(phdVar) && !ohdVar8.k) {
                        if (ohdVar8.b.q()) {
                            ohdVar8.d();
                            return true;
                        }
                        ohdVar8.o();
                        return true;
                    }
                }
                return true;
            case 16:
                phd phdVar2 = (phd) message.obj;
                if (concurrentHashMap.containsKey(phdVar2.a)) {
                    ohd ohdVar9 = (ohd) concurrentHashMap.get(phdVar2.a);
                    if (ohdVar9.l.remove(phdVar2)) {
                        l65 l65Var3 = ohdVar9.o;
                        l65Var3.y.removeMessages(15, phdVar2);
                        l65Var3.y.removeMessages(16, phdVar2);
                        yb4 yb4Var = phdVar2.b;
                        LinkedList<rid> linkedList = ohdVar9.a;
                        ArrayList arrayList = new ArrayList(linkedList.size());
                        for (rid ridVar2 : linkedList) {
                            if ((ridVar2 instanceof whd) && (f = ((whd) ridVar2).f(ohdVar9)) != null) {
                                int length = f.length;
                                int i5 = 0;
                                while (true) {
                                    if (i5 >= length) {
                                        break;
                                    }
                                    if (!l6f.a(f[i5], yb4Var)) {
                                        i5++;
                                    } else if (i5 >= 0) {
                                        arrayList.add(ridVar2);
                                    }
                                }
                            }
                        }
                        int size = arrayList.size();
                        for (int i6 = 0; i6 < size; i6++) {
                            rid ridVar3 = (rid) arrayList.get(i6);
                            linkedList.remove(ridVar3);
                            ridVar3.b(new okc(yb4Var));
                        }
                    }
                }
                return true;
            case 17:
                qub qubVar = this.c;
                if (qubVar != null) {
                    if (qubVar.a > 0 || f()) {
                        qe4 qe4Var = this.d;
                        if (qe4Var == null) {
                            qe4Var = new qe4(context, apVar, rubVar, e65.c);
                            this.d = qe4Var;
                        }
                        qe4Var.i(qubVar);
                    }
                    this.c = null;
                    return true;
                }
                return true;
            case 18:
                vhd vhdVar = (vhd) message.obj;
                long j = vhdVar.c;
                um7 um7Var = vhdVar.a;
                int i7 = vhdVar.b;
                if (j == 0) {
                    qub qubVar2 = new qub(i7, Arrays.asList(um7Var));
                    qe4 qe4Var2 = this.d;
                    if (qe4Var2 == null) {
                        qe4Var2 = new qe4(context, apVar, rubVar, e65.c);
                        this.d = qe4Var2;
                    }
                    qe4Var2.i(qubVar2);
                    return true;
                }
                qub qubVar3 = this.c;
                if (qubVar3 != null) {
                    List list = qubVar3.b;
                    if (qubVar3.a != i7 || (list != null && list.size() >= vhdVar.d)) {
                        di9Var.removeMessages(17);
                        qub qubVar4 = this.c;
                        if (qubVar4 != null) {
                            if (qubVar4.a > 0 || f()) {
                                qe4 qe4Var3 = this.d;
                                if (qe4Var3 == null) {
                                    qe4Var3 = new qe4(context, apVar, rubVar, e65.c);
                                    this.d = qe4Var3;
                                }
                                qe4Var3.i(qubVar4);
                            }
                            this.c = null;
                        }
                    } else {
                        qub qubVar5 = this.c;
                        if (qubVar5.b == null) {
                            qubVar5.b = new ArrayList();
                        }
                        qubVar5.b.add(um7Var);
                    }
                }
                if (this.c == null) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(um7Var);
                    this.c = new qub(i7, arrayList2);
                    di9Var.sendMessageDelayed(di9Var.obtainMessage(17), j);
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
