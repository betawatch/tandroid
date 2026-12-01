// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class si7 {
    public final long a;
    public final TLRPC.TL_messageReactions b;
    public final TLRPC.TL_messageReactions c;

    public si7(long j, TLRPC.Message message, TLRPC.Message message2) {
        this.a = z77.Q1(j, message2);
        this.b = message.reactions;
        this.c = message2.reactions;
    }
}
