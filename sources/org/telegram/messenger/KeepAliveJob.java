package org.telegram.messenger;

import android.content.Intent;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.support.JobIntentService;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class KeepAliveJob extends JobIntentService {
    public static volatile CountDownLatch a;
    public static volatile boolean b;
    public static final Object c = new Object();
    public static final wt3 d = new wt3((byte) 16);

    public static void a() {
        synchronized (c) {
            if (a != null) {
                if (z31.a) {
                    lk4.b("finish keep-alive job");
                }
                a.countDown();
            }
            if (b) {
                if (z31.a) {
                    lk4.b("finish queued keep-alive job");
                }
                b = false;
            }
        }
    }

    @Override // org.telegram.messenger.support.JobIntentService
    public final void onHandleWork(Intent intent) {
        synchronized (c) {
            if (b) {
                a = new CountDownLatch(1);
                if (z31.a) {
                    lk4.b("started keep-alive job");
                }
                Utilities.e.c(d, 60000L);
                try {
                    a.await();
                } catch (Throwable unused) {
                }
                Utilities.e.a(d);
                synchronized (c) {
                    a = null;
                }
                if (z31.a) {
                    lk4.b("ended keep-alive job");
                }
            }
        }
    }
}
