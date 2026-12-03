// default package

import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
