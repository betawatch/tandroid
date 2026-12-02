// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class mj7 {
    public final long a;
    public final TLRPC.TL_messageReactions b;
    public final TLRPC.TL_messageReactions c;

    public mj7(long j, TLRPC.Message message, TLRPC.Message message2) {
        this.a = t87.Q1(j, message2);
        this.b = message.reactions;
        this.c = message2.reactions;
    }
}
