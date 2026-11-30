// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class rh7 {
    public final long a;
    public final TLRPC.TL_messageReactions b;
    public final TLRPC.TL_messageReactions c;

    public rh7(long j, TLRPC.Message message, TLRPC.Message message2) {
        this.a = a77.Q1(j, message2);
        this.b = message.reactions;
        this.c = message2.reactions;
    }
}
