package org.telegram.messenger;

import android.text.TextUtils;
import org.telegram.messenger.PushListenerController;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class b implements PushListenerController.IPushListenerServiceProvider {
    public static final b b = new b();
    public Boolean a;

    @Override // org.telegram.messenger.PushListenerController.IPushListenerServiceProvider
    public final String getLogTitle() {
        return "Google Play Services";
    }

    @Override // org.telegram.messenger.PushListenerController.IPushListenerServiceProvider
    public final int getPushType() {
        return 2;
    }

    @Override // org.telegram.messenger.PushListenerController.IPushListenerServiceProvider
    public final boolean hasServices() {
        Boolean bool = this.a;
        if (bool == null) {
            try {
                Boolean valueOf = Boolean.valueOf(o65.e.c(a.b, p65.a) == 0);
                this.a = valueOf;
                bool = valueOf;
            } catch (Exception e) {
                zf4.g(e, true);
                bool = Boolean.FALSE;
                this.a = bool;
            }
        }
        return bool.booleanValue();
    }

    @Override // org.telegram.messenger.PushListenerController.IPushListenerServiceProvider
    public final void onRequestPushToken() {
        if (!TextUtils.isEmpty(hqa.f)) {
            boolean z = l21.a;
        } else if (l21.a) {
            zf4.b("FCM Registration not found.");
        }
        Utilities.e.b(new j69(this, (byte) 3));
    }
}
