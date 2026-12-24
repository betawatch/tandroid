// default package

import java.util.Comparator;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ph2 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ph2(Object obj, int i, byte b) {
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
        TLRPC.UserStatus userStatus;
        TLRPC.UserStatus userStatus2;
        TLRPC.UserStatus userStatus3;
        TLRPC.UserStatus userStatus4;
        byte b = this.a;
        int i2 = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                ji2 ji2Var = (ji2) obj3;
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) ((TLObject) obj);
                TLRPC.ChannelParticipant channelParticipant2 = (TLRPC.ChannelParticipant) ((TLObject) obj2);
                long F1 = fc7.F1(channelParticipant.peer);
                long F12 = fc7.F1(channelParticipant2.peer);
                int i3 = -100;
                if (F1 > 0) {
                    TLRPC.User Z1 = ji2Var.getMessagesController().Z1(Long.valueOf(fc7.F1(channelParticipant.peer)));
                    i = (Z1 == null || (userStatus2 = Z1.status) == null) ? 0 : Z1.self ? i2 + 50000 : userStatus2.expires;
                } else {
                    i = -100;
                }
                if (F12 > 0) {
                    TLRPC.User Z12 = ji2Var.getMessagesController().Z1(Long.valueOf(fc7.F1(channelParticipant2.peer)));
                    i3 = (Z12 == null || (userStatus = Z12.status) == null) ? 0 : Z12.self ? i2 + 50000 : userStatus.expires;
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
                pk5 pk5Var = (pk5) obj3;
                TLRPC.User Z13 = pk7.u1(pk5Var.a).Z1(Long.valueOf(fc7.F1(((TLRPC.ChannelParticipant) ((TLObject) obj)).peer)));
                TLRPC.User Z14 = pk7.u1(pk5Var.a).Z1(Long.valueOf(fc7.F1(((TLRPC.ChannelParticipant) ((TLObject) obj2)).peer)));
                int i4 = (Z13 == null || (userStatus4 = Z13.status) == null) ? 0 : Z13.self ? i2 + 50000 : userStatus4.expires;
                int i5 = (Z14 == null || (userStatus3 = Z14.status) == null) ? 0 : Z14.self ? i2 + 50000 : userStatus3.expires;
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
