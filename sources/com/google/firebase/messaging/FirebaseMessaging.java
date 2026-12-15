package com.google.firebase.messaging;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.FirebaseMessaging;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public class FirebaseMessaging {
    public static uz8 l;
    public static x59 m = new gt2((byte) 5);
    public static ScheduledThreadPoolExecutor n;
    public final gm4 a;
    public final Context b;
    public final eq c;
    public final mo2 d;
    public final vt4 e;
    public final tl4 f;
    public final ScheduledThreadPoolExecutor g;
    public final ThreadPoolExecutor h;
    public final gm7 i;
    public final pm4 j;
    public boolean k;

    public FirebaseMessaging(gm4 gm4Var, x59 x59Var, x59 x59Var2, pm4 pm4Var, x59 x59Var3, aob aobVar) {
        gm4Var.a();
        Context context = gm4Var.a;
        gm7 gm7Var = new gm7();
        final byte b = 0;
        gm7Var.a = (byte) 0;
        gm7Var.d = context;
        gm4Var.a();
        py9 py9Var = new py9(gm4Var.a);
        eq eqVar = new eq();
        eqVar.a = gm4Var;
        eqVar.b = gm7Var;
        eqVar.c = py9Var;
        eqVar.d = x59Var;
        eqVar.e = x59Var2;
        eqVar.f = pm4Var;
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new oy7("Firebase-Messaging-Task"));
        final byte b2 = 1;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new oy7("Firebase-Messaging-Init"));
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new oy7("Firebase-Messaging-File-Io"));
        this.k = false;
        m = x59Var3;
        this.a = gm4Var;
        tl4 tl4Var = new tl4();
        tl4Var.d = this;
        tl4Var.b = aobVar;
        this.f = tl4Var;
        gm4Var.a();
        Context context2 = gm4Var.a;
        this.b = context2;
        ub4 ub4Var = new ub4();
        this.i = gm7Var;
        this.c = eqVar;
        this.j = pm4Var;
        mo2 mo2Var = new mo2(context2, gm4Var, pm4Var, eqVar, gm7Var);
        this.d = mo2Var;
        this.e = new vt4(newSingleThreadExecutor);
        this.g = scheduledThreadPoolExecutor;
        this.h = threadPoolExecutor;
        gm4Var.a();
        Context context3 = gm4Var.a;
        if (context3 instanceof Application) {
            ((Application) context3).registerActivityLifecycleCallbacks(ub4Var);
        } else {
            Log.w("FirebaseMessaging", "Context " + context3 + " was not an application, can't register for lifecycle callbacks. Some notification events may be dropped as a result.");
        }
        if (mo2Var.r()) {
            sm4 sm4Var = new sm4(this);
            om4 om4Var = (om4) pm4Var;
            synchronized (om4Var) {
                om4Var.j.add(sm4Var);
            }
        }
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: tm4
            public final /* synthetic */ FirebaseMessaging b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Task forException;
                int i;
                byte b3 = b;
                FirebaseMessaging firebaseMessaging = this.b;
                switch (b3) {
                    case 0:
                        if (firebaseMessaging.f.z() && firebaseMessaging.j(firebaseMessaging.d())) {
                            firebaseMessaging.h();
                            return;
                        }
                        return;
                    default:
                        Context context4 = firebaseMessaging.b;
                        td.j(context4);
                        eq eqVar2 = firebaseMessaging.c;
                        boolean g = firebaseMessaging.g();
                        if (Build.VERSION.SDK_INT >= 29) {
                            SharedPreferences a = s7f.a(context4);
                            if (!a.contains("proxy_retention") || a.getBoolean("proxy_retention", false) != g) {
                                py9 py9Var2 = (py9) eqVar2.c;
                                if (py9Var2.c.b() >= 241100000) {
                                    Bundle j = zu2.j("proxy_retention", g);
                                    ovf t = ovf.t(py9Var2.b);
                                    synchronized (t) {
                                        i = t.a;
                                        t.a = i + 1;
                                    }
                                    forException = t.u(new kqf(i, 4, j, (byte) 0));
                                } else {
                                    forException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
                                }
                                forException.addOnSuccessListener(new tc((byte) 1), new c61((byte) 12, context4, g));
                            }
                        }
                        if (firebaseMessaging.g()) {
                            firebaseMessaging.e();
                            return;
                        }
                        return;
                }
            }
        });
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor2 = new ScheduledThreadPoolExecutor(1, new oy7("Firebase-Messaging-Topics-Io"));
        Tasks.call(scheduledThreadPoolExecutor2, new nac(context2, scheduledThreadPoolExecutor2, gm7Var, gm4Var, this, pm4Var, (byte) 0)).addOnSuccessListener(scheduledThreadPoolExecutor, new um4(this, b));
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: tm4
            public final /* synthetic */ FirebaseMessaging b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Task forException;
                int i;
                byte b3 = b2;
                FirebaseMessaging firebaseMessaging = this.b;
                switch (b3) {
                    case 0:
                        if (firebaseMessaging.f.z() && firebaseMessaging.j(firebaseMessaging.d())) {
                            firebaseMessaging.h();
                            return;
                        }
                        return;
                    default:
                        Context context4 = firebaseMessaging.b;
                        td.j(context4);
                        eq eqVar2 = firebaseMessaging.c;
                        boolean g = firebaseMessaging.g();
                        if (Build.VERSION.SDK_INT >= 29) {
                            SharedPreferences a = s7f.a(context4);
                            if (!a.contains("proxy_retention") || a.getBoolean("proxy_retention", false) != g) {
                                py9 py9Var2 = (py9) eqVar2.c;
                                if (py9Var2.c.b() >= 241100000) {
                                    Bundle j = zu2.j("proxy_retention", g);
                                    ovf t = ovf.t(py9Var2.b);
                                    synchronized (t) {
                                        i = t.a;
                                        t.a = i + 1;
                                    }
                                    forException = t.u(new kqf(i, 4, j, (byte) 0));
                                } else {
                                    forException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
                                }
                                forException.addOnSuccessListener(new tc((byte) 1), new c61((byte) 12, context4, g));
                            }
                        }
                        if (firebaseMessaging.g()) {
                            firebaseMessaging.e();
                            return;
                        }
                        return;
                }
            }
        });
    }

    public static void b(Runnable runnable, long j) {
        synchronized (FirebaseMessaging.class) {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = n;
            if (scheduledThreadPoolExecutor == null) {
                scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new oy7("TAG"));
                n = scheduledThreadPoolExecutor;
            }
            scheduledThreadPoolExecutor.schedule(runnable, j, TimeUnit.SECONDS);
        }
    }

    public static synchronized uz8 c(Context context) {
        uz8 uz8Var;
        synchronized (FirebaseMessaging.class) {
            uz8Var = l;
            if (uz8Var == null) {
                uz8Var = new uz8(context);
                l = uz8Var;
            }
        }
        return uz8Var;
    }

    @Deprecated
    public static synchronized FirebaseMessaging getInstance(gm4 gm4Var) {
        FirebaseMessaging firebaseMessaging;
        synchronized (FirebaseMessaging.class) {
            firebaseMessaging = (FirebaseMessaging) gm4Var.b(FirebaseMessaging.class);
            z6f.i(firebaseMessaging, "Firebase Messaging component is not present");
        }
        return firebaseMessaging;
    }

    public final String a() {
        Task task;
        t30 d = d();
        if (!j(d)) {
            return (String) d.b;
        }
        String b = gm7.b(this.a);
        vt4 vt4Var = this.e;
        synchronized (vt4Var) {
            task = (Task) ((pt) vt4Var.c).get(b);
            if (task == null) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Making new request for: " + b);
                }
                mo2 mo2Var = this.d;
                task = mo2Var.E().continueWithTask(Executors.newSingleThreadExecutor(new oy7("Firebase-Messaging-Task")), new x55((Object) mo2Var, (byte) 0)).onSuccessTask(this.h, new ww2((Object) this, (Object) b, (Object) d, (byte) 12)).continueWithTask((ExecutorService) vt4Var.b, new me8((Object) vt4Var, (Object) b, (byte) 21));
                ((pt) vt4Var.c).put(b, task);
            } else if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Joining ongoing request for: " + b);
            }
        }
        try {
            return (String) Tasks.await(task);
        } catch (InterruptedException | ExecutionException e) {
            throw new IOException("FCM Registration failed!", e);
        }
    }

    public final t30 d() {
        t30 c;
        uz8 c2 = c(this.b);
        gm4 gm4Var = this.a;
        gm4Var.a();
        String d = "[DEFAULT]".equals(gm4Var.b) ? "" : gm4Var.d();
        String b = gm7.b(this.a);
        synchronized (c2) {
            c = t30.c(((SharedPreferences) c2.b).getString(d + "|T|" + b + "|*", null));
        }
        return c;
    }

    public final void e() {
        Task forException;
        int i;
        py9 py9Var = (py9) this.c.c;
        byte b = 1;
        if (py9Var.c.b() >= 241100000) {
            ovf t = ovf.t(py9Var.b);
            Bundle bundle = Bundle.EMPTY;
            synchronized (t) {
                i = t.a;
                t.a = i + 1;
            }
            forException = t.u(new kqf(i, 5, bundle, (byte) 1)).continueWith(kr3.d, ild.a);
        } else {
            forException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
        }
        forException.addOnSuccessListener(this.g, new um4(this, b));
    }

    public final synchronized void f(boolean z) {
        this.k = z;
    }

    public final boolean g() {
        Context context = this.b;
        td.j(context);
        if (!td.k(context)) {
            return false;
        }
        if (this.a.b(lk.class) == null) {
            return r4f.a() && m != null;
        }
        return true;
    }

    public final synchronized void h() {
        if (!this.k) {
            i(0L);
        }
    }

    public final synchronized void i(long j) {
        b(new xs0(this, Math.min(Math.max(30L, j << 1), 28800L)), j);
        this.k = true;
    }

    public final boolean j(t30 t30Var) {
        String str;
        if (t30Var != null) {
            String str2 = (String) t30Var.b;
            String a = this.i.a();
            if (System.currentTimeMillis() <= t30Var.a + 604800000 && a.equals((String) t30Var.c)) {
                if (!this.d.r()) {
                    return str2.length() <= 22;
                }
                try {
                    str = (String) Tasks.await(((om4) this.j).e());
                } catch (InterruptedException | ExecutionException unused) {
                    str = null;
                }
                return !str2.equalsIgnoreCase(str);
            }
        }
        return true;
    }
}
