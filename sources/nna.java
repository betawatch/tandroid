// default package

import android.util.Pair;
import java.util.Comparator;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class nna implements Comparator {
    public final /* synthetic */ byte a;

    public /* synthetic */ nna(byte b) {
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
                int i = ((hna) obj).c;
                int i2 = ((hna) obj2).c;
                if (i < i2) {
                    return 1;
                }
                return i > i2 ? -1 : 0;
            case 1:
                foa foaVar = (foa) obj;
                foa foaVar2 = (foa) obj2;
                foa foaVar3 = goa.x1;
                long j = foaVar3 == foaVar ? -200000L : 0L;
                if (!foaVar.d) {
                    j += 100000;
                }
                long j2 = foaVar3 == foaVar2 ? -200000L : 0L;
                if (!foaVar2.d) {
                    j2 += 100000;
                }
                return Long.compare(foaVar.b + j, foaVar2.b + j2);
            case 2:
                return ((qra) obj2).c - ((qra) obj).c;
            case 3:
                return ((vwa) obj).a - ((vwa) obj2).a;
            case 4:
                return Float.compare(((vwa) obj).c, ((vwa) obj2).c);
            case 5:
                return ((TL_stars.SavedStarGift) obj2).date - ((TL_stars.SavedStarGift) obj).date;
            case 6:
                return ((TL_stars.SavedStarGift) obj2).date - ((TL_stars.SavedStarGift) obj).date;
            case 7:
                return (int) (((v9b) obj2).d - ((v9b) obj).d);
            case 8:
                return (int) (((Long) obj2).longValue() - ((Long) obj).longValue());
            case 9:
                ayb aybVar = (ayb) obj;
                ayb aybVar2 = (ayb) obj2;
                if (!cyb.j1(aybVar)) {
                    if (!cyb.j1(aybVar2)) {
                        ?? r9 = aybVar.z;
                        ?? r3 = aybVar2.z;
                        if (r9 == r3) {
                            int i3 = aybVar.a;
                            int i4 = aybVar2.a;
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
                byb bybVar = (byb) obj;
                byb bybVar2 = (byb) obj2;
                if (bybVar.b == null && bybVar.d == null) {
                    return -1;
                }
                if (bybVar2.b == null && bybVar2.d == null) {
                    return 1;
                }
                return bybVar.a.compareTo(bybVar2.a);
            case 11:
                return Integer.compare(((byb) obj).W, ((byb) obj2).W);
            case 12:
                return String.valueOf(pbf.c(((Integer) obj).intValue())).compareTo(String.valueOf(pbf.c(((Integer) obj2).intValue())));
            case 13:
                return (int) (((n2c) obj2).e - ((n2c) obj).e);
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
                long j3 = dlc.h(((Integer) obj).intValue()).Z;
                long j4 = dlc.h(((Integer) obj2).intValue()).Z;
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
                long j5 = dlc.h(((Integer) obj).intValue()).Z;
                long j6 = dlc.h(((Integer) obj2).intValue()).Z;
                if (j5 > j6) {
                    return 1;
                }
                return j5 < j6 ? -1 : 0;
            case 19:
                return Integer.compare(((pad) obj).a.b, ((pad) obj2).a.b);
            case 20:
                return Long.compare(((oad) obj).b, ((oad) obj2).b);
            default:
                return Long.compare(((kbd) obj2).A, ((kbd) obj).A);
        }
    }
}
