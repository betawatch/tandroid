// default package

import android.util.Pair;
import java.util.Comparator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class mx9 implements Comparator {
    public final /* synthetic */ byte a;

    public /* synthetic */ mx9(byte b) {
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
                int i = ((qz9) obj).b;
                int i2 = ((qz9) obj2).b;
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
                int i3 = ((s1a) obj).b.out_seq_no;
                int i4 = ((s1a) obj2).b.out_seq_no;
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
                long j = zhf.h(((Integer) obj).intValue()).c0;
                long j2 = zhf.h(((Integer) obj2).intValue()).c0;
                if (j <= j2) {
                    if (j < j2) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 9:
                int i5 = ((rha) obj).c;
                int i6 = ((rha) obj2).c;
                if (i5 >= i6) {
                    if (i5 > i6) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 10:
                nia niaVar = (nia) obj;
                nia niaVar2 = (nia) obj2;
                nia niaVar3 = oia.x1;
                long j3 = niaVar3 == niaVar ? -200000L : 0L;
                if (!niaVar.d) {
                    j3 += 100000;
                }
                long j4 = niaVar3 == niaVar2 ? -200000L : 0L;
                if (!niaVar2.d) {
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
                rqa rqaVar = (rqa) obj;
                rqa rqaVar2 = (rqa) obj2;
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
                yue yueVar = (yue) obj;
                yue yueVar2 = (yue) obj2;
                if (!ave.k1(yueVar)) {
                    if (!ave.k1(yueVar2)) {
                        ?? r9 = yueVar.z;
                        ?? r3 = yueVar2.z;
                        if (r9 == r3) {
                            int i7 = yueVar.a;
                            int i8 = yueVar2.a;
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
                zue zueVar = (zue) obj;
                zue zueVar2 = (zue) obj2;
                if (zueVar.b != null || zueVar.d != null) {
                    if (zueVar2.b != null || zueVar2.d != null) {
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
                iye iyeVar = (iye) obj;
                iye iyeVar2 = (iye) obj2;
                int i9 = iyeVar.a;
                int i10 = iyeVar2.a;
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
                fyb fybVar = (fyb) obj;
                fyb fybVar2 = (fyb) obj2;
                boolean z = fybVar.hidden;
                if (z == fybVar2.hidden) {
                    boolean z2 = fybVar.pinned;
                    boolean z3 = fybVar2.pinned;
                    if (z2 == z3) {
                        if (!z2 || !z3) {
                            fac facVar = fybVar2.topMessage;
                            int i11 = facVar != null ? facVar.date : 0;
                            fac facVar2 = fybVar.topMessage;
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
                long j5 = zhf.h(((Integer) obj).intValue()).c0;
                long j6 = zhf.h(((Integer) obj2).intValue()).c0;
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
