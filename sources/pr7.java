// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class pr7 {
    public final long a;
    public final TLRPC.TL_messageReactions b;
    public final TLRPC.TL_messageReactions c;

    public pr7(long j, TLRPC.Message message, TLRPC.Message message2) {
        this.a = ug7.T1(j, message2);
        this.b = message.reactions;
        this.c = message2.reactions;
    }
}
