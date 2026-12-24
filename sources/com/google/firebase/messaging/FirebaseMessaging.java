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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class FirebaseMessaging {
    public static r39 l;
    public static ne9 m = new ov2((byte) 5);
    public static ScheduledThreadPoolExecutor n;
    public final hr4 a;
    public final Context b;
    public final fr c;
    public final rq2 d;
    public final aj4 e;
    public final vq4 f;
    public final ScheduledThreadPoolExecutor g;
    public final ThreadPoolExecutor h;
    public final pt7 i;
    public final qr4 j;
    public boolean k;

    public FirebaseMessaging(hr4 hr4Var, ne9 ne9Var, ne9 ne9Var2, qr4 qr4Var, ne9 ne9Var3, nyb nybVar) {
        hr4Var.a();
        Context context = hr4Var.a;
        pt7 pt7Var = new pt7();
        final byte b = 0;
        pt7Var.a = (byte) 0;
        pt7Var.d = context;
        hr4Var.a();
        w7a w7aVar = new w7a(hr4Var.a);
        fr frVar = new fr();
        frVar.a = hr4Var;
        frVar.b = pt7Var;
        frVar.c = w7aVar;
        frVar.d = ne9Var;
        frVar.e = ne9Var2;
        frVar.f = qr4Var;
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new k68("Firebase-Messaging-Task"));
        final byte b2 = 1;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new k68("Firebase-Messaging-Init"));
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new k68("Firebase-Messaging-File-Io"));
        this.k = false;
        m = ne9Var3;
        this.a = hr4Var;
        vq4 vq4Var = new vq4();
        vq4Var.d = this;
        vq4Var.b = nybVar;
        this.f = vq4Var;
        hr4Var.a();
        Context context2 = hr4Var.a;
        this.b = context2;
        og4 og4Var = new og4();
        this.i = pt7Var;
        this.c = frVar;
        this.j = qr4Var;
        rq2 rq2Var = new rq2(context2, hr4Var, qr4Var, frVar, pt7Var);
        this.d = rq2Var;
        this.e = new aj4(newSingleThreadExecutor);
        this.g = scheduledThreadPoolExecutor;
        this.h = threadPoolExecutor;
        hr4Var.a();
        Context context3 = hr4Var.a;
        if (context3 instanceof Application) {
            ((Application) context3).registerActivityLifecycleCallbacks(og4Var);
        } else {
            Log.w("FirebaseMessaging", "Context " + context3 + " was not an application, can't register for lifecycle callbacks. Some notification events may be dropped as a result.");
        }
        if (rq2Var.r()) {
            tr4 tr4Var = new tr4(this);
            pr4 pr4Var = (pr4) qr4Var;
            synchronized (pr4Var) {
                pr4Var.j.add(tr4Var);
            }
        }
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: ur4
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
                        ue.n(context4);
                        fr frVar2 = firebaseMessaging.c;
                        boolean g = firebaseMessaging.g();
                        if (Build.VERSION.SDK_INT >= 29) {
                            SharedPreferences a = qlf.a(context4);
                            if (!a.contains("proxy_retention") || a.getBoolean("proxy_retention", false) != g) {
                                w7a w7aVar2 = (w7a) frVar2.c;
                                if (w7aVar2.c.b() >= 241100000) {
                                    Bundle m2 = ax2.m("proxy_retention", g);
                                    u8g t = u8g.t(w7aVar2.b);
                                    synchronized (t) {
                                        i = t.a;
                                        t.a = i + 1;
                                    }
                                    forException = t.u(new q3g(i, 4, m2, (byte) 0));
                                } else {
                                    forException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
                                }
                                forException.addOnSuccessListener(new oc((byte) 1), new t71((byte) 12, context4, g));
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
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor2 = new ScheduledThreadPoolExecutor(1, new k68("Firebase-Messaging-Topics-Io"));
        Tasks.call(scheduledThreadPoolExecutor2, new llc(context2, scheduledThreadPoolExecutor2, pt7Var, hr4Var, this, qr4Var, (byte) 0)).addOnSuccessListener(scheduledThreadPoolExecutor, new vr4(this, b));
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: ur4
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
                        ue.n(context4);
                        fr frVar2 = firebaseMessaging.c;
                        boolean g = firebaseMessaging.g();
                        if (Build.VERSION.SDK_INT >= 29) {
                            SharedPreferences a = qlf.a(context4);
                            if (!a.contains("proxy_retention") || a.getBoolean("proxy_retention", false) != g) {
                                w7a w7aVar2 = (w7a) frVar2.c;
                                if (w7aVar2.c.b() >= 241100000) {
                                    Bundle m2 = ax2.m("proxy_retention", g);
                                    u8g t = u8g.t(w7aVar2.b);
                                    synchronized (t) {
                                        i = t.a;
                                        t.a = i + 1;
                                    }
                                    forException = t.u(new q3g(i, 4, m2, (byte) 0));
                                } else {
                                    forException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
                                }
                                forException.addOnSuccessListener(new oc((byte) 1), new t71((byte) 12, context4, g));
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
                scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new k68("TAG"));
                n = scheduledThreadPoolExecutor;
            }
            scheduledThreadPoolExecutor.schedule(runnable, j, TimeUnit.SECONDS);
        }
    }

    public static synchronized r39 c(Context context) {
        r39 r39Var;
        synchronized (FirebaseMessaging.class) {
            r39Var = l;
            if (r39Var == null) {
                r39Var = new r39(context);
                l = r39Var;
            }
        }
        return r39Var;
    }

    @Deprecated
    public static synchronized FirebaseMessaging getInstance(hr4 hr4Var) {
        FirebaseMessaging firebaseMessaging;
        synchronized (FirebaseMessaging.class) {
            firebaseMessaging = (FirebaseMessaging) hr4Var.b(FirebaseMessaging.class);
            zkf.i(firebaseMessaging, "Firebase Messaging component is not present");
        }
        return firebaseMessaging;
    }

    public final String a() {
        Task task;
        e50 d = d();
        if (!j(d)) {
            return (String) d.b;
        }
        String b = pt7.b(this.a);
        aj4 aj4Var = this.e;
        synchronized (aj4Var) {
            task = (Task) ((ru) aj4Var.c).get(b);
            byte b2 = 3;
            if (task == null) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Making new request for: " + b);
                }
                rq2 rq2Var = this.d;
                task = rq2Var.F().continueWithTask(Executors.newSingleThreadExecutor(new k68("Firebase-Messaging-Task")), new g75(rq2Var, b2)).onSuccessTask(this.h, new ez2((Object) this, (Object) b, (Object) d, (byte) 12)).continueWithTask((ExecutorService) aj4Var.b, new ol8((Object) aj4Var, (Object) b, (byte) 23));
                ((ru) aj4Var.c).put(b, task);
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

    public final e50 d() {
        e50 c;
        r39 c2 = c(this.b);
        hr4 hr4Var = this.a;
        hr4Var.a();
        String d = "[DEFAULT]".equals(hr4Var.b) ? "" : hr4Var.d();
        String b = pt7.b(this.a);
        synchronized (c2) {
            c = e50.c(((SharedPreferences) c2.b).getString(d + "|T|" + b + "|*", null));
        }
        return c;
    }

    public final void e() {
        Task forException;
        int i;
        w7a w7aVar = (w7a) this.c.c;
        byte b = 1;
        if (w7aVar.c.b() >= 241100000) {
            u8g t = u8g.t(w7aVar.b);
            Bundle bundle = Bundle.EMPTY;
            synchronized (t) {
                i = t.a;
                t.a = i + 1;
            }
            forException = t.u(new q3g(i, 5, bundle, (byte) 1)).continueWith(jv3.d, s7d.a);
        } else {
            forException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
        }
        forException.addOnSuccessListener(this.g, new vr4(this, b));
    }

    public final synchronized void f(boolean z) {
        this.k = z;
    }

    public final boolean g() {
        Context context = this.b;
        ue.n(context);
        if (!ue.p(context)) {
            return false;
        }
        if (this.a.b(ml.class) == null) {
            return fif.a() && m != null;
        }
        return true;
    }

    public final synchronized void h() {
        if (!this.k) {
            i(0L);
        }
    }

    public final synchronized void i(long j) {
        b(new lu0(this, Math.min(Math.max(30L, j << 1), 28800L)), j);
        this.k = true;
    }

    public final boolean j(e50 e50Var) {
        String str;
        if (e50Var != null) {
            String str2 = (String) e50Var.b;
            String a = this.i.a();
            if (System.currentTimeMillis() <= e50Var.a + 604800000 && a.equals((String) e50Var.c)) {
                if (!this.d.r()) {
                    return str2.length() <= 22;
                }
                try {
                    str = (String) Tasks.await(((pr4) this.j).e());
                } catch (InterruptedException | ExecutionException unused) {
                    str = null;
                }
                return !str2.equalsIgnoreCase(str);
            }
        }
        return true;
    }
}
