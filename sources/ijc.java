// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
