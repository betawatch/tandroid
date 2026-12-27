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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ac5 implements Handler.Callback {
    public static final Status I = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status J = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object K = new Object();
    public static ac5 L;
    public volatile boolean H;
    public int a;
    public boolean b;
    public mmd c;
    public zi4 d;
    public final Context e;
    public final vb5 f;
    public final m7b h;
    public final AtomicInteger n;
    public final AtomicInteger r;
    public final ConcurrentHashMap s;
    public final ru w;
    public final ru x;
    public final mp9 y;

    public ac5(Context context, Looper looper) {
        vb5 vb5Var = vb5.e;
        this.a = 10000;
        this.b = false;
        this.n = new AtomicInteger(1);
        this.r = new AtomicInteger(0);
        this.s = new ConcurrentHashMap(5, 0.75f, 1);
        this.w = new ru(0);
        this.x = new ru(0);
        this.H = true;
        this.e = context;
        mp9 mp9Var = new mp9(looper, this);
        this.y = mp9Var;
        this.f = vb5Var;
        this.h = new m7b(vb5Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = vog.d;
        if (bool == null) {
            bool = Boolean.valueOf(p2h.a() && packageManager.hasSystemFeature("android.hardware.type.automotive"));
            vog.d = bool;
        }
        if (bool.booleanValue()) {
            this.H = false;
        }
        mp9Var.sendMessage(mp9Var.obtainMessage(6));
    }

    public static void a() {
        synchronized (K) {
            ac5 ac5Var = L;
            if (ac5Var != null) {
                ac5Var.r.incrementAndGet();
                mp9 mp9Var = ac5Var.y;
                mp9Var.sendMessageAtFrontOfQueue(mp9Var.obtainMessage(10));
            }
        }
    }

    public static Status d(gq gqVar, mx2 mx2Var) {
        String str = gqVar.b.c;
        String valueOf = String.valueOf(mx2Var);
        StringBuilder sb = new StringBuilder(str.length() + 63 + valueOf.length());
        sb.append("API: ");
        sb.append(str);
        sb.append(" is not available on this device. Connection failed with: ");
        sb.append(valueOf);
        return new Status(17, sb.toString(), mx2Var.c, mx2Var);
    }

    public static ac5 e(Context context) {
        ac5 ac5Var;
        synchronized (K) {
            ac5Var = L;
            if (ac5Var == null) {
                Looper looper = njh.a().getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = vb5.d;
                ac5 ac5Var2 = new ac5(applicationContext, looper);
                L = ac5Var2;
                ac5Var = ac5Var2;
            }
        }
        return ac5Var;
    }

    public final fcf b(ub5 ub5Var) {
        gq gqVar = ub5Var.f;
        ConcurrentHashMap concurrentHashMap = this.s;
        fcf fcfVar = (fcf) concurrentHashMap.get(gqVar);
        if (fcfVar == null) {
            fcfVar = new fcf(this, ub5Var);
            concurrentHashMap.put(gqVar, fcfVar);
        }
        if (fcfVar.b.w()) {
            this.x.add(gqVar);
        }
        fcfVar.o();
        return fcfVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(TaskCompletionSource taskCompletionSource, int i, ub5 ub5Var) {
        lcf lcfVar;
        ac5 ac5Var;
        long j;
        long j2;
        if (i == 0) {
            return;
        }
        gq gqVar = ub5Var.f;
        if (f()) {
            i3a i3aVar = (i3a) h3a.C().b;
            boolean z = true;
            if (i3aVar != null) {
                if (i3aVar.b) {
                    boolean z2 = i3aVar.c;
                    fcf fcfVar = (fcf) this.s.get(gqVar);
                    if (fcfVar != null) {
                        rb5 rb5Var = fcfVar.b;
                        if (rb5Var instanceof aj0) {
                            rb5 rb5Var2 = rb5Var;
                            if (rb5Var2.B != null && !rb5Var2.r()) {
                                ox2 a = lcf.a(fcfVar, rb5Var2, i);
                                if (a != null) {
                                    fcfVar.n++;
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
            ac5Var = this;
            lcfVar = new lcf(ac5Var, i, gqVar, j, j2);
            if (lcfVar == null) {
                Task task = taskCompletionSource.getTask();
                mp9 mp9Var = ac5Var.y;
                Objects.requireNonNull(mp9Var);
                task.addOnCompleteListener(new nq5(mp9Var, (byte) 2), lcfVar);
                return;
            }
            return;
        }
        lcfVar = null;
        ac5Var = this;
        if (lcfVar == null) {
        }
    }

    public final boolean f() {
        if (this.b) {
            return false;
        }
        i3a i3aVar = (i3a) h3a.C().b;
        if (i3aVar != null && !i3aVar.b) {
            return false;
        }
        int G = this.h.G(203400000);
        return G == -1 || G == 0;
    }

    public final boolean g(mx2 mx2Var, int i) {
        PendingIntent pendingIntent;
        vb5 vb5Var = this.f;
        vb5Var.getClass();
        Context context = this.e;
        if (!u26.f(context)) {
            boolean b = mx2Var.b();
            int i2 = mx2Var.b;
            if (b) {
                pendingIntent = mx2Var.c;
            } else {
                pendingIntent = null;
                Intent a = vb5Var.a(i2, context, null);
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
                vb5Var.g(context, i2, PendingIntent.getActivity(context, 0, intent, mdf.a | TLObject.FLAG_27));
                Integer num = mx2Var.e;
                ybf ybfVar = new ybf(num == null ? -1 : num.intValue(), mx2Var.b, System.currentTimeMillis(), context.getPackageName(), false);
                zi4 zi4Var = vb5Var.c;
                if (zi4Var == null) {
                    zi4Var = new zi4(context, zi4.n, wp.g, tb5.c);
                    vb5Var.c = zi4Var;
                }
                bmd b2 = cmd.b();
                b2.c = new hg4[]{oof.b};
                b2.b = false;
                b2.a = new qr8((Object) ybfVar, (byte) 28);
                zi4Var.e(2, b2.a());
                return true;
            }
        }
        return false;
    }

    public final void h(mx2 mx2Var, int i) {
        if (g(mx2Var, i)) {
            return;
        }
        mp9 mp9Var = this.y;
        mp9Var.sendMessage(mp9Var.obtainMessage(5, i, 0, mx2Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:161:0x02ef  */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean handleMessage(Message message) {
        fcf fcfVar;
        boolean z;
        hg4[] f;
        zp zpVar = zi4.o;
        int i = message.what;
        nmd nmdVar = nmd.b;
        Context context = this.e;
        mp9 mp9Var = this.y;
        ConcurrentHashMap concurrentHashMap = this.s;
        switch (i) {
            case 1:
                this.a = (int) (true != ((Boolean) message.obj).booleanValue() ? 300000L : 10000L);
                mp9Var.removeMessages(12);
                Iterator it = concurrentHashMap.keySet().iterator();
                while (it.hasNext()) {
                    mp9Var.sendMessageDelayed(mp9Var.obtainMessage(12, (gq) it.next()), this.a);
                }
                return true;
            case 2:
                message.obj.getClass();
                mvd.f();
                return false;
            case 3:
                for (fcf fcfVar2 : concurrentHashMap.values()) {
                    t2h.d(fcfVar2.o.y);
                    fcfVar2.m = null;
                    fcfVar2.o();
                }
                return true;
            case 4:
            case 8:
            case 13:
                qcf qcfVar = (qcf) message.obj;
                ub5 ub5Var = qcfVar.c;
                idf idfVar = qcfVar.a;
                fcf fcfVar3 = (fcf) concurrentHashMap.get(ub5Var.f);
                if (fcfVar3 == null) {
                    fcfVar3 = b(ub5Var);
                }
                if (!fcfVar3.b.w() || this.r.get() == qcfVar.b) {
                    fcfVar3.m(idfVar);
                    return true;
                }
                idfVar.a(I);
                fcfVar3.n();
                return true;
            case 5:
                int i2 = message.arg1;
                mx2 mx2Var = (mx2) message.obj;
                Iterator it2 = concurrentHashMap.values().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        fcfVar = (fcf) it2.next();
                        if (fcfVar.i == i2) {
                        }
                    } else {
                        fcfVar = null;
                    }
                }
                if (fcfVar == null) {
                    StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 65);
                    sb.append("Could not find API instance ");
                    sb.append(i2);
                    sb.append(" while trying to fail enqueued calls.");
                    Log.wtf("GoogleApiManager", sb.toString(), new Exception());
                    return true;
                }
                int i3 = mx2Var.b;
                if (i3 != 13) {
                    fcfVar.g(d(fcfVar.c, mx2Var));
                    return true;
                }
                this.f.getClass();
                int i4 = qc5.e;
                String e = mx2.e(i3);
                String str = mx2Var.d;
                StringBuilder sb2 = new StringBuilder(e.length() + 69 + String.valueOf(str).length());
                sb2.append("Error resolution was canceled by the user, original error message: ");
                sb2.append(e);
                sb2.append(": ");
                sb2.append(str);
                fcfVar.g(new Status(17, sb2.toString(), null, null));
                return true;
            case 6:
                if (context.getApplicationContext() instanceof Application) {
                    hg0.b((Application) context.getApplicationContext());
                    hg0 hg0Var = hg0.e;
                    hg0Var.a(new ecf(this));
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
                b((ub5) message.obj);
                return true;
            case 9:
                if (concurrentHashMap.containsKey(message.obj)) {
                    fcf fcfVar4 = (fcf) concurrentHashMap.get(message.obj);
                    t2h.d(fcfVar4.o.y);
                    if (fcfVar4.k) {
                        fcfVar4.o();
                        return true;
                    }
                }
                return true;
            case 10:
                ru ruVar = this.x;
                ruVar.getClass();
                mu muVar = new mu(ruVar);
                while (muVar.hasNext()) {
                    fcf fcfVar5 = (fcf) concurrentHashMap.remove((gq) muVar.next());
                    if (fcfVar5 != null) {
                        fcfVar5.n();
                    }
                }
                ruVar.clear();
                return true;
            case 11:
                if (concurrentHashMap.containsKey(message.obj)) {
                    fcf fcfVar6 = (fcf) concurrentHashMap.get(message.obj);
                    ac5 ac5Var = fcfVar6.o;
                    t2h.d(ac5Var.y);
                    boolean z2 = fcfVar6.k;
                    if (z2) {
                        if (z2) {
                            ac5 ac5Var2 = fcfVar6.o;
                            gq gqVar = fcfVar6.c;
                            ac5Var2.y.removeMessages(11, gqVar);
                            ac5Var2.y.removeMessages(9, gqVar);
                            fcfVar6.k = false;
                        }
                        fcfVar6.g(ac5Var.f.c(ac5Var.e, wb5.a) == 18 ? new Status(21, "Connection timed out waiting for Google Play services update to complete.", null, null) : new Status(22, "API failed to connect while resuming due to an unknown error.", null, null));
                        fcfVar6.b.d("Timing out connection while resuming.");
                        return true;
                    }
                }
                return true;
            case 12:
                if (concurrentHashMap.containsKey(message.obj)) {
                    fcf fcfVar7 = (fcf) concurrentHashMap.get(message.obj);
                    t2h.d(fcfVar7.o.y);
                    rb5 rb5Var = fcfVar7.b;
                    if (rb5Var.q() && fcfVar7.f.isEmpty()) {
                        m7b m7bVar = fcfVar7.d;
                        if (((Map) m7bVar.b).isEmpty() && ((Map) m7bVar.c).isEmpty()) {
                            rb5Var.d("Timing out service connection.");
                            return true;
                        }
                        fcfVar7.h();
                    }
                    return true;
                }
                return true;
            case 14:
                message.obj.getClass();
                mvd.f();
                return false;
            case 15:
                gcf gcfVar = (gcf) message.obj;
                if (concurrentHashMap.containsKey(gcfVar.a)) {
                    fcf fcfVar8 = (fcf) concurrentHashMap.get(gcfVar.a);
                    if (fcfVar8.l.contains(gcfVar) && !fcfVar8.k) {
                        if (fcfVar8.b.q()) {
                            fcfVar8.d();
                            return true;
                        }
                        fcfVar8.o();
                        return true;
                    }
                }
                return true;
            case 16:
                gcf gcfVar2 = (gcf) message.obj;
                if (concurrentHashMap.containsKey(gcfVar2.a)) {
                    fcf fcfVar9 = (fcf) concurrentHashMap.get(gcfVar2.a);
                    if (fcfVar9.l.remove(gcfVar2)) {
                        ac5 ac5Var3 = fcfVar9.o;
                        ac5Var3.y.removeMessages(15, gcfVar2);
                        ac5Var3.y.removeMessages(16, gcfVar2);
                        hg4 hg4Var = gcfVar2.b;
                        LinkedList<idf> linkedList = fcfVar9.a;
                        ArrayList arrayList = new ArrayList(linkedList.size());
                        for (idf idfVar2 : linkedList) {
                            if ((idfVar2 instanceof ncf) && (f = ((ncf) idfVar2).f(fcfVar9)) != null) {
                                int length = f.length;
                                int i5 = 0;
                                while (true) {
                                    if (i5 >= length) {
                                        break;
                                    }
                                    if (!m1h.a(f[i5], hg4Var)) {
                                        i5++;
                                    } else if (i5 >= 0) {
                                        arrayList.add(idfVar2);
                                    }
                                }
                            }
                        }
                        int size = arrayList.size();
                        for (int i6 = 0; i6 < size; i6++) {
                            idf idfVar3 = (idf) arrayList.get(i6);
                            linkedList.remove(idfVar3);
                            idfVar3.b(new gde(hg4Var));
                        }
                    }
                }
                return true;
            case 17:
                mmd mmdVar = this.c;
                if (mmdVar != null) {
                    if (mmdVar.a > 0 || f()) {
                        zi4 zi4Var = this.d;
                        if (zi4Var == null) {
                            zi4Var = new zi4(context, zpVar, nmdVar, tb5.c);
                            this.d = zi4Var;
                        }
                        zi4Var.i(mmdVar);
                    }
                    this.c = null;
                    return true;
                }
                return true;
            case 18:
                mcf mcfVar = (mcf) message.obj;
                long j = mcfVar.c;
                ft7 ft7Var = mcfVar.a;
                int i7 = mcfVar.b;
                if (j == 0) {
                    mmd mmdVar2 = new mmd(i7, Arrays.asList(ft7Var));
                    zi4 zi4Var2 = this.d;
                    if (zi4Var2 == null) {
                        zi4Var2 = new zi4(context, zpVar, nmdVar, tb5.c);
                        this.d = zi4Var2;
                    }
                    zi4Var2.i(mmdVar2);
                    return true;
                }
                mmd mmdVar3 = this.c;
                if (mmdVar3 != null) {
                    List list = mmdVar3.b;
                    if (mmdVar3.a != i7 || (list != null && list.size() >= mcfVar.d)) {
                        mp9Var.removeMessages(17);
                        mmd mmdVar4 = this.c;
                        if (mmdVar4 != null) {
                            if (mmdVar4.a > 0 || f()) {
                                zi4 zi4Var3 = this.d;
                                if (zi4Var3 == null) {
                                    zi4Var3 = new zi4(context, zpVar, nmdVar, tb5.c);
                                    this.d = zi4Var3;
                                }
                                zi4Var3.i(mmdVar4);
                            }
                            this.c = null;
                        }
                    } else {
                        mmd mmdVar5 = this.c;
                        if (mmdVar5.b == null) {
                            mmdVar5.b = new ArrayList();
                        }
                        mmdVar5.b.add(ft7Var);
                    }
                }
                if (this.c == null) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(ft7Var);
                    this.c = new mmd(i7, arrayList2);
                    mp9Var.sendMessageDelayed(mp9Var.obtainMessage(17), j);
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
