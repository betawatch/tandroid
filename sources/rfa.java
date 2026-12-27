// default package

import android.util.Pair;
import java.util.Comparator;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class rfa implements Comparator {
    public final /* synthetic */ byte a;

    public /* synthetic */ rfa(byte b) {
        this.a = b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x0192, code lost:
    
        if (r9 > r3) goto L90;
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
                int i = ((sfa) obj).b.out_seq_no;
                int i2 = ((sfa) obj2).b.out_seq_no;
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
                return ((za0) ((t33) obj)).a.compareTo(((za0) ((t33) obj2)).a);
            case 4:
                long j = mfe.h(((Integer) obj).intValue()).c0;
                long j2 = mfe.h(((Integer) obj2).intValue()).c0;
                if (j > j2) {
                    return 1;
                }
                return j < j2 ? -1 : 0;
            case 5:
                int i3 = ((qwa) obj).c;
                int i4 = ((qwa) obj2).c;
                if (i3 < i4) {
                    return 1;
                }
                return i3 > i4 ? -1 : 0;
            case 6:
                oxa oxaVar = (oxa) obj;
                oxa oxaVar2 = (oxa) obj2;
                oxa oxaVar3 = pxa.x1;
                long j3 = oxaVar3 == oxaVar ? -200000L : 0L;
                if (!oxaVar.d) {
                    j3 += 100000;
                }
                long j4 = oxaVar3 == oxaVar2 ? -200000L : 0L;
                if (!oxaVar2.d) {
                    j4 += 100000;
                }
                return Long.compare(oxaVar.b + j3, oxaVar2.b + j4);
            case 7:
                return ((s0b) obj2).c - ((s0b) obj).c;
            case 8:
                return ((k6b) obj).a - ((k6b) obj2).a;
            case 9:
                return Float.compare(((k6b) obj).c, ((k6b) obj2).c);
            case 10:
                q6b q6bVar = (q6b) obj;
                q6b q6bVar2 = (q6b) obj2;
                return au2.a.b(q6bVar.a, q6bVar2.a).b(q6bVar.b, q6bVar2.b).a(q6bVar.c, q6bVar2.c).f();
            case 11:
                return ((TL_stars.SavedStarGift) obj2).date - ((TL_stars.SavedStarGift) obj).date;
            case 12:
                return ((TL_stars.SavedStarGift) obj2).date - ((TL_stars.SavedStarGift) obj).date;
            case 13:
                return (int) (((ijb) obj2).d - ((ijb) obj).d);
            case 14:
                return (int) (((Long) obj2).longValue() - ((Long) obj).longValue());
            case 15:
                mrd mrdVar = (mrd) obj;
                mrd mrdVar2 = (mrd) obj2;
                if (!ord.k1(mrdVar)) {
                    if (!ord.k1(mrdVar2)) {
                        ?? r9 = mrdVar.z;
                        ?? r3 = mrdVar2.z;
                        if (r9 == r3) {
                            int i5 = mrdVar.a;
                            int i6 = mrdVar2.a;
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
                nrd nrdVar = (nrd) obj;
                nrd nrdVar2 = (nrd) obj2;
                if (nrdVar.b == null && nrdVar.d == null) {
                    return -1;
                }
                if (nrdVar2.b == null && nrdVar2.d == null) {
                    return 1;
                }
                return nrdVar.a.compareTo(nrdVar2.a);
            case 17:
                return Integer.compare(((nrd) obj).Z, ((nrd) obj2).Z);
            case 18:
                return String.valueOf(j9h.c(((Integer) obj).intValue())).compareTo(String.valueOf(j9h.c(((Integer) obj2).intValue())));
            case 19:
                jvd jvdVar = (jvd) obj;
                jvd jvdVar2 = (jvd) obj2;
                int i7 = jvdVar.a;
                int i8 = jvdVar2.a;
                return i7 != i8 ? Integer.compare(i7, i8) : Float.compare(jvdVar.b, jvdVar2.b);
            case 20:
                return Integer.compare(((jvd) obj2).a, ((jvd) obj).a);
            case 21:
                return (int) (((iwd) obj2).e - ((iwd) obj).e);
            case 22:
                return Long.compare(((TLRPC.PollAnswer) obj).shuffle_hash ^ Long.MIN_VALUE, ((TLRPC.PollAnswer) obj2).shuffle_hash ^ Long.MIN_VALUE);
            case 23:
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
                        int i9 = message != null ? message.date : 0;
                        TLRPC.Message message2 = tL_forumTopic.topMessage;
                        return i9 - (message2 != null ? message2.date : 0);
                    }
                    if (z2) {
                        return -1;
                    }
                } else if (z) {
                    return -1;
                }
                return 1;
            case 24:
                long j5 = mfe.h(((Integer) obj).intValue()).c0;
                long j6 = mfe.h(((Integer) obj2).intValue()).c0;
                if (j5 > j6) {
                    return 1;
                }
                return j5 < j6 ? -1 : 0;
            case 25:
                Pair pair5 = (Pair) obj;
                Pair pair6 = (Pair) obj2;
                if (((Float) pair5.first).floatValue() > ((Float) pair6.first).floatValue()) {
                    return 1;
                }
                return ((Float) pair6.first).floatValue() > ((Float) pair5.first).floatValue() ? -1 : 0;
            case 26:
                long j7 = mfe.h(((Integer) obj).intValue()).c0;
                long j8 = mfe.h(((Integer) obj2).intValue()).c0;
                if (j7 > j8) {
                    return 1;
                }
                return j7 < j8 ? -1 : 0;
            case 27:
                return Integer.compare(((v6f) obj).a.b, ((v6f) obj2).a.b);
            case 28:
                return Long.compare(((u6f) obj).b, ((u6f) obj2).b);
            default:
                return Long.compare(((r7f) obj2).A, ((r7f) obj).A);
        }
    }
}
