// default package

import android.graphics.Typeface;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Comparator;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class jm6 implements Comparator {
    public final /* synthetic */ byte a;

    public /* synthetic */ jm6(byte b) {
        this.a = b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0028, code lost:
    
        if (r7 < r0) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0033, code lost:
    
        if (r7 > r0) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x003c, code lost:
    
        if (r7 < r8) goto L38;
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
                break;
            case 1:
                break;
            case 2:
                long j = hwc.h(((Integer) obj).intValue()).c0;
                long j2 = hwc.h(((Integer) obj2).intValue()).c0;
                if (j <= j2) {
                    if (j >= j2) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 3:
                su5 su5Var = (su5) obj;
                su5 su5Var2 = (su5) obj2;
                int compare2 = Integer.compare(su5Var.b, su5Var2.b);
                if (compare2 == 0) {
                    break;
                }
                break;
            case 4:
                fi7 fi7Var = (fi7) obj;
                fi7 fi7Var2 = (fi7) obj2;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                int i1 = fi7Var.i1();
                int i12 = fi7Var2.i1();
                long j3 = fi7Var.k.grouped_id;
                long j4 = fi7Var2.k.grouped_id;
                if (i1 >= 0 || i12 >= 0) {
                    if (j3 == 0 || j3 != j4) {
                        break;
                    } else {
                        compare = Integer.compare(i12, i1);
                    }
                } else if (j3 == 0 || j3 != j4) {
                    break;
                } else {
                    compare = Integer.compare(i1, i12);
                }
                break;
            case 5:
                double d = ((TLRPC.TL_topPeer) obj).rating;
                double d2 = ((TLRPC.TL_topPeer) obj2).rating;
                if (d <= d2) {
                    if (d >= d2) {
                        break;
                    } else {
                        break;
                    }
                }
                break;
            case 6:
                double d3 = ((TLRPC.TL_topPeer) obj).rating;
                double d4 = ((TLRPC.TL_topPeer) obj2).rating;
                if (d3 <= d4) {
                    if (d3 >= d4) {
                        break;
                    } else {
                        break;
                    }
                }
                break;
            case 7:
                double d5 = ((TLRPC.TL_topPeer) obj).rating;
                double d6 = ((TLRPC.TL_topPeer) obj2).rating;
                if (d5 <= d6) {
                    if (d5 >= d6) {
                        break;
                    } else {
                        break;
                    }
                }
                break;
            case 8:
                int i7 = ((TLRPC.MessageEntity) obj).offset;
                int i8 = ((TLRPC.MessageEntity) obj2).offset;
                if (i7 <= i8) {
                    if (i7 >= i8) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 9:
                break;
            case 10:
                int i9 = ((TLRPC.MessageEntity) obj).offset;
                int i10 = ((TLRPC.MessageEntity) obj2).offset;
                if (i9 <= i10) {
                    if (i9 >= i10) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 11:
                break;
            case 12:
                int i11 = ((TLRPC.MessageEntity) obj).offset;
                int i13 = ((TLRPC.MessageEntity) obj2).offset;
                if (i11 <= i13) {
                    if (i11 >= i13) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 13:
                break;
            case 14:
                break;
            case 15:
                break;
            case 16:
                break;
            case 17:
                fi7 fi7Var3 = (fi7) obj;
                fi7 fi7Var4 = (fi7) obj2;
                if (fi7Var3.k.date != fi7Var4.k.date || fi7Var3.i1() < 0 || fi7Var4.i1() < 0) {
                    i = fi7Var4.k.date;
                    i2 = fi7Var3.k.date;
                } else {
                    i = fi7Var4.i1();
                    i2 = fi7Var3.i1();
                }
                break;
            case 18:
                break;
            case 19:
                TLRPC.Update update = (TLRPC.Update) obj;
                TLRPC.Update update2 = (TLRPC.Update) obj2;
                int Y1 = pq7.Y1(update);
                int Y12 = pq7.Y1(update2);
                if (Y1 == Y12) {
                    if (Y1 != 0) {
                        if (Y1 != 1) {
                            if (Y1 == 2) {
                                long V1 = pq7.V1(update);
                                long V12 = pq7.V1(update2);
                                if (V1 != V12) {
                                    Typeface typeface = cn.a;
                                    if (V1 != V12) {
                                        if (V1 > V12) {
                                            break;
                                        }
                                    }
                                } else {
                                    break;
                                }
                            }
                            break;
                        } else {
                            break;
                        }
                    } else {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 20:
                TLRPC.TL_savedReactionTag tL_savedReactionTag = (TLRPC.TL_savedReactionTag) obj;
                TLRPC.TL_savedReactionTag tL_savedReactionTag2 = (TLRPC.TL_savedReactionTag) obj2;
                int i14 = tL_savedReactionTag.count;
                int i15 = tL_savedReactionTag2.count;
                if (i14 != i15) {
                    break;
                } else {
                    break;
                }
            case 21:
                TLRPC.TL_savedReactionTag tL_savedReactionTag3 = (TLRPC.TL_savedReactionTag) obj;
                TLRPC.TL_savedReactionTag tL_savedReactionTag4 = (TLRPC.TL_savedReactionTag) obj2;
                int i16 = tL_savedReactionTag3.count;
                int i17 = tL_savedReactionTag4.count;
                if (i16 != i17) {
                    break;
                } else {
                    break;
                }
            case 22:
                int i18 = ((vp7) obj).f;
                int i19 = ((vp7) obj2).f;
                if (i18 <= i19) {
                    if (i18 >= i19) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 23:
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.Updates updates2 = (TLRPC.Updates) obj2;
                break;
            case 24:
                break;
            case 25:
                break;
            case 26:
                int i20 = ((vp7) obj).f;
                int i21 = ((vp7) obj2).f;
                if (i20 <= i21) {
                    if (i20 >= i21) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 27:
                int i22 = ((vp7) obj).f;
                int i23 = ((vp7) obj2).f;
                if (i22 <= i23) {
                    if (i22 >= i23) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 28:
                int i24 = ((as3) obj).b;
                int i25 = ((as3) obj2).b;
                if (i24 >= i25) {
                    if (i24 <= i25) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            default:
                TLRPC.Message message = (TLRPC.Message) obj;
                TLRPC.Message message2 = (TLRPC.Message) obj2;
                if (fi7.r3(message.id) || fi7.r3(message2.id)) {
                    int i26 = message.date;
                    int i27 = message2.date;
                    if (i26 <= i27) {
                        if (i26 >= i27) {
                            if (!fi7.r3(message.id) || fi7.r3(message2.id)) {
                                if ((fi7.r3(message.id) || !fi7.r3(message2.id)) && (i3 = message.id) <= (i4 = message2.id)) {
                                    if (i3 < i4) {
                                    }
                                    break;
                                }
                            }
                        }
                        break;
                    }
                } else {
                    int i28 = message.id;
                    if (i28 <= 0 || (i6 = message2.id) <= 0) {
                        if (i28 >= 0 || (i5 = message2.id) >= 0) {
                            int i29 = message.date;
                            int i30 = message2.date;
                            if (i29 <= i30) {
                            }
                        } else if (i28 >= i5) {
                        }
                    } else if (i28 <= i6) {
                    }
                }
                break;
        }
        return 0;
    }

    public /* synthetic */ jm6(f38 f38Var, byte b) {
        this.a = b;
    }
}
