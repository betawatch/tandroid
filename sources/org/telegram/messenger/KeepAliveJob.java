package org.telegram.messenger;

import android.content.Intent;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.support.JobIntentService;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class KeepAliveJob extends JobIntentService {
    public static volatile CountDownLatch a;
    public static volatile boolean b;
    public static final Object c = new Object();
    public static final fp3 d = new fp3((byte) 17);

    public static void a() {
        synchronized (c) {
            if (a != null) {
                if (l21.a) {
                    zf4.b("finish keep-alive job");
                }
                a.countDown();
            }
            if (b) {
                if (l21.a) {
                    zf4.b("finish queued keep-alive job");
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
                if (l21.a) {
                    zf4.b("started keep-alive job");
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
                if (l21.a) {
                    zf4.b("ended keep-alive job");
                }
            }
        }
    }
}
