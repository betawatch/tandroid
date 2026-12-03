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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public class FirebaseMessaging {
    public static gw8 l;
    public static f29 m = new ms2((byte) 5);
    public static ScheduledThreadPoolExecutor n;
    public final cl4 a;
    public final Context b;
    public final rp c;
    public final sn2 d;
    public final em4 e;
    public final qk4 f;
    public final ScheduledThreadPoolExecutor g;
    public final ThreadPoolExecutor h;
    public final zj7 i;
    public final ll4 j;
    public boolean k;

    public FirebaseMessaging(cl4 cl4Var, f29 f29Var, f29 f29Var2, ll4 ll4Var, f29 f29Var3, ckb ckbVar) {
        cl4Var.a();
        Context context = cl4Var.a;
        zj7 zj7Var = new zj7();
        final byte b = 0;
        zj7Var.a = (byte) 0;
        zj7Var.d = context;
        cl4Var.a();
        ev9 ev9Var = new ev9(cl4Var.a);
        rp rpVar = new rp();
        rpVar.a = cl4Var;
        rpVar.b = zj7Var;
        rpVar.c = ev9Var;
        rpVar.d = f29Var;
        rpVar.e = f29Var2;
        rpVar.f = ll4Var;
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new iv7("Firebase-Messaging-Task"));
        final byte b2 = 1;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new iv7("Firebase-Messaging-Init"));
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new iv7("Firebase-Messaging-File-Io"));
        this.k = false;
        m = f29Var3;
        this.a = cl4Var;
        qk4 qk4Var = new qk4();
        qk4Var.d = this;
        qk4Var.b = ckbVar;
        this.f = qk4Var;
        cl4Var.a();
        Context context2 = cl4Var.a;
        this.b = context2;
        ab4 ab4Var = new ab4();
        this.i = zj7Var;
        this.c = rpVar;
        this.j = ll4Var;
        sn2 sn2Var = new sn2(context2, cl4Var, ll4Var, rpVar, zj7Var);
        this.d = sn2Var;
        this.e = new em4(newSingleThreadExecutor);
        this.g = scheduledThreadPoolExecutor;
        this.h = threadPoolExecutor;
        cl4Var.a();
        Context context3 = cl4Var.a;
        if (context3 instanceof Application) {
            ((Application) context3).registerActivityLifecycleCallbacks(ab4Var);
        } else {
            Log.w("FirebaseMessaging", "Context " + context3 + " was not an application, can't register for lifecycle callbacks. Some notification events may be dropped as a result.");
        }
        if (sn2Var.r()) {
            ol4 ol4Var = new ol4(this);
            kl4 kl4Var = (kl4) ll4Var;
            synchronized (kl4Var) {
                kl4Var.j.add(ol4Var);
            }
        }
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: pl4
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
                        es.j(context4);
                        rp rpVar2 = firebaseMessaging.c;
                        boolean g = firebaseMessaging.g();
                        if (Build.VERSION.SDK_INT >= 29) {
                            SharedPreferences a = o3f.a(context4);
                            if (!a.contains("proxy_retention") || a.getBoolean("proxy_retention", false) != g) {
                                ev9 ev9Var2 = (ev9) rpVar2.c;
                                if (ev9Var2.c.b() >= 241100000) {
                                    Bundle k = zt2.k("proxy_retention", g);
                                    prf t = prf.t(ev9Var2.b);
                                    synchronized (t) {
                                        i = t.a;
                                        t.a = i + 1;
                                    }
                                    forException = t.u(new lmf(i, 4, k, (byte) 0));
                                } else {
                                    forException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
                                }
                                forException.addOnSuccessListener(new qc((byte) 1), new s51((byte) 12, context4, g));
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
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor2 = new ScheduledThreadPoolExecutor(1, new iv7("Firebase-Messaging-Topics-Io"));
        Tasks.call(scheduledThreadPoolExecutor2, new n6c(context2, scheduledThreadPoolExecutor2, zj7Var, cl4Var, this, ll4Var, (byte) 0)).addOnSuccessListener(scheduledThreadPoolExecutor, new ql4(this, b));
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: pl4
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
                        es.j(context4);
                        rp rpVar2 = firebaseMessaging.c;
                        boolean g = firebaseMessaging.g();
                        if (Build.VERSION.SDK_INT >= 29) {
                            SharedPreferences a = o3f.a(context4);
                            if (!a.contains("proxy_retention") || a.getBoolean("proxy_retention", false) != g) {
                                ev9 ev9Var2 = (ev9) rpVar2.c;
                                if (ev9Var2.c.b() >= 241100000) {
                                    Bundle k = zt2.k("proxy_retention", g);
                                    prf t = prf.t(ev9Var2.b);
                                    synchronized (t) {
                                        i = t.a;
                                        t.a = i + 1;
                                    }
                                    forException = t.u(new lmf(i, 4, k, (byte) 0));
                                } else {
                                    forException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
                                }
                                forException.addOnSuccessListener(new qc((byte) 1), new s51((byte) 12, context4, g));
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
                scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new iv7("TAG"));
                n = scheduledThreadPoolExecutor;
            }
            scheduledThreadPoolExecutor.schedule(runnable, j, TimeUnit.SECONDS);
        }
    }

    public static synchronized gw8 c(Context context) {
        gw8 gw8Var;
        synchronized (FirebaseMessaging.class) {
            gw8Var = l;
            if (gw8Var == null) {
                gw8Var = new gw8(context);
                l = gw8Var;
            }
        }
        return gw8Var;
    }

    @Deprecated
    public static synchronized FirebaseMessaging getInstance(cl4 cl4Var) {
        FirebaseMessaging firebaseMessaging;
        synchronized (FirebaseMessaging.class) {
            firebaseMessaging = (FirebaseMessaging) cl4Var.b(FirebaseMessaging.class);
            u2f.i(firebaseMessaging, "Firebase Messaging component is not present");
        }
        return firebaseMessaging;
    }

    public final String a() {
        Task task;
        k30 d = d();
        if (!j(d)) {
            return (String) d.b;
        }
        String b = zj7.b(this.a);
        em4 em4Var = this.e;
        synchronized (em4Var) {
            task = (Task) ((ct) em4Var.c).get(b);
            if (task == null) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Making new request for: " + b);
                }
                sn2 sn2Var = this.d;
                task = sn2Var.E().continueWithTask(Executors.newSingleThreadExecutor(new iv7("Firebase-Messaging-Task")), new p35((Object) sn2Var, (byte) 0)).onSuccessTask(this.h, new cw2((Object) this, (Object) b, (Object) d, (byte) 12)).continueWithTask((ExecutorService) em4Var.b, new md8((Object) em4Var, (Object) b, (byte) 20));
                ((ct) em4Var.c).put(b, task);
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

    public final k30 d() {
        k30 c;
        gw8 c2 = c(this.b);
        cl4 cl4Var = this.a;
        cl4Var.a();
        String d = "[DEFAULT]".equals(cl4Var.b) ? "" : cl4Var.d();
        String b = zj7.b(this.a);
        synchronized (c2) {
            c = k30.c(((SharedPreferences) c2.b).getString(d + "|T|" + b + "|*", null));
        }
        return c;
    }

    public final void e() {
        Task forException;
        int i;
        ev9 ev9Var = (ev9) this.c.c;
        byte b = 1;
        if (ev9Var.c.b() >= 241100000) {
            prf t = prf.t(ev9Var.b);
            Bundle bundle = Bundle.EMPTY;
            synchronized (t) {
                i = t.a;
                t.a = i + 1;
            }
            forException = t.u(new lmf(i, 5, bundle, (byte) 1)).continueWith(pq3.d, ihd.a);
        } else {
            forException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
        }
        forException.addOnSuccessListener(this.g, new ql4(this, b));
    }

    public final synchronized void f(boolean z) {
        this.k = z;
    }

    public final boolean g() {
        Context context = this.b;
        es.j(context);
        if (!es.k(context)) {
            return false;
        }
        if (this.a.b(zj.class) == null) {
            return k0f.a() && m != null;
        }
        return true;
    }

    public final synchronized void h() {
        if (!this.k) {
            i(0L);
        }
    }

    public final synchronized void i(long j) {
        b(new ns0(this, Math.min(Math.max(30L, j << 1), 28800L)), j);
        this.k = true;
    }

    public final boolean j(k30 k30Var) {
        String str;
        if (k30Var != null) {
            String str2 = (String) k30Var.b;
            String a = this.i.a();
            if (System.currentTimeMillis() <= k30Var.a + 604800000 && a.equals((String) k30Var.c)) {
                if (!this.d.r()) {
                    return str2.length() <= 22;
                }
                try {
                    str = (String) Tasks.await(((kl4) this.j).e());
                } catch (InterruptedException | ExecutionException unused) {
                    str = null;
                }
                return !str2.equalsIgnoreCase(str);
            }
        }
        return true;
    }
}
