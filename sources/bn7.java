// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class bn7 {
    public final long a;
    public final TLRPC.TL_messageReactions b;
    public final TLRPC.TL_messageReactions c;

    public bn7(long j, TLRPC.Message message, TLRPC.Message message2) {
        this.a = fc7.U1(j, message2);
        this.b = message.reactions;
        this.c = message2.reactions;
    }
}
