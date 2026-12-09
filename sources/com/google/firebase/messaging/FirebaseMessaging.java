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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class FirebaseMessaging {
    public static a15 l;
    public static g59 m = new vs2((byte) 5);
    public static ScheduledThreadPoolExecutor n;
    public final sl4 a;
    public final Context b;
    public final dq c;
    public final ao2 d;
    public final kt4 e;
    public final hl4 f;
    public final ScheduledThreadPoolExecutor g;
    public final ThreadPoolExecutor h;
    public final wl7 i;
    public final bm4 j;
    public boolean k;

    public FirebaseMessaging(sl4 sl4Var, g59 g59Var, g59 g59Var2, bm4 bm4Var, g59 g59Var3, tmb tmbVar) {
        sl4Var.a();
        Context context = sl4Var.a;
        wl7 wl7Var = new wl7();
        final byte b = 0;
        wl7Var.a = (byte) 0;
        wl7Var.d = context;
        sl4Var.a();
        sx9 sx9Var = new sx9(sl4Var.a);
        dq dqVar = new dq();
        dqVar.a = sl4Var;
        dqVar.b = wl7Var;
        dqVar.c = sx9Var;
        dqVar.d = g59Var;
        dqVar.e = g59Var2;
        dqVar.f = bm4Var;
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new ey7("Firebase-Messaging-Task"));
        final byte b2 = 1;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new ey7("Firebase-Messaging-Init"));
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ey7("Firebase-Messaging-File-Io"));
        this.k = false;
        m = g59Var3;
        this.a = sl4Var;
        hl4 hl4Var = new hl4();
        hl4Var.d = this;
        hl4Var.b = tmbVar;
        this.f = hl4Var;
        sl4Var.a();
        Context context2 = sl4Var.a;
        this.b = context2;
        hb4 hb4Var = new hb4();
        this.i = wl7Var;
        this.c = dqVar;
        this.j = bm4Var;
        ao2 ao2Var = new ao2(context2, sl4Var, bm4Var, dqVar, wl7Var);
        this.d = ao2Var;
        this.e = new kt4(newSingleThreadExecutor);
        this.g = scheduledThreadPoolExecutor;
        this.h = threadPoolExecutor;
        sl4Var.a();
        Context context3 = sl4Var.a;
        if (context3 instanceof Application) {
            ((Application) context3).registerActivityLifecycleCallbacks(hb4Var);
        } else {
            Log.w("FirebaseMessaging", "Context " + context3 + " was not an application, can't register for lifecycle callbacks. Some notification events may be dropped as a result.");
        }
        if (ao2Var.r()) {
            em4 em4Var = new em4(this);
            am4 am4Var = (am4) bm4Var;
            synchronized (am4Var) {
                am4Var.j.add(em4Var);
            }
        }
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: fm4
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
                        td.j(context4);
                        dq dqVar2 = firebaseMessaging.c;
                        boolean g = firebaseMessaging.g();
                        if (Build.VERSION.SDK_INT >= 29) {
                            SharedPreferences a = h6f.a(context4);
                            if (!a.contains("proxy_retention") || a.getBoolean("proxy_retention", false) != g) {
                                sx9 sx9Var2 = (sx9) dqVar2.c;
                                if (sx9Var2.c.b() >= 241100000) {
                                    Bundle k = lu2.k("proxy_retention", g);
                                    duf t = duf.t(sx9Var2.b);
                                    synchronized (t) {
                                        i = t.a;
                                        t.a = i + 1;
                                    }
                                    forException = t.u(new zof(i, 4, k, (byte) 0));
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
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor2 = new ScheduledThreadPoolExecutor(1, new ey7("Firebase-Messaging-Topics-Io"));
        Tasks.call(scheduledThreadPoolExecutor2, new b9c(context2, scheduledThreadPoolExecutor2, wl7Var, sl4Var, this, bm4Var, (byte) 0)).addOnSuccessListener(scheduledThreadPoolExecutor, new gm4(this, b));
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: fm4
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
                        td.j(context4);
                        dq dqVar2 = firebaseMessaging.c;
                        boolean g = firebaseMessaging.g();
                        if (Build.VERSION.SDK_INT >= 29) {
                            SharedPreferences a = h6f.a(context4);
                            if (!a.contains("proxy_retention") || a.getBoolean("proxy_retention", false) != g) {
                                sx9 sx9Var2 = (sx9) dqVar2.c;
                                if (sx9Var2.c.b() >= 241100000) {
                                    Bundle k = lu2.k("proxy_retention", g);
                                    duf t = duf.t(sx9Var2.b);
                                    synchronized (t) {
                                        i = t.a;
                                        t.a = i + 1;
                                    }
                                    forException = t.u(new zof(i, 4, k, (byte) 0));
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
                scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new ey7("TAG"));
                n = scheduledThreadPoolExecutor;
            }
            scheduledThreadPoolExecutor.schedule(runnable, j, TimeUnit.SECONDS);
        }
    }

    public static synchronized a15 c(Context context) {
        a15 a15Var;
        synchronized (FirebaseMessaging.class) {
            a15Var = l;
            if (a15Var == null) {
                a15Var = new a15(context);
                l = a15Var;
            }
        }
        return a15Var;
    }

    @Deprecated
    public static synchronized FirebaseMessaging getInstance(sl4 sl4Var) {
        FirebaseMessaging firebaseMessaging;
        synchronized (FirebaseMessaging.class) {
            firebaseMessaging = (FirebaseMessaging) sl4Var.b(FirebaseMessaging.class);
            o5f.i(firebaseMessaging, "Firebase Messaging component is not present");
        }
        return firebaseMessaging;
    }

    public final String a() {
        Task task;
        u30 d = d();
        if (!j(d)) {
            return (String) d.b;
        }
        String b = wl7.b(this.a);
        kt4 kt4Var = this.e;
        synchronized (kt4Var) {
            task = (Task) ((ot) kt4Var.c).get(b);
            if (task == null) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Making new request for: " + b);
                }
                ao2 ao2Var = this.d;
                task = ao2Var.F().continueWithTask(Executors.newSingleThreadExecutor(new ey7("Firebase-Messaging-Task")), new c35((Object) ao2Var, (byte) 1)).onSuccessTask(this.h, new lw2((Object) this, (Object) b, (Object) d, (byte) 12)).continueWithTask((ExecutorService) kt4Var.b, new gg8((Object) kt4Var, (Object) b, (byte) 19));
                ((ot) kt4Var.c).put(b, task);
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

    public final u30 d() {
        u30 c;
        a15 c2 = c(this.b);
        sl4 sl4Var = this.a;
        sl4Var.a();
        String d = "[DEFAULT]".equals(sl4Var.b) ? "" : sl4Var.d();
        String b = wl7.b(this.a);
        synchronized (c2) {
            c = u30.c(c2.a.getString(d + "|T|" + b + "|*", null));
        }
        return c;
    }

    public final void e() {
        Task forException;
        int i;
        sx9 sx9Var = (sx9) this.c.c;
        byte b = 1;
        if (sx9Var.c.b() >= 241100000) {
            duf t = duf.t(sx9Var.b);
            Bundle bundle = Bundle.EMPTY;
            synchronized (t) {
                i = t.a;
                t.a = i + 1;
            }
            forException = t.u(new zof(i, 5, bundle, (byte) 1)).continueWith(xq3.d, wjd.a);
        } else {
            forException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
        }
        forException.addOnSuccessListener(this.g, new gm4(this, b));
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
            return c3f.a() && m != null;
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

    public final boolean j(u30 u30Var) {
        String str;
        if (u30Var != null) {
            String str2 = (String) u30Var.b;
            String a = this.i.a();
            if (System.currentTimeMillis() <= u30Var.a + 604800000 && a.equals((String) u30Var.c)) {
                if (!this.d.r()) {
                    return str2.length() <= 22;
                }
                try {
                    str = (String) Tasks.await(((am4) this.j).e());
                } catch (InterruptedException | ExecutionException unused) {
                    str = null;
                }
                return !str2.equalsIgnoreCase(str);
            }
        }
        return true;
    }
}
