// default package

import android.graphics.Typeface;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Comparator;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class al6 implements Comparator {
    public final /* synthetic */ byte a;

    public /* synthetic */ al6(byte b) {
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
                long j = ztc.h(((Integer) obj).intValue()).c0;
                long j2 = ztc.h(((Integer) obj2).intValue()).c0;
                if (j <= j2) {
                    if (j >= j2) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 3:
                lt5 lt5Var = (lt5) obj;
                lt5 lt5Var2 = (lt5) obj2;
                int compare2 = Integer.compare(lt5Var.b, lt5Var2.b);
                if (compare2 == 0) {
                    break;
                }
                break;
            case 4:
                ug7 ug7Var = (ug7) obj;
                ug7 ug7Var2 = (ug7) obj2;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                int f1 = ug7Var.f1();
                int f12 = ug7Var2.f1();
                long j3 = ug7Var.k.grouped_id;
                long j4 = ug7Var2.k.grouped_id;
                if (f1 >= 0 || f12 >= 0) {
                    if (j3 == 0 || j3 != j4) {
                        break;
                    } else {
                        compare = Integer.compare(f12, f1);
                    }
                } else if (j3 == 0 || j3 != j4) {
                    break;
                } else {
                    compare = Integer.compare(f1, f12);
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
                int i12 = ((TLRPC.MessageEntity) obj2).offset;
                if (i11 <= i12) {
                    if (i11 >= i12) {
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
                ug7 ug7Var3 = (ug7) obj;
                ug7 ug7Var4 = (ug7) obj2;
                if (ug7Var3.k.date != ug7Var4.k.date || ug7Var3.f1() < 0 || ug7Var4.f1() < 0) {
                    i = ug7Var4.k.date;
                    i2 = ug7Var3.k.date;
                } else {
                    i = ug7Var4.f1();
                    i2 = ug7Var3.f1();
                }
                break;
            case 18:
                break;
            case 19:
                TLRPC.Update update = (TLRPC.Update) obj;
                TLRPC.Update update2 = (TLRPC.Update) obj2;
                int V1 = ep7.V1(update);
                int V12 = ep7.V1(update2);
                if (V1 == V12) {
                    if (V1 != 0) {
                        if (V1 != 1) {
                            if (V1 == 2) {
                                long S1 = ep7.S1(update);
                                long S12 = ep7.S1(update2);
                                if (S1 != S12) {
                                    Typeface typeface = cm.a;
                                    if (S1 != S12) {
                                        if (S1 > S12) {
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
                int i13 = tL_savedReactionTag.count;
                int i14 = tL_savedReactionTag2.count;
                if (i13 != i14) {
                    break;
                } else {
                    break;
                }
            case 21:
                TLRPC.TL_savedReactionTag tL_savedReactionTag3 = (TLRPC.TL_savedReactionTag) obj;
                TLRPC.TL_savedReactionTag tL_savedReactionTag4 = (TLRPC.TL_savedReactionTag) obj2;
                int i15 = tL_savedReactionTag3.count;
                int i16 = tL_savedReactionTag4.count;
                if (i15 != i16) {
                    break;
                } else {
                    break;
                }
            case 22:
                int i17 = ((ko7) obj).f;
                int i18 = ((ko7) obj2).f;
                if (i17 <= i18) {
                    if (i17 >= i18) {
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
                int i19 = ((ko7) obj).f;
                int i20 = ((ko7) obj2).f;
                if (i19 <= i20) {
                    if (i19 >= i20) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 27:
                int i21 = ((ko7) obj).f;
                int i22 = ((ko7) obj2).f;
                if (i21 <= i22) {
                    if (i21 >= i22) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 28:
                int i23 = ((wq3) obj).b;
                int i24 = ((wq3) obj2).b;
                if (i23 >= i24) {
                    if (i23 <= i24) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            default:
                TLRPC.Message message = (TLRPC.Message) obj;
                TLRPC.Message message2 = (TLRPC.Message) obj2;
                if (ug7.k3(message.id) || ug7.k3(message2.id)) {
                    int i25 = message.date;
                    int i26 = message2.date;
                    if (i25 <= i26) {
                        if (i25 >= i26) {
                            if (!ug7.k3(message.id) || ug7.k3(message2.id)) {
                                if ((ug7.k3(message.id) || !ug7.k3(message2.id)) && (i3 = message.id) <= (i4 = message2.id)) {
                                    if (i3 < i4) {
                                    }
                                    break;
                                }
                            }
                        }
                        break;
                    }
                } else {
                    int i27 = message.id;
                    if (i27 <= 0 || (i6 = message2.id) <= 0) {
                        if (i27 >= 0 || (i5 = message2.id) >= 0) {
                            int i28 = message.date;
                            int i29 = message2.date;
                            if (i28 <= i29) {
                            }
                        } else if (i27 >= i5) {
                        }
                    } else if (i27 <= i6) {
                    }
                }
                break;
        }
        return 0;
    }

    public /* synthetic */ al6(r18 r18Var, byte b) {
        this.a = b;
    }
}
