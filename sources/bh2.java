// default package

import java.util.Comparator;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class bh2 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ bh2(Object obj, int i, byte b) {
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
        h3d h3dVar;
        h3d h3dVar2;
        h3d h3dVar3;
        h3d h3dVar4;
        byte b = this.a;
        int i2 = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                vh2 vh2Var = (vh2) obj3;
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) ((TLObject) obj);
                TLRPC.ChannelParticipant channelParticipant2 = (TLRPC.ChannelParticipant) ((TLObject) obj2);
                long G1 = dc7.G1(channelParticipant.peer);
                long G12 = dc7.G1(channelParticipant2.peer);
                int i3 = -100;
                if (G1 > 0) {
                    k2d b2 = vh2Var.getMessagesController().b2(Long.valueOf(dc7.G1(channelParticipant.peer)));
                    i = (b2 == null || (h3dVar2 = b2.status) == null) ? 0 : b2.self ? i2 + 50000 : h3dVar2.expires;
                } else {
                    i = -100;
                }
                if (G12 > 0) {
                    k2d b22 = vh2Var.getMessagesController().b2(Long.valueOf(dc7.G1(channelParticipant2.peer)));
                    i3 = (b22 == null || (h3dVar = b22.status) == null) ? 0 : b22.self ? i2 + 50000 : h3dVar.expires;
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
                ik5 ik5Var = (ik5) obj3;
                k2d b23 = mk7.w1(ik5Var.a).b2(Long.valueOf(dc7.G1(((TLRPC.ChannelParticipant) ((TLObject) obj)).peer)));
                k2d b24 = mk7.w1(ik5Var.a).b2(Long.valueOf(dc7.G1(((TLRPC.ChannelParticipant) ((TLObject) obj2)).peer)));
                int i4 = (b23 == null || (h3dVar4 = b23.status) == null) ? 0 : b23.self ? i2 + 50000 : h3dVar4.expires;
                int i5 = (b24 == null || (h3dVar3 = b24.status) == null) ? 0 : b24.self ? i2 + 50000 : h3dVar3.expires;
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
