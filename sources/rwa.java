// default package

import android.telephony.SubscriptionManager;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class rwa extends SubscriptionManager.OnSubscriptionsChangedListener {
    public boolean a;

    @Override // android.telephony.SubscriptionManager.OnSubscriptionsChangedListener
    public final void onSubscriptionsChanged() {
        if (this.a) {
            this.a = false;
        } else {
            Utilities.d.b(new ft6((byte) 27));
        }
    }
}
