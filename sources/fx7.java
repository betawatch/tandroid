// default package

import android.util.SparseArray;
import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class fx7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mx7 b;
    public final /* synthetic */ LongSparseIntArray c;
    public final /* synthetic */ ArrayList d;

    public /* synthetic */ fx7(mx7 mx7Var, LongSparseIntArray longSparseIntArray, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = mx7Var;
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
        boolean v2;
        ArrayList arrayList;
        ro6 ro6Var;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ro6 ro6Var2;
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
                mx7 mx7Var = this.b;
                ro6 ro6Var3 = mx7Var.c;
                ArrayList arrayList6 = mx7Var.b;
                ro6 ro6Var4 = mx7Var.r;
                ArrayList arrayList7 = mx7Var.a;
                ro6 ro6Var5 = mx7Var.f;
                int i4 = mx7Var.J;
                mx7Var.getAccountInstance().d();
                int i5 = 0;
                while (i5 < longSparseIntArray.size()) {
                    long keyAt = longSparseIntArray.keyAt(i5);
                    Integer num3 = (Integer) ro6Var5.f(keyAt);
                    int i6 = longSparseIntArray.get(keyAt);
                    if (ri3.y(keyAt)) {
                        TLRPC.Chat M0 = mx7Var.getMessagesController().M0(Long.valueOf(-keyAt));
                        int i7 = (M0 == null || M0.min || bf2.r0(M0) || bf2.Y(M0)) ? 0 : i6;
                        if (M0 != null) {
                            z = M0.forum;
                            i = i7;
                            if (z) {
                                int o = mx7Var.o(keyAt, 0L);
                                if (o == -1) {
                                    j = 0;
                                    z2 = mx7Var.x(keyAt, null, false, false);
                                } else {
                                    j = 0;
                                    if (o == 2) {
                                        z2 = false;
                                    }
                                }
                                if (mx7Var.L && !z2 && (num = (Integer) ro6Var4.f(keyAt)) != null && num.intValue() != 0) {
                                    i = num.intValue();
                                    z2 = true;
                                }
                                if (i == 0) {
                                    mx7Var.e.l(keyAt);
                                }
                                if (i < 0) {
                                    if (num3 != null) {
                                        i = num3.intValue() + i;
                                    }
                                    arrayList = arrayList6;
                                    ro6Var = ro6Var4;
                                    arrayList2 = arrayList7;
                                    i5++;
                                    arrayList7 = arrayList2;
                                    arrayList6 = arrayList;
                                    ro6Var4 = ro6Var;
                                }
                                if ((!z2 || i == 0) && num3 != null) {
                                    v2 = mx7Var.getMessagesController().v2(keyAt);
                                    int i8 = mx7Var.J;
                                    if (v2) {
                                        mx7Var.J = i8 - (num3.intValue() > 0 ? 1 : 0);
                                    } else {
                                        mx7Var.J = i8 - num3.intValue();
                                    }
                                }
                                if (i == 0) {
                                    ro6Var5.l(keyAt);
                                    ro6Var4.l(keyAt);
                                    int i9 = 0;
                                    while (i9 < arrayList7.size()) {
                                        xa7 xa7Var = (xa7) arrayList7.get(i9);
                                        TLRPC.Message message = xa7Var.k;
                                        if (message.from_scheduled || xa7.B0(message) != keyAt || xa7Var.J) {
                                            arrayList3 = arrayList6;
                                            ro6Var2 = ro6Var4;
                                            arrayList4 = arrayList7;
                                        } else {
                                            if (mx7.y(xa7Var)) {
                                                mx7Var.K--;
                                            }
                                            arrayList7.remove(i9);
                                            i9--;
                                            arrayList6.remove(xa7Var);
                                            arrayList3 = arrayList6;
                                            ro6Var2 = ro6Var4;
                                            long j3 = xa7Var.k.peer_id.channel_id;
                                            long j4 = j3 != j ? -j3 : j;
                                            SparseArray sparseArray = (SparseArray) ro6Var3.f(j4);
                                            arrayList4 = arrayList7;
                                            if (sparseArray != null) {
                                                sparseArray.remove(xa7Var.f1());
                                                if (sparseArray.size() == 0) {
                                                    ro6Var3.l(j4);
                                                }
                                            }
                                            arrayList5.add(xa7Var);
                                        }
                                        i9++;
                                        arrayList7 = arrayList4;
                                        arrayList6 = arrayList3;
                                        ro6Var4 = ro6Var2;
                                    }
                                    arrayList = arrayList6;
                                    ro6Var = ro6Var4;
                                    arrayList2 = arrayList7;
                                    i5++;
                                    arrayList7 = arrayList2;
                                    arrayList6 = arrayList;
                                    ro6Var4 = ro6Var;
                                } else {
                                    arrayList = arrayList6;
                                    ro6Var = ro6Var4;
                                    arrayList2 = arrayList7;
                                    if (z2) {
                                        if (!mx7Var.getMessagesController().n2(keyAt)) {
                                            boolean v22 = mx7Var.getMessagesController().v2(keyAt);
                                            int i10 = mx7Var.J;
                                            if (v22) {
                                                mx7Var.J = i10 + (i > 0 ? 1 : 0);
                                            } else {
                                                mx7Var.J = i10 + i;
                                            }
                                        }
                                        ro6Var5.k(keyAt, Integer.valueOf(i));
                                    }
                                    i5++;
                                    arrayList7 = arrayList2;
                                    arrayList6 = arrayList;
                                    ro6Var4 = ro6Var;
                                }
                            } else {
                                j = 0;
                            }
                            z2 = true;
                            if (mx7Var.L) {
                                i = num.intValue();
                                z2 = true;
                            }
                            if (i == 0) {
                            }
                            if (i < 0) {
                            }
                            if (!z2) {
                            }
                            v2 = mx7Var.getMessagesController().v2(keyAt);
                            int i82 = mx7Var.J;
                            if (v2) {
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
                    if (mx7Var.L) {
                    }
                    if (i == 0) {
                    }
                    if (i < 0) {
                    }
                    if (!z2) {
                    }
                    v2 = mx7Var.getMessagesController().v2(keyAt);
                    int i822 = mx7Var.J;
                    if (v2) {
                    }
                    if (i == 0) {
                    }
                }
                ArrayList arrayList8 = arrayList6;
                if (!arrayList5.isEmpty()) {
                    bm.f3(new cx7(mx7Var, arrayList5, (byte) 3));
                }
                if (i4 != mx7Var.J) {
                    if (mx7Var.L) {
                        mx7Var.Q(mx7Var.M > mx7Var.getConnectionsManager().getCurrentTime());
                    } else {
                        arrayList8.clear();
                        mx7Var.Z(mx7Var.L);
                    }
                    bm.f3(new gx7(mx7Var, ro6Var5.m(), (byte) 2));
                }
                mx7Var.L = false;
                if (mx7Var.S) {
                    mx7Var.S(mx7Var.t());
                    break;
                }
                break;
            default:
                mx7 mx7Var2 = this.b;
                ArrayList arrayList9 = mx7Var2.b;
                ro6 ro6Var6 = mx7Var2.c;
                ArrayList arrayList10 = mx7Var2.a;
                ro6 ro6Var7 = mx7Var2.f;
                int i11 = mx7Var2.J;
                mx7Var2.getAccountInstance().d();
                Integer num4 = 0;
                int i12 = 0;
                while (i12 < longSparseIntArray.size()) {
                    long keyAt2 = longSparseIntArray.keyAt(i12);
                    long j5 = -keyAt2;
                    long j6 = longSparseIntArray.get(keyAt2);
                    Integer num5 = (Integer) ro6Var7.f(j5);
                    Integer num6 = num5 == null ? num4 : num5;
                    Integer num7 = num4;
                    Integer num8 = num6;
                    int i13 = 0;
                    while (i13 < arrayList10.size()) {
                        xa7 xa7Var2 = (xa7) arrayList10.get(i13);
                        int i14 = i13;
                        if (xa7.B0(xa7Var2.k) == j5) {
                            i2 = i12;
                            j2 = j6;
                            if (xa7Var2.f1() <= j2) {
                                SparseArray sparseArray2 = (SparseArray) ro6Var6.f(j5);
                                if (sparseArray2 != null) {
                                    sparseArray2.remove(xa7Var2.f1());
                                    if (sparseArray2.size() == 0) {
                                        ro6Var6.l(j5);
                                    }
                                }
                                arrayList9.remove(xa7Var2);
                                arrayList10.remove(xa7Var2);
                                i3 = i14 - 1;
                                if (mx7.y(xa7Var2)) {
                                    mx7Var2.K--;
                                }
                                arrayList5.add(xa7Var2);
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
                        mx7Var2.e.l(j5);
                        num2 = num7;
                    } else {
                        num2 = num8;
                    }
                    if (!num2.equals(num6)) {
                        if (!mx7Var2.getMessagesController().n2(j5)) {
                            boolean v23 = mx7Var2.getMessagesController().v2(j5);
                            int i16 = mx7Var2.J;
                            if (v23) {
                                int i17 = i16 - (num6.intValue() > 0 ? 1 : 0);
                                mx7Var2.J = i17;
                                mx7Var2.J = i17 + (num2.intValue() > 0 ? 1 : 0);
                            } else {
                                int intValue = i16 - num6.intValue();
                                mx7Var2.J = intValue;
                                mx7Var2.J = num2.intValue() + intValue;
                            }
                        }
                        ro6Var7.k(j5, num2);
                    }
                    if (num2.intValue() == 0) {
                        ro6Var7.l(j5);
                        mx7Var2.r.l(j5);
                    }
                    i12 = i15 + 1;
                    num4 = num7;
                }
                if (arrayList5.isEmpty()) {
                    bm.f3(new cx7(mx7Var2, arrayList5, (byte) 4));
                }
                if (i11 != mx7Var2.J) {
                    if (mx7Var2.L) {
                        mx7Var2.Q(mx7Var2.M > mx7Var2.getConnectionsManager().getCurrentTime());
                    } else {
                        arrayList9.clear();
                        mx7Var2.Z(mx7Var2.L);
                    }
                    bm.f3(new gx7(mx7Var2, ro6Var7.m(), (byte) 3));
                }
                mx7Var2.L = false;
                if (mx7Var2.S) {
                    mx7Var2.S(mx7Var2.t());
                    break;
                }
                break;
        }
    }
}
