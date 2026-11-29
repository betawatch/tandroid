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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class FirebaseMessaging {
    public static ha9 l;
    public static kz8 m = new bs2((byte) 5);
    public static ScheduledThreadPoolExecutor n;
    public final oj4 a;
    public final Context b;
    public final eq c;
    public final hn2 d;
    public final pk4 e;
    public final bj4 f;
    public final ScheduledThreadPoolExecutor g;
    public final ThreadPoolExecutor h;
    public final xh7 i;
    public final xj4 j;
    public boolean k;

    public FirebaseMessaging(oj4 oj4Var, kz8 kz8Var, kz8 kz8Var2, xj4 xj4Var, kz8 kz8Var3, ghb ghbVar) {
        oj4Var.a();
        Context context = oj4Var.a;
        xh7 xh7Var = new xh7();
        final byte b = 0;
        xh7Var.a = (byte) 0;
        xh7Var.d = context;
        oj4Var.a();
        ms9 ms9Var = new ms9(oj4Var.a);
        eq eqVar = new eq();
        eqVar.a = oj4Var;
        eqVar.b = xh7Var;
        eqVar.c = ms9Var;
        eqVar.d = kz8Var;
        eqVar.e = kz8Var2;
        eqVar.f = xj4Var;
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new qs7("Firebase-Messaging-Task"));
        final byte b2 = 1;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new qs7("Firebase-Messaging-Init"));
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new qs7("Firebase-Messaging-File-Io"));
        this.k = false;
        m = kz8Var3;
        this.a = oj4Var;
        bj4 bj4Var = new bj4();
        bj4Var.d = this;
        bj4Var.b = ghbVar;
        this.f = bj4Var;
        oj4Var.a();
        Context context2 = oj4Var.a;
        this.b = context2;
        ca4 ca4Var = new ca4();
        this.i = xh7Var;
        this.c = eqVar;
        this.j = xj4Var;
        hn2 hn2Var = new hn2(context2, oj4Var, xj4Var, eqVar, xh7Var);
        this.d = hn2Var;
        this.e = new pk4(newSingleThreadExecutor);
        this.g = scheduledThreadPoolExecutor;
        this.h = threadPoolExecutor;
        oj4Var.a();
        Context context3 = oj4Var.a;
        if (context3 instanceof Application) {
            ((Application) context3).registerActivityLifecycleCallbacks(ca4Var);
        } else {
            Log.w("FirebaseMessaging", "Context " + context3 + " was not an application, can't register for lifecycle callbacks. Some notification events may be dropped as a result.");
        }
        if (hn2Var.r()) {
            ak4 ak4Var = new ak4(this);
            wj4 wj4Var = (wj4) xj4Var;
            synchronized (wj4Var) {
                wj4Var.j.add(ak4Var);
            }
        }
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: bk4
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
                        rs.j(context4);
                        eq eqVar2 = firebaseMessaging.c;
                        boolean g = firebaseMessaging.g();
                        if (Build.VERSION.SDK_INT >= 29) {
                            SharedPreferences a = uze.a(context4);
                            if (!a.contains("proxy_retention") || a.getBoolean("proxy_retention", false) != g) {
                                ms9 ms9Var2 = (ms9) eqVar2.c;
                                if (ms9Var2.c.b() >= 241100000) {
                                    Bundle l2 = ht2.l("proxy_retention", g);
                                    hof t = hof.t(ms9Var2.b);
                                    synchronized (t) {
                                        i = t.a;
                                        t.a = i + 1;
                                    }
                                    forException = t.u(new djf(i, 4, l2, (byte) 0));
                                } else {
                                    forException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
                                }
                                forException.addOnSuccessListener(new lc((byte) 1), new t51((byte) 12, context4, g));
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
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor2 = new ScheduledThreadPoolExecutor(1, new qs7("Firebase-Messaging-Topics-Io"));
        Tasks.call(scheduledThreadPoolExecutor2, new q3c(context2, scheduledThreadPoolExecutor2, xh7Var, oj4Var, this, xj4Var, (byte) 0)).addOnSuccessListener(scheduledThreadPoolExecutor, new ck4(this, b));
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: bk4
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
                        rs.j(context4);
                        eq eqVar2 = firebaseMessaging.c;
                        boolean g = firebaseMessaging.g();
                        if (Build.VERSION.SDK_INT >= 29) {
                            SharedPreferences a = uze.a(context4);
                            if (!a.contains("proxy_retention") || a.getBoolean("proxy_retention", false) != g) {
                                ms9 ms9Var2 = (ms9) eqVar2.c;
                                if (ms9Var2.c.b() >= 241100000) {
                                    Bundle l2 = ht2.l("proxy_retention", g);
                                    hof t = hof.t(ms9Var2.b);
                                    synchronized (t) {
                                        i = t.a;
                                        t.a = i + 1;
                                    }
                                    forException = t.u(new djf(i, 4, l2, (byte) 0));
                                } else {
                                    forException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
                                }
                                forException.addOnSuccessListener(new lc((byte) 1), new t51((byte) 12, context4, g));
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
                scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new qs7("TAG"));
                n = scheduledThreadPoolExecutor;
            }
            scheduledThreadPoolExecutor.schedule(runnable, j, TimeUnit.SECONDS);
        }
    }

    public static synchronized ha9 c(Context context) {
        ha9 ha9Var;
        synchronized (FirebaseMessaging.class) {
            ha9Var = l;
            if (ha9Var == null) {
                ha9Var = new ha9(context);
                l = ha9Var;
            }
        }
        return ha9Var;
    }

    @Deprecated
    public static synchronized FirebaseMessaging getInstance(oj4 oj4Var) {
        FirebaseMessaging firebaseMessaging;
        synchronized (FirebaseMessaging.class) {
            firebaseMessaging = (FirebaseMessaging) oj4Var.b(FirebaseMessaging.class);
            hze.i(firebaseMessaging, "Firebase Messaging component is not present");
        }
        return firebaseMessaging;
    }

    public final String a() {
        Task task;
        m30 d = d();
        if (!j(d)) {
            return (String) d.b;
        }
        String b = xh7.b(this.a);
        pk4 pk4Var = this.e;
        synchronized (pk4Var) {
            task = (Task) ((qt) pk4Var.c).get(b);
            byte b2 = 3;
            if (task == null) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Making new request for: " + b);
                }
                hn2 hn2Var = this.d;
                task = hn2Var.E().continueWithTask(Executors.newSingleThreadExecutor(new qs7("Firebase-Messaging-Task")), new ux4(hn2Var, b2)).onSuccessTask(this.h, new kv2((Object) this, (Object) b, (Object) d, (byte) 12)).continueWithTask((ExecutorService) pk4Var.b, new va8((Object) pk4Var, (Object) b, (byte) 20));
                ((qt) pk4Var.c).put(b, task);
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

    public final m30 d() {
        m30 c;
        ha9 c2 = c(this.b);
        oj4 oj4Var = this.a;
        oj4Var.a();
        String d = "[DEFAULT]".equals(oj4Var.b) ? "" : oj4Var.d();
        String b = xh7.b(this.a);
        synchronized (c2) {
            c = m30.c(((SharedPreferences) c2.b).getString(d + "|T|" + b + "|*", null));
        }
        return c;
    }

    public final void e() {
        Task forException;
        int i;
        ms9 ms9Var = (ms9) this.c.c;
        byte b = 1;
        if (ms9Var.c.b() >= 241100000) {
            hof t = hof.t(ms9Var.b);
            Bundle bundle = Bundle.EMPTY;
            synchronized (t) {
                i = t.a;
                t.a = i + 1;
            }
            forException = t.u(new djf(i, 5, bundle, (byte) 1)).continueWith(up3.d, aed.a);
        } else {
            forException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
        }
        forException.addOnSuccessListener(this.g, new ck4(this, b));
    }

    public final synchronized void f(boolean z) {
        this.k = z;
    }

    public final boolean g() {
        Context context = this.b;
        rs.j(context);
        if (!rs.k(context)) {
            return false;
        }
        if (this.a.b(rk.class) == null) {
            return bxe.a() && m != null;
        }
        return true;
    }

    public final synchronized void h() {
        if (!this.k) {
            i(0L);
        }
    }

    public final synchronized void i(long j) {
        b(new ps0(this, Math.min(Math.max(30L, j << 1), 28800L)), j);
        this.k = true;
    }

    public final boolean j(m30 m30Var) {
        String str;
        if (m30Var != null) {
            String str2 = (String) m30Var.b;
            String a = this.i.a();
            if (System.currentTimeMillis() <= m30Var.a + 604800000 && a.equals((String) m30Var.c)) {
                if (!this.d.r()) {
                    return str2.length() <= 22;
                }
                try {
                    str = (String) Tasks.await(((wj4) this.j).e());
                } catch (InterruptedException | ExecutionException unused) {
                    str = null;
                }
                return !str2.equalsIgnoreCase(str);
            }
        }
        return true;
    }
}
