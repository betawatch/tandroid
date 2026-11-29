// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class kh7 {
    public final long a;
    public final TLRPC.TL_messageReactions b;
    public final TLRPC.TL_messageReactions c;

    public kh7(long j, TLRPC.Message message, TLRPC.Message message2) {
        this.a = s67.Q1(j, message2);
        this.b = message.reactions;
        this.c = message2.reactions;
    }
}
