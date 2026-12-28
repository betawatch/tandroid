// default package

import android.graphics.Typeface;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Comparator;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class uf6 implements Comparator {
    public final /* synthetic */ byte a;

    public /* synthetic */ uf6(byte b) {
        this.a = b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int compare;
        int i;
        int i2;
        switch (this.a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                long j = b6f.h(((Integer) obj).intValue()).c0;
                long j2 = b6f.h(((Integer) obj2).intValue()).c0;
                if (j <= j2) {
                    if (j < j2) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 4:
                uo5 uo5Var = (uo5) obj;
                uo5 uo5Var2 = (uo5) obj2;
                int compare2 = Integer.compare(uo5Var.b, uo5Var2.b);
                if (compare2 == 0) {
                    break;
                }
                break;
            case 5:
                xa7 xa7Var = (xa7) obj;
                xa7 xa7Var2 = (xa7) obj2;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                int j1 = xa7Var.j1();
                int j12 = xa7Var2.j1();
                long j3 = xa7Var.k.grouped_id;
                long j4 = xa7Var2.k.grouped_id;
                if (j1 >= 0 || j12 >= 0) {
                    if (j3 == 0 || j3 != j4) {
                        break;
                    } else {
                        compare = Integer.compare(j12, j1);
                    }
                } else if (j3 == 0 || j3 != j4) {
                    break;
                } else {
                    compare = Integer.compare(j1, j12);
                }
                break;
            case 6:
                int i3 = ((TLRPC.MessageEntity) obj).offset;
                int i4 = ((TLRPC.MessageEntity) obj2).offset;
                if (i3 <= i4) {
                    if (i3 < i4) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 7:
                double d = ((tsc) obj).rating;
                double d2 = ((tsc) obj2).rating;
                if (d <= d2) {
                    if (d < d2) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 8:
                double d3 = ((tsc) obj).rating;
                double d4 = ((tsc) obj2).rating;
                if (d3 <= d4) {
                    if (d3 < d4) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 9:
                double d5 = ((tsc) obj).rating;
                double d6 = ((tsc) obj2).rating;
                if (d5 <= d6) {
                    if (d5 < d6) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 10:
                int i5 = ((TLRPC.MessageEntity) obj).offset;
                int i6 = ((TLRPC.MessageEntity) obj2).offset;
                if (i5 <= i6) {
                    if (i5 < i6) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 11:
                break;
            case 12:
                break;
            case 13:
                int i7 = ((TLRPC.MessageEntity) obj).offset;
                int i8 = ((TLRPC.MessageEntity) obj2).offset;
                if (i7 <= i8) {
                    if (i7 < i8) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 14:
                break;
            case 15:
                break;
            case 16:
                break;
            case 17:
                zsc zscVar = (zsc) obj;
                zsc zscVar2 = (zsc) obj2;
                int Z1 = gj7.Z1(zscVar);
                int Z12 = gj7.Z1(zscVar2);
                if (Z1 == Z12) {
                    if (Z1 != 0) {
                        if (Z1 != 1) {
                            if (Z1 == 2) {
                                long W1 = gj7.W1(zscVar);
                                long W12 = gj7.W1(zscVar2);
                                if (W1 != W12) {
                                    Typeface typeface = nm.a;
                                    if (W1 != W12) {
                                        if (W1 <= W12) {
                                            break;
                                        } else {
                                            break;
                                        }
                                    }
                                } else {
                                    break;
                                }
                            }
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
            case 18:
                break;
            case 19:
                xa7 xa7Var3 = (xa7) obj;
                xa7 xa7Var4 = (xa7) obj2;
                if (xa7Var3.k.date != xa7Var4.k.date || xa7Var3.j1() < 0 || xa7Var4.j1() < 0) {
                    i = xa7Var4.k.date;
                    i2 = xa7Var3.k.date;
                } else {
                    i = xa7Var4.j1();
                    i2 = xa7Var3.j1();
                }
                break;
            case 20:
                break;
            case 21:
                cmc cmcVar = (cmc) obj;
                cmc cmcVar2 = (cmc) obj2;
                int i9 = cmcVar.count;
                int i10 = cmcVar2.count;
                if (i9 != i10) {
                    break;
                } else {
                    break;
                }
            case 22:
                cmc cmcVar3 = (cmc) obj;
                cmc cmcVar4 = (cmc) obj2;
                int i11 = cmcVar3.count;
                int i12 = cmcVar4.count;
                if (i11 != i12) {
                    break;
                } else {
                    break;
                }
            case 23:
                int i13 = ((ni7) obj).f;
                int i14 = ((ni7) obj2).f;
                if (i13 <= i14) {
                    if (i13 < i14) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 24:
                ezc ezcVar = (ezc) obj;
                ezc ezcVar2 = (ezc) obj2;
                break;
            case 25:
                break;
            case 26:
                break;
            case 27:
                int i15 = ((ni7) obj).f;
                int i16 = ((ni7) obj2).f;
                if (i15 <= i16) {
                    if (i15 < i16) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 28:
                int i17 = ((ni7) obj).f;
                int i18 = ((ni7) obj2).f;
                if (i17 <= i18) {
                    if (i17 < i18) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            default:
                int i19 = ((to3) obj).b;
                int i20 = ((to3) obj2).b;
                if (i19 >= i20) {
                    if (i19 > i20) {
                        break;
                    }
                } else {
                    break;
                }
                break;
        }
        return -1;
    }

    public /* synthetic */ uf6(uv7 uv7Var, byte b) {
        this.a = b;
    }
}
