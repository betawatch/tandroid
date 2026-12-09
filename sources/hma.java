// default package

import android.util.Pair;
import java.util.Comparator;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hma implements Comparator {
    public final /* synthetic */ byte a;

    public /* synthetic */ hma(byte b) {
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
                int i = ((bma) obj).c;
                int i2 = ((bma) obj2).c;
                if (i < i2) {
                    return 1;
                }
                return i > i2 ? -1 : 0;
            case 1:
                ana anaVar = (ana) obj;
                ana anaVar2 = (ana) obj2;
                ana anaVar3 = bna.w1;
                long j = anaVar3 == anaVar ? -200000L : 0L;
                if (!anaVar.d) {
                    j += 100000;
                }
                long j2 = anaVar3 == anaVar2 ? -200000L : 0L;
                if (!anaVar2.d) {
                    j2 += 100000;
                }
                return Long.compare(anaVar.b + j, anaVar2.b + j2);
            case 2:
                return ((kqa) obj2).c - ((kqa) obj).c;
            case 3:
                return ((qva) obj).a - ((qva) obj2).a;
            case 4:
                return Float.compare(((qva) obj).c, ((qva) obj2).c);
            case 5:
                return ((TL_stars.SavedStarGift) obj2).date - ((TL_stars.SavedStarGift) obj).date;
            case 6:
                return ((TL_stars.SavedStarGift) obj2).date - ((TL_stars.SavedStarGift) obj).date;
            case 7:
                return (int) (((k8b) obj2).d - ((k8b) obj).d);
            case 8:
                return (int) (((Long) obj2).longValue() - ((Long) obj).longValue());
            case 9:
                lwb lwbVar = (lwb) obj;
                lwb lwbVar2 = (lwb) obj2;
                if (!nwb.l1(lwbVar)) {
                    if (!nwb.l1(lwbVar2)) {
                        ?? r9 = lwbVar.z;
                        ?? r3 = lwbVar2.z;
                        if (r9 == r3) {
                            int i3 = lwbVar.a;
                            int i4 = lwbVar2.a;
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
                mwb mwbVar = (mwb) obj;
                mwb mwbVar2 = (mwb) obj2;
                if (mwbVar.b == null && mwbVar.d == null) {
                    return -1;
                }
                if (mwbVar2.b == null && mwbVar2.d == null) {
                    return 1;
                }
                return mwbVar.a.compareTo(mwbVar2.a);
            case 11:
                return Integer.compare(((mwb) obj).W, ((mwb) obj2).W);
            case 12:
                return String.valueOf(s9f.c(((Integer) obj).intValue())).compareTo(String.valueOf(s9f.c(((Integer) obj2).intValue())));
            case 13:
                return (int) (((t0c) obj2).e - ((t0c) obj).e);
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
                long j3 = njc.h(((Integer) obj).intValue()).Z;
                long j4 = njc.h(((Integer) obj2).intValue()).Z;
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
                long j5 = njc.h(((Integer) obj).intValue()).Z;
                long j6 = njc.h(((Integer) obj2).intValue()).Z;
                if (j5 > j6) {
                    return 1;
                }
                return j5 < j6 ? -1 : 0;
            case 19:
                return Integer.compare(((u8d) obj).a.b, ((u8d) obj2).a.b);
            case 20:
                return Long.compare(((t8d) obj).b, ((t8d) obj2).b);
            default:
                return Long.compare(((p9d) obj2).A, ((p9d) obj).A);
        }
    }
}
