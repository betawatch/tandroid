// default package

import android.content.Context;
import android.os.Build;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.messaging.FirebaseMessaging;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class qve {
    public final Context a;
    public final im7 b;
    public final wa7 c;
    public final ScheduledThreadPoolExecutor e;
    public final ove g;
    public final bu d = new bu(0);
    public boolean f = false;

    public qve(im7 im7Var, ove oveVar, wa7 wa7Var, Context context, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.b = im7Var;
        this.g = oveVar;
        this.c = wa7Var;
        this.a = context;
        this.e = scheduledThreadPoolExecutor;
    }

    public static boolean a() {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            return true;
        }
        return Build.VERSION.SDK_INT == 23 && Log.isLoggable("FirebaseMessaging", 3);
    }

    public final void b(bte bteVar) {
        synchronized (this.d) {
            String str = bteVar.c;
            if (this.d.containsKey(str)) {
                ArrayDeque arrayDeque = (ArrayDeque) this.d.get(str);
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) arrayDeque.poll();
                if (taskCompletionSource != null) {
                    taskCompletionSource.setResult(null);
                }
                if (arrayDeque.isEmpty()) {
                    this.d.remove(str);
                }
            }
        }
    }

    public final synchronized void c(boolean z) {
        this.f = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00ce A[Catch: IOException -> 0x00ec, TRY_LEAVE, TryCatch #1 {IOException -> 0x00ec, blocks: (B:8:0x0026, B:12:0x0036, B:14:0x003e, B:16:0x006c, B:20:0x00c8, B:22:0x00ce, B:25:0x007f, B:27:0x0087, B:29:0x00b5), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00e2 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d() {
        bte a;
        while (true) {
            synchronized (this) {
                a = this.g.a();
                if (a == null) {
                    break;
                }
            }
            wa7 wa7Var = this.c;
            try {
                String str = a.b;
                String str2 = a.a;
                int hashCode = str.hashCode();
                if (hashCode != 83) {
                    if (hashCode == 85 && str.equals("U")) {
                        ln4 ln4Var = (ln4) ((mn4) wa7Var.b);
                        String str3 = ((bc0) wa7.s(ln4Var.f())).a;
                        ((FirebaseMessaging) wa7Var.d).a();
                        wa7Var.O(str2, str3, (String) wa7.s(ln4Var.e()), "unsubscribe");
                        if (a()) {
                            Log.d("FirebaseMessaging", "Unsubscribe from topic: " + str2 + " succeeded.");
                        }
                    }
                    if (!a()) {
                        Log.d("FirebaseMessaging", "Unknown topic operation" + a + ".");
                    }
                } else {
                    if (str.equals("S")) {
                        ln4 ln4Var2 = (ln4) ((mn4) wa7Var.b);
                        String str4 = ((bc0) wa7.s(ln4Var2.f())).a;
                        ((FirebaseMessaging) wa7Var.d).a();
                        wa7Var.O(str2, str4, (String) wa7.s(ln4Var2.e()), "subscribe");
                        if (a()) {
                            Log.d("FirebaseMessaging", "Subscribe to topic: " + str2 + " succeeded.");
                        }
                    }
                    if (!a()) {
                    }
                }
                this.g.c(a);
                b(a);
            } catch (IOException e) {
                if (!"SERVICE_NOT_AVAILABLE".equals(e.getMessage()) && !"INTERNAL_SERVER_ERROR".equals(e.getMessage())) {
                    if (e.getMessage() != null) {
                        throw e;
                    }
                    Log.e("FirebaseMessaging", "Topic operation failed without exception message. Will retry Topic operation.");
                    return false;
                }
                Log.e("FirebaseMessaging", "Topic operation failed: " + e.getMessage() + ". Will retry Topic operation.");
                return false;
            }
        }
        if (a()) {
            Log.d("FirebaseMessaging", "topic sync succeeded");
        }
        return true;
    }

    public final void e(long j) {
        this.e.schedule(new sve(this, this.a, this.b, Math.min(Math.max(30L, j << 1), 28800L)), j, TimeUnit.SECONDS);
        c(true);
    }
}
