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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class FirebaseMessaging {
    public static r29 l;
    public static bz8 m = new er2((byte) 5);
    public static ScheduledThreadPoolExecutor n;
    public final gj4 a;
    public final Context b;
    public final ep c;
    public final jm2 d;
    public final vn4 e;
    public final si4 f;
    public final ScheduledThreadPoolExecutor g;
    public final ThreadPoolExecutor h;
    public final bh7 i;
    public final oj4 j;
    public boolean k;

    public FirebaseMessaging(gj4 gj4Var, bz8 bz8Var, bz8 bz8Var2, oj4 oj4Var, bz8 bz8Var3, wgb wgbVar) {
        gj4Var.a();
        Context context = gj4Var.a;
        bh7 bh7Var = new bh7();
        final byte b = 0;
        bh7Var.a = (byte) 0;
        bh7Var.d = context;
        gj4Var.a();
        es9 es9Var = new es9(gj4Var.a);
        ep epVar = new ep();
        epVar.a = gj4Var;
        epVar.b = bh7Var;
        epVar.c = es9Var;
        epVar.d = bz8Var;
        epVar.e = bz8Var2;
        epVar.f = oj4Var;
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new fs7("Firebase-Messaging-Task"));
        final byte b2 = 1;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new fs7("Firebase-Messaging-Init"));
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new fs7("Firebase-Messaging-File-Io"));
        this.k = false;
        m = bz8Var3;
        this.a = gj4Var;
        si4 si4Var = new si4();
        si4Var.d = this;
        si4Var.b = wgbVar;
        this.f = si4Var;
        gj4Var.a();
        Context context2 = gj4Var.a;
        this.b = context2;
        i94 i94Var = new i94();
        this.i = bh7Var;
        this.c = epVar;
        this.j = oj4Var;
        jm2 jm2Var = new jm2(context2, gj4Var, oj4Var, epVar, bh7Var);
        this.d = jm2Var;
        this.e = new vn4(newSingleThreadExecutor);
        this.g = scheduledThreadPoolExecutor;
        this.h = threadPoolExecutor;
        gj4Var.a();
        Context context3 = gj4Var.a;
        if (context3 instanceof Application) {
            ((Application) context3).registerActivityLifecycleCallbacks(i94Var);
        } else {
            Log.w("FirebaseMessaging", "Context " + context3 + " was not an application, can't register for lifecycle callbacks. Some notification events may be dropped as a result.");
        }
        if (jm2Var.r()) {
            rj4 rj4Var = new rj4(this);
            nj4 nj4Var = (nj4) oj4Var;
            synchronized (nj4Var) {
                nj4Var.j.add(rj4Var);
            }
        }
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: sj4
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
                        if (firebaseMessaging.f.x() && firebaseMessaging.j(firebaseMessaging.d())) {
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
                            SharedPreferences a = ize.a(context4);
                            if (!a.contains("proxy_retention") || a.getBoolean("proxy_retention", false) != g) {
                                es9 es9Var2 = (es9) epVar2.c;
                                if (es9Var2.c.b() >= 241100000) {
                                    Bundle l2 = ks2.l("proxy_retention", g);
                                    vnf t = vnf.t(es9Var2.b);
                                    synchronized (t) {
                                        i = t.a;
                                        t.a = i + 1;
                                    }
                                    forException = t.u(new rif(i, 4, l2, (byte) 0));
                                } else {
                                    forException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
                                }
                                forException.addOnSuccessListener(new hc((byte) 1), new u41((byte) 12, context4, g));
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
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor2 = new ScheduledThreadPoolExecutor(1, new fs7("Firebase-Messaging-Topics-Io"));
        Tasks.call(scheduledThreadPoolExecutor2, new g3c(context2, scheduledThreadPoolExecutor2, bh7Var, gj4Var, this, oj4Var, (byte) 0)).addOnSuccessListener(scheduledThreadPoolExecutor, new tj4(this, b));
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: sj4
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
                        if (firebaseMessaging.f.x() && firebaseMessaging.j(firebaseMessaging.d())) {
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
                            SharedPreferences a = ize.a(context4);
                            if (!a.contains("proxy_retention") || a.getBoolean("proxy_retention", false) != g) {
                                es9 es9Var2 = (es9) epVar2.c;
                                if (es9Var2.c.b() >= 241100000) {
                                    Bundle l2 = ks2.l("proxy_retention", g);
                                    vnf t = vnf.t(es9Var2.b);
                                    synchronized (t) {
                                        i = t.a;
                                        t.a = i + 1;
                                    }
                                    forException = t.u(new rif(i, 4, l2, (byte) 0));
                                } else {
                                    forException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
                                }
                                forException.addOnSuccessListener(new hc((byte) 1), new u41((byte) 12, context4, g));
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
                scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new fs7("TAG"));
                n = scheduledThreadPoolExecutor;
            }
            scheduledThreadPoolExecutor.schedule(runnable, j, TimeUnit.SECONDS);
        }
    }

    public static synchronized r29 c(Context context) {
        r29 r29Var;
        synchronized (FirebaseMessaging.class) {
            r29Var = l;
            if (r29Var == null) {
                r29Var = new r29(context);
                l = r29Var;
            }
        }
        return r29Var;
    }

    @Deprecated
    public static synchronized FirebaseMessaging getInstance(gj4 gj4Var) {
        FirebaseMessaging firebaseMessaging;
        synchronized (FirebaseMessaging.class) {
            firebaseMessaging = (FirebaseMessaging) gj4Var.b(FirebaseMessaging.class);
            vye.i(firebaseMessaging, "Firebase Messaging component is not present");
        }
        return firebaseMessaging;
    }

    public final String a() {
        Task task;
        m20 d = d();
        if (!j(d)) {
            return (String) d.b;
        }
        String b = bh7.b(this.a);
        vn4 vn4Var = this.e;
        synchronized (vn4Var) {
            task = (Task) ((ps) vn4Var.c).get(b);
            if (task == null) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Making new request for: " + b);
                }
                jm2 jm2Var = this.d;
                task = jm2Var.E().continueWithTask(Executors.newSingleThreadExecutor(new fs7("Firebase-Messaging-Task")), new b15((Object) jm2Var, (byte) 0)).onSuccessTask(this.h, new ou2((Object) this, (Object) b, (Object) d, (byte) 12)).continueWithTask((ExecutorService) vn4Var.b, new ka8((Object) vn4Var, (Object) b, (byte) 20));
                ((ps) vn4Var.c).put(b, task);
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
        r29 c2 = c(this.b);
        gj4 gj4Var = this.a;
        gj4Var.a();
        String d = "[DEFAULT]".equals(gj4Var.b) ? "" : gj4Var.d();
        String b = bh7.b(this.a);
        synchronized (c2) {
            c = m20.c(((SharedPreferences) c2.b).getString(d + "|T|" + b + "|*", null));
        }
        return c;
    }

    public final void e() {
        Task forException;
        int i;
        es9 es9Var = (es9) this.c.c;
        byte b = 1;
        if (es9Var.c.b() >= 241100000) {
            vnf t = vnf.t(es9Var.b);
            Bundle bundle = Bundle.EMPTY;
            synchronized (t) {
                i = t.a;
                t.a = i + 1;
            }
            forException = t.u(new rif(i, 5, bundle, (byte) 1)).continueWith(xo3.d, odd.a);
        } else {
            forException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
        }
        forException.addOnSuccessListener(this.g, new tj4(this, b));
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
        if (this.a.b(qj.class) == null) {
            return owe.a() && m != null;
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
                    str = (String) Tasks.await(((nj4) this.j).e());
                } catch (InterruptedException | ExecutionException unused) {
                    str = null;
                }
                return !str2.equalsIgnoreCase(str);
            }
        }
        return true;
    }
}
