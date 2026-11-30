// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class og7 {
    public final long a;
    public final TLRPC.TL_messageReactions b;
    public final TLRPC.TL_messageReactions c;

    public og7(long j, TLRPC.Message message, TLRPC.Message message2) {
        this.a = y57.Q1(j, message2);
        this.b = message.reactions;
        this.c = message2.reactions;
    }
}
