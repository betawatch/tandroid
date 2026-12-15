// default package

import android.util.Pair;
import java.util.Comparator;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ona implements Comparator {
    public final /* synthetic */ byte a;

    public /* synthetic */ ona(byte b) {
        this.a = b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:93:0x016d, code lost:
    
        if (r9 > r3) goto L83;
     */
    /* JADX WARN: Type inference failed for: r3v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v24, types: [boolean] */
    @Override // java.util.Comparator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                int i = ((ina) obj).c;
                int i2 = ((ina) obj2).c;
                if (i < i2) {
                    return 1;
                }
                return i > i2 ? -1 : 0;
            case 1:
                goa goaVar = (goa) obj;
                goa goaVar2 = (goa) obj2;
                goa goaVar3 = hoa.x1;
                long j = goaVar3 == goaVar ? -200000L : 0L;
                if (!goaVar.d) {
                    j += 100000;
                }
                long j2 = goaVar3 == goaVar2 ? -200000L : 0L;
                if (!goaVar2.d) {
                    j2 += 100000;
                }
                return Long.compare(goaVar.b + j, goaVar2.b + j2);
            case 2:
                return ((rra) obj2).c - ((rra) obj).c;
            case 3:
                return ((wwa) obj).a - ((wwa) obj2).a;
            case 4:
                return Float.compare(((wwa) obj).c, ((wwa) obj2).c);
            case 5:
                return ((TL_stars.SavedStarGift) obj2).date - ((TL_stars.SavedStarGift) obj).date;
            case 6:
                return ((TL_stars.SavedStarGift) obj2).date - ((TL_stars.SavedStarGift) obj).date;
            case 7:
                return (int) (((w9b) obj2).d - ((w9b) obj).d);
            case 8:
                return (int) (((Long) obj2).longValue() - ((Long) obj).longValue());
            case 9:
                cyb cybVar = (cyb) obj;
                cyb cybVar2 = (cyb) obj2;
                if (!eyb.j1(cybVar)) {
                    if (!eyb.j1(cybVar2)) {
                        ?? r9 = cybVar.z;
                        ?? r3 = cybVar2.z;
                        if (r9 == r3) {
                            int i3 = cybVar.a;
                            int i4 = cybVar2.a;
                            if (r9 != 0) {
                                if (i3 <= i4) {
                                    if (i3 >= i4) {
                                        return 0;
                                    }
                                }
                            } else if (i3 <= i4) {
                                if (i3 >= i4) {
                                    return 0;
                                }
                            }
                        }
                    }
                    return 1;
                }
                return -1;
            case 10:
                dyb dybVar = (dyb) obj;
                dyb dybVar2 = (dyb) obj2;
                if (dybVar.b == null && dybVar.d == null) {
                    return -1;
                }
                if (dybVar2.b == null && dybVar2.d == null) {
                    return 1;
                }
                return dybVar.a.compareTo(dybVar2.a);
            case 11:
                return Integer.compare(((dyb) obj).W, ((dyb) obj2).W);
            case 12:
                return String.valueOf(rbf.c(((Integer) obj).intValue())).compareTo(String.valueOf(rbf.c(((Integer) obj2).intValue())));
            case 13:
                return (int) (((p2c) obj2).e - ((p2c) obj).e);
            case 14:
                return Long.compare(((TLRPC.PollAnswer) obj).shuffle_hash ^ Long.MIN_VALUE, ((TLRPC.PollAnswer) obj2).shuffle_hash ^ Long.MIN_VALUE);
            case 15:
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
                        int i5 = message != null ? message.date : 0;
                        TLRPC.Message message2 = tL_forumTopic.topMessage;
                        return i5 - (message2 != null ? message2.date : 0);
                    }
                    if (z2) {
                        return -1;
                    }
                } else if (z) {
                    return -1;
                }
                return 1;
            case 16:
                long j3 = glc.h(((Integer) obj).intValue()).Z;
                long j4 = glc.h(((Integer) obj2).intValue()).Z;
                if (j3 > j4) {
                    return 1;
                }
                return j3 < j4 ? -1 : 0;
            case 17:
                Pair pair = (Pair) obj;
                Pair pair2 = (Pair) obj2;
                if (((Float) pair.first).floatValue() > ((Float) pair2.first).floatValue()) {
                    return 1;
                }
                return ((Float) pair2.first).floatValue() > ((Float) pair.first).floatValue() ? -1 : 0;
            case 18:
                long j5 = glc.h(((Integer) obj).intValue()).Z;
                long j6 = glc.h(((Integer) obj2).intValue()).Z;
                if (j5 > j6) {
                    return 1;
                }
                return j5 < j6 ? -1 : 0;
            case 19:
                return Integer.compare(((rad) obj).a.b, ((rad) obj2).a.b);
            case 20:
                return Long.compare(((qad) obj).b, ((qad) obj2).b);
            default:
                return Long.compare(((mbd) obj2).A, ((mbd) obj).A);
        }
    }
}
