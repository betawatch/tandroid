package org.telegram.messenger;

import android.content.Intent;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.support.JobIntentService;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public class KeepAliveJob extends JobIntentService {
    public static volatile CountDownLatch a;
    public static volatile boolean b;
    public static final Object c = new Object();
    public static final go3 d = new go3((byte) 18);

    public static void a() {
        synchronized (c) {
            if (a != null) {
                if (d21.a) {
                    ve4.b("finish keep-alive job");
                }
                a.countDown();
            }
            if (b) {
                if (d21.a) {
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
                if (d21.a) {
                    ve4.b("started keep-alive job");
                }
                Utilities.e.d(d, 60000L);
                try {
                    a.await();
                } catch (Throwable unused) {
                }
                Utilities.e.a(d);
                synchronized (c) {
                    a = null;
                }
                if (d21.a) {
                    ve4.b("ended keep-alive job");
                }
            }
        }
    }
}
