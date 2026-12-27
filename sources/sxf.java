// default package

import android.content.Intent;
import android.graphics.Typeface;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import android.util.SparseArray;
import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.WearAuthListenerService;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class sxf implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;
    public final Object c;

    public /* synthetic */ sxf(nk0 nk0Var, ey2 ey2Var, dy2 dy2Var) {
        this.a = (byte) 15;
        this.b = nk0Var;
        this.c = ey2Var;
    }

    private final void a() {
        IBinder iBinder = (IBinder) this.c;
        ejh ejhVar = (ejh) this.b;
        synchronized (ejhVar) {
            if (iBinder == null) {
                ejhVar.b("Null service connection");
                return;
            }
            try {
                ejhVar.c = new l8b(iBinder);
                ejhVar.a = (byte) 2;
                ((ScheduledExecutorService) ejhVar.f.c).execute(new nyg(ejhVar, (byte) 1));
            } catch (RemoteException e) {
                ejhVar.b(e.getMessage());
            }
        }
    }

    private final void b() {
        wmh wmhVar = (wmh) this.c;
        ejh ejhVar = (ejh) this.b;
        int i = wmhVar.a;
        synchronized (ejhVar) {
            SparseArray sparseArray = ejhVar.e;
            wmh wmhVar2 = (wmh) sparseArray.get(i);
            if (wmhVar2 != null) {
                StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 20);
                sb.append("Timing out request: ");
                sb.append(i);
                Log.w("MessengerIpcClient", sb.toString());
                sparseArray.remove(i);
                wmhVar2.c(new n60("Timed out waiting for response", null));
                ejhVar.d();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0049, code lost:
    
        r1 = r1 | java.lang.Thread.interrupted();
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x004b, code lost:
    
        ((java.lang.Runnable) r10.b).run();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0073, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0074, code lost:
    
        r10.b = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0076, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0053, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0054, code lost:
    
        wqa.f.log(java.util.logging.Level.SEVERE, "Exception while executing runnable " + ((java.lang.Runnable) r10.b), (java.lang.Throwable) r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c() {
        boolean z = false;
        boolean z2 = false;
        while (true) {
            try {
                synchronized (((wqa) this.c).b) {
                    if (!z) {
                        wqa wqaVar = (wqa) this.c;
                        if (wqaVar.c != 4) {
                            wqaVar.d++;
                            wqaVar.c = 4;
                            z = true;
                        }
                    }
                    Runnable runnable = (Runnable) ((wqa) this.c).b.poll();
                    this.b = runnable;
                    if (runnable == null) {
                        ((wqa) this.c).c = 1;
                    }
                }
                if (!z2) {
                    return;
                }
                this.b = null;
            } finally {
                if (z2) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Throwable d;
        boolean z;
        Object[] objArr = null;
        int i = 0;
        int i2 = 0;
        switch (this.a) {
            case 0:
                je8 je8Var = (je8) this.c;
                wyf wyfVar = (wyf) this.b;
                if ((wyfVar instanceof zvf) && (d = ((zvf) wyfVar).d()) != null) {
                    je8Var.c(d);
                    return;
                }
                try {
                    if (!wyfVar.isDone()) {
                        throw new IllegalStateException(cdh.a("Future was expected to be done: %s", wyfVar));
                    }
                    while (true) {
                        try {
                            Object obj = wyfVar.get();
                            if (objArr != null) {
                                Thread.currentThread().interrupt();
                            }
                            Integer num = (Integer) obj;
                            int intValue = num.intValue();
                            juf jufVar = (juf) je8Var.e;
                            if (intValue <= 0) {
                                ((Runnable) je8Var.d).run();
                                return;
                            }
                            byte b = je8Var.b;
                            yk0 a = pvf.a(num.intValue(), "Billing override value was set by a license tester.");
                            jufVar.E(93, b, a);
                            ((gy2) je8Var.c).accept(a);
                            return;
                        } catch (InterruptedException unused) {
                            objArr = 1;
                        } catch (Throwable th) {
                            if (objArr != null) {
                                Thread.currentThread().interrupt();
                            }
                            throw th;
                        }
                    }
                } catch (ExecutionException e) {
                    je8Var.c(e.getCause());
                    return;
                } catch (Throwable th2) {
                    je8Var.c(th2);
                    return;
                }
                break;
            case 1:
                ((r9) this.b).a = this.c;
                return;
            case 2:
                Object obj2 = this.c;
                Object obj3 = this.b;
                try {
                    Method method = s9.d;
                    if (method != null) {
                        method.invoke(obj3, obj2, Boolean.FALSE, "AppCompat recreation");
                    } else {
                        s9.e.invoke(obj3, obj2, Boolean.FALSE);
                    }
                    return;
                } catch (RuntimeException e2) {
                    if (e2.getClass() == RuntimeException.class && e2.getMessage() != null && e2.getMessage().startsWith("Unable to stop")) {
                        throw e2;
                    }
                    return;
                } catch (Throwable th3) {
                    Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th3);
                    return;
                }
            case 3:
                ((hs) ((c89) this.b).b).l((Typeface) this.c);
                return;
            case 4:
                ye2 ye2Var = (ye2) this.c;
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj4 = arrayList.get(i2);
                    i2++;
                    ye2Var.B((jh3) obj4);
                }
                arrayList.clear();
                ye2Var.v.remove(arrayList);
                return;
            case 5:
                ((td1) this.b).C((nq5) this.c);
                return;
            case 6:
                lh6 lh6Var = (lh6) this.c;
                f23 f23Var = lh6Var.d;
                while (true) {
                    try {
                        ((Runnable) this.b).run();
                    } catch (Throwable th4) {
                        bng.a(p94.a, th4);
                    }
                    Runnable i3 = lh6Var.i();
                    if (i3 == null) {
                        return;
                    }
                    this.b = i3;
                    i++;
                    if (i >= 16 && f23Var.e(lh6Var)) {
                        f23Var.d(lh6Var, this);
                        return;
                    }
                }
                break;
            case 7:
                oz ozVar = (oz) this.c;
                Object obj5 = this.b;
                boolean z2 = ozVar.c.get();
                zff zffVar = ozVar.e;
                if (z2) {
                    if (zffVar.h == ozVar) {
                        SystemClock.uptimeMillis();
                        zffVar.h = null;
                        zffVar.a();
                    }
                } else if (zffVar.g != ozVar) {
                    if (zffVar.h == ozVar) {
                        SystemClock.uptimeMillis();
                        zffVar.h = null;
                        zffVar.a();
                    }
                } else if (!zffVar.c) {
                    SystemClock.uptimeMillis();
                    zffVar.g = null;
                    tn6 tn6Var = zffVar.a;
                    if (tn6Var != null) {
                        if (Looper.myLooper() == Looper.getMainLooper()) {
                            tn6Var.i(obj5);
                        } else {
                            tn6Var.g(obj5);
                        }
                    }
                }
                ozVar.b = 3;
                return;
            case 8:
                ((td1) this.c).C((kc4) this.b);
                return;
            case 9:
                try {
                    c();
                    return;
                } catch (Error e3) {
                    synchronized (((wqa) this.c).b) {
                        ((wqa) this.c).c = 1;
                        throw e3;
                    }
                }
            case 10:
                zu9 zu9Var = (zu9) this.c;
                try {
                    ((zu9) this.b).get();
                    zu9Var.k(null);
                    return;
                } catch (Exception e4) {
                    zu9Var.l(e4);
                    return;
                }
            case 11:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl = (ShortcutInfoCompatSaverImpl) this.c;
                shortcutInfoCompatSaverImpl.b.clear();
                pu puVar = shortcutInfoCompatSaverImpl.c;
                Iterator it = ((iu) puVar.values()).iterator();
                while (it.hasNext()) {
                    ((xk6) it.next()).cancel(false);
                }
                puVar.clear();
                shortcutInfoCompatSaverImpl.h((zu9) this.b);
                return;
            case 12:
                if (((zu9) this.b).a instanceof u3) {
                    return;
                }
                try {
                    ((Runnable) this.c).run();
                    ((zu9) this.b).k(null);
                    return;
                } catch (Exception e5) {
                    ((zu9) this.b).l(e5);
                    return;
                }
            case 13:
                al6 al6Var = (al6) this.b;
                zk6 zk6Var = (zk6) this.c;
                yk6 yk6Var = al6Var.b;
                if (yk6Var != null) {
                    zk6Var.i(yk6Var.a);
                    return;
                }
                return;
            case 14:
                nk0 nk0Var = (nk0) this.b;
                yk0 yk0Var = (yk0) this.c;
                vk0 vk0Var = (vk0) nk0Var.f.c;
                xk0 xk0Var = nk0Var.f;
                if (vk0Var != null) {
                    ((vk0) xk0Var.c).m(yk0Var, null, null);
                    return;
                } else {
                    vsf.h("BillingClient", "No valid listener is set in BroadcastManager");
                    return;
                }
            case 15:
                nk0 nk0Var2 = (nk0) this.b;
                ey2 ey2Var = (ey2) this.c;
                yk0 yk0Var2 = pvf.i;
                nk0Var2.x(24, 4, yk0Var2);
                ey2Var.e(yk0Var2);
                return;
            case 16:
                nk0 nk0Var3 = (nk0) this.b;
                vf9 vf9Var = (vf9) this.c;
                yk0 yk0Var3 = pvf.i;
                nk0Var3.x(24, 9, yk0Var3);
                qqf qqfVar = crf.b;
                vf9Var.a(yk0Var3, ltf.e);
                return;
            case 17:
                ((oof) this.b).V((f97) this.c);
                return;
            case 18:
                yqf yqfVar = ((rqf) this.b).c;
                fhf fhfVar = (fhf) this.c;
                lr6 lr6Var = yqf.H;
                String str = fhfVar.a;
                if (pg1.d(str, yqfVar.v)) {
                    z = false;
                } else {
                    yqfVar.v = str;
                    z = true;
                }
                yqf.H.b("hasChanged=%b, mFirstApplicationStatusUpdate=%b", Boolean.valueOf(z), Boolean.valueOf(yqfVar.o));
                nth nthVar = yqfVar.E;
                if (nthVar != null && (z || yqfVar.o)) {
                    nthVar.d();
                }
                yqfVar.o = false;
                return;
            case 19:
                a();
                return;
            case 20:
                b();
                return;
            case 21:
                WearAuthListenerService wearAuthListenerService = ((jhf) this.c).c;
                dhg dhgVar = (dhg) this.b;
                String str2 = dhgVar.b;
                String str3 = dhgVar.d;
                byte[] bArr = dhgVar.c;
                if ("/tg-wear-auth/offer".equals(str2)) {
                    try {
                        Intent intent = new Intent(wearAuthListenerService, (Class<?>) LaunchActivity.class);
                        intent.addFlags(268566528);
                        wearAuthListenerService.startActivity(intent);
                    } catch (Exception e6) {
                        mk4.e("wear-auth: failed to pop LaunchActivity", e6);
                    }
                }
                an.h3(new yle(str2, str3, bArr, (byte) 22));
                return;
            case 22:
                mq4 mq4Var = (mq4) this.b;
                AtomicReference atomicReference = (AtomicReference) mq4Var.d;
                g4h.k(((Thread) atomicReference.getAndSet(Thread.currentThread())) == null);
                try {
                    ((Runnable) this.c).run();
                    atomicReference.set(null);
                    mq4Var.L();
                    return;
                } catch (Throwable th5) {
                    try {
                        atomicReference.set(null);
                        mq4Var.L();
                    } catch (Throwable th6) {
                        th5.addSuppressed(th6);
                    }
                    throw th5;
                }
            default:
                tof tofVar = (tof) this.b;
                WearAuthListenerService wearAuthListenerService2 = ((jhf) this.c).c;
                tofVar.b(wearAuthListenerService2);
                tofVar.b(wearAuthListenerService2.n);
                return;
        }
    }

    public final String toString() {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                sh8 sh8Var = new sh8(sxf.class.getSimpleName(), (byte) 29);
                x5b x5bVar = new x5b((byte) 16, false);
                ((x5b) sh8Var.d).c = x5bVar;
                sh8Var.d = x5bVar;
                x5bVar.b = (je8) obj;
                return sh8Var.toString();
            case 9:
                Runnable runnable = (Runnable) this.b;
                if (runnable != null) {
                    return "SequentialExecutorWorker{running=" + runnable + "}";
                }
                StringBuilder sb = new StringBuilder("SequentialExecutorWorker{state=");
                int i = ((wqa) obj).c;
                sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "RUNNING" : "QUEUED" : "QUEUING" : "IDLE");
                sb.append("}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ sxf(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ sxf(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public sxf(wqa wqaVar) {
        this.a = (byte) 9;
        this.c = wqaVar;
    }
}
