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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class FirebaseMessaging {
    public static zk8 l;
    public static kd9 m = new fv2((byte) 5);
    public static ScheduledThreadPoolExecutor n;
    public final xq4 a;
    public final Context b;
    public final dr c;
    public final iq2 d;
    public final si4 e;
    public final lq4 f;
    public final ScheduledThreadPoolExecutor g;
    public final ThreadPoolExecutor h;
    public final xs7 i;
    public final gr4 j;
    public boolean k;

    public FirebaseMessaging(xq4 xq4Var, kd9 kd9Var, kd9 kd9Var2, gr4 gr4Var, kd9 kd9Var3, bxb bxbVar) {
        xq4Var.a();
        Context context = xq4Var.a;
        xs7 xs7Var = new xs7();
        final byte b = 0;
        xs7Var.a = (byte) 0;
        xs7Var.d = context;
        xq4Var.a();
        q6a q6aVar = new q6a(xq4Var.a);
        dr drVar = new dr();
        drVar.a = xq4Var;
        drVar.b = xs7Var;
        drVar.c = q6aVar;
        drVar.d = kd9Var;
        drVar.e = kd9Var2;
        drVar.f = gr4Var;
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new r58("Firebase-Messaging-Task"));
        final byte b2 = 1;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new r58("Firebase-Messaging-Init"));
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new r58("Firebase-Messaging-File-Io"));
        this.k = false;
        m = kd9Var3;
        this.a = xq4Var;
        lq4 lq4Var = new lq4();
        lq4Var.d = this;
        lq4Var.b = bxbVar;
        this.f = lq4Var;
        xq4Var.a();
        Context context2 = xq4Var.a;
        this.b = context2;
        gg4 gg4Var = new gg4();
        this.i = xs7Var;
        this.c = drVar;
        this.j = gr4Var;
        iq2 iq2Var = new iq2(context2, xq4Var, gr4Var, drVar, xs7Var);
        this.d = iq2Var;
        this.e = new si4(newSingleThreadExecutor);
        this.g = scheduledThreadPoolExecutor;
        this.h = threadPoolExecutor;
        xq4Var.a();
        Context context3 = xq4Var.a;
        if (context3 instanceof Application) {
            ((Application) context3).registerActivityLifecycleCallbacks(gg4Var);
        } else {
            Log.w("FirebaseMessaging", "Context " + context3 + " was not an application, can't register for lifecycle callbacks. Some notification events may be dropped as a result.");
        }
        if (iq2Var.n()) {
            jr4 jr4Var = new jr4(this);
            fr4 fr4Var = (fr4) gr4Var;
            synchronized (fr4Var) {
                fr4Var.j.add(jr4Var);
            }
        }
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: kr4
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
                        if (firebaseMessaging.f.y() && firebaseMessaging.j(firebaseMessaging.d())) {
                            firebaseMessaging.h();
                            return;
                        }
                        return;
                    default:
                        Context context4 = firebaseMessaging.b;
                        te.n(context4);
                        dr drVar2 = firebaseMessaging.c;
                        boolean g = firebaseMessaging.g();
                        if (Build.VERSION.SDK_INT >= 29) {
                            SharedPreferences a = l3h.a(context4);
                            if (!a.contains("proxy_retention") || a.getBoolean("proxy_retention", false) != g) {
                                q6a q6aVar2 = (q6a) drVar2.c;
                                if (q6aVar2.c.b() >= 241100000) {
                                    Bundle m2 = rw2.m("proxy_retention", g);
                                    mqh t = mqh.t(q6aVar2.b);
                                    synchronized (t) {
                                        i = t.a;
                                        t.a = i + 1;
                                    }
                                    forException = t.u(new hlh(i, 4, m2, (byte) 0));
                                } else {
                                    forException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
                                }
                                forException.addOnSuccessListener(new oc((byte) 1), new m71((byte) 12, context4, g));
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
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor2 = new ScheduledThreadPoolExecutor(1, new r58("Firebase-Messaging-Topics-Io"));
        Tasks.call(scheduledThreadPoolExecutor2, new c3e(context2, scheduledThreadPoolExecutor2, xs7Var, xq4Var, this, gr4Var, (byte) 0)).addOnSuccessListener(scheduledThreadPoolExecutor, new lr4(this, b));
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: kr4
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
                        if (firebaseMessaging.f.y() && firebaseMessaging.j(firebaseMessaging.d())) {
                            firebaseMessaging.h();
                            return;
                        }
                        return;
                    default:
                        Context context4 = firebaseMessaging.b;
                        te.n(context4);
                        dr drVar2 = firebaseMessaging.c;
                        boolean g = firebaseMessaging.g();
                        if (Build.VERSION.SDK_INT >= 29) {
                            SharedPreferences a = l3h.a(context4);
                            if (!a.contains("proxy_retention") || a.getBoolean("proxy_retention", false) != g) {
                                q6a q6aVar2 = (q6a) drVar2.c;
                                if (q6aVar2.c.b() >= 241100000) {
                                    Bundle m2 = rw2.m("proxy_retention", g);
                                    mqh t = mqh.t(q6aVar2.b);
                                    synchronized (t) {
                                        i = t.a;
                                        t.a = i + 1;
                                    }
                                    forException = t.u(new hlh(i, 4, m2, (byte) 0));
                                } else {
                                    forException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
                                }
                                forException.addOnSuccessListener(new oc((byte) 1), new m71((byte) 12, context4, g));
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
                scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new r58("TAG"));
                n = scheduledThreadPoolExecutor;
            }
            scheduledThreadPoolExecutor.schedule(runnable, j, TimeUnit.SECONDS);
        }
    }

    public static synchronized zk8 c(Context context) {
        zk8 zk8Var;
        synchronized (FirebaseMessaging.class) {
            zk8Var = l;
            if (zk8Var == null) {
                zk8Var = new zk8(context);
                l = zk8Var;
            }
        }
        return zk8Var;
    }

    @Deprecated
    public static synchronized FirebaseMessaging getInstance(xq4 xq4Var) {
        FirebaseMessaging firebaseMessaging;
        synchronized (FirebaseMessaging.class) {
            firebaseMessaging = (FirebaseMessaging) xq4Var.b(FirebaseMessaging.class);
            t2h.i(firebaseMessaging, "Firebase Messaging component is not present");
        }
        return firebaseMessaging;
    }

    public final String a() {
        Task task;
        c50 d = d();
        if (!j(d)) {
            return (String) d.b;
        }
        String b = xs7.b(this.a);
        si4 si4Var = this.e;
        synchronized (si4Var) {
            task = (Task) ((pu) si4Var.c).get(b);
            if (task == null) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Making new request for: " + b);
                }
                iq2 iq2Var = this.d;
                task = iq2Var.E().continueWithTask(Executors.newSingleThreadExecutor(new r58("Firebase-Messaging-Task")), new s55((Object) iq2Var, (byte) 4)).onSuccessTask(this.h, new vy2((Object) this, (Object) b, (Object) d, (byte) 12)).continueWithTask((ExecutorService) si4Var.b, new hk8((Object) si4Var, (Object) b, (byte) 24));
                ((pu) si4Var.c).put(b, task);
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

    public final c50 d() {
        c50 f;
        zk8 c = c(this.b);
        xq4 xq4Var = this.a;
        xq4Var.a();
        String d = "[DEFAULT]".equals(xq4Var.b) ? "" : xq4Var.d();
        String b = xs7.b(this.a);
        synchronized (c) {
            f = c50.f(((SharedPreferences) c.b).getString(d + "|T|" + b + "|*", null));
        }
        return f;
    }

    public final void e() {
        Task forException;
        int i;
        q6a q6aVar = (q6a) this.c.c;
        byte b = 1;
        if (q6aVar.c.b() >= 241100000) {
            mqh t = mqh.t(q6aVar.b);
            Bundle bundle = Bundle.EMPTY;
            synchronized (t) {
                i = t.a;
                t.a = i + 1;
            }
            forException = t.u(new hlh(i, 5, bundle, (byte) 1)).continueWith(cv3.d, kpe.a);
        } else {
            forException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
        }
        forException.addOnSuccessListener(this.g, new lr4(this, b));
    }

    public final synchronized void f(boolean z) {
        this.k = z;
    }

    public final boolean g() {
        Context context = this.b;
        te.n(context);
        if (!te.p(context)) {
            return false;
        }
        if (this.a.b(kl.class) == null) {
            return b0h.a() && m != null;
        }
        return true;
    }

    public final synchronized void h() {
        if (!this.k) {
            i(0L);
        }
    }

    public final synchronized void i(long j) {
        b(new gu0(this, Math.min(Math.max(30L, j << 1), 28800L)), j);
        this.k = true;
    }

    public final boolean j(c50 c50Var) {
        String str;
        if (c50Var != null) {
            String str2 = (String) c50Var.b;
            String a = this.i.a();
            if (System.currentTimeMillis() <= c50Var.a + 604800000 && a.equals((String) c50Var.c)) {
                if (!this.d.n()) {
                    return str2.length() <= 22;
                }
                try {
                    str = (String) Tasks.await(((fr4) this.j).e());
                } catch (InterruptedException | ExecutionException unused) {
                    str = null;
                }
                return !str2.equalsIgnoreCase(str);
            }
        }
        return true;
    }
}
