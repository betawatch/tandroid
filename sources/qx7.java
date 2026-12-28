// default package

import android.util.SparseArray;
import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class qx7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xx7 b;
    public final /* synthetic */ LongSparseIntArray c;
    public final /* synthetic */ ArrayList d;

    public /* synthetic */ qx7(xx7 xx7Var, LongSparseIntArray longSparseIntArray, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = xx7Var;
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
        boolean z22;
        ArrayList arrayList;
        xo6 xo6Var;
        ArrayList arrayList2;
        ArrayList arrayList3;
        xo6 xo6Var2;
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
                xx7 xx7Var = this.b;
                xo6 xo6Var3 = xx7Var.c;
                ArrayList arrayList6 = xx7Var.b;
                xo6 xo6Var4 = xx7Var.r;
                ArrayList arrayList7 = xx7Var.a;
                xo6 xo6Var5 = xx7Var.f;
                int i4 = xx7Var.M;
                xx7Var.getAccountInstance().d();
                int i5 = 0;
                while (i5 < longSparseIntArray.size()) {
                    long keyAt = longSparseIntArray.keyAt(i5);
                    Integer num3 = (Integer) xo6Var5.f(keyAt);
                    int i6 = longSparseIntArray.get(keyAt);
                    if (fj3.y(keyAt)) {
                        tub O0 = xx7Var.getMessagesController().O0(Long.valueOf(-keyAt));
                        int i7 = (O0 == null || O0.min || pe2.r0(O0) || pe2.Y(O0)) ? 0 : i6;
                        if (O0 != null) {
                            z = O0.forum;
                            i = i7;
                            if (z) {
                                int o = xx7Var.o(keyAt, 0L);
                                if (o == -1) {
                                    j = 0;
                                    z2 = xx7Var.x(keyAt, null, false, false);
                                } else {
                                    j = 0;
                                    if (o == 2) {
                                        z2 = false;
                                    }
                                }
                                if (xx7Var.O && !z2 && (num = (Integer) xo6Var4.f(keyAt)) != null && num.intValue() != 0) {
                                    i = num.intValue();
                                    z2 = true;
                                }
                                if (i == 0) {
                                    xx7Var.e.l(keyAt);
                                }
                                if (i < 0) {
                                    if (num3 != null) {
                                        i = num3.intValue() + i;
                                    }
                                    arrayList = arrayList6;
                                    xo6Var = xo6Var4;
                                    arrayList2 = arrayList7;
                                    i5++;
                                    arrayList7 = arrayList2;
                                    arrayList6 = arrayList;
                                    xo6Var4 = xo6Var;
                                }
                                if ((!z2 || i == 0) && num3 != null) {
                                    z22 = xx7Var.getMessagesController().z2(keyAt);
                                    int i8 = xx7Var.M;
                                    if (z22) {
                                        xx7Var.M = i8 - (num3.intValue() > 0 ? 1 : 0);
                                    } else {
                                        xx7Var.M = i8 - num3.intValue();
                                    }
                                }
                                if (i == 0) {
                                    xo6Var5.l(keyAt);
                                    xo6Var4.l(keyAt);
                                    int i9 = 0;
                                    while (i9 < arrayList7.size()) {
                                        xa7 xa7Var = (xa7) arrayList7.get(i9);
                                        TLRPC.Message message = xa7Var.k;
                                        if (message.from_scheduled || xa7.E0(message) != keyAt || xa7Var.J) {
                                            arrayList3 = arrayList6;
                                            xo6Var2 = xo6Var4;
                                            arrayList4 = arrayList7;
                                        } else {
                                            if (xx7.y(xa7Var)) {
                                                xx7Var.N--;
                                            }
                                            arrayList7.remove(i9);
                                            i9--;
                                            arrayList6.remove(xa7Var);
                                            arrayList3 = arrayList6;
                                            xo6Var2 = xo6Var4;
                                            long j3 = xa7Var.k.peer_id.channel_id;
                                            long j4 = j3 != j ? -j3 : j;
                                            SparseArray sparseArray = (SparseArray) xo6Var3.f(j4);
                                            arrayList4 = arrayList7;
                                            if (sparseArray != null) {
                                                sparseArray.remove(xa7Var.j1());
                                                if (sparseArray.size() == 0) {
                                                    xo6Var3.l(j4);
                                                }
                                            }
                                            arrayList5.add(xa7Var);
                                        }
                                        i9++;
                                        arrayList7 = arrayList4;
                                        arrayList6 = arrayList3;
                                        xo6Var4 = xo6Var2;
                                    }
                                    arrayList = arrayList6;
                                    xo6Var = xo6Var4;
                                    arrayList2 = arrayList7;
                                    i5++;
                                    arrayList7 = arrayList2;
                                    arrayList6 = arrayList;
                                    xo6Var4 = xo6Var;
                                } else {
                                    arrayList = arrayList6;
                                    xo6Var = xo6Var4;
                                    arrayList2 = arrayList7;
                                    if (z2) {
                                        if (!xx7Var.getMessagesController().r2(keyAt)) {
                                            boolean z23 = xx7Var.getMessagesController().z2(keyAt);
                                            int i10 = xx7Var.M;
                                            if (z23) {
                                                xx7Var.M = i10 + (i > 0 ? 1 : 0);
                                            } else {
                                                xx7Var.M = i10 + i;
                                            }
                                        }
                                        xo6Var5.k(keyAt, Integer.valueOf(i));
                                    }
                                    i5++;
                                    arrayList7 = arrayList2;
                                    arrayList6 = arrayList;
                                    xo6Var4 = xo6Var;
                                }
                            } else {
                                j = 0;
                            }
                            z2 = true;
                            if (xx7Var.O) {
                                i = num.intValue();
                                z2 = true;
                            }
                            if (i == 0) {
                            }
                            if (i < 0) {
                            }
                            if (!z2) {
                            }
                            z22 = xx7Var.getMessagesController().z2(keyAt);
                            int i82 = xx7Var.M;
                            if (z22) {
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
                    if (xx7Var.O) {
                    }
                    if (i == 0) {
                    }
                    if (i < 0) {
                    }
                    if (!z2) {
                    }
                    z22 = xx7Var.getMessagesController().z2(keyAt);
                    int i822 = xx7Var.M;
                    if (z22) {
                    }
                    if (i == 0) {
                    }
                }
                ArrayList arrayList8 = arrayList6;
                if (!arrayList5.isEmpty()) {
                    nm.h3(new nx7(xx7Var, arrayList5, (byte) 3));
                }
                if (i4 != xx7Var.M) {
                    if (xx7Var.O) {
                        xx7Var.Q(xx7Var.P > xx7Var.getConnectionsManager().getCurrentTime());
                    } else {
                        arrayList8.clear();
                        xx7Var.Z(xx7Var.O);
                    }
                    nm.h3(new rx7(xx7Var, xo6Var5.m(), (byte) 2));
                }
                xx7Var.O = false;
                if (xx7Var.V) {
                    xx7Var.S(xx7Var.t());
                    break;
                }
                break;
            default:
                xx7 xx7Var2 = this.b;
                ArrayList arrayList9 = xx7Var2.b;
                xo6 xo6Var6 = xx7Var2.c;
                ArrayList arrayList10 = xx7Var2.a;
                xo6 xo6Var7 = xx7Var2.f;
                int i11 = xx7Var2.M;
                xx7Var2.getAccountInstance().d();
                Integer num4 = 0;
                int i12 = 0;
                while (i12 < longSparseIntArray.size()) {
                    long keyAt2 = longSparseIntArray.keyAt(i12);
                    long j5 = -keyAt2;
                    long j6 = longSparseIntArray.get(keyAt2);
                    Integer num5 = (Integer) xo6Var7.f(j5);
                    Integer num6 = num5 == null ? num4 : num5;
                    Integer num7 = num4;
                    Integer num8 = num6;
                    int i13 = 0;
                    while (i13 < arrayList10.size()) {
                        xa7 xa7Var2 = (xa7) arrayList10.get(i13);
                        int i14 = i13;
                        if (xa7.E0(xa7Var2.k) == j5) {
                            i2 = i12;
                            j2 = j6;
                            if (xa7Var2.j1() <= j2) {
                                SparseArray sparseArray2 = (SparseArray) xo6Var6.f(j5);
                                if (sparseArray2 != null) {
                                    sparseArray2.remove(xa7Var2.j1());
                                    if (sparseArray2.size() == 0) {
                                        xo6Var6.l(j5);
                                    }
                                }
                                arrayList9.remove(xa7Var2);
                                arrayList10.remove(xa7Var2);
                                i3 = i14 - 1;
                                if (xx7.y(xa7Var2)) {
                                    xx7Var2.N--;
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
                        xx7Var2.e.l(j5);
                        num2 = num7;
                    } else {
                        num2 = num8;
                    }
                    if (!num2.equals(num6)) {
                        if (!xx7Var2.getMessagesController().r2(j5)) {
                            boolean z24 = xx7Var2.getMessagesController().z2(j5);
                            int i16 = xx7Var2.M;
                            if (z24) {
                                int i17 = i16 - (num6.intValue() > 0 ? 1 : 0);
                                xx7Var2.M = i17;
                                xx7Var2.M = i17 + (num2.intValue() > 0 ? 1 : 0);
                            } else {
                                int intValue = i16 - num6.intValue();
                                xx7Var2.M = intValue;
                                xx7Var2.M = num2.intValue() + intValue;
                            }
                        }
                        xo6Var7.k(j5, num2);
                    }
                    if (num2.intValue() == 0) {
                        xo6Var7.l(j5);
                        xx7Var2.r.l(j5);
                    }
                    i12 = i15 + 1;
                    num4 = num7;
                }
                if (arrayList5.isEmpty()) {
                    nm.h3(new nx7(xx7Var2, arrayList5, (byte) 4));
                }
                if (i11 != xx7Var2.M) {
                    if (xx7Var2.O) {
                        xx7Var2.Q(xx7Var2.P > xx7Var2.getConnectionsManager().getCurrentTime());
                    } else {
                        arrayList9.clear();
                        xx7Var2.Z(xx7Var2.O);
                    }
                    nm.h3(new rx7(xx7Var2, xo6Var7.m(), (byte) 3));
                }
                xx7Var2.O = false;
                if (xx7Var2.V) {
                    xx7Var2.S(xx7Var2.t());
                    break;
                }
                break;
        }
    }
}
