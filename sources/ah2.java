// default package

import java.util.Comparator;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ah2 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ah2(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x007a, code lost:
    
        if (r6 <= 0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x010d, code lost:
    
        if (r9 <= 0) goto L75;
     */
    @Override // java.util.Comparator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int compare(Object obj, Object obj2) {
        int i;
        n0d n0dVar;
        n0d n0dVar2;
        n0d n0dVar3;
        n0d n0dVar4;
        byte b = this.a;
        int i2 = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                uh2 uh2Var = (uh2) obj3;
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) ((TLObject) obj);
                TLRPC.ChannelParticipant channelParticipant2 = (TLRPC.ChannelParticipant) ((TLObject) obj2);
                long G1 = xa7.G1(channelParticipant.peer);
                long G12 = xa7.G1(channelParticipant2.peer);
                int i3 = -100;
                if (G1 > 0) {
                    qzc b2 = uh2Var.getMessagesController().b2(Long.valueOf(xa7.G1(channelParticipant.peer)));
                    i = (b2 == null || (n0dVar2 = b2.status) == null) ? 0 : b2.self ? i2 + 50000 : n0dVar2.expires;
                } else {
                    i = -100;
                }
                if (G12 > 0) {
                    qzc b22 = uh2Var.getMessagesController().b2(Long.valueOf(xa7.G1(channelParticipant2.peer)));
                    i3 = (b22 == null || (n0dVar = b22.status) == null) ? 0 : b22.self ? i2 + 50000 : n0dVar.expires;
                }
                if (i <= 0 || i3 <= 0) {
                    if (i < 0) {
                        if (i3 < 0) {
                            if (i <= i3) {
                                if (i >= i3) {
                                }
                            }
                            break;
                        }
                        break;
                    }
                    if (i != 0 || i3 == 0) {
                        if ((i3 >= 0 || i <= 0) && (i3 != 0 || i == 0)) {
                        }
                    }
                } else if (i <= i3) {
                    if (i >= i3) {
                    }
                }
                break;
            default:
                gk5 gk5Var = (gk5) obj3;
                qzc b23 = gj7.w1(gk5Var.a).b2(Long.valueOf(xa7.G1(((TLRPC.ChannelParticipant) ((TLObject) obj)).peer)));
                qzc b24 = gj7.w1(gk5Var.a).b2(Long.valueOf(xa7.G1(((TLRPC.ChannelParticipant) ((TLObject) obj2)).peer)));
                int i4 = (b23 == null || (n0dVar4 = b23.status) == null) ? 0 : b23.self ? i2 + 50000 : n0dVar4.expires;
                int i5 = (b24 == null || (n0dVar3 = b24.status) == null) ? 0 : b24.self ? i2 + 50000 : n0dVar3.expires;
                if (i4 <= 0 || i5 <= 0) {
                    if (i4 < 0) {
                        if (i5 < 0) {
                            if (i4 <= i5) {
                                if (i4 >= i5) {
                                }
                            }
                            break;
                        }
                        break;
                    }
                    if (i4 != 0 || i5 == 0) {
                        if ((i5 >= 0 || i4 <= 0) && (i5 != 0 || i4 == 0)) {
                        }
                    }
                } else if (i4 <= i5) {
                    if (i4 >= i5) {
                    }
                }
                break;
        }
        return 1;
    }
}
