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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class g65 implements Handler.Callback {
    public static final Status F = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status G = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object H = new Object();
    public static g65 I;
    public volatile boolean E;
    public int a;
    public boolean b;
    public fub c;
    public ne4 d;
    public final Context e;
    public final b65 f;
    public final bza h;
    public final AtomicInteger n;
    public final AtomicInteger r;
    public final ConcurrentHashMap s;
    public final rt w;
    public final rt x;
    public final xh9 y;

    public g65(Context context, Looper looper) {
        b65 b65Var = b65.e;
        this.a = 10000;
        this.b = false;
        this.n = new AtomicInteger(1);
        this.r = new AtomicInteger(0);
        this.s = new ConcurrentHashMap(5, 0.75f, 1);
        this.w = new rt(0);
        this.x = new rt(0);
        this.E = true;
        this.e = context;
        xh9 xh9Var = new xh9(looper, this);
        this.y = xh9Var;
        this.f = b65Var;
        this.h = new bza(b65Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = ete.d;
        if (bool == null) {
            bool = Boolean.valueOf(u6f.a() && packageManager.hasSystemFeature("android.hardware.type.automotive"));
            ete.d = bool;
        }
        if (bool.booleanValue()) {
            this.E = false;
        }
        xh9Var.sendMessage(xh9Var.obtainMessage(6));
    }

    public static void a() {
        synchronized (H) {
            g65 g65Var = I;
            if (g65Var != null) {
                g65Var.r.incrementAndGet();
                xh9 xh9Var = g65Var.y;
                xh9Var.sendMessageAtFrontOfQueue(xh9Var.obtainMessage(10));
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

    public static g65 e(Context context) {
        g65 g65Var;
        synchronized (H) {
            g65Var = I;
            if (g65Var == null) {
                Looper looper = pof.a().getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = b65.d;
                g65 g65Var2 = new g65(applicationContext, looper);
                I = g65Var2;
                g65Var = g65Var2;
            }
        }
        return g65Var;
    }

    public final bhd b(a65 a65Var) {
        hp hpVar = a65Var.f;
        ConcurrentHashMap concurrentHashMap = this.s;
        bhd bhdVar = (bhd) concurrentHashMap.get(hpVar);
        if (bhdVar == null) {
            bhdVar = new bhd(this, a65Var);
            concurrentHashMap.put(hpVar, bhdVar);
        }
        if (bhdVar.b.w()) {
            this.x.add(hpVar);
        }
        bhdVar.o();
        return bhdVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(TaskCompletionSource taskCompletionSource, int i, a65 a65Var) {
        hhd hhdVar;
        g65 g65Var;
        long j;
        long j2;
        if (i == 0) {
            return;
        }
        hp hpVar = a65Var.f;
        if (f()) {
            wv9 wv9Var = (wv9) vv9.z().b;
            boolean z = true;
            if (wv9Var != null) {
                if (wv9Var.b) {
                    boolean z2 = wv9Var.c;
                    bhd bhdVar = (bhd) this.s.get(hpVar);
                    if (bhdVar != null) {
                        w55 w55Var = bhdVar.b;
                        if (w55Var instanceof rh0) {
                            w55 w55Var2 = w55Var;
                            if (w55Var2.B != null && !w55Var2.r()) {
                                ov2 a = hhd.a(bhdVar, w55Var2, i);
                                if (a != null) {
                                    bhdVar.n++;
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
            g65Var = this;
            hhdVar = new hhd(g65Var, i, hpVar, j, j2);
            if (hhdVar == null) {
                Task task = taskCompletionSource.getTask();
                xh9 xh9Var = g65Var.y;
                Objects.requireNonNull(xh9Var);
                task.addOnCompleteListener(new uk5(xh9Var, (byte) 2), hhdVar);
                return;
            }
            return;
        }
        hhdVar = null;
        g65Var = this;
        if (hhdVar == null) {
        }
    }

    public final boolean f() {
        if (this.b) {
            return false;
        }
        wv9 wv9Var = (wv9) vv9.z().b;
        if (wv9Var != null && !wv9Var.b) {
            return false;
        }
        int v = this.h.v(203400000);
        return v == -1 || v == 0;
    }

    public final boolean g(mv2 mv2Var, int i) {
        PendingIntent pendingIntent;
        b65 b65Var = this.f;
        b65Var.getClass();
        Context context = this.e;
        if (!ww5.f(context)) {
            boolean b = mv2Var.b();
            int i2 = mv2Var.b;
            if (b) {
                pendingIntent = mv2Var.c;
            } else {
                pendingIntent = null;
                Intent a = b65Var.a(i2, context, null);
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
                b65Var.g(context, i2, PendingIntent.getActivity(context, 0, intent, iid.a | TLObject.FLAG_27));
                Integer num = mv2Var.e;
                ugd ugdVar = new ugd(num == null ? -1 : num.intValue(), mv2Var.b, System.currentTimeMillis(), context.getPackageName(), false);
                ne4 ne4Var = b65Var.c;
                if (ne4Var == null) {
                    ne4Var = new ne4(context, ne4.n, xo.g, z55.c);
                    b65Var.c = ne4Var;
                }
                qtb b2 = rtb.b();
                b2.c = new vb4[]{itd.b};
                b2.b = false;
                b2.a = new mid(ugdVar, (byte) 0);
                ne4Var.e(2, b2.a());
                return true;
            }
        }
        return false;
    }

    public final void h(mv2 mv2Var, int i) {
        if (g(mv2Var, i)) {
            return;
        }
        xh9 xh9Var = this.y;
        xh9Var.sendMessage(xh9Var.obtainMessage(5, i, 0, mv2Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:161:0x02ef  */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean handleMessage(Message message) {
        bhd bhdVar;
        boolean z;
        vb4[] f;
        ap apVar = ne4.o;
        int i = message.what;
        gub gubVar = gub.b;
        Context context = this.e;
        xh9 xh9Var = this.y;
        ConcurrentHashMap concurrentHashMap = this.s;
        switch (i) {
            case 1:
                this.a = (int) (true != ((Boolean) message.obj).booleanValue() ? 300000L : 10000L);
                xh9Var.removeMessages(12);
                Iterator it = concurrentHashMap.keySet().iterator();
                while (it.hasNext()) {
                    xh9Var.sendMessageDelayed(xh9Var.obtainMessage(12, (hp) it.next()), this.a);
                }
                return true;
            case 2:
                message.obj.getClass();
                gfc.e();
                return false;
            case 3:
                for (bhd bhdVar2 : concurrentHashMap.values()) {
                    z6f.d(bhdVar2.o.y);
                    bhdVar2.m = null;
                    bhdVar2.o();
                }
                return true;
            case 4:
            case 8:
            case 13:
                mhd mhdVar = (mhd) message.obj;
                a65 a65Var = mhdVar.c;
                eid eidVar = mhdVar.a;
                bhd bhdVar3 = (bhd) concurrentHashMap.get(a65Var.f);
                if (bhdVar3 == null) {
                    bhdVar3 = b(a65Var);
                }
                if (!bhdVar3.b.w() || this.r.get() == mhdVar.b) {
                    bhdVar3.m(eidVar);
                    return true;
                }
                eidVar.a(F);
                bhdVar3.n();
                return true;
            case 5:
                int i2 = message.arg1;
                mv2 mv2Var = (mv2) message.obj;
                Iterator it2 = concurrentHashMap.values().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        bhdVar = (bhd) it2.next();
                        if (bhdVar.i == i2) {
                        }
                    } else {
                        bhdVar = null;
                    }
                }
                if (bhdVar == null) {
                    StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 65);
                    sb.append("Could not find API instance ");
                    sb.append(i2);
                    sb.append(" while trying to fail enqueued calls.");
                    Log.wtf("GoogleApiManager", sb.toString(), new Exception());
                    return true;
                }
                int i3 = mv2Var.b;
                if (i3 != 13) {
                    bhdVar.g(d(bhdVar.c, mv2Var));
                    return true;
                }
                this.f.getClass();
                int i4 = v65.e;
                String d = mv2.d(i3);
                String str = mv2Var.d;
                StringBuilder sb2 = new StringBuilder(d.length() + 69 + String.valueOf(str).length());
                sb2.append("Error resolution was canceled by the user, original error message: ");
                sb2.append(d);
                sb2.append(": ");
                sb2.append(str);
                bhdVar.g(new Status(17, sb2.toString(), null, null));
                return true;
            case 6:
                if (context.getApplicationContext() instanceof Application) {
                    ze0.b((Application) context.getApplicationContext());
                    ze0 ze0Var = ze0.e;
                    ze0Var.a(new ahd(this));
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
                b((a65) message.obj);
                return true;
            case 9:
                if (concurrentHashMap.containsKey(message.obj)) {
                    bhd bhdVar4 = (bhd) concurrentHashMap.get(message.obj);
                    z6f.d(bhdVar4.o.y);
                    if (bhdVar4.k) {
                        bhdVar4.o();
                        return true;
                    }
                }
                return true;
            case 10:
                rt rtVar = this.x;
                rtVar.getClass();
                mt mtVar = new mt(rtVar);
                while (mtVar.hasNext()) {
                    bhd bhdVar5 = (bhd) concurrentHashMap.remove((hp) mtVar.next());
                    if (bhdVar5 != null) {
                        bhdVar5.n();
                    }
                }
                rtVar.clear();
                return true;
            case 11:
                if (concurrentHashMap.containsKey(message.obj)) {
                    bhd bhdVar6 = (bhd) concurrentHashMap.get(message.obj);
                    g65 g65Var = bhdVar6.o;
                    z6f.d(g65Var.y);
                    boolean z2 = bhdVar6.k;
                    if (z2) {
                        if (z2) {
                            g65 g65Var2 = bhdVar6.o;
                            hp hpVar = bhdVar6.c;
                            g65Var2.y.removeMessages(11, hpVar);
                            g65Var2.y.removeMessages(9, hpVar);
                            bhdVar6.k = false;
                        }
                        bhdVar6.g(g65Var.f.c(g65Var.e, c65.a) == 18 ? new Status(21, "Connection timed out waiting for Google Play services update to complete.", null, null) : new Status(22, "API failed to connect while resuming due to an unknown error.", null, null));
                        bhdVar6.b.d("Timing out connection while resuming.");
                        return true;
                    }
                }
                return true;
            case 12:
                if (concurrentHashMap.containsKey(message.obj)) {
                    bhd bhdVar7 = (bhd) concurrentHashMap.get(message.obj);
                    z6f.d(bhdVar7.o.y);
                    w55 w55Var = bhdVar7.b;
                    if (w55Var.q() && bhdVar7.f.isEmpty()) {
                        bza bzaVar = bhdVar7.d;
                        if (((Map) bzaVar.b).isEmpty() && ((Map) bzaVar.c).isEmpty()) {
                            w55Var.d("Timing out service connection.");
                            return true;
                        }
                        bhdVar7.h();
                    }
                    return true;
                }
                return true;
            case 14:
                message.obj.getClass();
                gfc.e();
                return false;
            case 15:
                chd chdVar = (chd) message.obj;
                if (concurrentHashMap.containsKey(chdVar.a)) {
                    bhd bhdVar8 = (bhd) concurrentHashMap.get(chdVar.a);
                    if (bhdVar8.l.contains(chdVar) && !bhdVar8.k) {
                        if (bhdVar8.b.q()) {
                            bhdVar8.d();
                            return true;
                        }
                        bhdVar8.o();
                        return true;
                    }
                }
                return true;
            case 16:
                chd chdVar2 = (chd) message.obj;
                if (concurrentHashMap.containsKey(chdVar2.a)) {
                    bhd bhdVar9 = (bhd) concurrentHashMap.get(chdVar2.a);
                    if (bhdVar9.l.remove(chdVar2)) {
                        g65 g65Var3 = bhdVar9.o;
                        g65Var3.y.removeMessages(15, chdVar2);
                        g65Var3.y.removeMessages(16, chdVar2);
                        vb4 vb4Var = chdVar2.b;
                        LinkedList<eid> linkedList = bhdVar9.a;
                        ArrayList arrayList = new ArrayList(linkedList.size());
                        for (eid eidVar2 : linkedList) {
                            if ((eidVar2 instanceof jhd) && (f = ((jhd) eidVar2).f(bhdVar9)) != null) {
                                int length = f.length;
                                int i5 = 0;
                                while (true) {
                                    if (i5 >= length) {
                                        break;
                                    }
                                    if (!x5f.a(f[i5], vb4Var)) {
                                        i5++;
                                    } else if (i5 >= 0) {
                                        arrayList.add(eidVar2);
                                    }
                                }
                            }
                        }
                        int size = arrayList.size();
                        for (int i6 = 0; i6 < size; i6++) {
                            eid eidVar3 = (eid) arrayList.get(i6);
                            linkedList.remove(eidVar3);
                            eidVar3.b(new dkc(vb4Var));
                        }
                    }
                }
                return true;
            case 17:
                fub fubVar = this.c;
                if (fubVar != null) {
                    if (fubVar.a > 0 || f()) {
                        ne4 ne4Var = this.d;
                        if (ne4Var == null) {
                            ne4Var = new ne4(context, apVar, gubVar, z55.c);
                            this.d = ne4Var;
                        }
                        ne4Var.i(fubVar);
                    }
                    this.c = null;
                    return true;
                }
                return true;
            case 18:
                ihd ihdVar = (ihd) message.obj;
                long j = ihdVar.c;
                om7 om7Var = ihdVar.a;
                int i7 = ihdVar.b;
                if (j == 0) {
                    fub fubVar2 = new fub(i7, Arrays.asList(om7Var));
                    ne4 ne4Var2 = this.d;
                    if (ne4Var2 == null) {
                        ne4Var2 = new ne4(context, apVar, gubVar, z55.c);
                        this.d = ne4Var2;
                    }
                    ne4Var2.i(fubVar2);
                    return true;
                }
                fub fubVar3 = this.c;
                if (fubVar3 != null) {
                    List list = fubVar3.b;
                    if (fubVar3.a != i7 || (list != null && list.size() >= ihdVar.d)) {
                        xh9Var.removeMessages(17);
                        fub fubVar4 = this.c;
                        if (fubVar4 != null) {
                            if (fubVar4.a > 0 || f()) {
                                ne4 ne4Var3 = this.d;
                                if (ne4Var3 == null) {
                                    ne4Var3 = new ne4(context, apVar, gubVar, z55.c);
                                    this.d = ne4Var3;
                                }
                                ne4Var3.i(fubVar4);
                            }
                            this.c = null;
                        }
                    } else {
                        fub fubVar5 = this.c;
                        if (fubVar5.b == null) {
                            fubVar5.b = new ArrayList();
                        }
                        fubVar5.b.add(om7Var);
                    }
                }
                if (this.c == null) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(om7Var);
                    this.c = new fub(i7, arrayList2);
                    xh9Var.sendMessageDelayed(xh9Var.obtainMessage(17), j);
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
