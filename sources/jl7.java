// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class jl7 {
    public final long a;
    public final TLRPC.TL_messageReactions b;
    public final TLRPC.TL_messageReactions c;

    public jl7(long j, TLRPC.Message message, TLRPC.Message message2) {
        this.a = pa7.R1(j, message2);
        this.b = message.reactions;
        this.c = message2.reactions;
    }
}
