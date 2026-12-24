// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class bt7 {
    public final long a;
    public final TLRPC.TL_messageReactions b;
    public final TLRPC.TL_messageReactions c;

    public bt7(long j, TLRPC.Message message, TLRPC.Message message2) {
        this.a = fi7.X1(j, message2);
        this.b = message.reactions;
        this.c = message2.reactions;
    }
}
