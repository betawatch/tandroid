package com.google.firebase.messaging;

import android.app.Service;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public class FirebaseMessagingService extends Service {
    public static final ArrayDeque h = new ArrayDeque(10);
    public final ExecutorService a;
    public qhd b;
    public final Object c;
    public int d;
    public int e;
    public p0a f;

    public FirebaseMessagingService() {
        xz7 xz7Var = new xz7("Firebase-Messaging-Intent-Handle");
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), xz7Var);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.a = Executors.unconfigurableExecutorService(threadPoolExecutor);
        this.c = new Object();
        this.e = 0;
    }

    public final void a(Intent intent) {
        if (intent != null) {
            rwd.b(intent);
        }
        synchronized (this.c) {
            int i = this.e - 1;
            this.e = i;
            if (i == 0) {
                stopSelfResult(this.d);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Intent intent) {
        String stringExtra;
        FirebaseMessagingService firebaseMessagingService;
        p0a p0aVar;
        int i;
        String action = intent.getAction();
        if (!"com.google.android.c2dm.intent.RECEIVE".equals(action) && !"com.google.firebase.messaging.RECEIVE_DIRECT_BOOT".equals(action)) {
            if ("com.google.firebase.messaging.NEW_TOKEN".equals(action)) {
                d(intent.getStringExtra("token"));
                return;
            }
            if ("com.google.firebase.messaging.FCM_REGISTERED".equals(action)) {
                intent.getStringExtra("token");
                return;
            } else {
                if ("com.google.firebase.messaging.FCM_UNREGISTERED".equals(action)) {
                    intent.getStringExtra("token");
                    return;
                }
                Log.d("FirebaseMessaging", "Unknown intent action: " + intent.getAction());
                return;
            }
        }
        String stringExtra2 = intent.getStringExtra("google.message_id");
        if (!TextUtils.isEmpty(stringExtra2)) {
            ArrayDeque arrayDeque = h;
            if (arrayDeque.contains(stringExtra2)) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Received duplicate message: " + stringExtra2);
                }
                firebaseMessagingService = this;
                p0aVar = firebaseMessagingService.f;
                if (p0aVar == null) {
                    p0aVar = new p0a(firebaseMessagingService.getApplicationContext());
                    firebaseMessagingService.f = p0aVar;
                }
                if (p0aVar.c.b() < 233700000) {
                    Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
                    return;
                }
                Bundle bundle = new Bundle();
                String stringExtra3 = intent.getStringExtra("google.message_id");
                if (stringExtra3 == null) {
                    stringExtra3 = intent.getStringExtra("message_id");
                }
                bundle.putString("google.message_id", stringExtra3);
                Integer valueOf = intent.hasExtra("google.product_id") ? Integer.valueOf(intent.getIntExtra("google.product_id", 0)) : null;
                if (valueOf != null) {
                    bundle.putInt("google.product_id", valueOf.intValue());
                }
                kzf t = kzf.t(p0aVar.b);
                synchronized (t) {
                    i = t.a;
                    t.a = i + 1;
                }
                t.u(new guf(i, 3, bundle, (byte) 0));
                return;
            }
            if (arrayDeque.size() >= 10) {
                arrayDeque.remove();
            }
            arrayDeque.add(stringExtra2);
        }
        stringExtra = intent.getStringExtra("message_type");
        if (stringExtra == null) {
            stringExtra = "gcm";
        }
        switch (stringExtra) {
            case "deleted_messages":
                firebaseMessagingService = this;
                p0aVar = firebaseMessagingService.f;
                if (p0aVar == null) {
                }
                if (p0aVar.c.b() < 233700000) {
                }
                break;
            case "gcm":
                g8f.b(intent);
                Bundle extras = intent.getExtras();
                if (extras == null) {
                    extras = new Bundle();
                }
                extras.remove("androidx.content.wakelockid");
                if (y07.f(extras)) {
                    y07 y07Var = new y07(extras);
                    ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new xz7("Firebase-Messaging-Network-Io"));
                    firebaseMessagingService = this;
                    try {
                        if (!new ue3((Object) firebaseMessagingService, (Object) y07Var, (Object) newSingleThreadExecutor, false, (byte) 2).x()) {
                            if (g8f.d(intent)) {
                                g8f.c("_nf", intent.getExtras());
                            }
                        }
                        p0aVar = firebaseMessagingService.f;
                        if (p0aVar == null) {
                        }
                        if (p0aVar.c.b() < 233700000) {
                        }
                    } finally {
                        newSingleThreadExecutor.shutdown();
                    }
                } else {
                    firebaseMessagingService = this;
                }
                firebaseMessagingService.c(new tk9(extras));
                p0aVar = firebaseMessagingService.f;
                if (p0aVar == null) {
                }
                if (p0aVar.c.b() < 233700000) {
                }
                break;
            case "send_error":
                if (intent.getStringExtra("google.message_id") == null) {
                    intent.getStringExtra("message_id");
                }
                String stringExtra4 = intent.getStringExtra("error");
                new e50(stringExtra4);
                if (stringExtra4 != null) {
                    stringExtra4.toLowerCase(Locale.US).getClass();
                }
                firebaseMessagingService = this;
                p0aVar = firebaseMessagingService.f;
                if (p0aVar == null) {
                }
                if (p0aVar.c.b() < 233700000) {
                }
                break;
            case "send_event":
                intent.getStringExtra("google.message_id");
                firebaseMessagingService = this;
                p0aVar = firebaseMessagingService.f;
                if (p0aVar == null) {
                }
                if (p0aVar.c.b() < 233700000) {
                }
                break;
            default:
                Log.w("FirebaseMessaging", "Received message with unknown type: ".concat(stringExtra));
                firebaseMessagingService = this;
                p0aVar = firebaseMessagingService.f;
                if (p0aVar == null) {
                }
                if (p0aVar.c.b() < 233700000) {
                }
                break;
        }
    }

    @Override // android.app.Service
    public final synchronized IBinder onBind(Intent intent) {
        qhd qhdVar;
        if (Log.isLoggable("EnhancedIntentService", 3)) {
            Log.d("EnhancedIntentService", "Service received bind request");
        }
        qhdVar = this.b;
        if (qhdVar == null) {
            qhdVar = new qhd(new zd3(this));
            this.b = qhdVar;
        }
        return qhdVar;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        this.a.shutdown();
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        synchronized (this.c) {
            this.d = i2;
            this.e++;
        }
        Intent intent2 = (Intent) ((ArrayDeque) yja.E().e).poll();
        if (intent2 == null) {
            a(intent);
            return 2;
        }
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.a.execute(new n13(this, intent2, taskCompletionSource, (byte) 20));
        Task task = taskCompletionSource.getTask();
        if (task.isComplete()) {
            a(intent);
            return 2;
        }
        task.addOnCompleteListener(new tc((byte) 1), new t64(this, intent, (byte) 0));
        return 3;
    }

    public void c(tk9 tk9Var) {
    }

    public void d(String str) {
    }
}
