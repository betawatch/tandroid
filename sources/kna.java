// default package

import android.util.Pair;
import java.util.Comparator;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class kna implements Comparator {
    public final /* synthetic */ byte a;

    public /* synthetic */ kna(byte b) {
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
                int i = ((ena) obj).c;
                int i2 = ((ena) obj2).c;
                if (i < i2) {
                    return 1;
                }
                return i > i2 ? -1 : 0;
            case 1:
                coa coaVar = (coa) obj;
                coa coaVar2 = (coa) obj2;
                coa coaVar3 = doa.x1;
                long j = coaVar3 == coaVar ? -200000L : 0L;
                if (!coaVar.d) {
                    j += 100000;
                }
                long j2 = coaVar3 == coaVar2 ? -200000L : 0L;
                if (!coaVar2.d) {
                    j2 += 100000;
                }
                return Long.compare(coaVar.b + j, coaVar2.b + j2);
            case 2:
                return ((nra) obj2).c - ((nra) obj).c;
            case 3:
                return ((swa) obj).a - ((swa) obj2).a;
            case 4:
                return Float.compare(((swa) obj).c, ((swa) obj2).c);
            case 5:
                return ((TL_stars.SavedStarGift) obj2).date - ((TL_stars.SavedStarGift) obj).date;
            case 6:
                return ((TL_stars.SavedStarGift) obj2).date - ((TL_stars.SavedStarGift) obj).date;
            case 7:
                return (int) (((s9b) obj2).d - ((s9b) obj).d);
            case 8:
                return (int) (((Long) obj2).longValue() - ((Long) obj).longValue());
            case 9:
                txb txbVar = (txb) obj;
                txb txbVar2 = (txb) obj2;
                if (!vxb.j1(txbVar)) {
                    if (!vxb.j1(txbVar2)) {
                        ?? r9 = txbVar.z;
                        ?? r3 = txbVar2.z;
                        if (r9 == r3) {
                            int i3 = txbVar.a;
                            int i4 = txbVar2.a;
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
                uxb uxbVar = (uxb) obj;
                uxb uxbVar2 = (uxb) obj2;
                if (uxbVar.b == null && uxbVar.d == null) {
                    return -1;
                }
                if (uxbVar2.b == null && uxbVar2.d == null) {
                    return 1;
                }
                return uxbVar.a.compareTo(uxbVar2.a);
            case 11:
                return Integer.compare(((uxb) obj).W, ((uxb) obj2).W);
            case 12:
                return String.valueOf(fbf.c(((Integer) obj).intValue())).compareTo(String.valueOf(fbf.c(((Integer) obj2).intValue())));
            case 13:
                return (int) (((f2c) obj2).e - ((f2c) obj).e);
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
                long j3 = wkc.h(((Integer) obj).intValue()).Z;
                long j4 = wkc.h(((Integer) obj2).intValue()).Z;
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
                long j5 = wkc.h(((Integer) obj).intValue()).Z;
                long j6 = wkc.h(((Integer) obj2).intValue()).Z;
                if (j5 > j6) {
                    return 1;
                }
                return j5 < j6 ? -1 : 0;
            case 19:
                return Integer.compare(((gad) obj).a.b, ((gad) obj2).a.b);
            case 20:
                return Long.compare(((fad) obj).b, ((fad) obj2).b);
            default:
                return Long.compare(((bbd) obj2).A, ((bbd) obj).A);
        }
    }
}
