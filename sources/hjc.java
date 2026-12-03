// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class hjc extends ImageReceiver {
    public final /* synthetic */ ijc K1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hjc(ijc ijcVar) {
        super(null);
        this.K1 = ijcVar;
    }

    @Override // org.telegram.messenger.ImageReceiver, lm
    public final void invalidate() {
        this.K1.invalidate();
    }
}
