// default package

import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
