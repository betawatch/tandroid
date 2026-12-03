// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
