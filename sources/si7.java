// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
