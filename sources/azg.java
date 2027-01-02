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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class azg implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;
    public final Object c;

    public /* synthetic */ azg(nj0 nj0Var, bt2 bt2Var, at2 at2Var) {
        this.a = (byte) 15;
        this.b = nj0Var;
        this.c = bt2Var;
    }

    private final void a() {
        IBinder iBinder = (IBinder) this.c;
        mki mkiVar = (mki) this.b;
        synchronized (mkiVar) {
            if (iBinder == null) {
                mkiVar.b("Null service connection");
                return;
            }
            try {
                mkiVar.c = new slg(iBinder);
                mkiVar.a = (byte) 2;
                ((ScheduledExecutorService) mkiVar.f.c).execute(new vzh(mkiVar, (byte) 1));
            } catch (RemoteException e) {
                mkiVar.b(e.getMessage());
            }
        }
    }

    private final void b() {
        coi coiVar = (coi) this.c;
        mki mkiVar = (mki) this.b;
        int i = coiVar.a;
        synchronized (mkiVar) {
            SparseArray sparseArray = mkiVar.e;
            coi coiVar2 = (coi) sparseArray.get(i);
            if (coiVar2 != null) {
                StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 20);
                sb.append("Timing out request: ");
                sb.append(i);
                Log.w("MessengerIpcClient", sb.toString());
                sparseArray.remove(i);
                coiVar2.c(new s50("Timed out waiting for response", null));
                mkiVar.d();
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
    
        t7a.f.log(java.util.logging.Level.SEVERE, "Exception while executing runnable " + ((java.lang.Runnable) r10.b), (java.lang.Throwable) r3);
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
                synchronized (((t7a) this.c).b) {
                    if (!z) {
                        t7a t7aVar = (t7a) this.c;
                        if (t7aVar.c != 4) {
                            t7aVar.d++;
                            t7aVar.c = 4;
                            z = true;
                        }
                    }
                    Runnable runnable = (Runnable) ((t7a) this.c).b.poll();
                    this.b = runnable;
                    if (runnable == null) {
                        ((t7a) this.c).c = 1;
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
                h18 h18Var = (h18) this.c;
                e0h e0hVar = (e0h) this.b;
                if ((e0hVar instanceof hxg) && (d = ((hxg) e0hVar).d()) != null) {
                    h18Var.c(d);
                    return;
                }
                try {
                    if (!e0hVar.isDone()) {
                        throw new IllegalStateException(bji.a("Future was expected to be done: %s", e0hVar));
                    }
                    while (true) {
                        try {
                            Object obj = e0hVar.get();
                            if (objArr != null) {
                                Thread.currentThread().interrupt();
                            }
                            Integer num = (Integer) obj;
                            int intValue = num.intValue();
                            tvg tvgVar = (tvg) h18Var.e;
                            if (intValue <= 0) {
                                ((Runnable) h18Var.d).run();
                                return;
                            }
                            byte b = h18Var.b;
                            yj0 a = xwg.a(num.intValue(), "Billing override value was set by a license tester.");
                            tvgVar.E(93, b, a);
                            ((dt2) h18Var.c).accept(a);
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
                    h18Var.c(e.getCause());
                    return;
                } catch (Throwable th2) {
                    h18Var.c(th2);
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
                ((wr) ((abb) this.b).b).m((Typeface) this.c);
                return;
            case 4:
                oa2 oa2Var = (oa2) this.c;
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj4 = arrayList.get(i2);
                    i2++;
                    oa2Var.B((ub3) obj4);
                }
                arrayList.clear();
                oa2Var.v.remove(arrayList);
                return;
            case 5:
                ((rb1) this.b).C((dg5) this.c);
                return;
            case 6:
                v56 v56Var = (v56) this.c;
                xw2 xw2Var = v56Var.d;
                while (true) {
                    try {
                        ((Runnable) this.b).run();
                    } catch (Throwable th4) {
                        tqh.a(j24.a, th4);
                    }
                    Runnable i3 = v56Var.i();
                    if (i3 == null) {
                        return;
                    }
                    this.b = i3;
                    i++;
                    if (i >= 16 && xw2Var.e(v56Var)) {
                        xw2Var.d(v56Var, this);
                        return;
                    }
                }
                break;
            case 7:
                uy uyVar = (uy) this.c;
                Object obj5 = this.b;
                boolean z2 = uyVar.c.get();
                lhg lhgVar = uyVar.e;
                if (z2) {
                    if (lhgVar.h == uyVar) {
                        SystemClock.uptimeMillis();
                        lhgVar.h = null;
                        lhgVar.a();
                    }
                } else if (lhgVar.g != uyVar) {
                    if (lhgVar.h == uyVar) {
                        SystemClock.uptimeMillis();
                        lhgVar.h = null;
                        lhgVar.a();
                    }
                } else if (!lhgVar.c) {
                    SystemClock.uptimeMillis();
                    lhgVar.g = null;
                    bc6 bc6Var = lhgVar.a;
                    if (bc6Var != null) {
                        if (Looper.myLooper() == Looper.getMainLooper()) {
                            bc6Var.i(obj5);
                        } else {
                            bc6Var.g(obj5);
                        }
                    }
                }
                uyVar.b = 3;
                return;
            case 8:
                ((rb1) this.c).C((d54) this.b);
                return;
            case 9:
                try {
                    c();
                    return;
                } catch (Error e3) {
                    synchronized (((t7a) this.c).b) {
                        ((t7a) this.c).c = 1;
                        throw e3;
                    }
                }
            case 10:
                ee9 ee9Var = (ee9) this.c;
                try {
                    ((ee9) this.b).get();
                    ee9Var.k(null);
                    return;
                } catch (Exception e4) {
                    ee9Var.l(e4);
                    return;
                }
            case 11:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl = (ShortcutInfoCompatSaverImpl) this.c;
                shortcutInfoCompatSaverImpl.b.clear();
                cu cuVar = shortcutInfoCompatSaverImpl.c;
                Iterator it = ((vt) cuVar.values()).iterator();
                while (it.hasNext()) {
                    ((f96) it.next()).cancel(false);
                }
                cuVar.clear();
                shortcutInfoCompatSaverImpl.h((ee9) this.b);
                return;
            case 12:
                if (((ee9) this.b).a instanceof v3) {
                    return;
                }
                try {
                    ((Runnable) this.c).run();
                    ((ee9) this.b).k(null);
                    return;
                } catch (Exception e5) {
                    ((ee9) this.b).l(e5);
                    return;
                }
            case 13:
                i96 i96Var = (i96) this.b;
                h96 h96Var = (h96) this.c;
                g96 g96Var = i96Var.b;
                if (g96Var != null) {
                    h96Var.l(g96Var.a);
                    return;
                }
                return;
            case 14:
                nj0 nj0Var = (nj0) this.b;
                yj0 yj0Var = (yj0) this.c;
                vj0 vj0Var = (vj0) nj0Var.f.c;
                xj0 xj0Var = nj0Var.f;
                if (vj0Var != null) {
                    ((vj0) xj0Var.c).m(yj0Var, null, null);
                    return;
                } else {
                    fug.h("BillingClient", "No valid listener is set in BroadcastManager");
                    return;
                }
            case 15:
                nj0 nj0Var2 = (nj0) this.b;
                bt2 bt2Var = (bt2) this.c;
                yj0 yj0Var2 = xwg.i;
                nj0Var2.x(24, 4, yj0Var2);
                bt2Var.b(yj0Var2);
                return;
            case 16:
                nj0 nj0Var3 = (nj0) this.b;
                wz8 wz8Var = (wz8) this.c;
                yj0 yj0Var3 = xwg.i;
                nj0Var3.x(24, 9, yj0Var3);
                asg asgVar = msg.b;
                wz8Var.a(yj0Var3, vug.e);
                return;
            case 17:
                ((ypg) this.b).V((kx6) this.c);
                return;
            case 18:
                isg isgVar = ((bsg) this.b).c;
                pig pigVar = (pig) this.c;
                dg6 dg6Var = isg.H;
                String str = pigVar.a;
                if (me1.d(str, isgVar.v)) {
                    z = false;
                } else {
                    isgVar.v = str;
                    z = true;
                }
                isg.H.b("hasChanged=%b, mFirstApplicationStatusUpdate=%b", Boolean.valueOf(z), Boolean.valueOf(isgVar.o));
                sui suiVar = isgVar.E;
                if (suiVar != null && (z || isgVar.o)) {
                    suiVar.d();
                }
                isgVar.o = false;
                return;
            case 19:
                a();
                return;
            case 20:
                b();
                return;
            case 21:
                WearAuthListenerService wearAuthListenerService = ((tig) this.c).c;
                mih mihVar = (mih) this.b;
                String str2 = mihVar.b;
                String str3 = mihVar.d;
                byte[] bArr = mihVar.c;
                if ("/tg-wear-auth/offer".equals(str2)) {
                    try {
                        Intent intent = new Intent(wearAuthListenerService, (Class<?>) LaunchActivity.class);
                        intent.addFlags(268566528);
                        wearAuthListenerService.startActivity(intent);
                    } catch (Exception e6) {
                        xc4.e("wear-auth: failed to pop LaunchActivity", e6);
                    }
                }
                pm.h3(new gmf(str2, str3, bArr, (byte) 23));
                return;
            case 22:
                mi4 mi4Var = (mi4) this.b;
                AtomicReference atomicReference = (AtomicReference) mi4Var.e;
                c7i.k(((Thread) atomicReference.getAndSet(Thread.currentThread())) == null);
                try {
                    ((Runnable) this.c).run();
                    atomicReference.set(null);
                    mi4Var.u0();
                    return;
                } catch (Throwable th5) {
                    try {
                        atomicReference.set(null);
                        mi4Var.u0();
                    } catch (Throwable th6) {
                        th5.addSuppressed(th6);
                    }
                    throw th5;
                }
            default:
                dqg dqgVar = (dqg) this.b;
                WearAuthListenerService wearAuthListenerService2 = ((tig) this.c).c;
                dqgVar.b(wearAuthListenerService2);
                dqgVar.b(wearAuthListenerService2.n);
                return;
        }
    }

    public final String toString() {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                mlf mlfVar = new mlf(azg.class.getSimpleName(), (byte) 11);
                slg slgVar = new slg();
                ((slg) mlfVar.d).b = slgVar;
                mlfVar.d = slgVar;
                slgVar.a = (h18) obj;
                return mlfVar.toString();
            case 9:
                Runnable runnable = (Runnable) this.b;
                if (runnable != null) {
                    return "SequentialExecutorWorker{running=" + runnable + "}";
                }
                StringBuilder sb = new StringBuilder("SequentialExecutorWorker{state=");
                int i = ((t7a) obj).c;
                sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "RUNNING" : "QUEUED" : "QUEUING" : "IDLE");
                sb.append("}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ azg(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ azg(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public azg(t7a t7aVar) {
        this.a = (byte) 9;
        this.c = t7aVar;
    }
}
