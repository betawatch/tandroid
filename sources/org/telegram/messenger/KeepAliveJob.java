package org.telegram.messenger;

import android.content.Intent;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.support.JobIntentService;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public class KeepAliveJob extends JobIntentService {
    public static volatile CountDownLatch a;
    public static volatile boolean b;
    public static final Object c = new Object();
    public static final ho3 d = new ho3((byte) 18);

    public static void a() {
        synchronized (c) {
            if (a != null) {
                if (e21.a) {
                    ve4.b("finish keep-alive job");
                }
                a.countDown();
            }
            if (b) {
                if (e21.a) {
                    ve4.b("finish queued keep-alive job");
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
                if (e21.a) {
                    ve4.b("started keep-alive job");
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
                if (e21.a) {
                    ve4.b("ended keep-alive job");
                }
            }
        }
    }
}
