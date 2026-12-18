// default package

import android.util.Pair;
import java.util.Comparator;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class lfa implements Comparator {
    public final /* synthetic */ byte a;

    public /* synthetic */ lfa(byte b) {
        this.a = b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x0192, code lost:
    
        if (r9 > r3) goto L90;
     */
    /* JADX WARN: Type inference failed for: r3v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v44, types: [boolean] */
    @Override // java.util.Comparator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Pair pair = (Pair) obj;
                Pair pair2 = (Pair) obj2;
                if (((Float) pair.first).floatValue() > ((Float) pair2.first).floatValue()) {
                    return 1;
                }
                return ((Float) pair2.first).floatValue() > ((Float) pair.first).floatValue() ? -1 : 0;
            case 1:
                return ((ba0) ((y23) obj)).a.compareTo(((ba0) ((y23) obj2)).a);
            case 2:
                long j = ztc.h(((Integer) obj).intValue()).c0;
                long j2 = ztc.h(((Integer) obj2).intValue()).c0;
                if (j > j2) {
                    return 1;
                }
                return j < j2 ? -1 : 0;
            case 3:
                int i = ((iva) obj).c;
                int i2 = ((iva) obj2).c;
                if (i < i2) {
                    return 1;
                }
                return i > i2 ? -1 : 0;
            case 4:
                gwa gwaVar = (gwa) obj;
                gwa gwaVar2 = (gwa) obj2;
                gwa gwaVar3 = hwa.x1;
                long j3 = gwaVar3 == gwaVar ? -200000L : 0L;
                if (!gwaVar.d) {
                    j3 += 100000;
                }
                long j4 = gwaVar3 == gwaVar2 ? -200000L : 0L;
                if (!gwaVar2.d) {
                    j4 += 100000;
                }
                return Long.compare(gwaVar.b + j3, gwaVar2.b + j4);
            case 5:
                return ((mza) obj2).c - ((mza) obj).c;
            case 6:
                return ((u4b) obj).a - ((u4b) obj2).a;
            case 7:
                return Float.compare(((u4b) obj).c, ((u4b) obj2).c);
            case 8:
                a5b a5bVar = (a5b) obj;
                a5b a5bVar2 = (a5b) obj2;
                return ft2.a.b(a5bVar.a, a5bVar2.a).b(a5bVar.b, a5bVar2.b).a(a5bVar.c, a5bVar2.c).f();
            case 9:
                return ((TL_stars.SavedStarGift) obj2).date - ((TL_stars.SavedStarGift) obj).date;
            case 10:
                return ((TL_stars.SavedStarGift) obj2).date - ((TL_stars.SavedStarGift) obj).date;
            case 11:
                return (int) (((rhb) obj2).d - ((rhb) obj).d);
            case 12:
                return (int) (((Long) obj2).longValue() - ((Long) obj).longValue());
            case 13:
                h6c h6cVar = (h6c) obj;
                h6c h6cVar2 = (h6c) obj2;
                if (!j6c.j1(h6cVar)) {
                    if (!j6c.j1(h6cVar2)) {
                        ?? r9 = h6cVar.z;
                        ?? r3 = h6cVar2.z;
                        if (r9 == r3) {
                            int i3 = h6cVar.a;
                            int i4 = h6cVar2.a;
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
            case 14:
                i6c i6cVar = (i6c) obj;
                i6c i6cVar2 = (i6c) obj2;
                if (i6cVar.b == null && i6cVar.d == null) {
                    return -1;
                }
                if (i6cVar2.b == null && i6cVar2.d == null) {
                    return 1;
                }
                return i6cVar.a.compareTo(i6cVar2.a);
            case 15:
                return Integer.compare(((i6c) obj).Z, ((i6c) obj2).Z);
            case 16:
                return String.valueOf(gnf.c(((Integer) obj).intValue())).compareTo(String.valueOf(gnf.c(((Integer) obj2).intValue())));
            case 17:
                dac dacVar = (dac) obj;
                dac dacVar2 = (dac) obj2;
                int i5 = dacVar.a;
                int i6 = dacVar2.a;
                return i5 != i6 ? Integer.compare(i5, i6) : Float.compare(dacVar.b, dacVar2.b);
            case 18:
                return Integer.compare(((dac) obj2).a, ((dac) obj).a);
            case 19:
                return (int) (((abc) obj2).e - ((abc) obj).e);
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
                long j5 = ztc.h(((Integer) obj).intValue()).c0;
                long j6 = ztc.h(((Integer) obj2).intValue()).c0;
                if (j5 > j6) {
                    return 1;
                }
                return j5 < j6 ? -1 : 0;
            case 23:
                Pair pair3 = (Pair) obj;
                Pair pair4 = (Pair) obj2;
                if (((Float) pair3.first).floatValue() > ((Float) pair4.first).floatValue()) {
                    return 1;
                }
                return ((Float) pair4.first).floatValue() > ((Float) pair3.first).floatValue() ? -1 : 0;
            case 24:
                long j7 = ztc.h(((Integer) obj).intValue()).c0;
                long j8 = ztc.h(((Integer) obj2).intValue()).c0;
                if (j7 > j8) {
                    return 1;
                }
                return j7 < j8 ? -1 : 0;
            case 25:
                return Integer.compare(((ald) obj).a.b, ((ald) obj2).a.b);
            case 26:
                return Long.compare(((zkd) obj).b, ((zkd) obj2).b);
            default:
                return Long.compare(((xld) obj2).A, ((xld) obj).A);
        }
    }
}
