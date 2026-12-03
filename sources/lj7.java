// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class lj7 {
    public final long a;
    public final TLRPC.TL_messageReactions b;
    public final TLRPC.TL_messageReactions c;

    public lj7(long j, TLRPC.Message message, TLRPC.Message message2) {
        this.a = s87.Q1(j, message2);
        this.b = message.reactions;
        this.c = message2.reactions;
    }
}
