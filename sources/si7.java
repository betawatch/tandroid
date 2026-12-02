// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
