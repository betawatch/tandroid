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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class mee implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;
    public final Object c;

    public /* synthetic */ mee(qk0 qk0Var, my2 my2Var, ly2 ly2Var) {
        this.a = (byte) 15;
        this.b = qk0Var;
        this.c = my2Var;
    }

    private final void a() {
        IBinder iBinder = (IBinder) this.c;
        yzf yzfVar = (yzf) this.b;
        synchronized (yzfVar) {
            if (iBinder == null) {
                yzfVar.b("Null service connection");
                return;
            }
            try {
                yzfVar.c = new s8b(iBinder);
                yzfVar.a = (byte) 2;
                ((ScheduledExecutorService) yzfVar.f.c).execute(new hff(yzfVar, (byte) 1));
            } catch (RemoteException e) {
                yzfVar.b(e.getMessage());
            }
        }
    }

    private final void b() {
        q3g q3gVar = (q3g) this.c;
        yzf yzfVar = (yzf) this.b;
        int i = q3gVar.a;
        synchronized (yzfVar) {
            SparseArray sparseArray = yzfVar.e;
            q3g q3gVar2 = (q3g) sparseArray.get(i);
            if (q3gVar2 != null) {
                StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 20);
                sb.append("Timing out request: ");
                sb.append(i);
                Log.w("MessengerIpcClient", sb.toString());
                sparseArray.remove(i);
                q3gVar2.c(new p60("Timed out waiting for response", null));
                yzfVar.d();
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
    
        era.f.log(java.util.logging.Level.SEVERE, "Exception while executing runnable " + ((java.lang.Runnable) r10.b), (java.lang.Throwable) r3);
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
                synchronized (((era) this.c).b) {
                    if (!z) {
                        era eraVar = (era) this.c;
                        if (eraVar.c != 4) {
                            eraVar.d++;
                            eraVar.c = 4;
                            z = true;
                        }
                    }
                    Runnable runnable = (Runnable) ((era) this.c).b.poll();
                    this.b = runnable;
                    if (runnable == null) {
                        ((era) this.c).c = 1;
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
        byte b = 24;
        Object[] objArr = null;
        int i = 0;
        int i2 = 0;
        switch (this.a) {
            case 0:
                oe8 oe8Var = (oe8) this.c;
                qfe qfeVar = (qfe) this.b;
                if ((qfeVar instanceof rce) && (d = ((rce) qfeVar).d()) != null) {
                    oe8Var.c(d);
                    return;
                }
                try {
                    if (!qfeVar.isDone()) {
                        throw new IllegalStateException(qtf.a("Future was expected to be done: %s", qfeVar));
                    }
                    while (true) {
                        try {
                            Object obj = qfeVar.get();
                            if (objArr != null) {
                                Thread.currentThread().interrupt();
                            }
                            Integer num = (Integer) obj;
                            int intValue = num.intValue();
                            cbe cbeVar = (cbe) oe8Var.e;
                            if (intValue <= 0) {
                                ((Runnable) oe8Var.d).run();
                                return;
                            }
                            byte b2 = oe8Var.b;
                            bl0 a = hce.a(num.intValue(), "Billing override value was set by a license tester.");
                            cbeVar.E(93, b2, a);
                            ((oy2) oe8Var.c).accept(a);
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
                    oe8Var.c(e.getCause());
                    return;
                } catch (Throwable th2) {
                    oe8Var.c(th2);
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
                ((js) ((zp8) this.b).b).l((Typeface) this.c);
                return;
            case 4:
                gf2 gf2Var = (gf2) this.c;
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj4 = arrayList.get(i2);
                    i2++;
                    gf2Var.B((rh3) obj4);
                }
                arrayList.clear();
                gf2Var.v.remove(arrayList);
                return;
            case 5:
                ((zd1) this.b).C((wq5) this.c);
                return;
            case 6:
                sh6 sh6Var = (sh6) this.c;
                n23 n23Var = sh6Var.d;
                while (true) {
                    try {
                        ((Runnable) this.b).run();
                    } catch (Throwable th4) {
                        q3f.a(v94.a, th4);
                    }
                    Runnable i3 = sh6Var.i();
                    if (i3 == null) {
                        return;
                    }
                    this.b = i3;
                    i++;
                    if (i >= 16 && n23Var.e(sh6Var)) {
                        n23Var.d(sh6Var, this);
                        return;
                    }
                }
                break;
            case 7:
                qz qzVar = (qz) this.c;
                Object obj5 = this.b;
                boolean z2 = qzVar.c.get();
                swd swdVar = qzVar.e;
                if (z2) {
                    if (swdVar.h == qzVar) {
                        SystemClock.uptimeMillis();
                        swdVar.h = null;
                        swdVar.a();
                    }
                } else if (swdVar.g != qzVar) {
                    if (swdVar.h == qzVar) {
                        SystemClock.uptimeMillis();
                        swdVar.h = null;
                        swdVar.a();
                    }
                } else if (!swdVar.c) {
                    SystemClock.uptimeMillis();
                    swdVar.g = null;
                    ao6 ao6Var = swdVar.a;
                    if (ao6Var != null) {
                        if (Looper.myLooper() == Looper.getMainLooper()) {
                            ao6Var.i(obj5);
                        } else {
                            ao6Var.g(obj5);
                        }
                    }
                }
                qzVar.b = 3;
                return;
            case 8:
                ((zd1) this.c).C((rc4) this.b);
                return;
            case 9:
                try {
                    c();
                    return;
                } catch (Error e3) {
                    synchronized (((era) this.c).b) {
                        ((era) this.c).c = 1;
                        throw e3;
                    }
                }
            case 10:
                ev9 ev9Var = (ev9) this.c;
                try {
                    ((ev9) this.b).get();
                    ev9Var.k(null);
                    return;
                } catch (Exception e4) {
                    ev9Var.l(e4);
                    return;
                }
            case 11:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl = (ShortcutInfoCompatSaverImpl) this.c;
                shortcutInfoCompatSaverImpl.b.clear();
                ru ruVar = shortcutInfoCompatSaverImpl.c;
                Iterator it = ((ku) ruVar.values()).iterator();
                while (it.hasNext()) {
                    ((dl6) it.next()).cancel(false);
                }
                ruVar.clear();
                shortcutInfoCompatSaverImpl.h((ev9) this.b);
                return;
            case 12:
                if (((ev9) this.b).a instanceof u3) {
                    return;
                }
                try {
                    ((Runnable) this.c).run();
                    ((ev9) this.b).k(null);
                    return;
                } catch (Exception e5) {
                    ((ev9) this.b).l(e5);
                    return;
                }
            case 13:
                gl6 gl6Var = (gl6) this.b;
                fl6 fl6Var = (fl6) this.c;
                el6 el6Var = gl6Var.b;
                if (el6Var != null) {
                    fl6Var.c(el6Var.a);
                    return;
                }
                return;
            case 14:
                qk0 qk0Var = (qk0) this.b;
                bl0 bl0Var = (bl0) this.c;
                yk0 yk0Var = (yk0) qk0Var.f.c;
                al0 al0Var = qk0Var.f;
                if (yk0Var != null) {
                    ((yk0) al0Var.c).m(bl0Var, null, null);
                    return;
                } else {
                    o9e.h("BillingClient", "No valid listener is set in BroadcastManager");
                    return;
                }
            case 15:
                qk0 qk0Var2 = (qk0) this.b;
                my2 my2Var = (my2) this.c;
                bl0 bl0Var2 = hce.i;
                qk0Var2.x(24, 4, bl0Var2);
                my2Var.d(bl0Var2);
                return;
            case 16:
                qk0 qk0Var3 = (qk0) this.b;
                yf9 yf9Var = (yf9) this.c;
                bl0 bl0Var3 = hce.i;
                qk0Var3.x(24, 9, bl0Var3);
                j7e j7eVar = v7e.b;
                yf9Var.a(bl0Var3, eae.e);
                return;
            case 17:
                ((h5e) this.b).V((n97) this.c);
                return;
            case 18:
                r7e r7eVar = ((k7e) this.b).c;
                yxd yxdVar = (yxd) this.c;
                sr6 sr6Var = r7e.H;
                String str = yxdVar.a;
                if (vg1.d(str, r7eVar.v)) {
                    z = false;
                } else {
                    r7eVar.v = str;
                    z = true;
                }
                r7e.H.b("hasChanged=%b, mFirstApplicationStatusUpdate=%b", Boolean.valueOf(z), Boolean.valueOf(r7eVar.o));
                gag gagVar = r7eVar.E;
                if (gagVar != null && (z || r7eVar.o)) {
                    gagVar.d();
                }
                r7eVar.o = false;
                return;
            case 19:
                a();
                return;
            case 20:
                b();
                return;
            case 21:
                WearAuthListenerService wearAuthListenerService = ((cyd) this.c).c;
                xxe xxeVar = (xxe) this.b;
                String str2 = xxeVar.b;
                String str3 = xxeVar.d;
                byte[] bArr = xxeVar.c;
                if ("/tg-wear-auth/offer".equals(str2)) {
                    try {
                        Intent intent = new Intent(wearAuthListenerService, (Class<?>) LaunchActivity.class);
                        intent.addFlags(268566528);
                        wearAuthListenerService.startActivity(intent);
                    } catch (Exception e6) {
                        tk4.e("wear-auth: failed to pop LaunchActivity", e6);
                    }
                }
                cn.g3(new d0d(str2, str3, bArr, b));
                return;
            case 22:
                vq4 vq4Var = (vq4) this.b;
                AtomicReference atomicReference = (AtomicReference) vq4Var.d;
                zkf.k(((Thread) atomicReference.getAndSet(Thread.currentThread())) == null);
                try {
                    ((Runnable) this.c).run();
                    atomicReference.set(null);
                    vq4Var.M();
                    return;
                } catch (Throwable th5) {
                    try {
                        atomicReference.set(null);
                        vq4Var.M();
                    } catch (Throwable th6) {
                        th5.addSuppressed(th6);
                    }
                    throw th5;
                }
            default:
                m5e m5eVar = (m5e) this.b;
                WearAuthListenerService wearAuthListenerService2 = ((cyd) this.c).c;
                m5eVar.b(wearAuthListenerService2);
                m5eVar.b(wearAuthListenerService2.n);
                return;
        }
    }

    public final String toString() {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                xh8 xh8Var = new xh8(mee.class.getSimpleName(), (byte) 29);
                e6b e6bVar = new e6b((byte) 16, false);
                ((e6b) xh8Var.d).c = e6bVar;
                xh8Var.d = e6bVar;
                e6bVar.b = (oe8) obj;
                return xh8Var.toString();
            case 9:
                Runnable runnable = (Runnable) this.b;
                if (runnable != null) {
                    return "SequentialExecutorWorker{running=" + runnable + "}";
                }
                StringBuilder sb = new StringBuilder("SequentialExecutorWorker{state=");
                int i = ((era) obj).c;
                sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "RUNNING" : "QUEUED" : "QUEUING" : "IDLE");
                sb.append("}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ mee(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ mee(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public mee(era eraVar) {
        this.a = (byte) 9;
        this.c = eraVar;
    }
}
