// default package

import java.util.Comparator;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class te2 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ te2(Object obj, int i, byte b) {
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
        x9d x9dVar;
        x9d x9dVar2;
        x9d x9dVar3;
        x9d x9dVar4;
        byte b = this.a;
        int i2 = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                nf2 nf2Var = (nf2) obj3;
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) ((TLObject) obj);
                TLRPC.ChannelParticipant channelParticipant2 = (TLRPC.ChannelParticipant) ((TLObject) obj2);
                long G1 = n57.G1(channelParticipant.peer);
                long G12 = n57.G1(channelParticipant2.peer);
                int i3 = -100;
                if (G1 > 0) {
                    w8d b2 = nf2Var.getMessagesController().b2(Long.valueOf(n57.G1(channelParticipant.peer)));
                    i = (b2 == null || (x9dVar2 = b2.status) == null) ? 0 : b2.self ? i2 + 50000 : x9dVar2.expires;
                } else {
                    i = -100;
                }
                if (G12 > 0) {
                    w8d b22 = nf2Var.getMessagesController().b2(Long.valueOf(n57.G1(channelParticipant2.peer)));
                    i3 = (b22 == null || (x9dVar = b22.status) == null) ? 0 : b22.self ? i2 + 50000 : x9dVar.expires;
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
                kf5 kf5Var = (kf5) obj3;
                w8d b23 = rd7.w1(kf5Var.a).b2(Long.valueOf(n57.G1(((TLRPC.ChannelParticipant) ((TLObject) obj)).peer)));
                w8d b24 = rd7.w1(kf5Var.a).b2(Long.valueOf(n57.G1(((TLRPC.ChannelParticipant) ((TLObject) obj2)).peer)));
                int i4 = (b23 == null || (x9dVar4 = b23.status) == null) ? 0 : b23.self ? i2 + 50000 : x9dVar4.expires;
                int i5 = (b24 == null || (x9dVar3 = b24.status) == null) ? 0 : b24.self ? i2 + 50000 : x9dVar3.expires;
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
