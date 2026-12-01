package org.telegram.messenger;

import android.text.TextUtils;
import org.telegram.messenger.PushListenerController;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
                Boolean valueOf = Boolean.valueOf(x25.e.c(a.b, y25.a) == 0);
                this.a = valueOf;
                bool = valueOf;
            } catch (Exception e) {
                zd4.g(e, true);
                bool = Boolean.FALSE;
                this.a = bool;
            }
        }
        return bool.booleanValue();
    }

    @Override // org.telegram.messenger.PushListenerController.IPushListenerServiceProvider
    public final void onRequestPushToken() {
        if (!TextUtils.isEmpty(wja.f)) {
            boolean z = r11.a;
        } else if (r11.a) {
            zd4.b("FCM Registration not found.");
        }
        Utilities.e.c(new bj8(this, (byte) 25));
    }
}
