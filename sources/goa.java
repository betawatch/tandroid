// default package

import android.telephony.SubscriptionManager;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class goa extends SubscriptionManager.OnSubscriptionsChangedListener {
    public boolean a;

    @Override // android.telephony.SubscriptionManager.OnSubscriptionsChangedListener
    public final void onSubscriptionsChanged() {
        if (this.a) {
            this.a = false;
        } else {
            Utilities.d.b(new doa((byte) 1));
        }
    }
}
