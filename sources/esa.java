// default package

import android.util.Pair;
import java.util.Comparator;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class esa implements Comparator {
    public final /* synthetic */ byte a;

    public /* synthetic */ esa(byte b) {
        this.a = b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:93:0x016d, code lost:
    
        if (r5 > r3) goto L83;
     */
    /* JADX WARN: Type inference failed for: r3v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v16, types: [boolean] */
    @Override // java.util.Comparator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                return ((fsa) obj).a - ((fsa) obj2).a;
            case 1:
                return Float.compare(((fsa) obj).c, ((fsa) obj2).c);
            case 2:
                return ((TL_stars.SavedStarGift) obj2).date - ((TL_stars.SavedStarGift) obj).date;
            case 3:
                return ((TL_stars.SavedStarGift) obj2).date - ((TL_stars.SavedStarGift) obj).date;
            case 4:
                return (int) (((x4b) obj2).d - ((x4b) obj).d);
            case 5:
                return (int) (((Long) obj2).longValue() - ((Long) obj).longValue());
            case 6:
                atb atbVar = (atb) obj;
                atb atbVar2 = (atb) obj2;
                if (!ctb.j1(atbVar)) {
                    if (!ctb.j1(atbVar2)) {
                        ?? r5 = atbVar.z;
                        ?? r3 = atbVar2.z;
                        if (r5 == r3) {
                            int i = atbVar.a;
                            int i2 = atbVar2.a;
                            if (r5 != 0) {
                                if (i <= i2) {
                                    if (i >= i2) {
                                        return 0;
                                    }
                                }
                            } else if (i <= i2) {
                                if (i >= i2) {
                                    return 0;
                                }
                            }
                        }
                    }
                    return 1;
                }
                return -1;
            case 7:
                btb btbVar = (btb) obj;
                btb btbVar2 = (btb) obj2;
                if (btbVar.b == null && btbVar.d == null) {
                    return -1;
                }
                if (btbVar2.b == null && btbVar2.d == null) {
                    return 1;
                }
                return btbVar.a.compareTo(btbVar2.a);
            case 8:
                return Integer.compare(((btb) obj).W, ((btb) obj2).W);
            case 9:
                return String.valueOf(z5f.c(((Integer) obj).intValue())).compareTo(String.valueOf(z5f.c(((Integer) obj2).intValue())));
            case 10:
                return (int) (((hxb) obj2).e - ((hxb) obj).e);
            case 11:
                return Long.compare(((TLRPC.PollAnswer) obj).shuffle_hash ^ Long.MIN_VALUE, ((TLRPC.PollAnswer) obj2).shuffle_hash ^ Long.MIN_VALUE);
            case 12:
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj;
                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) obj2;
                boolean z = tL_forumTopic.hidden;
                if (z == tL_forumTopic2.hidden) {
                    boolean z2 = tL_forumTopic.pinned;
                    boolean z3 = tL_forumTopic2.pinned;
                    if (z2 == z3) {
                        if (z2 && z3) {
                            return tL_forumTopic.pinnedOrder - tL_forumTopic2.pinnedOrder;
                        }
                        TLRPC.Message message = tL_forumTopic2.topMessage;
                        int i3 = message != null ? message.date : 0;
                        TLRPC.Message message2 = tL_forumTopic.topMessage;
                        return i3 - (message2 != null ? message2.date : 0);
                    }
                    if (z2) {
                        return -1;
                    }
                } else if (z) {
                    return -1;
                }
                return 1;
            case 13:
                long j = bgc.h(((Integer) obj).intValue()).Z;
                long j2 = bgc.h(((Integer) obj2).intValue()).Z;
                if (j > j2) {
                    return 1;
                }
                return j < j2 ? -1 : 0;
            case 14:
                Pair pair = (Pair) obj;
                Pair pair2 = (Pair) obj2;
                if (((Float) pair.first).floatValue() > ((Float) pair2.first).floatValue()) {
                    return 1;
                }
                return ((Float) pair2.first).floatValue() > ((Float) pair.first).floatValue() ? -1 : 0;
            case 15:
                long j3 = bgc.h(((Integer) obj).intValue()).Z;
                long j4 = bgc.h(((Integer) obj2).intValue()).Z;
                if (j3 > j4) {
                    return 1;
                }
                return j3 < j4 ? -1 : 0;
            case 16:
                return Integer.compare(((e5d) obj).a.b, ((e5d) obj2).a.b);
            case 17:
                return Long.compare(((d5d) obj).b, ((d5d) obj2).b);
            default:
                return Long.compare(((z5d) obj2).A, ((z5d) obj).A);
        }
    }
}
