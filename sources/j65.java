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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class j65 implements Handler.Callback {
    public static final Status F = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status G = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object H = new Object();
    public static j65 I;
    public volatile boolean E;
    public int a;
    public boolean b;
    public oub c;
    public qe4 d;
    public final Context e;
    public final e65 f;
    public final sgc h;
    public final AtomicInteger n;
    public final AtomicInteger r;
    public final ConcurrentHashMap s;
    public final rt w;
    public final rt x;
    public final bi9 y;

    public j65(Context context, Looper looper) {
        e65 e65Var = e65.e;
        this.a = 10000;
        this.b = false;
        this.n = new AtomicInteger(1);
        this.r = new AtomicInteger(0);
        this.s = new ConcurrentHashMap(5, 0.75f, 1);
        this.w = new rt(0);
        this.x = new rt(0);
        this.E = true;
        this.e = context;
        bi9 bi9Var = new bi9(looper, this);
        this.y = bi9Var;
        this.f = e65Var;
        this.h = new sgc(e65Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = qte.d;
        if (bool == null) {
            bool = Boolean.valueOf(g7f.a() && packageManager.hasSystemFeature("android.hardware.type.automotive"));
            qte.d = bool;
        }
        if (bool.booleanValue()) {
            this.E = false;
        }
        bi9Var.sendMessage(bi9Var.obtainMessage(6));
    }

    public static void a() {
        synchronized (H) {
            j65 j65Var = I;
            if (j65Var != null) {
                j65Var.r.incrementAndGet();
                bi9 bi9Var = j65Var.y;
                bi9Var.sendMessageAtFrontOfQueue(bi9Var.obtainMessage(10));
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

    public static j65 e(Context context) {
        j65 j65Var;
        synchronized (H) {
            j65Var = I;
            if (j65Var == null) {
                Looper looper = bpf.a().getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = e65.d;
                j65 j65Var2 = new j65(applicationContext, looper);
                I = j65Var2;
                j65Var = j65Var2;
            }
        }
        return j65Var;
    }

    public final mhd b(d65 d65Var) {
        hp hpVar = d65Var.f;
        ConcurrentHashMap concurrentHashMap = this.s;
        mhd mhdVar = (mhd) concurrentHashMap.get(hpVar);
        if (mhdVar == null) {
            mhdVar = new mhd(this, d65Var);
            concurrentHashMap.put(hpVar, mhdVar);
        }
        if (mhdVar.b.w()) {
            this.x.add(hpVar);
        }
        mhdVar.o();
        return mhdVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(TaskCompletionSource taskCompletionSource, int i, d65 d65Var) {
        shd shdVar;
        j65 j65Var;
        long j;
        long j2;
        if (i == 0) {
            return;
        }
        hp hpVar = d65Var.f;
        if (f()) {
            aw9 aw9Var = (aw9) zv9.z().b;
            boolean z = true;
            if (aw9Var != null) {
                if (aw9Var.b) {
                    boolean z2 = aw9Var.c;
                    mhd mhdVar = (mhd) this.s.get(hpVar);
                    if (mhdVar != null) {
                        z55 z55Var = mhdVar.b;
                        if (z55Var instanceof rh0) {
                            z55 z55Var2 = z55Var;
                            if (z55Var2.B != null && !z55Var2.r()) {
                                ov2 a = shd.a(mhdVar, z55Var2, i);
                                if (a != null) {
                                    mhdVar.n++;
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
            j65Var = this;
            shdVar = new shd(j65Var, i, hpVar, j, j2);
            if (shdVar == null) {
                Task task = taskCompletionSource.getTask();
                bi9 bi9Var = j65Var.y;
                Objects.requireNonNull(bi9Var);
                task.addOnCompleteListener(new xk5(bi9Var, (byte) 2), shdVar);
                return;
            }
            return;
        }
        shdVar = null;
        j65Var = this;
        if (shdVar == null) {
        }
    }

    public final boolean f() {
        if (this.b) {
            return false;
        }
        aw9 aw9Var = (aw9) zv9.z().b;
        if (aw9Var != null && !aw9Var.b) {
            return false;
        }
        int z = this.h.z(203400000);
        return z == -1 || z == 0;
    }

    public final boolean g(mv2 mv2Var, int i) {
        PendingIntent pendingIntent;
        e65 e65Var = this.f;
        e65Var.getClass();
        Context context = this.e;
        if (!zw5.f(context)) {
            boolean b = mv2Var.b();
            int i2 = mv2Var.b;
            if (b) {
                pendingIntent = mv2Var.c;
            } else {
                pendingIntent = null;
                Intent a = e65Var.a(i2, context, null);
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
                e65Var.g(context, i2, PendingIntent.getActivity(context, 0, intent, tid.a | TLObject.FLAG_27));
                Integer num = mv2Var.e;
                fhd fhdVar = new fhd(num == null ? -1 : num.intValue(), mv2Var.b, System.currentTimeMillis(), context.getPackageName(), false);
                qe4 qe4Var = e65Var.c;
                if (qe4Var == null) {
                    qe4Var = new qe4(context, qe4.n, xo.g, c65.c);
                    e65Var.c = qe4Var;
                }
                aub b2 = bub.b();
                b2.c = new yb4[]{utd.b};
                b2.b = false;
                b2.a = new xid(fhdVar, (byte) 0);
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
        bi9 bi9Var = this.y;
        bi9Var.sendMessage(bi9Var.obtainMessage(5, i, 0, mv2Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:161:0x02ef  */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean handleMessage(Message message) {
        mhd mhdVar;
        boolean z;
        yb4[] f;
        ap apVar = qe4.o;
        int i = message.what;
        pub pubVar = pub.b;
        Context context = this.e;
        bi9 bi9Var = this.y;
        ConcurrentHashMap concurrentHashMap = this.s;
        switch (i) {
            case 1:
                this.a = (int) (true != ((Boolean) message.obj).booleanValue() ? 300000L : 10000L);
                bi9Var.removeMessages(12);
                Iterator it = concurrentHashMap.keySet().iterator();
                while (it.hasNext()) {
                    bi9Var.sendMessageDelayed(bi9Var.obtainMessage(12, (hp) it.next()), this.a);
                }
                return true;
            case 2:
                message.obj.getClass();
                pfc.e();
                return false;
            case 3:
                for (mhd mhdVar2 : concurrentHashMap.values()) {
                    l7f.d(mhdVar2.o.y);
                    mhdVar2.m = null;
                    mhdVar2.o();
                }
                return true;
            case 4:
            case 8:
            case 13:
                xhd xhdVar = (xhd) message.obj;
                d65 d65Var = xhdVar.c;
                pid pidVar = xhdVar.a;
                mhd mhdVar3 = (mhd) concurrentHashMap.get(d65Var.f);
                if (mhdVar3 == null) {
                    mhdVar3 = b(d65Var);
                }
                if (!mhdVar3.b.w() || this.r.get() == xhdVar.b) {
                    mhdVar3.m(pidVar);
                    return true;
                }
                pidVar.a(F);
                mhdVar3.n();
                return true;
            case 5:
                int i2 = message.arg1;
                mv2 mv2Var = (mv2) message.obj;
                Iterator it2 = concurrentHashMap.values().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        mhdVar = (mhd) it2.next();
                        if (mhdVar.i == i2) {
                        }
                    } else {
                        mhdVar = null;
                    }
                }
                if (mhdVar == null) {
                    StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 65);
                    sb.append("Could not find API instance ");
                    sb.append(i2);
                    sb.append(" while trying to fail enqueued calls.");
                    Log.wtf("GoogleApiManager", sb.toString(), new Exception());
                    return true;
                }
                int i3 = mv2Var.b;
                if (i3 != 13) {
                    mhdVar.g(d(mhdVar.c, mv2Var));
                    return true;
                }
                this.f.getClass();
                int i4 = y65.e;
                String d = mv2.d(i3);
                String str = mv2Var.d;
                StringBuilder sb2 = new StringBuilder(d.length() + 69 + String.valueOf(str).length());
                sb2.append("Error resolution was canceled by the user, original error message: ");
                sb2.append(d);
                sb2.append(": ");
                sb2.append(str);
                mhdVar.g(new Status(17, sb2.toString(), null, null));
                return true;
            case 6:
                if (context.getApplicationContext() instanceof Application) {
                    ze0.b((Application) context.getApplicationContext());
                    ze0 ze0Var = ze0.e;
                    ze0Var.a(new lhd(this));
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
                b((d65) message.obj);
                return true;
            case 9:
                if (concurrentHashMap.containsKey(message.obj)) {
                    mhd mhdVar4 = (mhd) concurrentHashMap.get(message.obj);
                    l7f.d(mhdVar4.o.y);
                    if (mhdVar4.k) {
                        mhdVar4.o();
                        return true;
                    }
                }
                return true;
            case 10:
                rt rtVar = this.x;
                rtVar.getClass();
                mt mtVar = new mt(rtVar);
                while (mtVar.hasNext()) {
                    mhd mhdVar5 = (mhd) concurrentHashMap.remove((hp) mtVar.next());
                    if (mhdVar5 != null) {
                        mhdVar5.n();
                    }
                }
                rtVar.clear();
                return true;
            case 11:
                if (concurrentHashMap.containsKey(message.obj)) {
                    mhd mhdVar6 = (mhd) concurrentHashMap.get(message.obj);
                    j65 j65Var = mhdVar6.o;
                    l7f.d(j65Var.y);
                    boolean z2 = mhdVar6.k;
                    if (z2) {
                        if (z2) {
                            j65 j65Var2 = mhdVar6.o;
                            hp hpVar = mhdVar6.c;
                            j65Var2.y.removeMessages(11, hpVar);
                            j65Var2.y.removeMessages(9, hpVar);
                            mhdVar6.k = false;
                        }
                        mhdVar6.g(j65Var.f.c(j65Var.e, f65.a) == 18 ? new Status(21, "Connection timed out waiting for Google Play services update to complete.", null, null) : new Status(22, "API failed to connect while resuming due to an unknown error.", null, null));
                        mhdVar6.b.d("Timing out connection while resuming.");
                        return true;
                    }
                }
                return true;
            case 12:
                if (concurrentHashMap.containsKey(message.obj)) {
                    mhd mhdVar7 = (mhd) concurrentHashMap.get(message.obj);
                    l7f.d(mhdVar7.o.y);
                    z55 z55Var = mhdVar7.b;
                    if (z55Var.q() && mhdVar7.f.isEmpty()) {
                        sgc sgcVar = mhdVar7.d;
                        if (((Map) sgcVar.b).isEmpty() && ((Map) sgcVar.c).isEmpty()) {
                            z55Var.d("Timing out service connection.");
                            return true;
                        }
                        mhdVar7.h();
                    }
                    return true;
                }
                return true;
            case 14:
                message.obj.getClass();
                pfc.e();
                return false;
            case 15:
                nhd nhdVar = (nhd) message.obj;
                if (concurrentHashMap.containsKey(nhdVar.a)) {
                    mhd mhdVar8 = (mhd) concurrentHashMap.get(nhdVar.a);
                    if (mhdVar8.l.contains(nhdVar) && !mhdVar8.k) {
                        if (mhdVar8.b.q()) {
                            mhdVar8.d();
                            return true;
                        }
                        mhdVar8.o();
                        return true;
                    }
                }
                return true;
            case 16:
                nhd nhdVar2 = (nhd) message.obj;
                if (concurrentHashMap.containsKey(nhdVar2.a)) {
                    mhd mhdVar9 = (mhd) concurrentHashMap.get(nhdVar2.a);
                    if (mhdVar9.l.remove(nhdVar2)) {
                        j65 j65Var3 = mhdVar9.o;
                        j65Var3.y.removeMessages(15, nhdVar2);
                        j65Var3.y.removeMessages(16, nhdVar2);
                        yb4 yb4Var = nhdVar2.b;
                        LinkedList<pid> linkedList = mhdVar9.a;
                        ArrayList arrayList = new ArrayList(linkedList.size());
                        for (pid pidVar2 : linkedList) {
                            if ((pidVar2 instanceof uhd) && (f = ((uhd) pidVar2).f(mhdVar9)) != null) {
                                int length = f.length;
                                int i5 = 0;
                                while (true) {
                                    if (i5 >= length) {
                                        break;
                                    }
                                    if (!j6f.a(f[i5], yb4Var)) {
                                        i5++;
                                    } else if (i5 >= 0) {
                                        arrayList.add(pidVar2);
                                    }
                                }
                            }
                        }
                        int size = arrayList.size();
                        for (int i6 = 0; i6 < size; i6++) {
                            pid pidVar3 = (pid) arrayList.get(i6);
                            linkedList.remove(pidVar3);
                            pidVar3.b(new mkc(yb4Var));
                        }
                    }
                }
                return true;
            case 17:
                oub oubVar = this.c;
                if (oubVar != null) {
                    if (oubVar.a > 0 || f()) {
                        qe4 qe4Var = this.d;
                        if (qe4Var == null) {
                            qe4Var = new qe4(context, apVar, pubVar, c65.c);
                            this.d = qe4Var;
                        }
                        qe4Var.i(oubVar);
                    }
                    this.c = null;
                    return true;
                }
                return true;
            case 18:
                thd thdVar = (thd) message.obj;
                long j = thdVar.c;
                sm7 sm7Var = thdVar.a;
                int i7 = thdVar.b;
                if (j == 0) {
                    oub oubVar2 = new oub(i7, Arrays.asList(sm7Var));
                    qe4 qe4Var2 = this.d;
                    if (qe4Var2 == null) {
                        qe4Var2 = new qe4(context, apVar, pubVar, c65.c);
                        this.d = qe4Var2;
                    }
                    qe4Var2.i(oubVar2);
                    return true;
                }
                oub oubVar3 = this.c;
                if (oubVar3 != null) {
                    List list = oubVar3.b;
                    if (oubVar3.a != i7 || (list != null && list.size() >= thdVar.d)) {
                        bi9Var.removeMessages(17);
                        oub oubVar4 = this.c;
                        if (oubVar4 != null) {
                            if (oubVar4.a > 0 || f()) {
                                qe4 qe4Var3 = this.d;
                                if (qe4Var3 == null) {
                                    qe4Var3 = new qe4(context, apVar, pubVar, c65.c);
                                    this.d = qe4Var3;
                                }
                                qe4Var3.i(oubVar4);
                            }
                            this.c = null;
                        }
                    } else {
                        oub oubVar5 = this.c;
                        if (oubVar5.b == null) {
                            oubVar5.b = new ArrayList();
                        }
                        oubVar5.b.add(sm7Var);
                    }
                }
                if (this.c == null) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(sm7Var);
                    this.c = new oub(i7, arrayList2);
                    bi9Var.sendMessageDelayed(bi9Var.obtainMessage(17), j);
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
