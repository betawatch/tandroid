// default package

import android.graphics.Typeface;
import android.util.Pair;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Comparator;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class ed6 implements Comparator {
    public final /* synthetic */ byte a;

    public /* synthetic */ ed6(byte b) {
        this.a = b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0039, code lost:
    
        if (r7 < r0) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0044, code lost:
    
        if (r7 > r0) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x004d, code lost:
    
        if (r7 < r8) goto L40;
     */
    @Override // java.util.Comparator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int compare(Object obj, Object obj2) {
        int compare;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        switch (this.a) {
            case 0:
                return ((Integer) ((Pair) obj).first).intValue() - ((Integer) ((Pair) obj2).first).intValue();
            case 1:
                long j = ygc.h(((Integer) obj).intValue()).Z;
                long j2 = ygc.h(((Integer) obj2).intValue()).Z;
                if (j > j2) {
                    return 1;
                }
                return j >= j2 ? 0 : -1;
            case 2:
                dm5 dm5Var = (dm5) obj;
                dm5 dm5Var2 = (dm5) obj2;
                int compare2 = Integer.compare(dm5Var.b, dm5Var2.b);
                return compare2 == 0 ? Integer.compare(dm5Var2.d, dm5Var.d) : compare2;
            case 3:
                u87 u87Var = (u87) obj;
                u87 u87Var2 = (u87) obj2;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                int f1 = u87Var.f1();
                int f12 = u87Var2.f1();
                long j3 = u87Var.k.grouped_id;
                long j4 = u87Var2.k.grouped_id;
                if (f1 >= 0 || f12 >= 0) {
                    if (j3 == 0 || j3 != j4) {
                        return Integer.compare(f1, f12);
                    }
                    compare = Integer.compare(f12, f1);
                } else {
                    if (j3 == 0 || j3 != j4) {
                        return Integer.compare(f12, f1);
                    }
                    compare = Integer.compare(f1, f12);
                }
                return -compare;
            case 4:
                double d = ((TLRPC.TL_topPeer) obj).rating;
                double d2 = ((TLRPC.TL_topPeer) obj2).rating;
                if (d <= d2) {
                    return d < d2 ? 1 : 0;
                }
                return -1;
            case 5:
                double d3 = ((TLRPC.TL_topPeer) obj).rating;
                double d4 = ((TLRPC.TL_topPeer) obj2).rating;
                if (d3 <= d4) {
                    return d3 < d4 ? 1 : 0;
                }
                return -1;
            case 6:
                double d5 = ((TLRPC.TL_topPeer) obj).rating;
                double d6 = ((TLRPC.TL_topPeer) obj2).rating;
                if (d5 <= d6) {
                    return d5 < d6 ? 1 : 0;
                }
                return -1;
            case 7:
                int i7 = ((TLRPC.MessageEntity) obj).offset;
                int i8 = ((TLRPC.MessageEntity) obj2).offset;
                if (i7 > i8) {
                    return 1;
                }
                return i7 >= i8 ? 0 : -1;
            case 8:
                return Integer.compare(((TLRPC.MessageEntity) obj).offset, ((TLRPC.MessageEntity) obj2).offset);
            case 9:
                int i9 = ((TLRPC.MessageEntity) obj).offset;
                int i10 = ((TLRPC.MessageEntity) obj2).offset;
                if (i9 > i10) {
                    return 1;
                }
                return i9 >= i10 ? 0 : -1;
            case 10:
                return Double.compare(((TLRPC.TL_topPeer) obj2).rating, ((TLRPC.TL_topPeer) obj).rating);
            case 11:
                int i11 = ((TLRPC.MessageEntity) obj).offset;
                int i12 = ((TLRPC.MessageEntity) obj2).offset;
                if (i11 > i12) {
                    return 1;
                }
                return i11 >= i12 ? 0 : -1;
            case 12:
                return ((String) obj2).length() - ((String) obj).length();
            case 13:
                return ((m87) obj).a - ((m87) obj2).a;
            case 14:
                return pl.A(((TLRPC.Updates) obj).pts, ((TLRPC.Updates) obj2).pts);
            case 15:
                return ((u87) obj2).f1() - ((u87) obj).f1();
            case 16:
                u87 u87Var3 = (u87) obj;
                u87 u87Var4 = (u87) obj2;
                if (u87Var3.k.date != u87Var4.k.date || u87Var3.f1() < 0 || u87Var4.f1() < 0) {
                    i = u87Var4.k.date;
                    i2 = u87Var3.k.date;
                } else {
                    i = u87Var4.f1();
                    i2 = u87Var3.f1();
                }
                return i - i2;
            case 17:
                return ((u87) obj2).f1() - ((u87) obj).f1();
            case 18:
                TLRPC.Update update = (TLRPC.Update) obj;
                TLRPC.Update update2 = (TLRPC.Update) obj2;
                int V1 = ah7.V1(update);
                int V12 = ah7.V1(update2);
                if (V1 != V12) {
                    return pl.A(V1, V12);
                }
                if (V1 == 0) {
                    return pl.A(ah7.T1(update), ah7.T1(update2));
                }
                if (V1 == 1) {
                    return pl.A(update instanceof TL_update.TL_updateNewEncryptedMessage ? ((TL_update.TL_updateNewEncryptedMessage) update).qts : 0, update2 instanceof TL_update.TL_updateNewEncryptedMessage ? ((TL_update.TL_updateNewEncryptedMessage) update2).qts : 0);
                }
                if (V1 == 2) {
                    long S1 = ah7.S1(update);
                    long S12 = ah7.S1(update2);
                    if (S1 == S12) {
                        return pl.A(ah7.T1(update), ah7.T1(update2));
                    }
                    Typeface typeface = pl.a;
                    if (S1 != S12) {
                        return S1 > S12 ? 1 : -1;
                    }
                }
                return 0;
            case 19:
                TLRPC.TL_savedReactionTag tL_savedReactionTag = (TLRPC.TL_savedReactionTag) obj;
                TLRPC.TL_savedReactionTag tL_savedReactionTag2 = (TLRPC.TL_savedReactionTag) obj2;
                int i13 = tL_savedReactionTag.count;
                int i14 = tL_savedReactionTag2.count;
                return i13 == i14 ? Long.compare(ah7.P1(tL_savedReactionTag2.reaction) ^ Long.MIN_VALUE, ah7.P1(tL_savedReactionTag.reaction) ^ Long.MIN_VALUE) : i14 - i13;
            case 20:
                TLRPC.TL_savedReactionTag tL_savedReactionTag3 = (TLRPC.TL_savedReactionTag) obj;
                TLRPC.TL_savedReactionTag tL_savedReactionTag4 = (TLRPC.TL_savedReactionTag) obj2;
                int i15 = tL_savedReactionTag3.count;
                int i16 = tL_savedReactionTag4.count;
                return i15 == i16 ? Long.compare(ah7.P1(tL_savedReactionTag4.reaction) ^ Long.MIN_VALUE, ah7.P1(tL_savedReactionTag3.reaction) ^ Long.MIN_VALUE) : i16 - i15;
            case 21:
                int i17 = ((gg7) obj).f;
                int i18 = ((gg7) obj2).f;
                if (i17 > i18) {
                    return 1;
                }
                return i17 >= i18 ? 0 : -1;
            case 22:
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.Updates updates2 = (TLRPC.Updates) obj2;
                return pl.A(updates instanceof TLRPC.TL_updatesCombined ? updates.seq_start : updates.seq, updates2 instanceof TLRPC.TL_updatesCombined ? updates2.seq_start : updates2.seq);
            case 23:
                return pl.A(((TLRPC.Updates) obj).pts, ((TLRPC.Updates) obj2).pts);
            case 24:
                return pl.A(((TLRPC.Updates) obj).pts, ((TLRPC.Updates) obj2).pts);
            case 25:
                int i19 = ((gg7) obj).f;
                int i20 = ((gg7) obj2).f;
                if (i19 > i20) {
                    return 1;
                }
                return i19 >= i20 ? 0 : -1;
            case 26:
                int i21 = ((gg7) obj).f;
                int i22 = ((gg7) obj2).f;
                if (i21 > i22) {
                    return 1;
                }
                return i21 >= i22 ? 0 : -1;
            case 27:
                int i23 = ((nn3) obj).b;
                int i24 = ((nn3) obj2).b;
                if (i23 < i24) {
                    return 1;
                }
                return i23 <= i24 ? 0 : -1;
            case 28:
                TLRPC.Message message = (TLRPC.Message) obj;
                TLRPC.Message message2 = (TLRPC.Message) obj2;
                if (u87.g3(message.id) || u87.g3(message2.id)) {
                    int i25 = message.date;
                    int i26 = message2.date;
                    if (i25 > i26) {
                        return -1;
                    }
                    if (i25 >= i26) {
                        if (u87.g3(message.id) && !u87.g3(message2.id)) {
                            return -1;
                        }
                        if ((u87.g3(message.id) || !u87.g3(message2.id)) && (i3 = message.id) <= (i4 = message2.id)) {
                            if (i3 < i4) {
                                return -1;
                            }
                            return 0;
                        }
                    }
                    return 1;
                }
                int i27 = message.id;
                if (i27 <= 0 || (i6 = message2.id) <= 0) {
                    if (i27 >= 0 || (i5 = message2.id) >= 0) {
                        int i28 = message.date;
                        int i29 = message2.date;
                        if (i28 > i29) {
                            return -1;
                        }
                    } else if (i27 < i5) {
                        return -1;
                    }
                } else if (i27 > i6) {
                    return -1;
                }
                break;
            default:
                return Integer.compare(((u87) obj).f1(), ((u87) obj2).f1());
        }
    }

    public /* synthetic */ ed6(ah7 ah7Var, byte b) {
        this.a = b;
    }
}
