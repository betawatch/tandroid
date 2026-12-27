// default package

import android.util.Pair;
import java.util.Comparator;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class sea implements Comparator {
    public final /* synthetic */ byte a;

    public /* synthetic */ sea(byte b) {
        this.a = b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:93:0x016d, code lost:
    
        if (r9 > r3) goto L83;
     */
    /* JADX WARN: Type inference failed for: r3v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v54, types: [boolean] */
    @Override // java.util.Comparator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                int i = ((tea) obj).b.out_seq_no;
                int i2 = ((tea) obj2).b.out_seq_no;
                if (i > i2) {
                    return 1;
                }
                return i < i2 ? -1 : 0;
            case 1:
                Pair pair = (Pair) obj;
                Pair pair2 = (Pair) obj2;
                if (((Float) pair.first).floatValue() > ((Float) pair2.first).floatValue()) {
                    return 1;
                }
                return ((Float) pair2.first).floatValue() > ((Float) pair.first).floatValue() ? -1 : 0;
            case 2:
                Pair pair3 = (Pair) obj;
                Pair pair4 = (Pair) obj2;
                if (((Float) pair3.first).floatValue() > ((Float) pair4.first).floatValue()) {
                    return 1;
                }
                return ((Float) pair4.first).floatValue() > ((Float) pair3.first).floatValue() ? -1 : 0;
            case 3:
                return ((za0) ((s33) obj)).a.compareTo(((za0) ((s33) obj2)).a);
            case 4:
                long j = aee.h(((Integer) obj).intValue()).c0;
                long j2 = aee.h(((Integer) obj2).intValue()).c0;
                if (j > j2) {
                    return 1;
                }
                return j < j2 ? -1 : 0;
            case 5:
                int i3 = ((qva) obj).c;
                int i4 = ((qva) obj2).c;
                if (i3 < i4) {
                    return 1;
                }
                return i3 > i4 ? -1 : 0;
            case 6:
                owa owaVar = (owa) obj;
                owa owaVar2 = (owa) obj2;
                owa owaVar3 = pwa.x1;
                long j3 = owaVar3 == owaVar ? -200000L : 0L;
                if (!owaVar.d) {
                    j3 += 100000;
                }
                long j4 = owaVar3 == owaVar2 ? -200000L : 0L;
                if (!owaVar2.d) {
                    j4 += 100000;
                }
                return Long.compare(owaVar.b + j3, owaVar2.b + j4);
            case 7:
                return ((tza) obj2).c - ((tza) obj).c;
            case 8:
                return ((l5b) obj).a - ((l5b) obj2).a;
            case 9:
                return Float.compare(((l5b) obj).c, ((l5b) obj2).c);
            case 10:
                r5b r5bVar = (r5b) obj;
                r5b r5bVar2 = (r5b) obj2;
                return zt2.a.b(r5bVar.a, r5bVar2.a).b(r5bVar.b, r5bVar2.b).a(r5bVar.c, r5bVar2.c).f();
            case 11:
                return ((TL_stars.SavedStarGift) obj2).date - ((TL_stars.SavedStarGift) obj).date;
            case 12:
                return ((TL_stars.SavedStarGift) obj2).date - ((TL_stars.SavedStarGift) obj).date;
            case 13:
                return (int) (((jib) obj2).d - ((jib) obj).d);
            case 14:
                return (int) (((Long) obj2).longValue() - ((Long) obj).longValue());
            case 15:
                dqd dqdVar = (dqd) obj;
                dqd dqdVar2 = (dqd) obj2;
                if (!fqd.k1(dqdVar)) {
                    if (!fqd.k1(dqdVar2)) {
                        ?? r9 = dqdVar.z;
                        ?? r3 = dqdVar2.z;
                        if (r9 == r3) {
                            int i5 = dqdVar.a;
                            int i6 = dqdVar2.a;
                            if (r9 != 0) {
                                if (i5 <= i6) {
                                    if (i5 >= i6) {
                                        return 0;
                                    }
                                }
                            } else if (i5 <= i6) {
                                if (i5 >= i6) {
                                    return 0;
                                }
                            }
                        }
                    }
                    return 1;
                }
                return -1;
            case 16:
                eqd eqdVar = (eqd) obj;
                eqd eqdVar2 = (eqd) obj2;
                if (eqdVar.b == null && eqdVar.d == null) {
                    return -1;
                }
                if (eqdVar2.b == null && eqdVar2.d == null) {
                    return 1;
                }
                return eqdVar.a.compareTo(eqdVar2.a);
            case 17:
                return Integer.compare(((eqd) obj).Z, ((eqd) obj2).Z);
            case 18:
                return String.valueOf(v7h.c(((Integer) obj).intValue())).compareTo(String.valueOf(v7h.c(((Integer) obj2).intValue())));
            case 19:
                return (int) (((vud) obj2).e - ((vud) obj).e);
            case 20:
                return Long.compare(((TLRPC.PollAnswer) obj).shuffle_hash ^ Long.MIN_VALUE, ((TLRPC.PollAnswer) obj2).shuffle_hash ^ Long.MIN_VALUE);
            case 21:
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
                        int i7 = message != null ? message.date : 0;
                        TLRPC.Message message2 = tL_forumTopic.topMessage;
                        return i7 - (message2 != null ? message2.date : 0);
                    }
                    if (z2) {
                        return -1;
                    }
                } else if (z) {
                    return -1;
                }
                return 1;
            case 22:
                long j5 = aee.h(((Integer) obj).intValue()).c0;
                long j6 = aee.h(((Integer) obj2).intValue()).c0;
                if (j5 > j6) {
                    return 1;
                }
                return j5 < j6 ? -1 : 0;
            case 23:
                Pair pair5 = (Pair) obj;
                Pair pair6 = (Pair) obj2;
                if (((Float) pair5.first).floatValue() > ((Float) pair6.first).floatValue()) {
                    return 1;
                }
                return ((Float) pair6.first).floatValue() > ((Float) pair5.first).floatValue() ? -1 : 0;
            case 24:
                long j7 = aee.h(((Integer) obj).intValue()).c0;
                long j8 = aee.h(((Integer) obj2).intValue()).c0;
                if (j7 > j8) {
                    return 1;
                }
                return j7 < j8 ? -1 : 0;
            case 25:
                return Integer.compare(((g5f) obj).a.b, ((g5f) obj2).a.b);
            case 26:
                return Long.compare(((f5f) obj).b, ((f5f) obj2).b);
            default:
                return Long.compare(((c6f) obj2).A, ((c6f) obj).A);
        }
    }
}
