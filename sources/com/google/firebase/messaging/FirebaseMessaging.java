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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class FirebaseMessaging {
    public static xa8 l;
    public static f79 m = new ss2((byte) 5);
    public static ScheduledThreadPoolExecutor n;
    public final en4 a;
    public final Context b;
    public final qq c;
    public final vn2 d;
    public final ul9 e;
    public final tm4 f;
    public final ScheduledThreadPoolExecutor g;
    public final ThreadPoolExecutor h;
    public final nn7 i;
    public final nn4 j;
    public boolean k;

    public FirebaseMessaging(en4 en4Var, f79 f79Var, f79 f79Var2, nn4 nn4Var, f79 f79Var3, tob tobVar) {
        en4Var.a();
        Context context = en4Var.a;
        nn7 nn7Var = new nn7();
        final byte b = 0;
        nn7Var.a = (byte) 0;
        nn7Var.d = context;
        en4Var.a();
        zz9 zz9Var = new zz9(en4Var.a);
        qq qqVar = new qq();
        qqVar.a = en4Var;
        qqVar.b = nn7Var;
        qqVar.c = zz9Var;
        qqVar.d = f79Var;
        qqVar.e = f79Var2;
        qqVar.f = nn4Var;
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new f08("Firebase-Messaging-Task"));
        final byte b2 = 1;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new f08("Firebase-Messaging-Init"));
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new f08("Firebase-Messaging-File-Io"));
        this.k = false;
        m = f79Var3;
        this.a = en4Var;
        this.f = new tm4(this, tobVar);
        en4Var.a();
        Context context2 = en4Var.a;
        this.b = context2;
        sc4 sc4Var = new sc4();
        this.i = nn7Var;
        this.c = qqVar;
        this.j = nn4Var;
        vn2 vn2Var = new vn2(context2, en4Var, nn4Var, qqVar, nn7Var);
        this.d = vn2Var;
        this.e = new ul9(newSingleThreadExecutor);
        this.g = scheduledThreadPoolExecutor;
        this.h = threadPoolExecutor;
        en4Var.a();
        Context context3 = en4Var.a;
        if (context3 instanceof Application) {
            ((Application) context3).registerActivityLifecycleCallbacks(sc4Var);
        } else {
            Log.w("FirebaseMessaging", "Context " + context3 + " was not an application, can't register for lifecycle callbacks. Some notification events may be dropped as a result.");
        }
        if (vn2Var.t()) {
            qn4 qn4Var = new qn4(this);
            mn4 mn4Var = (mn4) nn4Var;
            synchronized (mn4Var) {
                mn4Var.j.add(qn4Var);
            }
        }
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: rn4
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
                        if (firebaseMessaging.f.A() && firebaseMessaging.j(firebaseMessaging.d())) {
                            firebaseMessaging.h();
                            return;
                        }
                        return;
                    default:
                        Context context4 = firebaseMessaging.b;
                        pe.n(context4);
                        qq qqVar2 = firebaseMessaging.c;
                        boolean g = firebaseMessaging.g();
                        if (Build.VERSION.SDK_INT >= 29) {
                            SharedPreferences a = hzh.a(context4);
                            if (!a.contains("proxy_retention") || a.getBoolean("proxy_retention", false) != g) {
                                zz9 zz9Var2 = (zz9) qqVar2.c;
                                if (zz9Var2.c.b() >= 241100000) {
                                    Bundle m2 = eu2.m("proxy_retention", g);
                                    cmi t = cmi.t(zz9Var2.b);
                                    synchronized (t) {
                                        i = t.a;
                                        t.a = i + 1;
                                    }
                                    forException = t.u(new ygi(i, 4, m2, (byte) 0));
                                } else {
                                    forException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
                                }
                                forException.addOnSuccessListener(new lc((byte) 1), new k61(context4, g, (byte) 12));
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
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor2 = new ScheduledThreadPoolExecutor(1, new f08("Firebase-Messaging-Topics-Io"));
        Tasks.call(scheduledThreadPoolExecutor2, new tye(context2, scheduledThreadPoolExecutor2, nn7Var, en4Var, this, nn4Var, (byte) 0)).addOnSuccessListener(scheduledThreadPoolExecutor, new sn4(this, b));
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: rn4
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
                        if (firebaseMessaging.f.A() && firebaseMessaging.j(firebaseMessaging.d())) {
                            firebaseMessaging.h();
                            return;
                        }
                        return;
                    default:
                        Context context4 = firebaseMessaging.b;
                        pe.n(context4);
                        qq qqVar2 = firebaseMessaging.c;
                        boolean g = firebaseMessaging.g();
                        if (Build.VERSION.SDK_INT >= 29) {
                            SharedPreferences a = hzh.a(context4);
                            if (!a.contains("proxy_retention") || a.getBoolean("proxy_retention", false) != g) {
                                zz9 zz9Var2 = (zz9) qqVar2.c;
                                if (zz9Var2.c.b() >= 241100000) {
                                    Bundle m2 = eu2.m("proxy_retention", g);
                                    cmi t = cmi.t(zz9Var2.b);
                                    synchronized (t) {
                                        i = t.a;
                                        t.a = i + 1;
                                    }
                                    forException = t.u(new ygi(i, 4, m2, (byte) 0));
                                } else {
                                    forException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
                                }
                                forException.addOnSuccessListener(new lc((byte) 1), new k61(context4, g, (byte) 12));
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
                scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new f08("TAG"));
                n = scheduledThreadPoolExecutor;
            }
            scheduledThreadPoolExecutor.schedule(runnable, j, TimeUnit.SECONDS);
        }
    }

    public static synchronized xa8 c(Context context) {
        xa8 xa8Var;
        synchronized (FirebaseMessaging.class) {
            xa8Var = l;
            if (xa8Var == null) {
                xa8Var = new xa8(context);
                l = xa8Var;
            }
        }
        return xa8Var;
    }

    @Deprecated
    public static synchronized FirebaseMessaging getInstance(en4 en4Var) {
        FirebaseMessaging firebaseMessaging;
        synchronized (FirebaseMessaging.class) {
            firebaseMessaging = (FirebaseMessaging) en4Var.b(FirebaseMessaging.class);
            ryh.i(firebaseMessaging, "Firebase Messaging component is not present");
        }
        return firebaseMessaging;
    }

    public final String a() {
        Task task;
        n40 d = d();
        if (!j(d)) {
            return (String) d.b;
        }
        String b = nn7.b(this.a);
        ul9 ul9Var = this.e;
        synchronized (ul9Var) {
            task = (Task) ((bu) ul9Var.c).get(b);
            if (task == null) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Making new request for: " + b);
                }
                vn2 vn2Var = this.d;
                task = vn2Var.I().continueWithTask(Executors.newSingleThreadExecutor(new f08("Firebase-Messaging-Task")), new t15((Object) vn2Var, (byte) 4)).onSuccessTask(this.h, new fw2((Object) this, (Object) b, (Object) d, (byte) 12)).continueWithTask((ExecutorService) ul9Var.b, new ve8((Object) ul9Var, (Object) b, (byte) 25));
                ((bu) ul9Var.c).put(b, task);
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

    public final n40 d() {
        n40 f;
        xa8 c = c(this.b);
        en4 en4Var = this.a;
        en4Var.a();
        String d = "[DEFAULT]".equals(en4Var.b) ? "" : en4Var.d();
        String b = nn7.b(this.a);
        synchronized (c) {
            f = n40.f(((SharedPreferences) c.b).getString(d + "|T|" + b + "|*", null));
        }
        return f;
    }

    public final void e() {
        Task forException;
        int i;
        zz9 zz9Var = (zz9) this.c.c;
        byte b = 1;
        if (zz9Var.c.b() >= 241100000) {
            cmi t = cmi.t(zz9Var.b);
            Bundle bundle = Bundle.EMPTY;
            synchronized (t) {
                i = t.a;
                t.a = i + 1;
            }
            forException = t.u(new ygi(i, 5, bundle, (byte) 1)).continueWith(ds3.d, klf.a);
        } else {
            forException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
        }
        forException.addOnSuccessListener(this.g, new sn4(this, b));
    }

    public final synchronized void f(boolean z) {
        this.k = z;
    }

    public final boolean g() {
        Context context = this.b;
        pe.n(context);
        if (!pe.p(context)) {
            return false;
        }
        if (this.a.b(xk.class) == null) {
            return xvh.a() && m != null;
        }
        return true;
    }

    public final synchronized void h() {
        if (!this.k) {
            i(0L);
        }
    }

    public final synchronized void i(long j) {
        b(new it0(this, Math.min(Math.max(30L, j << 1), 28800L)), j);
        this.k = true;
    }

    public final boolean j(n40 n40Var) {
        String str;
        if (n40Var != null) {
            String str2 = (String) n40Var.b;
            String a = this.i.a();
            if (System.currentTimeMillis() <= n40Var.a + 604800000 && a.equals((String) n40Var.c)) {
                if (!this.d.t()) {
                    return str2.length() <= 22;
                }
                try {
                    str = (String) Tasks.await(((mn4) this.j).e());
                } catch (InterruptedException | ExecutionException unused) {
                    str = null;
                }
                return !str2.equalsIgnoreCase(str);
            }
        }
        return true;
    }
}
