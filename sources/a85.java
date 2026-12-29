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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class a85 implements Handler.Callback {
    public static final Status I = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status J = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object K = new Object();
    public static a85 L;
    public volatile boolean H;
    public int a;
    public boolean b;
    public die c;
    public if4 d;
    public final Context e;
    public final v75 f;
    public final uk9 h;
    public final AtomicInteger n;
    public final AtomicInteger r;
    public final ConcurrentHashMap s;
    public final du w;
    public final du x;
    public final yi9 y;

    public a85(Context context, Looper looper) {
        v75 v75Var = v75.e;
        this.a = 10000;
        this.b = false;
        this.n = new AtomicInteger(1);
        this.r = new AtomicInteger(0);
        this.s = new ConcurrentHashMap(5, 0.75f, 1);
        this.w = new du(0);
        this.x = new du(0);
        this.H = true;
        this.e = context;
        yi9 yi9Var = new yi9(looper, this);
        this.y = yi9Var;
        this.f = v75Var;
        this.h = new uk9(v75Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = rkh.d;
        if (bool == null) {
            bool = Boolean.valueOf(kyh.a() && packageManager.hasSystemFeature("android.hardware.type.automotive"));
            rkh.d = bool;
        }
        if (bool.booleanValue()) {
            this.H = false;
        }
        yi9Var.sendMessage(yi9Var.obtainMessage(6));
    }

    public static void a() {
        synchronized (K) {
            a85 a85Var = L;
            if (a85Var != null) {
                a85Var.r.incrementAndGet();
                yi9 yi9Var = a85Var.y;
                yi9Var.sendMessageAtFrontOfQueue(yi9Var.obtainMessage(10));
            }
        }
    }

    public static Status d(tp tpVar, wu2 wu2Var) {
        String str = tpVar.b.c;
        String valueOf = String.valueOf(wu2Var);
        StringBuilder sb = new StringBuilder(str.length() + 63 + valueOf.length());
        sb.append("API: ");
        sb.append(str);
        sb.append(" is not available on this device. Connection failed with: ");
        sb.append(valueOf);
        return new Status(17, sb.toString(), wu2Var.c, wu2Var);
    }

    public static a85 e(Context context) {
        a85 a85Var;
        synchronized (K) {
            a85Var = L;
            if (a85Var == null) {
                Looper looper = efi.a().getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = v75.d;
                a85 a85Var2 = new a85(applicationContext, looper);
                L = a85Var2;
                a85Var = a85Var2;
            }
        }
        return a85Var;
    }

    public final y7g b(u75 u75Var) {
        tp tpVar = u75Var.f;
        ConcurrentHashMap concurrentHashMap = this.s;
        y7g y7gVar = (y7g) concurrentHashMap.get(tpVar);
        if (y7gVar == null) {
            y7gVar = new y7g(this, u75Var);
            concurrentHashMap.put(tpVar, y7gVar);
        }
        if (y7gVar.b.w()) {
            this.x.add(tpVar);
        }
        y7gVar.o();
        return y7gVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(TaskCompletionSource taskCompletionSource, int i, u75 u75Var) {
        e8g e8gVar;
        a85 a85Var;
        long j;
        long j2;
        if (i == 0) {
            return;
        }
        tp tpVar = u75Var.f;
        if (f()) {
            tw9 tw9Var = (tw9) sw9.I0().b;
            boolean z = true;
            if (tw9Var != null) {
                if (tw9Var.b) {
                    boolean z2 = tw9Var.c;
                    y7g y7gVar = (y7g) this.s.get(tpVar);
                    if (y7gVar != null) {
                        q75 q75Var = y7gVar.b;
                        if (q75Var instanceof hi0) {
                            q75 q75Var2 = q75Var;
                            if (q75Var2.B != null && !q75Var2.r()) {
                                yu2 a = e8g.a(y7gVar, q75Var2, i);
                                if (a != null) {
                                    y7gVar.n++;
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
            a85Var = this;
            e8gVar = new e8g(a85Var, i, tpVar, j, j2);
            if (e8gVar == null) {
                Task task = taskCompletionSource.getTask();
                yi9 yi9Var = a85Var.y;
                Objects.requireNonNull(yi9Var);
                task.addOnCompleteListener(new dl5(yi9Var, (byte) 2), e8gVar);
                return;
            }
            return;
        }
        e8gVar = null;
        a85Var = this;
        if (e8gVar == null) {
        }
    }

    public final boolean f() {
        if (this.b) {
            return false;
        }
        tw9 tw9Var = (tw9) sw9.I0().b;
        if (tw9Var != null && !tw9Var.b) {
            return false;
        }
        int Q0 = this.h.Q0(203400000);
        return Q0 == -1 || Q0 == 0;
    }

    public final boolean g(wu2 wu2Var, int i) {
        PendingIntent pendingIntent;
        v75 v75Var = this.f;
        v75Var.getClass();
        Context context = this.e;
        if (!ix5.f(context)) {
            boolean b = wu2Var.b();
            int i2 = wu2Var.b;
            if (b) {
                pendingIntent = wu2Var.c;
            } else {
                pendingIntent = null;
                Intent a = v75Var.a(i2, context, null);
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
                v75Var.g(context, i2, PendingIntent.getActivity(context, 0, intent, f9g.a | TLObject.FLAG_27));
                Integer num = wu2Var.e;
                r7g r7gVar = new r7g(num == null ? -1 : num.intValue(), wu2Var.b, System.currentTimeMillis(), context.getPackageName(), false);
                if4 if4Var = v75Var.c;
                if (if4Var == null) {
                    if4Var = new if4(context, if4.n, jp.g, t75.c);
                    v75Var.c = if4Var;
                }
                the b2 = uhe.b();
                b2.c = new tc4[]{dkg.b};
                b2.b = false;
                b2.a = new whe(r7gVar, (byte) 9);
                if4Var.e(2, b2.a());
                return true;
            }
        }
        return false;
    }

    public final void h(wu2 wu2Var, int i) {
        if (g(wu2Var, i)) {
            return;
        }
        yi9 yi9Var = this.y;
        yi9Var.sendMessage(yi9Var.obtainMessage(5, i, 0, wu2Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:161:0x02ef  */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean handleMessage(Message message) {
        y7g y7gVar;
        boolean z;
        tc4[] f;
        mp mpVar = if4.o;
        int i = message.what;
        eie eieVar = eie.b;
        Context context = this.e;
        yi9 yi9Var = this.y;
        ConcurrentHashMap concurrentHashMap = this.s;
        switch (i) {
            case 1:
                this.a = (int) (true != ((Boolean) message.obj).booleanValue() ? 300000L : 10000L);
                yi9Var.removeMessages(12);
                Iterator it = concurrentHashMap.keySet().iterator();
                while (it.hasNext()) {
                    yi9Var.sendMessageDelayed(yi9Var.obtainMessage(12, (tp) it.next()), this.a);
                }
                return true;
            case 2:
                message.obj.getClass();
                cze.e();
                return false;
            case 3:
                for (y7g y7gVar2 : concurrentHashMap.values()) {
                    ryh.d(y7gVar2.o.y);
                    y7gVar2.m = null;
                    y7gVar2.o();
                }
                return true;
            case 4:
            case 8:
            case 13:
                j8g j8gVar = (j8g) message.obj;
                u75 u75Var = j8gVar.c;
                b9g b9gVar = j8gVar.a;
                y7g y7gVar3 = (y7g) concurrentHashMap.get(u75Var.f);
                if (y7gVar3 == null) {
                    y7gVar3 = b(u75Var);
                }
                if (!y7gVar3.b.w() || this.r.get() == j8gVar.b) {
                    y7gVar3.m(b9gVar);
                    return true;
                }
                b9gVar.a(I);
                y7gVar3.n();
                return true;
            case 5:
                int i2 = message.arg1;
                wu2 wu2Var = (wu2) message.obj;
                Iterator it2 = concurrentHashMap.values().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        y7gVar = (y7g) it2.next();
                        if (y7gVar.i == i2) {
                        }
                    } else {
                        y7gVar = null;
                    }
                }
                if (y7gVar == null) {
                    StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 65);
                    sb.append("Could not find API instance ");
                    sb.append(i2);
                    sb.append(" while trying to fail enqueued calls.");
                    Log.wtf("GoogleApiManager", sb.toString(), new Exception());
                    return true;
                }
                int i3 = wu2Var.b;
                if (i3 != 13) {
                    y7gVar.g(d(y7gVar.c, wu2Var));
                    return true;
                }
                this.f.getClass();
                int i4 = p85.e;
                String e = wu2.e(i3);
                String str = wu2Var.d;
                StringBuilder sb2 = new StringBuilder(e.length() + 69 + String.valueOf(str).length());
                sb2.append("Error resolution was canceled by the user, original error message: ");
                sb2.append(e);
                sb2.append(": ");
                sb2.append(str);
                y7gVar.g(new Status(17, sb2.toString(), null, null));
                return true;
            case 6:
                if (context.getApplicationContext() instanceof Application) {
                    of0.b((Application) context.getApplicationContext());
                    of0 of0Var = of0.e;
                    of0Var.a(new x7g(this));
                    AtomicBoolean atomicBoolean = of0Var.a;
                    AtomicBoolean atomicBoolean2 = of0Var.b;
                    if (!atomicBoolean2.get()) {
                        if (sp.H()) {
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
                b((u75) message.obj);
                return true;
            case 9:
                if (concurrentHashMap.containsKey(message.obj)) {
                    y7g y7gVar4 = (y7g) concurrentHashMap.get(message.obj);
                    ryh.d(y7gVar4.o.y);
                    if (y7gVar4.k) {
                        y7gVar4.o();
                        return true;
                    }
                }
                return true;
            case 10:
                du duVar = this.x;
                duVar.getClass();
                yt ytVar = new yt(duVar);
                while (ytVar.hasNext()) {
                    y7g y7gVar5 = (y7g) concurrentHashMap.remove((tp) ytVar.next());
                    if (y7gVar5 != null) {
                        y7gVar5.n();
                    }
                }
                duVar.clear();
                return true;
            case 11:
                if (concurrentHashMap.containsKey(message.obj)) {
                    y7g y7gVar6 = (y7g) concurrentHashMap.get(message.obj);
                    a85 a85Var = y7gVar6.o;
                    ryh.d(a85Var.y);
                    boolean z2 = y7gVar6.k;
                    if (z2) {
                        if (z2) {
                            a85 a85Var2 = y7gVar6.o;
                            tp tpVar = y7gVar6.c;
                            a85Var2.y.removeMessages(11, tpVar);
                            a85Var2.y.removeMessages(9, tpVar);
                            y7gVar6.k = false;
                        }
                        y7gVar6.g(a85Var.f.c(a85Var.e, w75.a) == 18 ? new Status(21, "Connection timed out waiting for Google Play services update to complete.", null, null) : new Status(22, "API failed to connect while resuming due to an unknown error.", null, null));
                        y7gVar6.b.d("Timing out connection while resuming.");
                        return true;
                    }
                }
                return true;
            case 12:
                if (concurrentHashMap.containsKey(message.obj)) {
                    y7g y7gVar7 = (y7g) concurrentHashMap.get(message.obj);
                    ryh.d(y7gVar7.o.y);
                    q75 q75Var = y7gVar7.b;
                    if (q75Var.q() && y7gVar7.f.isEmpty()) {
                        uk9 uk9Var = y7gVar7.d;
                        if (((Map) uk9Var.b).isEmpty() && ((Map) uk9Var.c).isEmpty()) {
                            q75Var.d("Timing out service connection.");
                            return true;
                        }
                        y7gVar7.h();
                    }
                    return true;
                }
                return true;
            case 14:
                message.obj.getClass();
                cze.e();
                return false;
            case 15:
                z7g z7gVar = (z7g) message.obj;
                if (concurrentHashMap.containsKey(z7gVar.a)) {
                    y7g y7gVar8 = (y7g) concurrentHashMap.get(z7gVar.a);
                    if (y7gVar8.l.contains(z7gVar) && !y7gVar8.k) {
                        if (y7gVar8.b.q()) {
                            y7gVar8.d();
                            return true;
                        }
                        y7gVar8.o();
                        return true;
                    }
                }
                return true;
            case 16:
                z7g z7gVar2 = (z7g) message.obj;
                if (concurrentHashMap.containsKey(z7gVar2.a)) {
                    y7g y7gVar9 = (y7g) concurrentHashMap.get(z7gVar2.a);
                    if (y7gVar9.l.remove(z7gVar2)) {
                        a85 a85Var3 = y7gVar9.o;
                        a85Var3.y.removeMessages(15, z7gVar2);
                        a85Var3.y.removeMessages(16, z7gVar2);
                        tc4 tc4Var = z7gVar2.b;
                        LinkedList<b9g> linkedList = y7gVar9.a;
                        ArrayList arrayList = new ArrayList(linkedList.size());
                        for (b9g b9gVar2 : linkedList) {
                            if ((b9gVar2 instanceof g8g) && (f = ((g8g) b9gVar2).f(y7gVar9)) != null) {
                                int length = f.length;
                                int i5 = 0;
                                while (true) {
                                    if (i5 >= length) {
                                        break;
                                    }
                                    if (!kxh.a(f[i5], tc4Var)) {
                                        i5++;
                                    } else if (i5 >= 0) {
                                        arrayList.add(b9gVar2);
                                    }
                                }
                            }
                        }
                        int size = arrayList.size();
                        for (int i6 = 0; i6 < size; i6++) {
                            b9g b9gVar3 = (b9g) arrayList.get(i6);
                            linkedList.remove(b9gVar3);
                            b9gVar3.b(new b9f(tc4Var));
                        }
                    }
                }
                return true;
            case 17:
                die dieVar = this.c;
                if (dieVar != null) {
                    if (dieVar.a > 0 || f()) {
                        if4 if4Var = this.d;
                        if (if4Var == null) {
                            if4Var = new if4(context, mpVar, eieVar, t75.c);
                            this.d = if4Var;
                        }
                        if4Var.i(dieVar);
                    }
                    this.c = null;
                    return true;
                }
                return true;
            case 18:
                f8g f8gVar = (f8g) message.obj;
                long j = f8gVar.c;
                vn7 vn7Var = f8gVar.a;
                int i7 = f8gVar.b;
                if (j == 0) {
                    die dieVar2 = new die(i7, Arrays.asList(vn7Var));
                    if4 if4Var2 = this.d;
                    if (if4Var2 == null) {
                        if4Var2 = new if4(context, mpVar, eieVar, t75.c);
                        this.d = if4Var2;
                    }
                    if4Var2.i(dieVar2);
                    return true;
                }
                die dieVar3 = this.c;
                if (dieVar3 != null) {
                    List list = dieVar3.b;
                    if (dieVar3.a != i7 || (list != null && list.size() >= f8gVar.d)) {
                        yi9Var.removeMessages(17);
                        die dieVar4 = this.c;
                        if (dieVar4 != null) {
                            if (dieVar4.a > 0 || f()) {
                                if4 if4Var3 = this.d;
                                if (if4Var3 == null) {
                                    if4Var3 = new if4(context, mpVar, eieVar, t75.c);
                                    this.d = if4Var3;
                                }
                                if4Var3.i(dieVar4);
                            }
                            this.c = null;
                        }
                    } else {
                        die dieVar5 = this.c;
                        if (dieVar5.b == null) {
                            dieVar5.b = new ArrayList();
                        }
                        dieVar5.b.add(vn7Var);
                    }
                }
                if (this.c == null) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(vn7Var);
                    this.c = new die(i7, arrayList2);
                    yi9Var.sendMessageDelayed(yi9Var.obtainMessage(17), j);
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
