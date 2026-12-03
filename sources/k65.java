// default package

import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
