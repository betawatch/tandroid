// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ghc extends ImageReceiver {
    public final /* synthetic */ hhc K1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ghc(hhc hhcVar) {
        super(null);
        this.K1 = hhcVar;
    }

    @Override // org.telegram.messenger.ImageReceiver, em
    public final void invalidate() {
        this.K1.invalidate();
    }
}
