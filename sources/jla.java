// default package

import android.util.Pair;
import java.util.Comparator;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class jla implements Comparator {
    public final /* synthetic */ byte a;

    public /* synthetic */ jla(byte b) {
        this.a = b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x0192, code lost:
    
        if (r9 > r3) goto L90;
     */
    /* JADX WARN: Type inference failed for: r3v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v31, types: [boolean] */
    @Override // java.util.Comparator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                return ((q90) ((r13) obj)).a.compareTo(((q90) ((r13) obj2)).a);
            case 1:
                long j = znc.h(((Integer) obj).intValue()).Z;
                long j2 = znc.h(((Integer) obj2).intValue()).Z;
                if (j > j2) {
                    return 1;
                }
                return j < j2 ? -1 : 0;
            case 2:
                int i = ((ipa) obj).c;
                int i2 = ((ipa) obj2).c;
                if (i < i2) {
                    return 1;
                }
                return i > i2 ? -1 : 0;
            case 3:
                gqa gqaVar = (gqa) obj;
                gqa gqaVar2 = (gqa) obj2;
                gqa gqaVar3 = hqa.y1;
                long j3 = gqaVar3 == gqaVar ? -200000L : 0L;
                if (!gqaVar.d) {
                    j3 += 100000;
                }
                long j4 = gqaVar3 == gqaVar2 ? -200000L : 0L;
                if (!gqaVar2.d) {
                    j4 += 100000;
                }
                return Long.compare(gqaVar.b + j3, gqaVar2.b + j4);
            case 4:
                return ((kta) obj2).c - ((kta) obj).c;
            case 5:
                return ((xya) obj).a - ((xya) obj2).a;
            case 6:
                return Float.compare(((xya) obj).c, ((xya) obj2).c);
            case 7:
                return ((TL_stars.SavedStarGift) obj2).date - ((TL_stars.SavedStarGift) obj).date;
            case 8:
                return ((TL_stars.SavedStarGift) obj2).date - ((TL_stars.SavedStarGift) obj).date;
            case 9:
                return (int) (((rbb) obj2).d - ((rbb) obj).d);
            case 10:
                return (int) (((Long) obj2).longValue() - ((Long) obj).longValue());
            case 11:
                n0c n0cVar = (n0c) obj;
                n0c n0cVar2 = (n0c) obj2;
                if (!p0c.j1(n0cVar)) {
                    if (!p0c.j1(n0cVar2)) {
                        ?? r9 = n0cVar.z;
                        ?? r3 = n0cVar2.z;
                        if (r9 == r3) {
                            int i3 = n0cVar.a;
                            int i4 = n0cVar2.a;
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
            case 12:
                o0c o0cVar = (o0c) obj;
                o0c o0cVar2 = (o0c) obj2;
                if (o0cVar.b == null && o0cVar.d == null) {
                    return -1;
                }
                if (o0cVar2.b == null && o0cVar2.d == null) {
                    return 1;
                }
                return o0cVar.a.compareTo(o0cVar2.a);
            case 13:
                return Integer.compare(((o0c) obj).W, ((o0c) obj2).W);
            case 14:
                return String.valueOf(xef.c(((Integer) obj).intValue())).compareTo(String.valueOf(xef.c(((Integer) obj2).intValue())));
            case 15:
                i4c i4cVar = (i4c) obj;
                i4c i4cVar2 = (i4c) obj2;
                int i5 = i4cVar.a;
                int i6 = i4cVar2.a;
                return i5 != i6 ? Integer.compare(i5, i6) : Float.compare(i4cVar.b, i4cVar2.b);
            case 16:
                return Integer.compare(((i4c) obj2).a, ((i4c) obj).a);
            case 17:
                return (int) (((g5c) obj2).e - ((g5c) obj).e);
            case 18:
                return Long.compare(((TLRPC.PollAnswer) obj).shuffle_hash ^ Long.MIN_VALUE, ((TLRPC.PollAnswer) obj2).shuffle_hash ^ Long.MIN_VALUE);
            case 19:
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
            case 20:
                long j5 = znc.h(((Integer) obj).intValue()).Z;
                long j6 = znc.h(((Integer) obj2).intValue()).Z;
                if (j5 > j6) {
                    return 1;
                }
                return j5 < j6 ? -1 : 0;
            case 21:
                Pair pair = (Pair) obj;
                Pair pair2 = (Pair) obj2;
                if (((Float) pair.first).floatValue() > ((Float) pair2.first).floatValue()) {
                    return 1;
                }
                return ((Float) pair2.first).floatValue() > ((Float) pair.first).floatValue() ? -1 : 0;
            case 22:
                long j7 = znc.h(((Integer) obj).intValue()).Z;
                long j8 = znc.h(((Integer) obj2).intValue()).Z;
                if (j7 > j8) {
                    return 1;
                }
                return j7 < j8 ? -1 : 0;
            case 23:
                return Integer.compare(((zdd) obj).a.b, ((zdd) obj2).a.b);
            case 24:
                return Long.compare(((ydd) obj).b, ((ydd) obj2).b);
            default:
                return Long.compare(((wed) obj2).A, ((wed) obj).A);
        }
    }
}
