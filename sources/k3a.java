// default package

import android.util.Pair;
import java.util.Comparator;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class k3a implements Comparator {
    public final /* synthetic */ byte a;

    public /* synthetic */ k3a(byte b) {
        this.a = b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:87:0x0143, code lost:
    
        if (r9 > r3) goto L78;
     */
    /* JADX WARN: Type inference failed for: r3v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v61, types: [boolean] */
    @Override // java.util.Comparator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                int i = ((o5a) obj).b;
                int i2 = ((o5a) obj2).b;
                if (i >= i2) {
                    if (i > i2) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 3:
                break;
            case 4:
                int i3 = ((s7a) obj).b.out_seq_no;
                int i4 = ((s7a) obj2).b.out_seq_no;
                if (i3 <= i4) {
                    if (i3 < i4) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 5:
                Pair pair = (Pair) obj;
                Pair pair2 = (Pair) obj2;
                if (((Float) pair.first).floatValue() <= ((Float) pair2.first).floatValue()) {
                    if (((Float) pair2.first).floatValue() > ((Float) pair.first).floatValue()) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 6:
                Pair pair3 = (Pair) obj;
                Pair pair4 = (Pair) obj2;
                if (((Float) pair3.first).floatValue() <= ((Float) pair4.first).floatValue()) {
                    if (((Float) pair4.first).floatValue() > ((Float) pair3.first).floatValue()) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 7:
                break;
            case 8:
                long j = t9f.h(((Integer) obj).intValue()).c0;
                long j2 = t9f.h(((Integer) obj2).intValue()).c0;
                if (j <= j2) {
                    if (j < j2) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 9:
                int i5 = ((coa) obj).c;
                int i6 = ((coa) obj2).c;
                if (i5 >= i6) {
                    if (i5 > i6) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 10:
                zoa zoaVar = (zoa) obj;
                zoa zoaVar2 = (zoa) obj2;
                zoa zoaVar3 = apa.x1;
                long j3 = zoaVar3 == zoaVar ? -200000L : 0L;
                if (!zoaVar.d) {
                    j3 += 100000;
                }
                long j4 = zoaVar3 == zoaVar2 ? -200000L : 0L;
                if (!zoaVar2.d) {
                    j4 += 100000;
                }
                break;
            case 11:
                break;
            case 12:
                break;
            case 13:
                break;
            case 14:
                jxa jxaVar = (jxa) obj;
                jxa jxaVar2 = (jxa) obj2;
                break;
            case 15:
                break;
            case 16:
                break;
            case 17:
                break;
            case 18:
                break;
            case 19:
                wle wleVar = (wle) obj;
                wle wleVar2 = (wle) obj2;
                if (!yle.k1(wleVar)) {
                    if (!yle.k1(wleVar2)) {
                        ?? r9 = wleVar.z;
                        ?? r3 = wleVar2.z;
                        if (r9 == r3) {
                            int i7 = wleVar.a;
                            int i8 = wleVar2.a;
                            if (r9 != 0) {
                                if (i7 <= i8) {
                                    if (i7 >= i8) {
                                    }
                                }
                            } else if (i7 <= i8) {
                                if (i7 >= i8) {
                                }
                            }
                        }
                    }
                    break;
                }
                break;
            case 20:
                xle xleVar = (xle) obj;
                xle xleVar2 = (xle) obj2;
                if (xleVar.b != null || xleVar.d != null) {
                    if (xleVar2.b != null || xleVar2.d != null) {
                        break;
                    } else {
                        break;
                    }
                }
                break;
            case 21:
                break;
            case 22:
                break;
            case 23:
                mpe mpeVar = (mpe) obj;
                mpe mpeVar2 = (mpe) obj2;
                int i9 = mpeVar.a;
                int i10 = mpeVar2.a;
                if (i9 == i10) {
                    break;
                } else {
                    break;
                }
            case 24:
                break;
            case 25:
                break;
            case 26:
                break;
            case 27:
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) obj;
                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) obj2;
                boolean z = tL_forumTopic.hidden;
                if (z == tL_forumTopic2.hidden) {
                    boolean z2 = tL_forumTopic.pinned;
                    boolean z3 = tL_forumTopic2.pinned;
                    if (z2 == z3) {
                        if (!z2 || !z3) {
                            TLRPC.Message message = tL_forumTopic2.topMessage;
                            int i11 = message != null ? message.date : 0;
                            TLRPC.Message message2 = tL_forumTopic.topMessage;
                            break;
                        } else {
                            break;
                        }
                    } else if (z2) {
                    }
                } else if (z) {
                }
                break;
            case 28:
                long j5 = t9f.h(((Integer) obj).intValue()).c0;
                long j6 = t9f.h(((Integer) obj2).intValue()).c0;
                if (j5 <= j6) {
                    if (j5 < j6) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            default:
                Pair pair5 = (Pair) obj;
                Pair pair6 = (Pair) obj2;
                if (((Float) pair5.first).floatValue() <= ((Float) pair6.first).floatValue()) {
                    if (((Float) pair6.first).floatValue() > ((Float) pair5.first).floatValue()) {
                        break;
                    }
                } else {
                    break;
                }
                break;
        }
        return -1;
    }
}
