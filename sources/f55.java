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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class f55 implements Handler.Callback {
    public static final Status I = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status J = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object K = new Object();
    public static f55 L;
    public volatile boolean H;
    public int a;
    public boolean b;
    public fre c;
    public fd4 d;
    public final Context e;
    public final a55 f;
    public final k49 h;
    public final AtomicInteger n;
    public final AtomicInteger r;
    public final ConcurrentHashMap s;
    public final eu w;
    public final eu x;
    public final od9 y;

    public f55(Context context, Looper looper) {
        a55 a55Var = a55.e;
        this.a = 10000;
        this.b = false;
        this.n = new AtomicInteger(1);
        this.r = new AtomicInteger(0);
        this.s = new ConcurrentHashMap(5, 0.75f, 1);
        this.w = new eu(0);
        this.x = new eu(0);
        this.H = true;
        this.e = context;
        od9 od9Var = new od9(looper, this);
        this.y = od9Var;
        this.f = a55Var;
        this.h = new k49(a55Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = dth.d;
        if (bool == null) {
            bool = Boolean.valueOf(s6i.a() && packageManager.hasSystemFeature("android.hardware.type.automotive"));
            dth.d = bool;
        }
        if (bool.booleanValue()) {
            this.H = false;
        }
        od9Var.sendMessage(od9Var.obtainMessage(6));
    }

    public static void a() {
        synchronized (K) {
            f55 f55Var = L;
            if (f55Var != null) {
                f55Var.r.incrementAndGet();
                od9 od9Var = f55Var.y;
                od9Var.sendMessageAtFrontOfQueue(od9Var.obtainMessage(10));
            }
        }
    }

    public static Status d(vp vpVar, gt2 gt2Var) {
        String str = vpVar.b.c;
        String valueOf = String.valueOf(gt2Var);
        StringBuilder sb = new StringBuilder(str.length() + 63 + valueOf.length());
        sb.append("API: ");
        sb.append(str);
        sb.append(" is not available on this device. Connection failed with: ");
        sb.append(valueOf);
        return new Status(17, sb.toString(), gt2Var.c, gt2Var);
    }

    public static f55 e(Context context) {
        f55 f55Var;
        synchronized (K) {
            f55Var = L;
            if (f55Var == null) {
                Looper looper = pmi.a().getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = a55.d;
                f55 f55Var2 = new f55(applicationContext, looper);
                L = f55Var2;
                f55Var = f55Var2;
            }
        }
        return f55Var;
    }

    public final ofg b(z45 z45Var) {
        vp vpVar = z45Var.f;
        ConcurrentHashMap concurrentHashMap = this.s;
        ofg ofgVar = (ofg) concurrentHashMap.get(vpVar);
        if (ofgVar == null) {
            ofgVar = new ofg(this, z45Var);
            concurrentHashMap.put(vpVar, ofgVar);
        }
        if (ofgVar.b.w()) {
            this.x.add(vpVar);
        }
        ofgVar.o();
        return ofgVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(TaskCompletionSource taskCompletionSource, int i, z45 z45Var) {
        ufg ufgVar;
        f55 f55Var;
        long j;
        long j2;
        if (i == 0) {
            return;
        }
        vp vpVar = z45Var.f;
        if (f()) {
            uq9 uq9Var = (uq9) tq9.g0().b;
            boolean z = true;
            if (uq9Var != null) {
                if (uq9Var.b) {
                    boolean z2 = uq9Var.c;
                    ofg ofgVar = (ofg) this.s.get(vpVar);
                    if (ofgVar != null) {
                        w45 w45Var = ofgVar.b;
                        if (w45Var instanceof bi0) {
                            w45 w45Var2 = w45Var;
                            if (w45Var2.B != null && !w45Var2.r()) {
                                it2 a = ufg.a(ofgVar, w45Var2, i);
                                if (a != null) {
                                    ofgVar.n++;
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
            f55Var = this;
            ufgVar = new ufg(f55Var, i, vpVar, j, j2);
            if (ufgVar == null) {
                Task task = taskCompletionSource.getTask();
                od9 od9Var = f55Var.y;
                Objects.requireNonNull(od9Var);
                task.addOnCompleteListener(new bi5(od9Var, (byte) 2), ufgVar);
                return;
            }
            return;
        }
        ufgVar = null;
        f55Var = this;
        if (ufgVar == null) {
        }
    }

    public final boolean f() {
        if (this.b) {
            return false;
        }
        uq9 uq9Var = (uq9) tq9.g0().b;
        if (uq9Var != null && !uq9Var.b) {
            return false;
        }
        int D0 = this.h.D0(203400000);
        return D0 == -1 || D0 == 0;
    }

    public final boolean g(gt2 gt2Var, int i) {
        PendingIntent pendingIntent;
        a55 a55Var = this.f;
        a55Var.getClass();
        Context context = this.e;
        if (!yt5.f(context)) {
            boolean b = gt2Var.b();
            int i2 = gt2Var.b;
            if (b) {
                pendingIntent = gt2Var.c;
            } else {
                pendingIntent = null;
                Intent a = a55Var.a(i2, context, null);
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
                a55Var.g(context, i2, PendingIntent.getActivity(context, 0, intent, wgg.a | TLObject.FLAG_27));
                Integer num = gt2Var.e;
                hfg hfgVar = new hfg(num == null ? -1 : num.intValue(), gt2Var.b, System.currentTimeMillis(), context.getPackageName(), false);
                fd4 fd4Var = a55Var.c;
                if (fd4Var == null) {
                    fd4Var = new fd4(context, fd4.n, lp.g, y45.c);
                    a55Var.c = fd4Var;
                }
                wqe b2 = xqe.b();
                b2.c = new sa4[]{urg.b};
                b2.b = false;
                b2.a = new m59(hfgVar, (byte) 28);
                fd4Var.e(2, b2.a());
                return true;
            }
        }
        return false;
    }

    public final void h(gt2 gt2Var, int i) {
        if (g(gt2Var, i)) {
            return;
        }
        od9 od9Var = this.y;
        od9Var.sendMessage(od9Var.obtainMessage(5, i, 0, gt2Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:161:0x02ef  */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean handleMessage(Message message) {
        ofg ofgVar;
        boolean z;
        sa4[] f;
        op opVar = fd4.o;
        int i = message.what;
        gre greVar = gre.b;
        Context context = this.e;
        od9 od9Var = this.y;
        ConcurrentHashMap concurrentHashMap = this.s;
        switch (i) {
            case 1:
                this.a = (int) (true != ((Boolean) message.obj).booleanValue() ? 300000L : 10000L);
                od9Var.removeMessages(12);
                Iterator it = concurrentHashMap.keySet().iterator();
                while (it.hasNext()) {
                    od9Var.sendMessageDelayed(od9Var.obtainMessage(12, (vp) it.next()), this.a);
                }
                return true;
            case 2:
                message.obj.getClass();
                v8f.e();
                return false;
            case 3:
                for (ofg ofgVar2 : concurrentHashMap.values()) {
                    z6i.d(ofgVar2.o.y);
                    ofgVar2.m = null;
                    ofgVar2.o();
                }
                return true;
            case 4:
            case 8:
            case 13:
                zfg zfgVar = (zfg) message.obj;
                z45 z45Var = zfgVar.c;
                sgg sggVar = zfgVar.a;
                ofg ofgVar3 = (ofg) concurrentHashMap.get(z45Var.f);
                if (ofgVar3 == null) {
                    ofgVar3 = b(z45Var);
                }
                if (!ofgVar3.b.w() || this.r.get() == zfgVar.b) {
                    ofgVar3.m(sggVar);
                    return true;
                }
                sggVar.a(I);
                ofgVar3.n();
                return true;
            case 5:
                int i2 = message.arg1;
                gt2 gt2Var = (gt2) message.obj;
                Iterator it2 = concurrentHashMap.values().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        ofgVar = (ofg) it2.next();
                        if (ofgVar.i == i2) {
                        }
                    } else {
                        ofgVar = null;
                    }
                }
                if (ofgVar == null) {
                    StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 65);
                    sb.append("Could not find API instance ");
                    sb.append(i2);
                    sb.append(" while trying to fail enqueued calls.");
                    Log.wtf("GoogleApiManager", sb.toString(), new Exception());
                    return true;
                }
                int i3 = gt2Var.b;
                if (i3 != 13) {
                    ofgVar.g(d(ofgVar.c, gt2Var));
                    return true;
                }
                this.f.getClass();
                int i4 = u55.e;
                String e = gt2.e(i3);
                String str = gt2Var.d;
                StringBuilder sb2 = new StringBuilder(e.length() + 69 + String.valueOf(str).length());
                sb2.append("Error resolution was canceled by the user, original error message: ");
                sb2.append(e);
                sb2.append(": ");
                sb2.append(str);
                ofgVar.g(new Status(17, sb2.toString(), null, null));
                return true;
            case 6:
                if (context.getApplicationContext() instanceof Application) {
                    if0.b((Application) context.getApplicationContext());
                    if0 if0Var = if0.e;
                    if0Var.a(new nfg(this));
                    AtomicBoolean atomicBoolean = if0Var.a;
                    AtomicBoolean atomicBoolean2 = if0Var.b;
                    if (!atomicBoolean2.get()) {
                        if (up.J()) {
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
                b((z45) message.obj);
                return true;
            case 9:
                if (concurrentHashMap.containsKey(message.obj)) {
                    ofg ofgVar4 = (ofg) concurrentHashMap.get(message.obj);
                    z6i.d(ofgVar4.o.y);
                    if (ofgVar4.k) {
                        ofgVar4.o();
                        return true;
                    }
                }
                return true;
            case 10:
                eu euVar = this.x;
                euVar.getClass();
                zt ztVar = new zt(euVar);
                while (ztVar.hasNext()) {
                    ofg ofgVar5 = (ofg) concurrentHashMap.remove((vp) ztVar.next());
                    if (ofgVar5 != null) {
                        ofgVar5.n();
                    }
                }
                euVar.clear();
                return true;
            case 11:
                if (concurrentHashMap.containsKey(message.obj)) {
                    ofg ofgVar6 = (ofg) concurrentHashMap.get(message.obj);
                    f55 f55Var = ofgVar6.o;
                    z6i.d(f55Var.y);
                    boolean z2 = ofgVar6.k;
                    if (z2) {
                        if (z2) {
                            f55 f55Var2 = ofgVar6.o;
                            vp vpVar = ofgVar6.c;
                            f55Var2.y.removeMessages(11, vpVar);
                            f55Var2.y.removeMessages(9, vpVar);
                            ofgVar6.k = false;
                        }
                        ofgVar6.g(f55Var.f.c(f55Var.e, b55.a) == 18 ? new Status(21, "Connection timed out waiting for Google Play services update to complete.", null, null) : new Status(22, "API failed to connect while resuming due to an unknown error.", null, null));
                        ofgVar6.b.d("Timing out connection while resuming.");
                        return true;
                    }
                }
                return true;
            case 12:
                if (concurrentHashMap.containsKey(message.obj)) {
                    ofg ofgVar7 = (ofg) concurrentHashMap.get(message.obj);
                    z6i.d(ofgVar7.o.y);
                    w45 w45Var = ofgVar7.b;
                    if (w45Var.q() && ofgVar7.f.isEmpty()) {
                        k49 k49Var = ofgVar7.d;
                        if (((Map) k49Var.b).isEmpty() && ((Map) k49Var.c).isEmpty()) {
                            w45Var.d("Timing out service connection.");
                            return true;
                        }
                        ofgVar7.h();
                    }
                    return true;
                }
                return true;
            case 14:
                message.obj.getClass();
                v8f.e();
                return false;
            case 15:
                pfg pfgVar = (pfg) message.obj;
                if (concurrentHashMap.containsKey(pfgVar.a)) {
                    ofg ofgVar8 = (ofg) concurrentHashMap.get(pfgVar.a);
                    if (ofgVar8.l.contains(pfgVar) && !ofgVar8.k) {
                        if (ofgVar8.b.q()) {
                            ofgVar8.d();
                            return true;
                        }
                        ofgVar8.o();
                        return true;
                    }
                }
                return true;
            case 16:
                pfg pfgVar2 = (pfg) message.obj;
                if (concurrentHashMap.containsKey(pfgVar2.a)) {
                    ofg ofgVar9 = (ofg) concurrentHashMap.get(pfgVar2.a);
                    if (ofgVar9.l.remove(pfgVar2)) {
                        f55 f55Var3 = ofgVar9.o;
                        f55Var3.y.removeMessages(15, pfgVar2);
                        f55Var3.y.removeMessages(16, pfgVar2);
                        sa4 sa4Var = pfgVar2.b;
                        LinkedList<sgg> linkedList = ofgVar9.a;
                        ArrayList arrayList = new ArrayList(linkedList.size());
                        for (sgg sggVar2 : linkedList) {
                            if ((sggVar2 instanceof wfg) && (f = ((wfg) sggVar2).f(ofgVar9)) != null) {
                                int length = f.length;
                                int i5 = 0;
                                while (true) {
                                    if (i5 >= length) {
                                        break;
                                    }
                                    if (!t5i.a(f[i5], sa4Var)) {
                                        i5++;
                                    } else if (i5 >= 0) {
                                        arrayList.add(sggVar2);
                                    }
                                }
                            }
                        }
                        int size = arrayList.size();
                        for (int i6 = 0; i6 < size; i6++) {
                            sgg sggVar3 = (sgg) arrayList.get(i6);
                            linkedList.remove(sggVar3);
                            sggVar3.b(new fhf(sa4Var));
                        }
                    }
                }
                return true;
            case 17:
                fre freVar = this.c;
                if (freVar != null) {
                    if (freVar.a > 0 || f()) {
                        fd4 fd4Var = this.d;
                        if (fd4Var == null) {
                            fd4Var = new fd4(context, opVar, greVar, y45.c);
                            this.d = fd4Var;
                        }
                        fd4Var.i(freVar);
                    }
                    this.c = null;
                    return true;
                }
                return true;
            case 18:
                vfg vfgVar = (vfg) message.obj;
                long j = vfgVar.c;
                pj7 pj7Var = vfgVar.a;
                int i7 = vfgVar.b;
                if (j == 0) {
                    fre freVar2 = new fre(i7, Arrays.asList(pj7Var));
                    fd4 fd4Var2 = this.d;
                    if (fd4Var2 == null) {
                        fd4Var2 = new fd4(context, opVar, greVar, y45.c);
                        this.d = fd4Var2;
                    }
                    fd4Var2.i(freVar2);
                    return true;
                }
                fre freVar3 = this.c;
                if (freVar3 != null) {
                    List list = freVar3.b;
                    if (freVar3.a != i7 || (list != null && list.size() >= vfgVar.d)) {
                        od9Var.removeMessages(17);
                        fre freVar4 = this.c;
                        if (freVar4 != null) {
                            if (freVar4.a > 0 || f()) {
                                fd4 fd4Var3 = this.d;
                                if (fd4Var3 == null) {
                                    fd4Var3 = new fd4(context, opVar, greVar, y45.c);
                                    this.d = fd4Var3;
                                }
                                fd4Var3.i(freVar4);
                            }
                            this.c = null;
                        }
                    } else {
                        fre freVar5 = this.c;
                        if (freVar5.b == null) {
                            freVar5.b = new ArrayList();
                        }
                        freVar5.b.add(pj7Var);
                    }
                }
                if (this.c == null) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(pj7Var);
                    this.c = new fre(i7, arrayList2);
                    od9Var.sendMessageDelayed(od9Var.obtainMessage(17), j);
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
