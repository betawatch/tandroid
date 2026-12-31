// default package

import java.util.Comparator;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class of2 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ of2(Object obj, int i, byte b) {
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
        t9d t9dVar;
        t9d t9dVar2;
        t9d t9dVar3;
        t9d t9dVar4;
        byte b = this.a;
        int i2 = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                ig2 ig2Var = (ig2) obj3;
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) ((TLObject) obj);
                TLRPC.ChannelParticipant channelParticipant2 = (TLRPC.ChannelParticipant) ((TLObject) obj2);
                long G1 = z77.G1(channelParticipant.peer);
                long G12 = z77.G1(channelParticipant2.peer);
                int i3 = -100;
                if (G1 > 0) {
                    s8d b2 = ig2Var.getMessagesController().b2(Long.valueOf(z77.G1(channelParticipant.peer)));
                    i = (b2 == null || (t9dVar2 = b2.status) == null) ? 0 : b2.self ? i2 + 50000 : t9dVar2.expires;
                } else {
                    i = -100;
                }
                if (G12 > 0) {
                    s8d b22 = ig2Var.getMessagesController().b2(Long.valueOf(z77.G1(channelParticipant2.peer)));
                    i3 = (b22 == null || (t9dVar = b22.status) == null) ? 0 : b22.self ? i2 + 50000 : t9dVar.expires;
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
                gh5 gh5Var = (gh5) obj3;
                s8d b23 = gg7.w1(gh5Var.a).b2(Long.valueOf(z77.G1(((TLRPC.ChannelParticipant) ((TLObject) obj)).peer)));
                s8d b24 = gg7.w1(gh5Var.a).b2(Long.valueOf(z77.G1(((TLRPC.ChannelParticipant) ((TLObject) obj2)).peer)));
                int i4 = (b23 == null || (t9dVar4 = b23.status) == null) ? 0 : b23.self ? i2 + 50000 : t9dVar4.expires;
                int i5 = (b24 == null || (t9dVar3 = b24.status) == null) ? 0 : b24.self ? i2 + 50000 : t9dVar3.expires;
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
