// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class ijc extends ImageReceiver {
    public final /* synthetic */ jjc K1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ijc(jjc jjcVar) {
        super(null);
        this.K1 = jjcVar;
    }

    @Override // org.telegram.messenger.ImageReceiver, lm
    public final void invalidate() {
        this.K1.invalidate();
    }
}
