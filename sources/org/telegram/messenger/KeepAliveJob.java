package org.telegram.messenger;

import android.content.Intent;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.support.JobIntentService;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class KeepAliveJob extends JobIntentService {
    public static volatile CountDownLatch a;
    public static volatile boolean b;
    public static final Object c = new Object();
    public static final ur3 d = new ur3((byte) 17);

    public static void a() {
        synchronized (c) {
            if (a != null) {
                if (g31.a) {
                    pj4.b("finish keep-alive job");
                }
                a.countDown();
            }
            if (b) {
                if (g31.a) {
                    pj4.b("finish queued keep-alive job");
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
                if (g31.a) {
                    pj4.b("started keep-alive job");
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
                if (g31.a) {
                    pj4.b("ended keep-alive job");
                }
            }
        }
    }
}
