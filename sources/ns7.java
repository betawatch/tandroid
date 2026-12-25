// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ns7 {
    public final long a;
    public final TLRPC.TL_messageReactions b;
    public final TLRPC.TL_messageReactions c;

    public ns7(long j, TLRPC.Message message, TLRPC.Message message2) {
        this.a = qh7.X1(j, message2);
        this.b = message.reactions;
        this.c = message2.reactions;
    }
}
