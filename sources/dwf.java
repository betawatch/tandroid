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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class dwf implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;
    public final Object c;

    public /* synthetic */ dwf(nk0 nk0Var, dy2 dy2Var, cy2 cy2Var) {
        this.a = (byte) 15;
        this.b = nk0Var;
        this.c = dy2Var;
    }

    private final void a() {
        IBinder iBinder = (IBinder) this.c;
        phh phhVar = (phh) this.b;
        synchronized (phhVar) {
            if (iBinder == null) {
                phhVar.b("Null service connection");
                return;
            }
            try {
                phhVar.c = new m7b(iBinder);
                phhVar.a = (byte) 2;
                ((ScheduledExecutorService) phhVar.f.c).execute(new ywg(phhVar, (byte) 1));
            } catch (RemoteException e) {
                phhVar.b(e.getMessage());
            }
        }
    }

    private final void b() {
        hlh hlhVar = (hlh) this.c;
        phh phhVar = (phh) this.b;
        int i = hlhVar.a;
        synchronized (phhVar) {
            SparseArray sparseArray = phhVar.e;
            hlh hlhVar2 = (hlh) sparseArray.get(i);
            if (hlhVar2 != null) {
                StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 20);
                sb.append("Timing out request: ");
                sb.append(i);
                Log.w("MessengerIpcClient", sb.toString());
                sparseArray.remove(i);
                hlhVar2.c(new n60("Timed out waiting for response", null));
                phhVar.d();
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
    
        xpa.f.log(java.util.logging.Level.SEVERE, "Exception while executing runnable " + ((java.lang.Runnable) r10.b), (java.lang.Throwable) r3);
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
                synchronized (((xpa) this.c).b) {
                    if (!z) {
                        xpa xpaVar = (xpa) this.c;
                        if (xpaVar.c != 4) {
                            xpaVar.d++;
                            xpaVar.c = 4;
                            z = true;
                        }
                    }
                    Runnable runnable = (Runnable) ((xpa) this.c).b.poll();
                    this.b = runnable;
                    if (runnable == null) {
                        ((xpa) this.c).c = 1;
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
                jd8 jd8Var = (jd8) this.c;
                hxf hxfVar = (hxf) this.b;
                if ((hxfVar instanceof kuf) && (d = ((kuf) hxfVar).d()) != null) {
                    jd8Var.c(d);
                    return;
                }
                try {
                    if (!hxfVar.isDone()) {
                        throw new IllegalStateException(obh.a("Future was expected to be done: %s", hxfVar));
                    }
                    while (true) {
                        try {
                            Object obj = hxfVar.get();
                            if (objArr != null) {
                                Thread.currentThread().interrupt();
                            }
                            Integer num = (Integer) obj;
                            int intValue = num.intValue();
                            usf usfVar = (usf) jd8Var.e;
                            if (intValue <= 0) {
                                ((Runnable) jd8Var.d).run();
                                return;
                            }
                            byte b = jd8Var.b;
                            yk0 a = auf.a(num.intValue(), "Billing override value was set by a license tester.");
                            usfVar.E(93, b, a);
                            ((fy2) jd8Var.c).accept(a);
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
                    jd8Var.c(e.getCause());
                    return;
                } catch (Throwable th2) {
                    jd8Var.c(th2);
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
                ((hs) ((d79) this.b).b).l((Typeface) this.c);
                return;
            case 4:
                xe2 xe2Var = (xe2) this.c;
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj4 = arrayList.get(i2);
                    i2++;
                    xe2Var.B((ih3) obj4);
                }
                arrayList.clear();
                xe2Var.v.remove(arrayList);
                return;
            case 5:
                ((sd1) this.b).C((lq5) this.c);
                return;
            case 6:
                jh6 jh6Var = (jh6) this.c;
                e23 e23Var = jh6Var.d;
                while (true) {
                    try {
                        ((Runnable) this.b).run();
                    } catch (Throwable th4) {
                        qlg.a(o94.a, th4);
                    }
                    Runnable i3 = jh6Var.i();
                    if (i3 == null) {
                        return;
                    }
                    this.b = i3;
                    i++;
                    if (i >= 16 && e23Var.e(jh6Var)) {
                        e23Var.d(jh6Var, this);
                        return;
                    }
                }
                break;
            case 7:
                oz ozVar = (oz) this.c;
                Object obj5 = this.b;
                boolean z2 = ozVar.c.get();
                kef kefVar = ozVar.e;
                if (z2) {
                    if (kefVar.h == ozVar) {
                        SystemClock.uptimeMillis();
                        kefVar.h = null;
                        kefVar.a();
                    }
                } else if (kefVar.g != ozVar) {
                    if (kefVar.h == ozVar) {
                        SystemClock.uptimeMillis();
                        kefVar.h = null;
                        kefVar.a();
                    }
                } else if (!kefVar.c) {
                    SystemClock.uptimeMillis();
                    kefVar.g = null;
                    rn6 rn6Var = kefVar.a;
                    if (rn6Var != null) {
                        if (Looper.myLooper() == Looper.getMainLooper()) {
                            rn6Var.i(obj5);
                        } else {
                            rn6Var.g(obj5);
                        }
                    }
                }
                ozVar.b = 3;
                return;
            case 8:
                ((sd1) this.c).C((jc4) this.b);
                return;
            case 9:
                try {
                    c();
                    return;
                } catch (Error e3) {
                    synchronized (((xpa) this.c).b) {
                        ((xpa) this.c).c = 1;
                        throw e3;
                    }
                }
            case 10:
                au9 au9Var = (au9) this.c;
                try {
                    ((au9) this.b).get();
                    au9Var.k(null);
                    return;
                } catch (Exception e4) {
                    au9Var.l(e4);
                    return;
                }
            case 11:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl = (ShortcutInfoCompatSaverImpl) this.c;
                shortcutInfoCompatSaverImpl.b.clear();
                pu puVar = shortcutInfoCompatSaverImpl.c;
                Iterator it = ((iu) puVar.values()).iterator();
                while (it.hasNext()) {
                    ((vk6) it.next()).cancel(false);
                }
                puVar.clear();
                shortcutInfoCompatSaverImpl.h((au9) this.b);
                return;
            case 12:
                if (((au9) this.b).a instanceof u3) {
                    return;
                }
                try {
                    ((Runnable) this.c).run();
                    ((au9) this.b).k(null);
                    return;
                } catch (Exception e5) {
                    ((au9) this.b).l(e5);
                    return;
                }
            case 13:
                yk6 yk6Var = (yk6) this.b;
                xk6 xk6Var = (xk6) this.c;
                wk6 wk6Var = yk6Var.b;
                if (wk6Var != null) {
                    xk6Var.i(wk6Var.a);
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
                    grf.h("BillingClient", "No valid listener is set in BroadcastManager");
                    return;
                }
            case 15:
                nk0 nk0Var2 = (nk0) this.b;
                dy2 dy2Var = (dy2) this.c;
                yk0 yk0Var2 = auf.i;
                nk0Var2.x(24, 4, yk0Var2);
                dy2Var.e(yk0Var2);
                return;
            case 16:
                nk0 nk0Var3 = (nk0) this.b;
                ve9 ve9Var = (ve9) this.c;
                yk0 yk0Var3 = auf.i;
                nk0Var3.x(24, 9, yk0Var3);
                bpf bpfVar = npf.b;
                ve9Var.a(yk0Var3, wrf.e);
                return;
            case 17:
                ((zmf) this.b).V((r87) this.c);
                return;
            case 18:
                jpf jpfVar = ((cpf) this.b).c;
                qff qffVar = (qff) this.c;
                jr6 jr6Var = jpf.H;
                String str = qffVar.a;
                if (og1.d(str, jpfVar.v)) {
                    z = false;
                } else {
                    jpfVar.v = str;
                    z = true;
                }
                jpf.H.b("hasChanged=%b, mFirstApplicationStatusUpdate=%b", Boolean.valueOf(z), Boolean.valueOf(jpfVar.o));
                yrh yrhVar = jpfVar.E;
                if (yrhVar != null && (z || jpfVar.o)) {
                    yrhVar.d();
                }
                jpfVar.o = false;
                return;
            case 19:
                a();
                return;
            case 20:
                b();
                return;
            case 21:
                WearAuthListenerService wearAuthListenerService = ((uff) this.c).c;
                ofg ofgVar = (ofg) this.b;
                String str2 = ofgVar.b;
                String str3 = ofgVar.d;
                byte[] bArr = ofgVar.c;
                if ("/tg-wear-auth/offer".equals(str2)) {
                    try {
                        Intent intent = new Intent(wearAuthListenerService, (Class<?>) LaunchActivity.class);
                        intent.addFlags(268566528);
                        wearAuthListenerService.startActivity(intent);
                    } catch (Exception e6) {
                        lk4.e("wear-auth: failed to pop LaunchActivity", e6);
                    }
                }
                an.h3(new nke(str2, str3, bArr, (byte) 21));
                return;
            case 22:
                lq4 lq4Var = (lq4) this.b;
                AtomicReference atomicReference = (AtomicReference) lq4Var.d;
                t2h.k(((Thread) atomicReference.getAndSet(Thread.currentThread())) == null);
                try {
                    ((Runnable) this.c).run();
                    atomicReference.set(null);
                    lq4Var.L();
                    return;
                } catch (Throwable th5) {
                    try {
                        atomicReference.set(null);
                        lq4Var.L();
                    } catch (Throwable th6) {
                        th5.addSuppressed(th6);
                    }
                    throw th5;
                }
            default:
                enf enfVar = (enf) this.b;
                WearAuthListenerService wearAuthListenerService2 = ((uff) this.c).c;
                enfVar.b(wearAuthListenerService2);
                enfVar.b(wearAuthListenerService2.n);
                return;
        }
    }

    public final String toString() {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                sg8 sg8Var = new sg8(dwf.class.getSimpleName(), (byte) 29);
                y4b y4bVar = new y4b((byte) 16, false);
                ((y4b) sg8Var.d).c = y4bVar;
                sg8Var.d = y4bVar;
                y4bVar.b = (jd8) obj;
                return sg8Var.toString();
            case 9:
                Runnable runnable = (Runnable) this.b;
                if (runnable != null) {
                    return "SequentialExecutorWorker{running=" + runnable + "}";
                }
                StringBuilder sb = new StringBuilder("SequentialExecutorWorker{state=");
                int i = ((xpa) obj).c;
                sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "RUNNING" : "QUEUED" : "QUEUING" : "IDLE");
                sb.append("}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ dwf(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ dwf(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public dwf(xpa xpaVar) {
        this.a = (byte) 9;
        this.c = xpaVar;
    }
}
