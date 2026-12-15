// default package

import android.util.Pair;
import java.util.Comparator;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qna implements Comparator {
    public final /* synthetic */ byte a;

    public /* synthetic */ qna(byte b) {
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
                int i = ((kna) obj).c;
                int i2 = ((kna) obj2).c;
                if (i < i2) {
                    return 1;
                }
                return i > i2 ? -1 : 0;
            case 1:
                ioa ioaVar = (ioa) obj;
                ioa ioaVar2 = (ioa) obj2;
                ioa ioaVar3 = joa.x1;
                long j = ioaVar3 == ioaVar ? -200000L : 0L;
                if (!ioaVar.d) {
                    j += 100000;
                }
                long j2 = ioaVar3 == ioaVar2 ? -200000L : 0L;
                if (!ioaVar2.d) {
                    j2 += 100000;
                }
                return Long.compare(ioaVar.b + j, ioaVar2.b + j2);
            case 2:
                return ((tra) obj2).c - ((tra) obj).c;
            case 3:
                return ((ywa) obj).a - ((ywa) obj2).a;
            case 4:
                return Float.compare(((ywa) obj).c, ((ywa) obj2).c);
            case 5:
                return ((TL_stars.SavedStarGift) obj2).date - ((TL_stars.SavedStarGift) obj).date;
            case 6:
                return ((TL_stars.SavedStarGift) obj2).date - ((TL_stars.SavedStarGift) obj).date;
            case 7:
                return (int) (((y9b) obj2).d - ((y9b) obj).d);
            case 8:
                return (int) (((Long) obj2).longValue() - ((Long) obj).longValue());
            case 9:
                eyb eybVar = (eyb) obj;
                eyb eybVar2 = (eyb) obj2;
                if (!gyb.j1(eybVar)) {
                    if (!gyb.j1(eybVar2)) {
                        ?? r9 = eybVar.z;
                        ?? r3 = eybVar2.z;
                        if (r9 == r3) {
                            int i3 = eybVar.a;
                            int i4 = eybVar2.a;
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
                fyb fybVar = (fyb) obj;
                fyb fybVar2 = (fyb) obj2;
                if (fybVar.b == null && fybVar.d == null) {
                    return -1;
                }
                if (fybVar2.b == null && fybVar2.d == null) {
                    return 1;
                }
                return fybVar.a.compareTo(fybVar2.a);
            case 11:
                return Integer.compare(((fyb) obj).W, ((fyb) obj2).W);
            case 12:
                return String.valueOf(tbf.c(((Integer) obj).intValue())).compareTo(String.valueOf(tbf.c(((Integer) obj2).intValue())));
            case 13:
                return (int) (((r2c) obj2).e - ((r2c) obj).e);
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
                long j3 = ilc.h(((Integer) obj).intValue()).Z;
                long j4 = ilc.h(((Integer) obj2).intValue()).Z;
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
                long j5 = ilc.h(((Integer) obj).intValue()).Z;
                long j6 = ilc.h(((Integer) obj2).intValue()).Z;
                if (j5 > j6) {
                    return 1;
                }
                return j5 < j6 ? -1 : 0;
            case 19:
                return Integer.compare(((tad) obj).a.b, ((tad) obj2).a.b);
            case 20:
                return Long.compare(((sad) obj).b, ((sad) obj2).b);
            default:
                return Long.compare(((obd) obj2).A, ((obd) obj).A);
        }
    }
}
