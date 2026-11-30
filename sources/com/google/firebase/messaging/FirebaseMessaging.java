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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class FirebaseMessaging {
    public static eb9 l;
    public static k09 m = new fr2((byte) 5);
    public static ScheduledThreadPoolExecutor n;
    public final mj4 a;
    public final Context b;
    public final ep c;
    public final km2 d;
    public final ao4 e;
    public final zi4 f;
    public final ScheduledThreadPoolExecutor g;
    public final ThreadPoolExecutor h;
    public final ei7 i;
    public final vj4 j;
    public boolean k;

    public FirebaseMessaging(mj4 mj4Var, k09 k09Var, k09 k09Var2, vj4 vj4Var, k09 k09Var3, dib dibVar) {
        mj4Var.a();
        Context context = mj4Var.a;
        ei7 ei7Var = new ei7();
        final byte b = 0;
        ei7Var.a = (byte) 0;
        ei7Var.d = context;
        mj4Var.a();
        lt9 lt9Var = new lt9(mj4Var.a);
        ep epVar = new ep();
        epVar.a = mj4Var;
        epVar.b = ei7Var;
        epVar.c = lt9Var;
        epVar.d = k09Var;
        epVar.e = k09Var2;
        epVar.f = vj4Var;
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new nt7("Firebase-Messaging-Task"));
        final byte b2 = 1;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new nt7("Firebase-Messaging-Init"));
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new nt7("Firebase-Messaging-File-Io"));
        this.k = false;
        m = k09Var3;
        this.a = mj4Var;
        zi4 zi4Var = new zi4();
        zi4Var.d = this;
        zi4Var.b = dibVar;
        this.f = zi4Var;
        mj4Var.a();
        Context context2 = mj4Var.a;
        this.b = context2;
        k94 k94Var = new k94();
        this.i = ei7Var;
        this.c = epVar;
        this.j = vj4Var;
        km2 km2Var = new km2(context2, mj4Var, vj4Var, epVar, ei7Var);
        this.d = km2Var;
        this.e = new ao4(newSingleThreadExecutor);
        this.g = scheduledThreadPoolExecutor;
        this.h = threadPoolExecutor;
        mj4Var.a();
        Context context3 = mj4Var.a;
        if (context3 instanceof Application) {
            ((Application) context3).registerActivityLifecycleCallbacks(k94Var);
        } else {
            Log.w("FirebaseMessaging", "Context " + context3 + " was not an application, can't register for lifecycle callbacks. Some notification events may be dropped as a result.");
        }
        if (km2Var.r()) {
            yj4 yj4Var = new yj4(this);
            uj4 uj4Var = (uj4) vj4Var;
            synchronized (uj4Var) {
                uj4Var.j.add(yj4Var);
            }
        }
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: zj4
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
                        rr.j(context4);
                        ep epVar2 = firebaseMessaging.c;
                        boolean g = firebaseMessaging.g();
                        if (Build.VERSION.SDK_INT >= 29) {
                            SharedPreferences a = c1f.a(context4);
                            if (!a.contains("proxy_retention") || a.getBoolean("proxy_retention", false) != g) {
                                lt9 lt9Var2 = (lt9) epVar2.c;
                                if (lt9Var2.c.b() >= 241100000) {
                                    Bundle l2 = ls2.l("proxy_retention", g);
                                    npf t = npf.t(lt9Var2.b);
                                    synchronized (t) {
                                        i = t.a;
                                        t.a = i + 1;
                                    }
                                    forException = t.u(new jkf(i, 4, l2, (byte) 0));
                                } else {
                                    forException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
                                }
                                forException.addOnSuccessListener(new ic((byte) 1), new u41((byte) 12, context4, g));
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
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor2 = new ScheduledThreadPoolExecutor(1, new nt7("Firebase-Messaging-Topics-Io"));
        Tasks.call(scheduledThreadPoolExecutor2, new n4c(context2, scheduledThreadPoolExecutor2, ei7Var, mj4Var, this, vj4Var, (byte) 0)).addOnSuccessListener(scheduledThreadPoolExecutor, new ak4(this, b));
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: zj4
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
                        rr.j(context4);
                        ep epVar2 = firebaseMessaging.c;
                        boolean g = firebaseMessaging.g();
                        if (Build.VERSION.SDK_INT >= 29) {
                            SharedPreferences a = c1f.a(context4);
                            if (!a.contains("proxy_retention") || a.getBoolean("proxy_retention", false) != g) {
                                lt9 lt9Var2 = (lt9) epVar2.c;
                                if (lt9Var2.c.b() >= 241100000) {
                                    Bundle l2 = ls2.l("proxy_retention", g);
                                    npf t = npf.t(lt9Var2.b);
                                    synchronized (t) {
                                        i = t.a;
                                        t.a = i + 1;
                                    }
                                    forException = t.u(new jkf(i, 4, l2, (byte) 0));
                                } else {
                                    forException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
                                }
                                forException.addOnSuccessListener(new ic((byte) 1), new u41((byte) 12, context4, g));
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
                scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new nt7("TAG"));
                n = scheduledThreadPoolExecutor;
            }
            scheduledThreadPoolExecutor.schedule(runnable, j, TimeUnit.SECONDS);
        }
    }

    public static synchronized eb9 c(Context context) {
        eb9 eb9Var;
        synchronized (FirebaseMessaging.class) {
            eb9Var = l;
            if (eb9Var == null) {
                eb9Var = new eb9(context);
                l = eb9Var;
            }
        }
        return eb9Var;
    }

    @Deprecated
    public static synchronized FirebaseMessaging getInstance(mj4 mj4Var) {
        FirebaseMessaging firebaseMessaging;
        synchronized (FirebaseMessaging.class) {
            firebaseMessaging = (FirebaseMessaging) mj4Var.b(FirebaseMessaging.class);
            r0f.i(firebaseMessaging, "Firebase Messaging component is not present");
        }
        return firebaseMessaging;
    }

    public final String a() {
        Task task;
        m20 d = d();
        if (!j(d)) {
            return (String) d.b;
        }
        String b = ei7.b(this.a);
        ao4 ao4Var = this.e;
        synchronized (ao4Var) {
            task = (Task) ((ps) ao4Var.c).get(b);
            if (task == null) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Making new request for: " + b);
                }
                km2 km2Var = this.d;
                task = km2Var.E().continueWithTask(Executors.newSingleThreadExecutor(new nt7("Firebase-Messaging-Task")), new yu3(km2Var, (byte) 29)).onSuccessTask(this.h, new pu2((Object) this, (Object) b, (Object) d, (byte) 12)).continueWithTask((ExecutorService) ao4Var.b, new rb8((Object) ao4Var, (Object) b, (byte) 20));
                ((ps) ao4Var.c).put(b, task);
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

    public final m20 d() {
        m20 c;
        eb9 c2 = c(this.b);
        mj4 mj4Var = this.a;
        mj4Var.a();
        String d = "[DEFAULT]".equals(mj4Var.b) ? "" : mj4Var.d();
        String b = ei7.b(this.a);
        synchronized (c2) {
            c = m20.c(((SharedPreferences) c2.b).getString(d + "|T|" + b + "|*", null));
        }
        return c;
    }

    public final void e() {
        Task forException;
        int i;
        lt9 lt9Var = (lt9) this.c.c;
        byte b = 1;
        if (lt9Var.c.b() >= 241100000) {
            npf t = npf.t(lt9Var.b);
            Bundle bundle = Bundle.EMPTY;
            synchronized (t) {
                i = t.a;
                t.a = i + 1;
            }
            forException = t.u(new jkf(i, 5, bundle, (byte) 1)).continueWith(ap3.d, gfd.a);
        } else {
            forException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
        }
        forException.addOnSuccessListener(this.g, new ak4(this, b));
    }

    public final synchronized void f(boolean z) {
        this.k = z;
    }

    public final boolean g() {
        Context context = this.b;
        rr.j(context);
        if (!rr.k(context)) {
            return false;
        }
        if (this.a.b(rj.class) == null) {
            return jye.a() && m != null;
        }
        return true;
    }

    public final synchronized void h() {
        if (!this.k) {
            i(0L);
        }
    }

    public final synchronized void i(long j) {
        b(new pr0(this, Math.min(Math.max(30L, j << 1), 28800L)), j);
        this.k = true;
    }

    public final boolean j(m20 m20Var) {
        String str;
        if (m20Var != null) {
            String str2 = (String) m20Var.b;
            String a = this.i.a();
            if (System.currentTimeMillis() <= m20Var.a + 604800000 && a.equals((String) m20Var.c)) {
                if (!this.d.r()) {
                    return str2.length() <= 22;
                }
                try {
                    str = (String) Tasks.await(((uj4) this.j).e());
                } catch (InterruptedException | ExecutionException unused) {
                    str = null;
                }
                return !str2.equalsIgnoreCase(str);
            }
        }
        return true;
    }
}
