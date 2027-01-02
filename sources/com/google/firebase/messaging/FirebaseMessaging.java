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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class FirebaseMessaging {
    public static i88 l;
    public static oy8 m = new gq2((byte) 5);
    public static ScheduledThreadPoolExecutor n;
    public final xi4 a;
    public final Context b;
    public final sq c;
    public final ll2 d;
    public final u38 e;
    public final mi4 f;
    public final ScheduledThreadPoolExecutor g;
    public final ThreadPoolExecutor h;
    public final sg7 i;
    public final gj4 j;
    public boolean k;

    public FirebaseMessaging(xi4 xi4Var, oy8 oy8Var, oy8 oy8Var2, gj4 gj4Var, oy8 oy8Var3, acb acbVar) {
        xi4Var.a();
        Context context = xi4Var.a;
        sg7 sg7Var = new sg7();
        final byte b = 0;
        sg7Var.a = (byte) 0;
        sg7Var.d = context;
        xi4Var.a();
        sp9 sp9Var = new sp9(xi4Var.a);
        sq sqVar = new sq();
        sqVar.a = xi4Var;
        sqVar.b = sg7Var;
        sqVar.c = sp9Var;
        sqVar.d = oy8Var;
        sqVar.e = oy8Var2;
        sqVar.f = gj4Var;
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new jt7("Firebase-Messaging-Task"));
        final byte b2 = 1;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new jt7("Firebase-Messaging-Init"));
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new jt7("Firebase-Messaging-File-Io"));
        this.k = false;
        m = oy8Var3;
        this.a = xi4Var;
        this.f = new mi4(this, acbVar);
        xi4Var.a();
        Context context2 = xi4Var.a;
        this.b = context2;
        z84 z84Var = new z84();
        this.i = sg7Var;
        this.c = sqVar;
        this.j = gj4Var;
        ll2 ll2Var = new ll2(context2, xi4Var, gj4Var, sqVar, sg7Var);
        this.d = ll2Var;
        this.e = new u38(newSingleThreadExecutor);
        this.g = scheduledThreadPoolExecutor;
        this.h = threadPoolExecutor;
        xi4Var.a();
        Context context3 = xi4Var.a;
        if (context3 instanceof Application) {
            ((Application) context3).registerActivityLifecycleCallbacks(z84Var);
        } else {
            Log.w("FirebaseMessaging", "Context " + context3 + " was not an application, can't register for lifecycle callbacks. Some notification events may be dropped as a result.");
        }
        if (ll2Var.s()) {
            jj4 jj4Var = new jj4(this);
            fj4 fj4Var = (fj4) gj4Var;
            synchronized (fj4Var) {
                fj4Var.j.add(jj4Var);
            }
        }
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: kj4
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
                        if (firebaseMessaging.f.P() && firebaseMessaging.j(firebaseMessaging.d())) {
                            firebaseMessaging.h();
                            return;
                        }
                        return;
                    default:
                        Context context4 = firebaseMessaging.b;
                        re.n(context4);
                        sq sqVar2 = firebaseMessaging.c;
                        boolean g = firebaseMessaging.g();
                        if (Build.VERSION.SDK_INT >= 29) {
                            SharedPreferences a = n7i.a(context4);
                            if (!a.contains("proxy_retention") || a.getBoolean("proxy_retention", false) != g) {
                                sp9 sp9Var2 = (sp9) sqVar2.c;
                                if (sp9Var2.c.b() >= 241100000) {
                                    Bundle m2 = sr2.m("proxy_retention", g);
                                    gti t = gti.t(sp9Var2.b);
                                    synchronized (t) {
                                        i = t.a;
                                        t.a = i + 1;
                                    }
                                    forException = t.u(new coi(i, 4, m2, (byte) 0));
                                } else {
                                    forException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
                                }
                                forException.addOnSuccessListener(new mc((byte) 1), new s51(context4, g, (byte) 12));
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
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor2 = new ScheduledThreadPoolExecutor(1, new jt7("Firebase-Messaging-Topics-Io"));
        Tasks.call(scheduledThreadPoolExecutor2, new f7f(context2, scheduledThreadPoolExecutor2, sg7Var, xi4Var, this, gj4Var, (byte) 0)).addOnSuccessListener(scheduledThreadPoolExecutor, new lj4(this, b));
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: kj4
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
                        if (firebaseMessaging.f.P() && firebaseMessaging.j(firebaseMessaging.d())) {
                            firebaseMessaging.h();
                            return;
                        }
                        return;
                    default:
                        Context context4 = firebaseMessaging.b;
                        re.n(context4);
                        sq sqVar2 = firebaseMessaging.c;
                        boolean g = firebaseMessaging.g();
                        if (Build.VERSION.SDK_INT >= 29) {
                            SharedPreferences a = n7i.a(context4);
                            if (!a.contains("proxy_retention") || a.getBoolean("proxy_retention", false) != g) {
                                sp9 sp9Var2 = (sp9) sqVar2.c;
                                if (sp9Var2.c.b() >= 241100000) {
                                    Bundle m2 = sr2.m("proxy_retention", g);
                                    gti t = gti.t(sp9Var2.b);
                                    synchronized (t) {
                                        i = t.a;
                                        t.a = i + 1;
                                    }
                                    forException = t.u(new coi(i, 4, m2, (byte) 0));
                                } else {
                                    forException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
                                }
                                forException.addOnSuccessListener(new mc((byte) 1), new s51(context4, g, (byte) 12));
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
                scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new jt7("TAG"));
                n = scheduledThreadPoolExecutor;
            }
            scheduledThreadPoolExecutor.schedule(runnable, j, TimeUnit.SECONDS);
        }
    }

    public static synchronized i88 c(Context context) {
        i88 i88Var;
        synchronized (FirebaseMessaging.class) {
            i88Var = l;
            if (i88Var == null) {
                i88Var = new i88(context);
                l = i88Var;
            }
        }
        return i88Var;
    }

    @Deprecated
    public static synchronized FirebaseMessaging getInstance(xi4 xi4Var) {
        FirebaseMessaging firebaseMessaging;
        synchronized (FirebaseMessaging.class) {
            firebaseMessaging = (FirebaseMessaging) xi4Var.b(FirebaseMessaging.class);
            c7i.i(firebaseMessaging, "Firebase Messaging component is not present");
        }
        return firebaseMessaging;
    }

    public final String a() {
        Task task;
        h40 d = d();
        if (!j(d)) {
            return (String) d.b;
        }
        String b = sg7.b(this.a);
        u38 u38Var = this.e;
        synchronized (u38Var) {
            task = (Task) ((cu) u38Var.c).get(b);
            if (task == null) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Making new request for: " + b);
                }
                ll2 ll2Var = this.d;
                task = ll2Var.I().continueWithTask(Executors.newSingleThreadExecutor(new jt7("Firebase-Messaging-Task")), new ix4((Object) ll2Var, (byte) 4)).onSuccessTask(this.h, new st2((Object) this, (Object) b, (Object) d, (byte) 12)).continueWithTask((ExecutorService) u38Var.b, new n78((Object) u38Var, (Object) b, (byte) 24));
                ((cu) u38Var.c).put(b, task);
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

    public final h40 d() {
        h40 f;
        i88 c = c(this.b);
        xi4 xi4Var = this.a;
        xi4Var.a();
        String d = "[DEFAULT]".equals(xi4Var.b) ? "" : xi4Var.d();
        String b = sg7.b(this.a);
        synchronized (c) {
            f = h40.f(((SharedPreferences) c.b).getString(d + "|T|" + b + "|*", null));
        }
        return f;
    }

    public final void e() {
        Task forException;
        int i;
        sp9 sp9Var = (sp9) this.c.c;
        byte b = 1;
        if (sp9Var.c.b() >= 241100000) {
            gti t = gti.t(sp9Var.b);
            Bundle bundle = Bundle.EMPTY;
            synchronized (t) {
                i = t.a;
                t.a = i + 1;
            }
            forException = t.u(new coi(i, 5, bundle, (byte) 1)).continueWith(ep3.d, ltf.a);
        } else {
            forException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
        }
        forException.addOnSuccessListener(this.g, new lj4(this, b));
    }

    public final synchronized void f(boolean z) {
        this.k = z;
    }

    public final boolean g() {
        Context context = this.b;
        re.n(context);
        if (!re.p(context)) {
            return false;
        }
        if (this.a.b(zk.class) == null) {
            return h4i.a() && m != null;
        }
        return true;
    }

    public final synchronized void h() {
        if (!this.k) {
            i(0L);
        }
    }

    public final synchronized void i(long j) {
        b(new us0(this, Math.min(Math.max(30L, j << 1), 28800L)), j);
        this.k = true;
    }

    public final boolean j(h40 h40Var) {
        String str;
        if (h40Var != null) {
            String str2 = (String) h40Var.b;
            String a = this.i.a();
            if (System.currentTimeMillis() <= h40Var.a + 604800000 && a.equals((String) h40Var.c)) {
                if (!this.d.s()) {
                    return str2.length() <= 22;
                }
                try {
                    str = (String) Tasks.await(((fj4) this.j).e());
                } catch (InterruptedException | ExecutionException unused) {
                    str = null;
                }
                return !str2.equalsIgnoreCase(str);
            }
        }
        return true;
    }
}
