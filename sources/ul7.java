// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ul7 {
    public final long a;
    public final qfc b;
    public final qfc c;

    public ul7(long j, TLRPC.Message message, TLRPC.Message message2) {
        this.a = xa7.Y1(j, message2);
        this.b = message.reactions;
        this.c = message2.reactions;
    }
}
