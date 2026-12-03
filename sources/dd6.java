// default package

import android.graphics.Typeface;
import android.util.Pair;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Comparator;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class dd6 implements Comparator {
    public final /* synthetic */ byte a;

    public /* synthetic */ dd6(byte b) {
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
                cm5 cm5Var = (cm5) obj;
                cm5 cm5Var2 = (cm5) obj2;
                int compare2 = Integer.compare(cm5Var.b, cm5Var2.b);
                return compare2 == 0 ? Integer.compare(cm5Var2.d, cm5Var.d) : compare2;
            case 3:
                t87 t87Var = (t87) obj;
                t87 t87Var2 = (t87) obj2;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                int e1 = t87Var.e1();
                int e12 = t87Var2.e1();
                long j3 = t87Var.k.grouped_id;
                long j4 = t87Var2.k.grouped_id;
                if (e1 >= 0 || e12 >= 0) {
                    if (j3 == 0 || j3 != j4) {
                        return Integer.compare(e1, e12);
                    }
                    compare = Integer.compare(e12, e1);
                } else {
                    if (j3 == 0 || j3 != j4) {
                        return Integer.compare(e12, e1);
                    }
                    compare = Integer.compare(e1, e12);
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
                return ((l87) obj).a - ((l87) obj2).a;
            case 14:
                return ol.A(((TLRPC.Updates) obj).pts, ((TLRPC.Updates) obj2).pts);
            case 15:
                return ((t87) obj2).e1() - ((t87) obj).e1();
            case 16:
                t87 t87Var3 = (t87) obj;
                t87 t87Var4 = (t87) obj2;
                if (t87Var3.k.date != t87Var4.k.date || t87Var3.e1() < 0 || t87Var4.e1() < 0) {
                    i = t87Var4.k.date;
                    i2 = t87Var3.k.date;
                } else {
                    i = t87Var4.e1();
                    i2 = t87Var3.e1();
                }
                return i - i2;
            case 17:
                return ((t87) obj2).e1() - ((t87) obj).e1();
            case 18:
                TLRPC.Update update = (TLRPC.Update) obj;
                TLRPC.Update update2 = (TLRPC.Update) obj2;
                int V1 = zg7.V1(update);
                int V12 = zg7.V1(update2);
                if (V1 != V12) {
                    return ol.A(V1, V12);
                }
                if (V1 == 0) {
                    return ol.A(zg7.T1(update), zg7.T1(update2));
                }
                if (V1 == 1) {
                    return ol.A(update instanceof TL_update.TL_updateNewEncryptedMessage ? ((TL_update.TL_updateNewEncryptedMessage) update).qts : 0, update2 instanceof TL_update.TL_updateNewEncryptedMessage ? ((TL_update.TL_updateNewEncryptedMessage) update2).qts : 0);
                }
                if (V1 == 2) {
                    long S1 = zg7.S1(update);
                    long S12 = zg7.S1(update2);
                    if (S1 == S12) {
                        return ol.A(zg7.T1(update), zg7.T1(update2));
                    }
                    Typeface typeface = ol.a;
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
                return i13 == i14 ? Long.compare(zg7.P1(tL_savedReactionTag2.reaction) ^ Long.MIN_VALUE, zg7.P1(tL_savedReactionTag.reaction) ^ Long.MIN_VALUE) : i14 - i13;
            case 20:
                TLRPC.TL_savedReactionTag tL_savedReactionTag3 = (TLRPC.TL_savedReactionTag) obj;
                TLRPC.TL_savedReactionTag tL_savedReactionTag4 = (TLRPC.TL_savedReactionTag) obj2;
                int i15 = tL_savedReactionTag3.count;
                int i16 = tL_savedReactionTag4.count;
                return i15 == i16 ? Long.compare(zg7.P1(tL_savedReactionTag4.reaction) ^ Long.MIN_VALUE, zg7.P1(tL_savedReactionTag3.reaction) ^ Long.MIN_VALUE) : i16 - i15;
            case 21:
                int i17 = ((fg7) obj).f;
                int i18 = ((fg7) obj2).f;
                if (i17 > i18) {
                    return 1;
                }
                return i17 >= i18 ? 0 : -1;
            case 22:
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.Updates updates2 = (TLRPC.Updates) obj2;
                return ol.A(updates instanceof TLRPC.TL_updatesCombined ? updates.seq_start : updates.seq, updates2 instanceof TLRPC.TL_updatesCombined ? updates2.seq_start : updates2.seq);
            case 23:
                return ol.A(((TLRPC.Updates) obj).pts, ((TLRPC.Updates) obj2).pts);
            case 24:
                return ol.A(((TLRPC.Updates) obj).pts, ((TLRPC.Updates) obj2).pts);
            case 25:
                int i19 = ((fg7) obj).f;
                int i20 = ((fg7) obj2).f;
                if (i19 > i20) {
                    return 1;
                }
                return i19 >= i20 ? 0 : -1;
            case 26:
                int i21 = ((fg7) obj).f;
                int i22 = ((fg7) obj2).f;
                if (i21 > i22) {
                    return 1;
                }
                return i21 >= i22 ? 0 : -1;
            case 27:
                int i23 = ((mn3) obj).b;
                int i24 = ((mn3) obj2).b;
                if (i23 < i24) {
                    return 1;
                }
                return i23 <= i24 ? 0 : -1;
            case 28:
                TLRPC.Message message = (TLRPC.Message) obj;
                TLRPC.Message message2 = (TLRPC.Message) obj2;
                if (t87.f3(message.id) || t87.f3(message2.id)) {
                    int i25 = message.date;
                    int i26 = message2.date;
                    if (i25 > i26) {
                        return -1;
                    }
                    if (i25 >= i26) {
                        if (t87.f3(message.id) && !t87.f3(message2.id)) {
                            return -1;
                        }
                        if ((t87.f3(message.id) || !t87.f3(message2.id)) && (i3 = message.id) <= (i4 = message2.id)) {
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
                return Integer.compare(((t87) obj).e1(), ((t87) obj2).e1());
        }
    }

    public /* synthetic */ dd6(zg7 zg7Var, byte b) {
        this.a = b;
    }
}
