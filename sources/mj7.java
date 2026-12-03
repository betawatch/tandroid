// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
