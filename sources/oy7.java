// default package

import android.util.SparseArray;
import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class oy7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vy7 b;
    public final /* synthetic */ LongSparseIntArray c;
    public final /* synthetic */ ArrayList d;

    public /* synthetic */ oy7(vy7 vy7Var, LongSparseIntArray longSparseIntArray, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = vy7Var;
        this.c = longSparseIntArray;
        this.d = arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01ff A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0228 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01df  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        boolean z;
        long j;
        boolean z2;
        boolean w2;
        ArrayList arrayList;
        kp6 kp6Var;
        ArrayList arrayList2;
        ArrayList arrayList3;
        kp6 kp6Var2;
        ArrayList arrayList4;
        Integer num;
        Integer num2;
        int i2;
        long j2;
        int i3;
        byte b = this.a;
        ArrayList arrayList5 = this.d;
        LongSparseIntArray longSparseIntArray = this.c;
        switch (b) {
            case 0:
                vy7 vy7Var = this.b;
                kp6 kp6Var3 = vy7Var.c;
                ArrayList arrayList6 = vy7Var.b;
                kp6 kp6Var4 = vy7Var.r;
                ArrayList arrayList7 = vy7Var.a;
                kp6 kp6Var5 = vy7Var.f;
                int i4 = vy7Var.J;
                vy7Var.getAccountInstance().d();
                int i5 = 0;
                while (i5 < longSparseIntArray.size()) {
                    long keyAt = longSparseIntArray.keyAt(i5);
                    Integer num3 = (Integer) kp6Var5.f(keyAt);
                    int i6 = longSparseIntArray.get(keyAt);
                    if (qi3.y(keyAt)) {
                        TLRPC.Chat M0 = vy7Var.getMessagesController().M0(Long.valueOf(-keyAt));
                        int i7 = (M0 == null || M0.min || bf2.r0(M0) || bf2.Y(M0)) ? 0 : i6;
                        if (M0 != null) {
                            z = M0.forum;
                            i = i7;
                            if (z) {
                                int o = vy7Var.o(keyAt, 0L);
                                if (o == -1) {
                                    j = 0;
                                    z2 = vy7Var.x(keyAt, null, false, false);
                                } else {
                                    j = 0;
                                    if (o == 2) {
                                        z2 = false;
                                    }
                                }
                                if (vy7Var.L && !z2 && (num = (Integer) kp6Var4.f(keyAt)) != null && num.intValue() != 0) {
                                    i = num.intValue();
                                    z2 = true;
                                }
                                if (i == 0) {
                                    vy7Var.e.l(keyAt);
                                }
                                if (i < 0) {
                                    if (num3 != null) {
                                        i = num3.intValue() + i;
                                    }
                                    arrayList = arrayList6;
                                    kp6Var = kp6Var4;
                                    arrayList2 = arrayList7;
                                    i5++;
                                    arrayList7 = arrayList2;
                                    arrayList6 = arrayList;
                                    kp6Var4 = kp6Var;
                                }
                                if ((!z2 || i == 0) && num3 != null) {
                                    w2 = vy7Var.getMessagesController().w2(keyAt);
                                    int i8 = vy7Var.J;
                                    if (w2) {
                                        vy7Var.J = i8 - (num3.intValue() > 0 ? 1 : 0);
                                    } else {
                                        vy7Var.J = i8 - num3.intValue();
                                    }
                                }
                                if (i == 0) {
                                    kp6Var5.l(keyAt);
                                    kp6Var4.l(keyAt);
                                    int i9 = 0;
                                    while (i9 < arrayList7.size()) {
                                        fc7 fc7Var = (fc7) arrayList7.get(i9);
                                        TLRPC.Message message = fc7Var.k;
                                        if (message.from_scheduled || fc7.E0(message) != keyAt || fc7Var.J) {
                                            arrayList3 = arrayList6;
                                            kp6Var2 = kp6Var4;
                                            arrayList4 = arrayList7;
                                        } else {
                                            if (vy7.y(fc7Var)) {
                                                vy7Var.K--;
                                            }
                                            arrayList7.remove(i9);
                                            i9--;
                                            arrayList6.remove(fc7Var);
                                            arrayList3 = arrayList6;
                                            kp6Var2 = kp6Var4;
                                            long j3 = fc7Var.k.peer_id.channel_id;
                                            long j4 = j3 != j ? -j3 : j;
                                            SparseArray sparseArray = (SparseArray) kp6Var3.f(j4);
                                            arrayList4 = arrayList7;
                                            if (sparseArray != null) {
                                                sparseArray.remove(fc7Var.i1());
                                                if (sparseArray.size() == 0) {
                                                    kp6Var3.l(j4);
                                                }
                                            }
                                            arrayList5.add(fc7Var);
                                        }
                                        i9++;
                                        arrayList7 = arrayList4;
                                        arrayList6 = arrayList3;
                                        kp6Var4 = kp6Var2;
                                    }
                                    arrayList = arrayList6;
                                    kp6Var = kp6Var4;
                                    arrayList2 = arrayList7;
                                    i5++;
                                    arrayList7 = arrayList2;
                                    arrayList6 = arrayList;
                                    kp6Var4 = kp6Var;
                                } else {
                                    arrayList = arrayList6;
                                    kp6Var = kp6Var4;
                                    arrayList2 = arrayList7;
                                    if (z2) {
                                        if (!vy7Var.getMessagesController().p2(keyAt)) {
                                            boolean w22 = vy7Var.getMessagesController().w2(keyAt);
                                            int i10 = vy7Var.J;
                                            if (w22) {
                                                vy7Var.J = i10 + (i > 0 ? 1 : 0);
                                            } else {
                                                vy7Var.J = i10 + i;
                                            }
                                        }
                                        kp6Var5.k(keyAt, Integer.valueOf(i));
                                    }
                                    i5++;
                                    arrayList7 = arrayList2;
                                    arrayList6 = arrayList;
                                    kp6Var4 = kp6Var;
                                }
                            } else {
                                j = 0;
                            }
                            z2 = true;
                            if (vy7Var.L) {
                                i = num.intValue();
                                z2 = true;
                            }
                            if (i == 0) {
                            }
                            if (i < 0) {
                            }
                            if (!z2) {
                            }
                            w2 = vy7Var.getMessagesController().w2(keyAt);
                            int i82 = vy7Var.J;
                            if (w2) {
                            }
                            if (i == 0) {
                            }
                        } else {
                            i = i7;
                        }
                    } else {
                        i = i6;
                    }
                    z = false;
                    if (z) {
                    }
                    z2 = true;
                    if (vy7Var.L) {
                    }
                    if (i == 0) {
                    }
                    if (i < 0) {
                    }
                    if (!z2) {
                    }
                    w2 = vy7Var.getMessagesController().w2(keyAt);
                    int i822 = vy7Var.J;
                    if (w2) {
                    }
                    if (i == 0) {
                    }
                }
                ArrayList arrayList8 = arrayList6;
                if (!arrayList5.isEmpty()) {
                    bm.g3(new ly7(vy7Var, arrayList5, (byte) 3));
                }
                if (i4 != vy7Var.J) {
                    if (vy7Var.L) {
                        vy7Var.Q(vy7Var.M > vy7Var.getConnectionsManager().getCurrentTime());
                    } else {
                        arrayList8.clear();
                        vy7Var.Z(vy7Var.L);
                    }
                    bm.g3(new py7(vy7Var, kp6Var5.m(), (byte) 2));
                }
                vy7Var.L = false;
                if (vy7Var.S) {
                    vy7Var.S(vy7Var.t());
                    break;
                }
                break;
            default:
                vy7 vy7Var2 = this.b;
                ArrayList arrayList9 = vy7Var2.b;
                kp6 kp6Var6 = vy7Var2.c;
                ArrayList arrayList10 = vy7Var2.a;
                kp6 kp6Var7 = vy7Var2.f;
                int i11 = vy7Var2.J;
                vy7Var2.getAccountInstance().d();
                Integer num4 = 0;
                int i12 = 0;
                while (i12 < longSparseIntArray.size()) {
                    long keyAt2 = longSparseIntArray.keyAt(i12);
                    long j5 = -keyAt2;
                    long j6 = longSparseIntArray.get(keyAt2);
                    Integer num5 = (Integer) kp6Var7.f(j5);
                    Integer num6 = num5 == null ? num4 : num5;
                    Integer num7 = num4;
                    Integer num8 = num6;
                    int i13 = 0;
                    while (i13 < arrayList10.size()) {
                        fc7 fc7Var2 = (fc7) arrayList10.get(i13);
                        int i14 = i13;
                        if (fc7.E0(fc7Var2.k) == j5) {
                            i2 = i12;
                            j2 = j6;
                            if (fc7Var2.i1() <= j2) {
                                SparseArray sparseArray2 = (SparseArray) kp6Var6.f(j5);
                                if (sparseArray2 != null) {
                                    sparseArray2.remove(fc7Var2.i1());
                                    if (sparseArray2.size() == 0) {
                                        kp6Var6.l(j5);
                                    }
                                }
                                arrayList9.remove(fc7Var2);
                                arrayList10.remove(fc7Var2);
                                i3 = i14 - 1;
                                if (vy7.y(fc7Var2)) {
                                    vy7Var2.K--;
                                }
                                arrayList5.add(fc7Var2);
                                num8 = Integer.valueOf(num8.intValue() - 1);
                                i13 = i3 + 1;
                                i12 = i2;
                                j6 = j2;
                            }
                        } else {
                            i2 = i12;
                            j2 = j6;
                        }
                        i3 = i14;
                        i13 = i3 + 1;
                        i12 = i2;
                        j6 = j2;
                    }
                    int i15 = i12;
                    if (num8.intValue() <= 0) {
                        vy7Var2.e.l(j5);
                        num2 = num7;
                    } else {
                        num2 = num8;
                    }
                    if (!num2.equals(num6)) {
                        if (!vy7Var2.getMessagesController().p2(j5)) {
                            boolean w23 = vy7Var2.getMessagesController().w2(j5);
                            int i16 = vy7Var2.J;
                            if (w23) {
                                int i17 = i16 - (num6.intValue() > 0 ? 1 : 0);
                                vy7Var2.J = i17;
                                vy7Var2.J = i17 + (num2.intValue() > 0 ? 1 : 0);
                            } else {
                                int intValue = i16 - num6.intValue();
                                vy7Var2.J = intValue;
                                vy7Var2.J = num2.intValue() + intValue;
                            }
                        }
                        kp6Var7.k(j5, num2);
                    }
                    if (num2.intValue() == 0) {
                        kp6Var7.l(j5);
                        vy7Var2.r.l(j5);
                    }
                    i12 = i15 + 1;
                    num4 = num7;
                }
                if (arrayList5.isEmpty()) {
                    bm.g3(new ly7(vy7Var2, arrayList5, (byte) 4));
                }
                if (i11 != vy7Var2.J) {
                    if (vy7Var2.L) {
                        vy7Var2.Q(vy7Var2.M > vy7Var2.getConnectionsManager().getCurrentTime());
                    } else {
                        arrayList9.clear();
                        vy7Var2.Z(vy7Var2.L);
                    }
                    bm.g3(new py7(vy7Var2, kp6Var7.m(), (byte) 3));
                }
                vy7Var2.L = false;
                if (vy7Var2.S) {
                    vy7Var2.S(vy7Var2.t());
                    break;
                }
                break;
        }
    }
}
