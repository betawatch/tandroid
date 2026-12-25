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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ec5 implements Handler.Callback {
    public static final Status I = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status J = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object K = new Object();
    public static ec5 L;
    public volatile boolean H;
    public int a;
    public boolean b;
    public k3c c;
    public fj4 d;
    public final Context e;
    public final zb5 f;
    public final t7b h;
    public final AtomicInteger n;
    public final AtomicInteger r;
    public final ConcurrentHashMap s;
    public final tu w;
    public final tu x;
    public final rp9 y;

    public ec5(Context context, Looper looper) {
        zb5 zb5Var = zb5.e;
        this.a = 10000;
        this.b = false;
        this.n = new AtomicInteger(1);
        this.r = new AtomicInteger(0);
        this.s = new ConcurrentHashMap(5, 0.75f, 1);
        this.w = new tu(0);
        this.x = new tu(0);
        this.H = true;
        this.e = context;
        rp9 rp9Var = new rp9(looper, this);
        this.y = rp9Var;
        this.f = zb5Var;
        this.h = new t7b(zb5Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = q5f.d;
        if (bool == null) {
            bool = Boolean.valueOf(njf.a() && packageManager.hasSystemFeature("android.hardware.type.automotive"));
            q5f.d = bool;
        }
        if (bool.booleanValue()) {
            this.H = false;
        }
        rp9Var.sendMessage(rp9Var.obtainMessage(6));
    }

    public static void a() {
        synchronized (K) {
            ec5 ec5Var = L;
            if (ec5Var != null) {
                ec5Var.r.incrementAndGet();
                rp9 rp9Var = ec5Var.y;
                rp9Var.sendMessageAtFrontOfQueue(rp9Var.obtainMessage(10));
            }
        }
    }

    public static Status d(iq iqVar, tx2 tx2Var) {
        String str = iqVar.b.c;
        String valueOf = String.valueOf(tx2Var);
        StringBuilder sb = new StringBuilder(str.length() + 63 + valueOf.length());
        sb.append("API: ");
        sb.append(str);
        sb.append(" is not available on this device. Connection failed with: ");
        sb.append(valueOf);
        return new Status(17, sb.toString(), tx2Var.c, tx2Var);
    }

    public static ec5 e(Context context) {
        ec5 ec5Var;
        synchronized (K) {
            ec5Var = L;
            if (ec5Var == null) {
                Looper looper = n0g.a().getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = zb5.d;
                ec5 ec5Var2 = new ec5(applicationContext, looper);
                L = ec5Var2;
                ec5Var = ec5Var2;
            }
        }
        return ec5Var;
    }

    public final ftd b(yb5 yb5Var) {
        iq iqVar = yb5Var.f;
        ConcurrentHashMap concurrentHashMap = this.s;
        ftd ftdVar = (ftd) concurrentHashMap.get(iqVar);
        if (ftdVar == null) {
            ftdVar = new ftd(this, yb5Var);
            concurrentHashMap.put(iqVar, ftdVar);
        }
        if (ftdVar.b.w()) {
            this.x.add(iqVar);
        }
        ftdVar.o();
        return ftdVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(TaskCompletionSource taskCompletionSource, int i, yb5 yb5Var) {
        ltd ltdVar;
        ec5 ec5Var;
        long j;
        long j2;
        if (i == 0) {
            return;
        }
        iq iqVar = yb5Var.f;
        if (f()) {
            n3a n3aVar = (n3a) m3a.V().b;
            boolean z = true;
            if (n3aVar != null) {
                if (n3aVar.b) {
                    boolean z2 = n3aVar.c;
                    ftd ftdVar = (ftd) this.s.get(iqVar);
                    if (ftdVar != null) {
                        vb5 vb5Var = ftdVar.b;
                        if (vb5Var instanceof dj0) {
                            vb5 vb5Var2 = vb5Var;
                            if (vb5Var2.B != null && !vb5Var2.r()) {
                                vx2 a = ltd.a(ftdVar, vb5Var2, i);
                                if (a != null) {
                                    ftdVar.n++;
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
            ec5Var = this;
            ltdVar = new ltd(ec5Var, i, iqVar, j, j2);
            if (ltdVar == null) {
                Task task = taskCompletionSource.getTask();
                rp9 rp9Var = ec5Var.y;
                Objects.requireNonNull(rp9Var);
                task.addOnCompleteListener(new uq5(rp9Var, (byte) 2), ltdVar);
                return;
            }
            return;
        }
        ltdVar = null;
        ec5Var = this;
        if (ltdVar == null) {
        }
    }

    public final boolean f() {
        if (this.b) {
            return false;
        }
        n3a n3aVar = (n3a) m3a.V().b;
        if (n3aVar != null && !n3aVar.b) {
            return false;
        }
        int H = this.h.H(203400000);
        return H == -1 || H == 0;
    }

    public final boolean g(tx2 tx2Var, int i) {
        PendingIntent pendingIntent;
        zb5 zb5Var = this.f;
        zb5Var.getClass();
        Context context = this.e;
        if (!b36.f(context)) {
            boolean b = tx2Var.b();
            int i2 = tx2Var.b;
            if (b) {
                pendingIntent = tx2Var.c;
            } else {
                pendingIntent = null;
                Intent a = zb5Var.a(i2, context, null);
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
                zb5Var.g(context, i2, PendingIntent.getActivity(context, 0, intent, mud.a | TLObject.FLAG_27));
                Integer num = tx2Var.e;
                ysd ysdVar = new ysd(num == null ? -1 : num.intValue(), tx2Var.b, System.currentTimeMillis(), context.getPackageName(), false);
                fj4 fj4Var = zb5Var.c;
                if (fj4Var == null) {
                    fj4Var = new fj4(context, fj4.n, yp.g, xb5.c);
                    zb5Var.c = fj4Var;
                }
                z2c b2 = a3c.b();
                b2.c = new ng4[]{m5e.b};
                b2.b = false;
                b2.a = new r29((Object) ysdVar, (byte) 26);
                fj4Var.e(2, b2.a());
                return true;
            }
        }
        return false;
    }

    public final void h(tx2 tx2Var, int i) {
        if (g(tx2Var, i)) {
            return;
        }
        rp9 rp9Var = this.y;
        rp9Var.sendMessage(rp9Var.obtainMessage(5, i, 0, tx2Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:161:0x02ef  */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean handleMessage(Message message) {
        ftd ftdVar;
        boolean z;
        ng4[] f;
        bq bqVar = fj4.o;
        int i = message.what;
        l3c l3cVar = l3c.b;
        Context context = this.e;
        rp9 rp9Var = this.y;
        ConcurrentHashMap concurrentHashMap = this.s;
        switch (i) {
            case 1:
                this.a = (int) (true != ((Boolean) message.obj).booleanValue() ? 300000L : 10000L);
                rp9Var.removeMessages(12);
                Iterator it = concurrentHashMap.keySet().iterator();
                while (it.hasNext()) {
                    rp9Var.sendMessageDelayed(rp9Var.obtainMessage(12, (iq) it.next()), this.a);
                }
                return true;
            case 2:
                message.obj.getClass();
                qac.n();
                return false;
            case 3:
                for (ftd ftdVar2 : concurrentHashMap.values()) {
                    rjf.d(ftdVar2.o.y);
                    ftdVar2.m = null;
                    ftdVar2.o();
                }
                return true;
            case 4:
            case 8:
            case 13:
                qtd qtdVar = (qtd) message.obj;
                yb5 yb5Var = qtdVar.c;
                iud iudVar = qtdVar.a;
                ftd ftdVar3 = (ftd) concurrentHashMap.get(yb5Var.f);
                if (ftdVar3 == null) {
                    ftdVar3 = b(yb5Var);
                }
                if (!ftdVar3.b.w() || this.r.get() == qtdVar.b) {
                    ftdVar3.m(iudVar);
                    return true;
                }
                iudVar.a(I);
                ftdVar3.n();
                return true;
            case 5:
                int i2 = message.arg1;
                tx2 tx2Var = (tx2) message.obj;
                Iterator it2 = concurrentHashMap.values().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        ftdVar = (ftd) it2.next();
                        if (ftdVar.i == i2) {
                        }
                    } else {
                        ftdVar = null;
                    }
                }
                if (ftdVar == null) {
                    StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 65);
                    sb.append("Could not find API instance ");
                    sb.append(i2);
                    sb.append(" while trying to fail enqueued calls.");
                    Log.wtf("GoogleApiManager", sb.toString(), new Exception());
                    return true;
                }
                int i3 = tx2Var.b;
                if (i3 != 13) {
                    ftdVar.g(d(ftdVar.c, tx2Var));
                    return true;
                }
                this.f.getClass();
                int i4 = uc5.e;
                String e = tx2.e(i3);
                String str = tx2Var.d;
                StringBuilder sb2 = new StringBuilder(e.length() + 69 + String.valueOf(str).length());
                sb2.append("Error resolution was canceled by the user, original error message: ");
                sb2.append(e);
                sb2.append(": ");
                sb2.append(str);
                ftdVar.g(new Status(17, sb2.toString(), null, null));
                return true;
            case 6:
                if (context.getApplicationContext() instanceof Application) {
                    kg0.b((Application) context.getApplicationContext());
                    kg0 kg0Var = kg0.e;
                    kg0Var.a(new etd(this));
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
                b((yb5) message.obj);
                return true;
            case 9:
                if (concurrentHashMap.containsKey(message.obj)) {
                    ftd ftdVar4 = (ftd) concurrentHashMap.get(message.obj);
                    rjf.d(ftdVar4.o.y);
                    if (ftdVar4.k) {
                        ftdVar4.o();
                        return true;
                    }
                }
                return true;
            case 10:
                tu tuVar = this.x;
                tuVar.getClass();
                ou ouVar = new ou(tuVar);
                while (ouVar.hasNext()) {
                    ftd ftdVar5 = (ftd) concurrentHashMap.remove((iq) ouVar.next());
                    if (ftdVar5 != null) {
                        ftdVar5.n();
                    }
                }
                tuVar.clear();
                return true;
            case 11:
                if (concurrentHashMap.containsKey(message.obj)) {
                    ftd ftdVar6 = (ftd) concurrentHashMap.get(message.obj);
                    ec5 ec5Var = ftdVar6.o;
                    rjf.d(ec5Var.y);
                    boolean z2 = ftdVar6.k;
                    if (z2) {
                        if (z2) {
                            ec5 ec5Var2 = ftdVar6.o;
                            iq iqVar = ftdVar6.c;
                            ec5Var2.y.removeMessages(11, iqVar);
                            ec5Var2.y.removeMessages(9, iqVar);
                            ftdVar6.k = false;
                        }
                        ftdVar6.g(ec5Var.f.c(ec5Var.e, ac5.a) == 18 ? new Status(21, "Connection timed out waiting for Google Play services update to complete.", null, null) : new Status(22, "API failed to connect while resuming due to an unknown error.", null, null));
                        ftdVar6.b.d("Timing out connection while resuming.");
                        return true;
                    }
                }
                return true;
            case 12:
                if (concurrentHashMap.containsKey(message.obj)) {
                    ftd ftdVar7 = (ftd) concurrentHashMap.get(message.obj);
                    rjf.d(ftdVar7.o.y);
                    vb5 vb5Var = ftdVar7.b;
                    if (vb5Var.q() && ftdVar7.f.isEmpty()) {
                        t7b t7bVar = ftdVar7.d;
                        if (((Map) t7bVar.b).isEmpty() && ((Map) t7bVar.c).isEmpty()) {
                            vb5Var.d("Timing out service connection.");
                            return true;
                        }
                        ftdVar7.h();
                    }
                    return true;
                }
                return true;
            case 14:
                message.obj.getClass();
                qac.n();
                return false;
            case 15:
                gtd gtdVar = (gtd) message.obj;
                if (concurrentHashMap.containsKey(gtdVar.a)) {
                    ftd ftdVar8 = (ftd) concurrentHashMap.get(gtdVar.a);
                    if (ftdVar8.l.contains(gtdVar) && !ftdVar8.k) {
                        if (ftdVar8.b.q()) {
                            ftdVar8.d();
                            return true;
                        }
                        ftdVar8.o();
                        return true;
                    }
                }
                return true;
            case 16:
                gtd gtdVar2 = (gtd) message.obj;
                if (concurrentHashMap.containsKey(gtdVar2.a)) {
                    ftd ftdVar9 = (ftd) concurrentHashMap.get(gtdVar2.a);
                    if (ftdVar9.l.remove(gtdVar2)) {
                        ec5 ec5Var3 = ftdVar9.o;
                        ec5Var3.y.removeMessages(15, gtdVar2);
                        ec5Var3.y.removeMessages(16, gtdVar2);
                        ng4 ng4Var = gtdVar2.b;
                        LinkedList<iud> linkedList = ftdVar9.a;
                        ArrayList arrayList = new ArrayList(linkedList.size());
                        for (iud iudVar2 : linkedList) {
                            if ((iudVar2 instanceof ntd) && (f = ((ntd) iudVar2).f(ftdVar9)) != null) {
                                int length = f.length;
                                int i5 = 0;
                                while (true) {
                                    if (i5 >= length) {
                                        break;
                                    }
                                    if (!lif.a(f[i5], ng4Var)) {
                                        i5++;
                                    } else if (i5 >= 0) {
                                        arrayList.add(iudVar2);
                                    }
                                }
                            }
                        }
                        int size = arrayList.size();
                        for (int i6 = 0; i6 < size; i6++) {
                            iud iudVar3 = (iud) arrayList.get(i6);
                            linkedList.remove(iudVar3);
                            iudVar3.b(new fuc(ng4Var));
                        }
                    }
                }
                return true;
            case 17:
                k3c k3cVar = this.c;
                if (k3cVar != null) {
                    if (k3cVar.a > 0 || f()) {
                        fj4 fj4Var = this.d;
                        if (fj4Var == null) {
                            fj4Var = new fj4(context, bqVar, l3cVar, xb5.c);
                            this.d = fj4Var;
                        }
                        fj4Var.i(k3cVar);
                    }
                    this.c = null;
                    return true;
                }
                return true;
            case 18:
                mtd mtdVar = (mtd) message.obj;
                long j = mtdVar.c;
                jt7 jt7Var = mtdVar.a;
                int i7 = mtdVar.b;
                if (j == 0) {
                    k3c k3cVar2 = new k3c(i7, Arrays.asList(jt7Var));
                    fj4 fj4Var2 = this.d;
                    if (fj4Var2 == null) {
                        fj4Var2 = new fj4(context, bqVar, l3cVar, xb5.c);
                        this.d = fj4Var2;
                    }
                    fj4Var2.i(k3cVar2);
                    return true;
                }
                k3c k3cVar3 = this.c;
                if (k3cVar3 != null) {
                    List list = k3cVar3.b;
                    if (k3cVar3.a != i7 || (list != null && list.size() >= mtdVar.d)) {
                        rp9Var.removeMessages(17);
                        k3c k3cVar4 = this.c;
                        if (k3cVar4 != null) {
                            if (k3cVar4.a > 0 || f()) {
                                fj4 fj4Var3 = this.d;
                                if (fj4Var3 == null) {
                                    fj4Var3 = new fj4(context, bqVar, l3cVar, xb5.c);
                                    this.d = fj4Var3;
                                }
                                fj4Var3.i(k3cVar4);
                            }
                            this.c = null;
                        }
                    } else {
                        k3c k3cVar5 = this.c;
                        if (k3cVar5.b == null) {
                            k3cVar5.b = new ArrayList();
                        }
                        k3cVar5.b.add(jt7Var);
                    }
                }
                if (this.c == null) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(jt7Var);
                    this.c = new k3c(i7, arrayList2);
                    rp9Var.sendMessageDelayed(rp9Var.obtainMessage(17), j);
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
