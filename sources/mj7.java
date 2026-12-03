// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class mj7 {
    public final long a;
    public final TLRPC.TL_messageReactions b;
    public final TLRPC.TL_messageReactions c;

    public mj7(long j, TLRPC.Message message, TLRPC.Message message2) {
        this.a = u87.R1(j, message2);
        this.b = message.reactions;
        this.c = message2.reactions;
    }
}
