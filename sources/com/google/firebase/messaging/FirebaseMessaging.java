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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class FirebaseMessaging {
    public static tn4 l;
    public static n19 m = new yr2((byte) 5);
    public static ScheduledThreadPoolExecutor n;
    public final ik4 a;
    public final Context b;
    public final dp c;
    public final dn2 d;
    public final jl4 e;
    public final wj4 f;
    public final ScheduledThreadPoolExecutor g;
    public final ThreadPoolExecutor h;
    public final fj7 i;
    public final rk4 j;
    public boolean k;

    public FirebaseMessaging(ik4 ik4Var, n19 n19Var, n19 n19Var2, rk4 rk4Var, n19 n19Var3, ijb ijbVar) {
        ik4Var.a();
        Context context = ik4Var.a;
        fj7 fj7Var = new fj7();
        final byte b = 0;
        fj7Var.a = (byte) 0;
        fj7Var.d = context;
        ik4Var.a();
        nu9 nu9Var = new nu9(ik4Var.a);
        dp dpVar = new dp();
        dpVar.a = ik4Var;
        dpVar.b = fj7Var;
        dpVar.c = nu9Var;
        dpVar.d = n19Var;
        dpVar.e = n19Var2;
        dpVar.f = rk4Var;
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new ru7("Firebase-Messaging-Task"));
        final byte b2 = 1;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new ru7("Firebase-Messaging-Init"));
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ru7("Firebase-Messaging-File-Io"));
        this.k = false;
        m = n19Var3;
        this.a = ik4Var;
        wj4 wj4Var = new wj4();
        wj4Var.d = this;
        wj4Var.b = ijbVar;
        this.f = wj4Var;
        ik4Var.a();
        Context context2 = ik4Var.a;
        this.b = context2;
        ga4 ga4Var = new ga4();
        this.i = fj7Var;
        this.c = dpVar;
        this.j = rk4Var;
        dn2 dn2Var = new dn2(context2, ik4Var, rk4Var, dpVar, fj7Var);
        this.d = dn2Var;
        this.e = new jl4(newSingleThreadExecutor);
        this.g = scheduledThreadPoolExecutor;
        this.h = threadPoolExecutor;
        ik4Var.a();
        Context context3 = ik4Var.a;
        if (context3 instanceof Application) {
            ((Application) context3).registerActivityLifecycleCallbacks(ga4Var);
        } else {
            Log.w("FirebaseMessaging", "Context " + context3 + " was not an application, can't register for lifecycle callbacks. Some notification events may be dropped as a result.");
        }
        if (dn2Var.o()) {
            uk4 uk4Var = new uk4(this);
            qk4 qk4Var = (qk4) rk4Var;
            synchronized (qk4Var) {
                qk4Var.j.add(uk4Var);
            }
        }
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: vk4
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
                        qr.j(context4);
                        dp dpVar2 = firebaseMessaging.c;
                        boolean g = firebaseMessaging.g();
                        if (Build.VERSION.SDK_INT >= 29) {
                            SharedPreferences a = q2f.a(context4);
                            if (!a.contains("proxy_retention") || a.getBoolean("proxy_retention", false) != g) {
                                nu9 nu9Var2 = (nu9) dpVar2.c;
                                if (nu9Var2.c.b() >= 241100000) {
                                    Bundle l2 = et2.l("proxy_retention", g);
                                    pqf t = pqf.t(nu9Var2.b);
                                    synchronized (t) {
                                        i = t.a;
                                        t.a = i + 1;
                                    }
                                    forException = t.u(new llf(i, 4, l2, (byte) 0));
                                } else {
                                    forException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
                                }
                                forException.addOnSuccessListener(new hc((byte) 1), new f51((byte) 12, context4, g));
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
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor2 = new ScheduledThreadPoolExecutor(1, new ru7("Firebase-Messaging-Topics-Io"));
        Tasks.call(scheduledThreadPoolExecutor2, new s5c(context2, scheduledThreadPoolExecutor2, fj7Var, ik4Var, this, rk4Var, (byte) 0)).addOnSuccessListener(scheduledThreadPoolExecutor, new wk4(this, b));
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: vk4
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
                        qr.j(context4);
                        dp dpVar2 = firebaseMessaging.c;
                        boolean g = firebaseMessaging.g();
                        if (Build.VERSION.SDK_INT >= 29) {
                            SharedPreferences a = q2f.a(context4);
                            if (!a.contains("proxy_retention") || a.getBoolean("proxy_retention", false) != g) {
                                nu9 nu9Var2 = (nu9) dpVar2.c;
                                if (nu9Var2.c.b() >= 241100000) {
                                    Bundle l2 = et2.l("proxy_retention", g);
                                    pqf t = pqf.t(nu9Var2.b);
                                    synchronized (t) {
                                        i = t.a;
                                        t.a = i + 1;
                                    }
                                    forException = t.u(new llf(i, 4, l2, (byte) 0));
                                } else {
                                    forException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
                                }
                                forException.addOnSuccessListener(new hc((byte) 1), new f51((byte) 12, context4, g));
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
                scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new ru7("TAG"));
                n = scheduledThreadPoolExecutor;
            }
            scheduledThreadPoolExecutor.schedule(runnable, j, TimeUnit.SECONDS);
        }
    }

    public static synchronized tn4 c(Context context) {
        tn4 tn4Var;
        synchronized (FirebaseMessaging.class) {
            tn4Var = l;
            if (tn4Var == null) {
                tn4Var = new tn4(context);
                l = tn4Var;
            }
        }
        return tn4Var;
    }

    @Deprecated
    public static synchronized FirebaseMessaging getInstance(ik4 ik4Var) {
        FirebaseMessaging firebaseMessaging;
        synchronized (FirebaseMessaging.class) {
            firebaseMessaging = (FirebaseMessaging) ik4Var.b(FirebaseMessaging.class);
            w1f.i(firebaseMessaging, "Firebase Messaging component is not present");
        }
        return firebaseMessaging;
    }

    public final String a() {
        Task task;
        w20 d = d();
        if (!j(d)) {
            return (String) d.b;
        }
        String b = fj7.b(this.a);
        jl4 jl4Var = this.e;
        synchronized (jl4Var) {
            task = (Task) ((os) jl4Var.c).get(b);
            if (task == null) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Making new request for: " + b);
                }
                dn2 dn2Var = this.d;
                task = dn2Var.F().continueWithTask(Executors.newSingleThreadExecutor(new ru7("Firebase-Messaging-Task")), new u25((Object) dn2Var, (byte) 0)).onSuccessTask(this.h, new iv2((Object) this, (Object) b, (Object) d, (byte) 12)).continueWithTask((ExecutorService) jl4Var.b, new vc8((Object) jl4Var, (Object) b, (byte) 20));
                ((os) jl4Var.c).put(b, task);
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

    public final w20 d() {
        w20 c;
        tn4 c2 = c(this.b);
        ik4 ik4Var = this.a;
        ik4Var.a();
        String d = "[DEFAULT]".equals(ik4Var.b) ? "" : ik4Var.d();
        String b = fj7.b(this.a);
        synchronized (c2) {
            c = w20.c(c2.a.getString(d + "|T|" + b + "|*", null));
        }
        return c;
    }

    public final void e() {
        Task forException;
        int i;
        nu9 nu9Var = (nu9) this.c.c;
        byte b = 1;
        if (nu9Var.c.b() >= 241100000) {
            pqf t = pqf.t(nu9Var.b);
            Bundle bundle = Bundle.EMPTY;
            synchronized (t) {
                i = t.a;
                t.a = i + 1;
            }
            forException = t.u(new llf(i, 5, bundle, (byte) 1)).continueWith(up3.d, jgd.a);
        } else {
            forException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
        }
        forException.addOnSuccessListener(this.g, new wk4(this, b));
    }

    public final synchronized void f(boolean z) {
        this.k = z;
    }

    public final boolean g() {
        Context context = this.b;
        qr.j(context);
        if (!qr.k(context)) {
            return false;
        }
        if (this.a.b(qj.class) == null) {
            return mze.a() && m != null;
        }
        return true;
    }

    public final synchronized void h() {
        if (!this.k) {
            i(0L);
        }
    }

    public final synchronized void i(long j) {
        b(new as0(this, Math.min(Math.max(30L, j << 1), 28800L)), j);
        this.k = true;
    }

    public final boolean j(w20 w20Var) {
        String str;
        if (w20Var != null) {
            String str2 = (String) w20Var.b;
            String a = this.i.a();
            if (System.currentTimeMillis() <= w20Var.a + 604800000 && a.equals((String) w20Var.c)) {
                if (!this.d.o()) {
                    return str2.length() <= 22;
                }
                try {
                    str = (String) Tasks.await(((qk4) this.j).e());
                } catch (InterruptedException | ExecutionException unused) {
                    str = null;
                }
                return !str2.equalsIgnoreCase(str);
            }
        }
        return true;
    }
}
