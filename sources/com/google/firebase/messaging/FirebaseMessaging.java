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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class FirebaseMessaging {
    public static n59 l;
    public static v39 m = new qs2((byte) 5);
    public static ScheduledThreadPoolExecutor n;
    public final ol4 a;
    public final Context b;
    public final wp c;
    public final vn2 d;
    public final et4 e;
    public final dl4 f;
    public final ScheduledThreadPoolExecutor g;
    public final ThreadPoolExecutor h;
    public final qk7 i;
    public final xl4 j;
    public boolean k;

    public FirebaseMessaging(ol4 ol4Var, v39 v39Var, v39 v39Var2, xl4 xl4Var, v39 v39Var3, xlb xlbVar) {
        ol4Var.a();
        Context context = ol4Var.a;
        qk7 qk7Var = new qk7();
        final byte b = 0;
        qk7Var.a = (byte) 0;
        qk7Var.d = context;
        ol4Var.a();
        ww9 ww9Var = new ww9(ol4Var.a);
        wp wpVar = new wp();
        wpVar.a = ol4Var;
        wpVar.b = qk7Var;
        wpVar.c = ww9Var;
        wpVar.d = v39Var;
        wpVar.e = v39Var2;
        wpVar.f = xl4Var;
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new zw7("Firebase-Messaging-Task"));
        final byte b2 = 1;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new zw7("Firebase-Messaging-Init"));
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new zw7("Firebase-Messaging-File-Io"));
        this.k = false;
        m = v39Var3;
        this.a = ol4Var;
        dl4 dl4Var = new dl4();
        dl4Var.d = this;
        dl4Var.b = xlbVar;
        this.f = dl4Var;
        ol4Var.a();
        Context context2 = ol4Var.a;
        this.b = context2;
        db4 db4Var = new db4();
        this.i = qk7Var;
        this.c = wpVar;
        this.j = xl4Var;
        vn2 vn2Var = new vn2(context2, ol4Var, xl4Var, wpVar, qk7Var);
        this.d = vn2Var;
        this.e = new et4(newSingleThreadExecutor);
        this.g = scheduledThreadPoolExecutor;
        this.h = threadPoolExecutor;
        ol4Var.a();
        Context context3 = ol4Var.a;
        if (context3 instanceof Application) {
            ((Application) context3).registerActivityLifecycleCallbacks(db4Var);
        } else {
            Log.w("FirebaseMessaging", "Context " + context3 + " was not an application, can't register for lifecycle callbacks. Some notification events may be dropped as a result.");
        }
        if (vn2Var.s()) {
            am4 am4Var = new am4(this);
            wl4 wl4Var = (wl4) xl4Var;
            synchronized (wl4Var) {
                wl4Var.j.add(am4Var);
            }
        }
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: bm4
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
                        js.j(context4);
                        wp wpVar2 = firebaseMessaging.c;
                        boolean g = firebaseMessaging.g();
                        if (Build.VERSION.SDK_INT >= 29) {
                            SharedPreferences a = m5f.a(context4);
                            if (!a.contains("proxy_retention") || a.getBoolean("proxy_retention", false) != g) {
                                ww9 ww9Var2 = (ww9) wpVar2.c;
                                if (ww9Var2.c.b() >= 241100000) {
                                    Bundle k = gu2.k("proxy_retention", g);
                                    ktf t = ktf.t(ww9Var2.b);
                                    synchronized (t) {
                                        i = t.a;
                                        t.a = i + 1;
                                    }
                                    forException = t.u(new gof(i, 4, k, (byte) 0));
                                } else {
                                    forException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
                                }
                                forException.addOnSuccessListener(new sc((byte) 1), new x51((byte) 12, context4, g));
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
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor2 = new ScheduledThreadPoolExecutor(1, new zw7("Firebase-Messaging-Topics-Io"));
        Tasks.call(scheduledThreadPoolExecutor2, new h8c(context2, scheduledThreadPoolExecutor2, qk7Var, ol4Var, this, xl4Var, (byte) 0)).addOnSuccessListener(scheduledThreadPoolExecutor, new cm4(this, b));
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: bm4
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
                        js.j(context4);
                        wp wpVar2 = firebaseMessaging.c;
                        boolean g = firebaseMessaging.g();
                        if (Build.VERSION.SDK_INT >= 29) {
                            SharedPreferences a = m5f.a(context4);
                            if (!a.contains("proxy_retention") || a.getBoolean("proxy_retention", false) != g) {
                                ww9 ww9Var2 = (ww9) wpVar2.c;
                                if (ww9Var2.c.b() >= 241100000) {
                                    Bundle k = gu2.k("proxy_retention", g);
                                    ktf t = ktf.t(ww9Var2.b);
                                    synchronized (t) {
                                        i = t.a;
                                        t.a = i + 1;
                                    }
                                    forException = t.u(new gof(i, 4, k, (byte) 0));
                                } else {
                                    forException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
                                }
                                forException.addOnSuccessListener(new sc((byte) 1), new x51((byte) 12, context4, g));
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
                scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new zw7("TAG"));
                n = scheduledThreadPoolExecutor;
            }
            scheduledThreadPoolExecutor.schedule(runnable, j, TimeUnit.SECONDS);
        }
    }

    public static synchronized n59 c(Context context) {
        n59 n59Var;
        synchronized (FirebaseMessaging.class) {
            n59Var = l;
            if (n59Var == null) {
                n59Var = new n59(context);
                l = n59Var;
            }
        }
        return n59Var;
    }

    @Deprecated
    public static synchronized FirebaseMessaging getInstance(ol4 ol4Var) {
        FirebaseMessaging firebaseMessaging;
        synchronized (FirebaseMessaging.class) {
            firebaseMessaging = (FirebaseMessaging) ol4Var.b(FirebaseMessaging.class);
            r4f.i(firebaseMessaging, "Firebase Messaging component is not present");
        }
        return firebaseMessaging;
    }

    public final String a() {
        Task task;
        p30 d = d();
        if (!j(d)) {
            return (String) d.b;
        }
        String b = qk7.b(this.a);
        et4 et4Var = this.e;
        synchronized (et4Var) {
            task = (Task) ((ht) et4Var.c).get(b);
            if (task == null) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Making new request for: " + b);
                }
                vn2 vn2Var = this.d;
                task = vn2Var.E().continueWithTask(Executors.newSingleThreadExecutor(new zw7("Firebase-Messaging-Task")), new d45((Object) vn2Var, (byte) 0)).onSuccessTask(this.h, new gw2((Object) this, (Object) b, (Object) d, (byte) 12)).continueWithTask((ExecutorService) et4Var.b, new bf8((Object) et4Var, (Object) b, (byte) 19));
                ((ht) et4Var.c).put(b, task);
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

    public final p30 d() {
        p30 c;
        n59 c2 = c(this.b);
        ol4 ol4Var = this.a;
        ol4Var.a();
        String d = "[DEFAULT]".equals(ol4Var.b) ? "" : ol4Var.d();
        String b = qk7.b(this.a);
        synchronized (c2) {
            c = p30.c(((SharedPreferences) c2.b).getString(d + "|T|" + b + "|*", null));
        }
        return c;
    }

    public final void e() {
        Task forException;
        int i;
        ww9 ww9Var = (ww9) this.c.c;
        byte b = 1;
        if (ww9Var.c.b() >= 241100000) {
            ktf t = ktf.t(ww9Var.b);
            Bundle bundle = Bundle.EMPTY;
            synchronized (t) {
                i = t.a;
                t.a = i + 1;
            }
            forException = t.u(new gof(i, 5, bundle, (byte) 1)).continueWith(uq3.d, djd.a);
        } else {
            forException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
        }
        forException.addOnSuccessListener(this.g, new cm4(this, b));
    }

    public final synchronized void f(boolean z) {
        this.k = z;
    }

    public final boolean g() {
        Context context = this.b;
        js.j(context);
        if (!js.k(context)) {
            return false;
        }
        if (this.a.b(fk.class) == null) {
            return f2f.a() && m != null;
        }
        return true;
    }

    public final synchronized void h() {
        if (!this.k) {
            i(0L);
        }
    }

    public final synchronized void i(long j) {
        b(new ss0(this, Math.min(Math.max(30L, j << 1), 28800L)), j);
        this.k = true;
    }

    public final boolean j(p30 p30Var) {
        String str;
        if (p30Var != null) {
            String str2 = (String) p30Var.b;
            String a = this.i.a();
            if (System.currentTimeMillis() <= p30Var.a + 604800000 && a.equals((String) p30Var.c)) {
                if (!this.d.s()) {
                    return str2.length() <= 22;
                }
                try {
                    str = (String) Tasks.await(((wl4) this.j).e());
                } catch (InterruptedException | ExecutionException unused) {
                    str = null;
                }
                return !str2.equalsIgnoreCase(str);
            }
        }
        return true;
    }
}
