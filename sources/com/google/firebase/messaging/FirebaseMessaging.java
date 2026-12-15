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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class FirebaseMessaging {
    public static a09 l;
    public static b69 m = new gt2((byte) 5);
    public static ScheduledThreadPoolExecutor n;
    public final jm4 a;
    public final Context b;
    public final eq c;
    public final mo2 d;
    public final yt4 e;
    public final wl4 f;
    public final ScheduledThreadPoolExecutor g;
    public final ThreadPoolExecutor h;
    public final km7 i;
    public final sm4 j;
    public boolean k;

    public FirebaseMessaging(jm4 jm4Var, b69 b69Var, b69 b69Var2, sm4 sm4Var, b69 b69Var3, kob kobVar) {
        jm4Var.a();
        Context context = jm4Var.a;
        km7 km7Var = new km7();
        final byte b = 0;
        km7Var.a = (byte) 0;
        km7Var.d = context;
        jm4Var.a();
        ty9 ty9Var = new ty9(jm4Var.a);
        eq eqVar = new eq();
        eqVar.a = jm4Var;
        eqVar.b = km7Var;
        eqVar.c = ty9Var;
        eqVar.d = b69Var;
        eqVar.e = b69Var2;
        eqVar.f = sm4Var;
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new sy7("Firebase-Messaging-Task"));
        final byte b2 = 1;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new sy7("Firebase-Messaging-Init"));
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new sy7("Firebase-Messaging-File-Io"));
        this.k = false;
        m = b69Var3;
        this.a = jm4Var;
        wl4 wl4Var = new wl4();
        wl4Var.d = this;
        wl4Var.b = kobVar;
        this.f = wl4Var;
        jm4Var.a();
        Context context2 = jm4Var.a;
        this.b = context2;
        xb4 xb4Var = new xb4();
        this.i = km7Var;
        this.c = eqVar;
        this.j = sm4Var;
        mo2 mo2Var = new mo2(context2, jm4Var, sm4Var, eqVar, km7Var);
        this.d = mo2Var;
        this.e = new yt4(newSingleThreadExecutor);
        this.g = scheduledThreadPoolExecutor;
        this.h = threadPoolExecutor;
        jm4Var.a();
        Context context3 = jm4Var.a;
        if (context3 instanceof Application) {
            ((Application) context3).registerActivityLifecycleCallbacks(xb4Var);
        } else {
            Log.w("FirebaseMessaging", "Context " + context3 + " was not an application, can't register for lifecycle callbacks. Some notification events may be dropped as a result.");
        }
        if (mo2Var.r()) {
            vm4 vm4Var = new vm4(this);
            rm4 rm4Var = (rm4) sm4Var;
            synchronized (rm4Var) {
                rm4Var.j.add(vm4Var);
            }
        }
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: wm4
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
                            SharedPreferences a = e8f.a(context4);
                            if (!a.contains("proxy_retention") || a.getBoolean("proxy_retention", false) != g) {
                                ty9 ty9Var2 = (ty9) eqVar2.c;
                                if (ty9Var2.c.b() >= 241100000) {
                                    Bundle j = zu2.j("proxy_retention", g);
                                    awf t = awf.t(ty9Var2.b);
                                    synchronized (t) {
                                        i = t.a;
                                        t.a = i + 1;
                                    }
                                    forException = t.u(new wqf(i, 4, j, (byte) 0));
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
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor2 = new ScheduledThreadPoolExecutor(1, new sy7("Firebase-Messaging-Topics-Io"));
        Tasks.call(scheduledThreadPoolExecutor2, new wac(context2, scheduledThreadPoolExecutor2, km7Var, jm4Var, this, sm4Var, (byte) 0)).addOnSuccessListener(scheduledThreadPoolExecutor, new xm4(this, b));
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: wm4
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
                            SharedPreferences a = e8f.a(context4);
                            if (!a.contains("proxy_retention") || a.getBoolean("proxy_retention", false) != g) {
                                ty9 ty9Var2 = (ty9) eqVar2.c;
                                if (ty9Var2.c.b() >= 241100000) {
                                    Bundle j = zu2.j("proxy_retention", g);
                                    awf t = awf.t(ty9Var2.b);
                                    synchronized (t) {
                                        i = t.a;
                                        t.a = i + 1;
                                    }
                                    forException = t.u(new wqf(i, 4, j, (byte) 0));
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
                scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new sy7("TAG"));
                n = scheduledThreadPoolExecutor;
            }
            scheduledThreadPoolExecutor.schedule(runnable, j, TimeUnit.SECONDS);
        }
    }

    public static synchronized a09 c(Context context) {
        a09 a09Var;
        synchronized (FirebaseMessaging.class) {
            a09Var = l;
            if (a09Var == null) {
                a09Var = new a09(context);
                l = a09Var;
            }
        }
        return a09Var;
    }

    @Deprecated
    public static synchronized FirebaseMessaging getInstance(jm4 jm4Var) {
        FirebaseMessaging firebaseMessaging;
        synchronized (FirebaseMessaging.class) {
            firebaseMessaging = (FirebaseMessaging) jm4Var.b(FirebaseMessaging.class);
            l7f.i(firebaseMessaging, "Firebase Messaging component is not present");
        }
        return firebaseMessaging;
    }

    public final String a() {
        Task task;
        t30 d = d();
        if (!j(d)) {
            return (String) d.b;
        }
        String b = km7.b(this.a);
        yt4 yt4Var = this.e;
        synchronized (yt4Var) {
            task = (Task) ((pt) yt4Var.c).get(b);
            if (task == null) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Making new request for: " + b);
                }
                mo2 mo2Var = this.d;
                task = mo2Var.F().continueWithTask(Executors.newSingleThreadExecutor(new sy7("Firebase-Messaging-Task")), new a65((Object) mo2Var, (byte) 0)).onSuccessTask(this.h, new ww2((Object) this, (Object) b, (Object) d, (byte) 12)).continueWithTask((ExecutorService) yt4Var.b, new qe8((Object) yt4Var, (Object) b, (byte) 21));
                ((pt) yt4Var.c).put(b, task);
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
        a09 c2 = c(this.b);
        jm4 jm4Var = this.a;
        jm4Var.a();
        String d = "[DEFAULT]".equals(jm4Var.b) ? "" : jm4Var.d();
        String b = km7.b(this.a);
        synchronized (c2) {
            c = t30.c(((SharedPreferences) c2.b).getString(d + "|T|" + b + "|*", null));
        }
        return c;
    }

    public final void e() {
        Task forException;
        int i;
        ty9 ty9Var = (ty9) this.c.c;
        byte b = 1;
        if (ty9Var.c.b() >= 241100000) {
            awf t = awf.t(ty9Var.b);
            Bundle bundle = Bundle.EMPTY;
            synchronized (t) {
                i = t.a;
                t.a = i + 1;
            }
            forException = t.u(new wqf(i, 5, bundle, (byte) 1)).continueWith(nr3.d, tld.a);
        } else {
            forException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
        }
        forException.addOnSuccessListener(this.g, new xm4(this, b));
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
            return d5f.a() && m != null;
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
                    str = (String) Tasks.await(((rm4) this.j).e());
                } catch (InterruptedException | ExecutionException unused) {
                    str = null;
                }
                return !str2.equalsIgnoreCase(str);
            }
        }
        return true;
    }
}
