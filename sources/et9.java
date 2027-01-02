// default package

import android.util.Pair;
import java.util.Comparator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class et9 implements Comparator {
    public final /* synthetic */ byte a;

    public /* synthetic */ et9(byte b) {
        this.a = b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:74:0x0124, code lost:
    
        if (r9 > r3) goto L67;
     */
    /* JADX WARN: Type inference failed for: r3v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v66, types: [boolean] */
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
                int i = ((hv9) obj).b;
                int i2 = ((hv9) obj2).b;
                if (i >= i2) {
                    if (i > i2) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 3:
                int i3 = ((ix9) obj).b.out_seq_no;
                int i4 = ((ix9) obj2).b.out_seq_no;
                if (i3 <= i4) {
                    if (i3 < i4) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 4:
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
                long j = yhf.h(((Integer) obj).intValue()).c0;
                long j2 = yhf.h(((Integer) obj2).intValue()).c0;
                if (j <= j2) {
                    if (j < j2) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 9:
                int i5 = ((bda) obj).c;
                int i6 = ((bda) obj2).c;
                if (i5 >= i6) {
                    if (i5 > i6) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 10:
                xda xdaVar = (xda) obj;
                xda xdaVar2 = (xda) obj2;
                xda xdaVar3 = yda.x1;
                long j3 = xdaVar3 == xdaVar ? -200000L : 0L;
                if (!xdaVar.d) {
                    j3 += 100000;
                }
                long j4 = xdaVar3 == xdaVar2 ? -200000L : 0L;
                if (!xdaVar2.d) {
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
                vla vlaVar = (vla) obj;
                vla vlaVar2 = (vla) obj2;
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
                dve dveVar = (dve) obj;
                dve dveVar2 = (dve) obj2;
                if (dveVar.b != null || dveVar.d != null) {
                    if (dveVar2.b != null || dveVar2.d != null) {
                        break;
                    } else {
                        break;
                    }
                }
                break;
            case 20:
                cve cveVar = (cve) obj;
                cve cveVar2 = (cve) obj2;
                if (!eve.k1(cveVar)) {
                    if (!eve.k1(cveVar2)) {
                        ?? r9 = cveVar.z;
                        ?? r3 = cveVar2.z;
                        if (r9 == r3) {
                            int i7 = cveVar.a;
                            int i8 = cveVar2.a;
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
            case 21:
                break;
            case 22:
                break;
            case 23:
                mye myeVar = (mye) obj;
                mye myeVar2 = (mye) obj2;
                int i9 = myeVar.a;
                int i10 = myeVar2.a;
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
                xvb xvbVar = (xvb) obj;
                xvb xvbVar2 = (xvb) obj2;
                boolean z = xvbVar.hidden;
                if (z == xvbVar2.hidden) {
                    boolean z2 = xvbVar.pinned;
                    boolean z3 = xvbVar2.pinned;
                    if (z2 == z3) {
                        if (!z2 || !z3) {
                            a9c a9cVar = xvbVar2.topMessage;
                            int i11 = a9cVar != null ? a9cVar.date : 0;
                            a9c a9cVar2 = xvbVar.topMessage;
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
                long j5 = yhf.h(((Integer) obj).intValue()).c0;
                long j6 = yhf.h(((Integer) obj2).intValue()).c0;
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
