// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class tl7 {
    public final long a;
    public final TLRPC.TL_messageReactions b;
    public final TLRPC.TL_messageReactions c;

    public tl7(long j, TLRPC.Message message, TLRPC.Message message2) {
        this.a = xa7.R1(j, message2);
        this.b = message.reactions;
        this.c = message2.reactions;
    }
}
