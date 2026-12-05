// default package

import android.util.Pair;
import java.util.Comparator;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class kua implements Comparator {
    public final /* synthetic */ byte a;

    public /* synthetic */ kua(byte b) {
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
                return ((lua) obj).a - ((lua) obj2).a;
            case 1:
                return Float.compare(((lua) obj).c, ((lua) obj2).c);
            case 2:
                return ((TL_stars.SavedStarGift) obj2).date - ((TL_stars.SavedStarGift) obj).date;
            case 3:
                return ((TL_stars.SavedStarGift) obj2).date - ((TL_stars.SavedStarGift) obj).date;
            case 4:
                return (int) (((f7b) obj2).d - ((f7b) obj).d);
            case 5:
                return (int) (((Long) obj2).longValue() - ((Long) obj).longValue());
            case 6:
                jvb jvbVar = (jvb) obj;
                jvb jvbVar2 = (jvb) obj2;
                if (!lvb.j1(jvbVar)) {
                    if (!lvb.j1(jvbVar2)) {
                        ?? r5 = jvbVar.z;
                        ?? r3 = jvbVar2.z;
                        if (r5 == r3) {
                            int i = jvbVar.a;
                            int i2 = jvbVar2.a;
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
                kvb kvbVar = (kvb) obj;
                kvb kvbVar2 = (kvb) obj2;
                if (kvbVar.b == null && kvbVar.d == null) {
                    return -1;
                }
                if (kvbVar2.b == null && kvbVar2.d == null) {
                    return 1;
                }
                return kvbVar.a.compareTo(kvbVar2.a);
            case 8:
                return Integer.compare(((kvb) obj).W, ((kvb) obj2).W);
            case 9:
                return String.valueOf(s8f.c(((Integer) obj).intValue())).compareTo(String.valueOf(s8f.c(((Integer) obj2).intValue())));
            case 10:
                return (int) (((szb) obj2).e - ((szb) obj).e);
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
                long j = nic.h(((Integer) obj).intValue()).Z;
                long j2 = nic.h(((Integer) obj2).intValue()).Z;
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
                long j3 = nic.h(((Integer) obj).intValue()).Z;
                long j4 = nic.h(((Integer) obj2).intValue()).Z;
                if (j3 > j4) {
                    return 1;
                }
                return j3 < j4 ? -1 : 0;
            case 16:
                return Integer.compare(((t7d) obj).a.b, ((t7d) obj2).a.b);
            case 17:
                return Long.compare(((s7d) obj).b, ((s7d) obj2).b);
            default:
                return Long.compare(((q8d) obj2).A, ((q8d) obj).A);
        }
    }
}
