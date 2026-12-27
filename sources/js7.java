// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class js7 {
    public final long a;
    public final TLRPC.TL_messageReactions b;
    public final TLRPC.TL_messageReactions c;

    public js7(long j, TLRPC.Message message, TLRPC.Message message2) {
        this.a = hh7.X1(j, message2);
        this.b = message.reactions;
        this.c = message2.reactions;
    }
}
