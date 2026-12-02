package org.telegram.messenger;

import android.content.Intent;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.support.JobIntentService;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public class KeepAliveJob extends JobIntentService {
    public static volatile CountDownLatch a;
    public static volatile boolean b;
    public static final Object c = new Object();
    public static final nn3 d = new nn3((byte) 18);

    public static void a() {
        synchronized (c) {
            if (a != null) {
                if (r11.a) {
                    zd4.b("finish keep-alive job");
                }
                a.countDown();
            }
            if (b) {
                if (r11.a) {
                    zd4.b("finish queued keep-alive job");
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
                if (r11.a) {
                    zd4.b("started keep-alive job");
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
                if (r11.a) {
                    zd4.b("ended keep-alive job");
                }
            }
        }
    }
}
