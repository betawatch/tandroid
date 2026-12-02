// default package

import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class j65 implements AutoCloseable {
    public TL_wallet.sendTransfer a;
    public m65 b;
    public byte[] c;

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.b.close();
    }
}
