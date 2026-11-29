// default package

import java.util.Comparator;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ng2 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ng2(Object obj, int i, byte b) {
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
                hh2 hh2Var = (hh2) obj3;
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) ((TLObject) obj);
                TLRPC.ChannelParticipant channelParticipant2 = (TLRPC.ChannelParticipant) ((TLObject) obj2);
                long B1 = s67.B1(channelParticipant.peer);
                long B12 = s67.B1(channelParticipant2.peer);
                int i3 = -100;
                if (B1 > 0) {
                    TLRPC.User Y1 = hh2Var.getMessagesController().Y1(Long.valueOf(s67.B1(channelParticipant.peer)));
                    i = (Y1 == null || (userStatus2 = Y1.status) == null) ? 0 : Y1.self ? i2 + 50000 : userStatus2.expires;
                } else {
                    i = -100;
                }
                if (B12 > 0) {
                    TLRPC.User Y12 = hh2Var.getMessagesController().Y1(Long.valueOf(s67.B1(channelParticipant2.peer)));
                    i3 = (Y12 == null || (userStatus = Y12.status) == null) ? 0 : Y12.self ? i2 + 50000 : userStatus.expires;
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
                lf5 lf5Var = (lf5) obj3;
                TLRPC.User Y13 = ye7.t1(lf5Var.a).Y1(Long.valueOf(s67.B1(((TLRPC.ChannelParticipant) ((TLObject) obj)).peer)));
                TLRPC.User Y14 = ye7.t1(lf5Var.a).Y1(Long.valueOf(s67.B1(((TLRPC.ChannelParticipant) ((TLObject) obj2)).peer)));
                int i4 = (Y13 == null || (userStatus4 = Y13.status) == null) ? 0 : Y13.self ? i2 + 50000 : userStatus4.expires;
                int i5 = (Y14 == null || (userStatus3 = Y14.status) == null) ? 0 : Y14.self ? i2 + 50000 : userStatus3.expires;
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
