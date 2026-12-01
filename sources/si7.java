// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class si7 {
    public final long a;
    public final TLRPC.TL_messageReactions b;
    public final TLRPC.TL_messageReactions c;

    public si7(long j, TLRPC.Message message, TLRPC.Message message2) {
        this.a = a87.Q1(j, message2);
        this.b = message.reactions;
        this.c = message2.reactions;
    }
}
