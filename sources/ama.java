// default package

import android.util.Pair;
import java.util.Comparator;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ama implements Comparator {
    public final /* synthetic */ byte a;

    public /* synthetic */ ama(byte b) {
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
                int i = ((ula) obj).c;
                int i2 = ((ula) obj2).c;
                if (i < i2) {
                    return 1;
                }
                return i > i2 ? -1 : 0;
            case 1:
                tma tmaVar = (tma) obj;
                tma tmaVar2 = (tma) obj2;
                tma tmaVar3 = uma.w1;
                long j = tmaVar3 == tmaVar ? -200000L : 0L;
                if (!tmaVar.d) {
                    j += 100000;
                }
                long j2 = tmaVar3 == tmaVar2 ? -200000L : 0L;
                if (!tmaVar2.d) {
                    j2 += 100000;
                }
                return Long.compare(tmaVar.b + j, tmaVar2.b + j2);
            case 2:
                return ((eqa) obj2).c - ((eqa) obj).c;
            case 3:
                return ((kva) obj).a - ((kva) obj2).a;
            case 4:
                return Float.compare(((kva) obj).c, ((kva) obj2).c);
            case 5:
                return ((TL_stars.SavedStarGift) obj2).date - ((TL_stars.SavedStarGift) obj).date;
            case 6:
                return ((TL_stars.SavedStarGift) obj2).date - ((TL_stars.SavedStarGift) obj).date;
            case 7:
                return (int) (((f8b) obj2).d - ((f8b) obj).d);
            case 8:
                return (int) (((Long) obj2).longValue() - ((Long) obj).longValue());
            case 9:
                hwb hwbVar = (hwb) obj;
                hwb hwbVar2 = (hwb) obj2;
                if (!jwb.l1(hwbVar)) {
                    if (!jwb.l1(hwbVar2)) {
                        ?? r9 = hwbVar.z;
                        ?? r3 = hwbVar2.z;
                        if (r9 == r3) {
                            int i3 = hwbVar.a;
                            int i4 = hwbVar2.a;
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
                iwb iwbVar = (iwb) obj;
                iwb iwbVar2 = (iwb) obj2;
                if (iwbVar.b == null && iwbVar.d == null) {
                    return -1;
                }
                if (iwbVar2.b == null && iwbVar2.d == null) {
                    return 1;
                }
                return iwbVar.a.compareTo(iwbVar2.a);
            case 11:
                return Integer.compare(((iwb) obj).W, ((iwb) obj2).W);
            case 12:
                return String.valueOf(j9f.c(((Integer) obj).intValue())).compareTo(String.valueOf(j9f.c(((Integer) obj2).intValue())));
            case 13:
                return (int) (((o0c) obj2).e - ((o0c) obj).e);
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
                long j3 = djc.h(((Integer) obj).intValue()).Z;
                long j4 = djc.h(((Integer) obj2).intValue()).Z;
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
                long j5 = djc.h(((Integer) obj).intValue()).Z;
                long j6 = djc.h(((Integer) obj2).intValue()).Z;
                if (j5 > j6) {
                    return 1;
                }
                return j5 < j6 ? -1 : 0;
            case 19:
                return Integer.compare(((l8d) obj).a.b, ((l8d) obj2).a.b);
            case 20:
                return Long.compare(((k8d) obj).b, ((k8d) obj2).b);
            default:
                return Long.compare(((g9d) obj2).A, ((g9d) obj).A);
        }
    }
}
