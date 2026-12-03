// default package

import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class k65 implements AutoCloseable {
    public TL_wallet.sendTransfer a;
    public n65 b;
    public byte[] c;

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.b.close();
    }
}
