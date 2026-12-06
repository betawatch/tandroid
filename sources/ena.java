// default package

import android.util.Pair;
import java.util.Comparator;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ena implements Comparator {
    public final /* synthetic */ byte a;

    public /* synthetic */ ena(byte b) {
        this.a = b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:93:0x016d, code lost:
    
        if (r5 > r3) goto L83;
     */
    /* JADX WARN: Type inference failed for: r3v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v18, types: [boolean] */
    @Override // java.util.Comparator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                return ((opa) obj2).c - ((opa) obj).c;
            case 1:
                return ((tua) obj).a - ((tua) obj2).a;
            case 2:
                return Float.compare(((tua) obj).c, ((tua) obj2).c);
            case 3:
                return ((TL_stars.SavedStarGift) obj2).date - ((TL_stars.SavedStarGift) obj).date;
            case 4:
                return ((TL_stars.SavedStarGift) obj2).date - ((TL_stars.SavedStarGift) obj).date;
            case 5:
                return (int) (((o7b) obj2).d - ((o7b) obj).d);
            case 6:
                return (int) (((Long) obj2).longValue() - ((Long) obj).longValue());
            case 7:
                qvb qvbVar = (qvb) obj;
                qvb qvbVar2 = (qvb) obj2;
                if (!svb.l1(qvbVar)) {
                    if (!svb.l1(qvbVar2)) {
                        ?? r5 = qvbVar.z;
                        ?? r3 = qvbVar2.z;
                        if (r5 == r3) {
                            int i = qvbVar.a;
                            int i2 = qvbVar2.a;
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
            case 8:
                rvb rvbVar = (rvb) obj;
                rvb rvbVar2 = (rvb) obj2;
                if (rvbVar.b == null && rvbVar.d == null) {
                    return -1;
                }
                if (rvbVar2.b == null && rvbVar2.d == null) {
                    return 1;
                }
                return rvbVar.a.compareTo(rvbVar2.a);
            case 9:
                return Integer.compare(((rvb) obj).W, ((rvb) obj2).W);
            case 10:
                return String.valueOf(x8f.c(((Integer) obj).intValue())).compareTo(String.valueOf(x8f.c(((Integer) obj2).intValue())));
            case 11:
                return (int) (((zzb) obj2).e - ((zzb) obj).e);
            case 12:
                return Long.compare(((TLRPC.PollAnswer) obj).shuffle_hash ^ Long.MIN_VALUE, ((TLRPC.PollAnswer) obj2).shuffle_hash ^ Long.MIN_VALUE);
            case 13:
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
            case 14:
                long j = uic.h(((Integer) obj).intValue()).Z;
                long j2 = uic.h(((Integer) obj2).intValue()).Z;
                if (j > j2) {
                    return 1;
                }
                return j < j2 ? -1 : 0;
            case 15:
                Pair pair = (Pair) obj;
                Pair pair2 = (Pair) obj2;
                if (((Float) pair.first).floatValue() > ((Float) pair2.first).floatValue()) {
                    return 1;
                }
                return ((Float) pair2.first).floatValue() > ((Float) pair.first).floatValue() ? -1 : 0;
            case 16:
                long j3 = uic.h(((Integer) obj).intValue()).Z;
                long j4 = uic.h(((Integer) obj2).intValue()).Z;
                if (j3 > j4) {
                    return 1;
                }
                return j3 < j4 ? -1 : 0;
            case 17:
                return Integer.compare(((a8d) obj).a.b, ((a8d) obj2).a.b);
            case 18:
                return Long.compare(((z7d) obj).b, ((z7d) obj2).b);
            default:
                return Long.compare(((w8d) obj2).A, ((w8d) obj).A);
        }
    }
}
