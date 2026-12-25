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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class FirebaseMessaging {
    public static r29 l;
    public static od9 m = new mv2((byte) 5);
    public static ScheduledThreadPoolExecutor n;
    public final fr4 a;
    public final Context b;
    public final fr c;
    public final pq2 d;
    public final yi4 e;
    public final tq4 f;
    public final ScheduledThreadPoolExecutor g;
    public final ThreadPoolExecutor h;
    public final bt7 i;
    public final or4 j;
    public boolean k;

    public FirebaseMessaging(fr4 fr4Var, od9 od9Var, od9 od9Var2, or4 or4Var, od9 od9Var3, ixb ixbVar) {
        fr4Var.a();
        Context context = fr4Var.a;
        bt7 bt7Var = new bt7();
        final byte b = 0;
        bt7Var.a = (byte) 0;
        bt7Var.d = context;
        fr4Var.a();
        w6a w6aVar = new w6a(fr4Var.a);
        fr frVar = new fr();
        frVar.a = fr4Var;
        frVar.b = bt7Var;
        frVar.c = w6aVar;
        frVar.d = od9Var;
        frVar.e = od9Var2;
        frVar.f = or4Var;
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new w58("Firebase-Messaging-Task"));
        final byte b2 = 1;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new w58("Firebase-Messaging-Init"));
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new w58("Firebase-Messaging-File-Io"));
        this.k = false;
        m = od9Var3;
        this.a = fr4Var;
        tq4 tq4Var = new tq4();
        tq4Var.d = this;
        tq4Var.b = ixbVar;
        this.f = tq4Var;
        fr4Var.a();
        Context context2 = fr4Var.a;
        this.b = context2;
        mg4 mg4Var = new mg4();
        this.i = bt7Var;
        this.c = frVar;
        this.j = or4Var;
        pq2 pq2Var = new pq2(context2, fr4Var, or4Var, frVar, bt7Var);
        this.d = pq2Var;
        this.e = new yi4(newSingleThreadExecutor);
        this.g = scheduledThreadPoolExecutor;
        this.h = threadPoolExecutor;
        fr4Var.a();
        Context context3 = fr4Var.a;
        if (context3 instanceof Application) {
            ((Application) context3).registerActivityLifecycleCallbacks(mg4Var);
        } else {
            Log.w("FirebaseMessaging", "Context " + context3 + " was not an application, can't register for lifecycle callbacks. Some notification events may be dropped as a result.");
        }
        if (pq2Var.r()) {
            rr4 rr4Var = new rr4(this);
            nr4 nr4Var = (nr4) or4Var;
            synchronized (nr4Var) {
                nr4Var.j.add(rr4Var);
            }
        }
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: sr4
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
                            SharedPreferences a = ikf.a(context4);
                            if (!a.contains("proxy_retention") || a.getBoolean("proxy_retention", false) != g) {
                                w6a w6aVar2 = (w6a) frVar2.c;
                                if (w6aVar2.c.b() >= 241100000) {
                                    Bundle m2 = yw2.m("proxy_retention", g);
                                    l7g t = l7g.t(w6aVar2.b);
                                    synchronized (t) {
                                        i = t.a;
                                        t.a = i + 1;
                                    }
                                    forException = t.u(new h2g(i, 4, m2, (byte) 0));
                                } else {
                                    forException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
                                }
                                forException.addOnSuccessListener(new oc((byte) 1), new r71((byte) 12, context4, g));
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
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor2 = new ScheduledThreadPoolExecutor(1, new w58("Firebase-Messaging-Topics-Io"));
        Tasks.call(scheduledThreadPoolExecutor2, new bkc(context2, scheduledThreadPoolExecutor2, bt7Var, fr4Var, this, or4Var, (byte) 0)).addOnSuccessListener(scheduledThreadPoolExecutor, new tr4(this, b));
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: sr4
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
                            SharedPreferences a = ikf.a(context4);
                            if (!a.contains("proxy_retention") || a.getBoolean("proxy_retention", false) != g) {
                                w6a w6aVar2 = (w6a) frVar2.c;
                                if (w6aVar2.c.b() >= 241100000) {
                                    Bundle m2 = yw2.m("proxy_retention", g);
                                    l7g t = l7g.t(w6aVar2.b);
                                    synchronized (t) {
                                        i = t.a;
                                        t.a = i + 1;
                                    }
                                    forException = t.u(new h2g(i, 4, m2, (byte) 0));
                                } else {
                                    forException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
                                }
                                forException.addOnSuccessListener(new oc((byte) 1), new r71((byte) 12, context4, g));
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
                scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new w58("TAG"));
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
    public static synchronized FirebaseMessaging getInstance(fr4 fr4Var) {
        FirebaseMessaging firebaseMessaging;
        synchronized (FirebaseMessaging.class) {
            firebaseMessaging = (FirebaseMessaging) fr4Var.b(FirebaseMessaging.class);
            rjf.i(firebaseMessaging, "Firebase Messaging component is not present");
        }
        return firebaseMessaging;
    }

    public final String a() {
        Task task;
        e50 d = d();
        if (!j(d)) {
            return (String) d.b;
        }
        String b = bt7.b(this.a);
        yi4 yi4Var = this.e;
        synchronized (yi4Var) {
            task = (Task) ((ru) yi4Var.c).get(b);
            if (task == null) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Making new request for: " + b);
                }
                pq2 pq2Var = this.d;
                task = pq2Var.F().continueWithTask(Executors.newSingleThreadExecutor(new w58("Firebase-Messaging-Task")), new w55((Object) pq2Var, (byte) 4)).onSuccessTask(this.h, new cz2((Object) this, (Object) b, (Object) d, (byte) 12)).continueWithTask((ExecutorService) yi4Var.b, new nk8((Object) yi4Var, (Object) b, (byte) 23));
                ((ru) yi4Var.c).put(b, task);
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
        r29 c2 = c(this.b);
        fr4 fr4Var = this.a;
        fr4Var.a();
        String d = "[DEFAULT]".equals(fr4Var.b) ? "" : fr4Var.d();
        String b = bt7.b(this.a);
        synchronized (c2) {
            c = e50.c(((SharedPreferences) c2.b).getString(d + "|T|" + b + "|*", null));
        }
        return c;
    }

    public final void e() {
        Task forException;
        int i;
        w6a w6aVar = (w6a) this.c.c;
        byte b = 1;
        if (w6aVar.c.b() >= 241100000) {
            l7g t = l7g.t(w6aVar.b);
            Bundle bundle = Bundle.EMPTY;
            synchronized (t) {
                i = t.a;
                t.a = i + 1;
            }
            forException = t.u(new h2g(i, 5, bundle, (byte) 1)).continueWith(hv3.d, i6d.a);
        } else {
            forException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
        }
        forException.addOnSuccessListener(this.g, new tr4(this, b));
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
            return xgf.a() && m != null;
        }
        return true;
    }

    public final synchronized void h() {
        if (!this.k) {
            i(0L);
        }
    }

    public final synchronized void i(long j) {
        b(new ku0(this, Math.min(Math.max(30L, j << 1), 28800L)), j);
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
                    str = (String) Tasks.await(((nr4) this.j).e());
                } catch (InterruptedException | ExecutionException unused) {
                    str = null;
                }
                return !str2.equalsIgnoreCase(str);
            }
        }
        return true;
    }
}
