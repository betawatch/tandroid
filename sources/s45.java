// default package

import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class s45 implements AutoCloseable {
    public TL_wallet.sendTransfer a;
    public v45 b;
    public byte[] c;

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.b.close();
    }
}
