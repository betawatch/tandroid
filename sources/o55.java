// default package

import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class o55 implements AutoCloseable {
    public TL_wallet.sendTransfer a;
    public r55 b;
    public byte[] c;

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.b.close();
    }
}
