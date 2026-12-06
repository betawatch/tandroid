// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class dk7 {
    public final long a;
    public final TLRPC.TL_messageReactions b;
    public final TLRPC.TL_messageReactions c;

    public dk7(long j, TLRPC.Message message, TLRPC.Message message2) {
        this.a = k97.R1(j, message2);
        this.b = message.reactions;
        this.c = message2.reactions;
    }
}
