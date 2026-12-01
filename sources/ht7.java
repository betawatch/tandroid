// default package

import android.util.SparseArray;
import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class ht7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pt7 b;
    public final /* synthetic */ LongSparseIntArray c;
    public final /* synthetic */ ArrayList d;

    public /* synthetic */ ht7(pt7 pt7Var, LongSparseIntArray longSparseIntArray, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = pt7Var;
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
        fl6 fl6Var;
        ArrayList arrayList2;
        ArrayList arrayList3;
        fl6 fl6Var2;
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
                pt7 pt7Var = this.b;
                fl6 fl6Var3 = pt7Var.c;
                ArrayList arrayList6 = pt7Var.b;
                fl6 fl6Var4 = pt7Var.r;
                ArrayList arrayList7 = pt7Var.a;
                fl6 fl6Var5 = pt7Var.f;
                int i4 = pt7Var.J;
                pt7Var.getAccountInstance().d();
                int i5 = 0;
                while (i5 < longSparseIntArray.size()) {
                    long keyAt = longSparseIntArray.keyAt(i5);
                    Integer num3 = (Integer) fl6Var5.f(keyAt);
                    int i6 = longSparseIntArray.get(keyAt);
                    if (bh3.y(keyAt)) {
                        TLRPC.Chat M0 = pt7Var.getMessagesController().M0(Long.valueOf(-keyAt));
                        int i7 = (M0 == null || M0.min || ae2.r0(M0) || ae2.Y(M0)) ? 0 : i6;
                        if (M0 != null) {
                            z = M0.forum;
                            i = i7;
                            if (z) {
                                int o = pt7Var.o(keyAt, 0L);
                                if (o == -1) {
                                    j = 0;
                                    z2 = pt7Var.x(keyAt, null, false, false);
                                } else {
                                    j = 0;
                                    if (o == 2) {
                                        z2 = false;
                                    }
                                }
                                if (pt7Var.L && !z2 && (num = (Integer) fl6Var4.f(keyAt)) != null && num.intValue() != 0) {
                                    i = num.intValue();
                                    z2 = true;
                                }
                                if (i == 0) {
                                    pt7Var.e.l(keyAt);
                                }
                                if (i < 0) {
                                    if (num3 != null) {
                                        i = num3.intValue() + i;
                                    }
                                    arrayList = arrayList6;
                                    fl6Var = fl6Var4;
                                    arrayList2 = arrayList7;
                                    i5++;
                                    arrayList7 = arrayList2;
                                    arrayList6 = arrayList;
                                    fl6Var4 = fl6Var;
                                }
                                if ((!z2 || i == 0) && num3 != null) {
                                    v2 = pt7Var.getMessagesController().v2(keyAt);
                                    int i8 = pt7Var.J;
                                    if (v2) {
                                        pt7Var.J = i8 - (num3.intValue() > 0 ? 1 : 0);
                                    } else {
                                        pt7Var.J = i8 - num3.intValue();
                                    }
                                }
                                if (i == 0) {
                                    fl6Var5.l(keyAt);
                                    fl6Var4.l(keyAt);
                                    int i9 = 0;
                                    while (i9 < arrayList7.size()) {
                                        z77 z77Var = (z77) arrayList7.get(i9);
                                        TLRPC.Message message = z77Var.k;
                                        if (message.from_scheduled || z77.B0(message) != keyAt || z77Var.J) {
                                            arrayList3 = arrayList6;
                                            fl6Var2 = fl6Var4;
                                            arrayList4 = arrayList7;
                                        } else {
                                            if (pt7.y(z77Var)) {
                                                pt7Var.K--;
                                            }
                                            arrayList7.remove(i9);
                                            i9--;
                                            arrayList6.remove(z77Var);
                                            arrayList3 = arrayList6;
                                            fl6Var2 = fl6Var4;
                                            long j3 = z77Var.k.peer_id.channel_id;
                                            long j4 = j3 != j ? -j3 : j;
                                            SparseArray sparseArray = (SparseArray) fl6Var3.f(j4);
                                            arrayList4 = arrayList7;
                                            if (sparseArray != null) {
                                                sparseArray.remove(z77Var.e1());
                                                if (sparseArray.size() == 0) {
                                                    fl6Var3.l(j4);
                                                }
                                            }
                                            arrayList5.add(z77Var);
                                        }
                                        i9++;
                                        arrayList7 = arrayList4;
                                        arrayList6 = arrayList3;
                                        fl6Var4 = fl6Var2;
                                    }
                                    arrayList = arrayList6;
                                    fl6Var = fl6Var4;
                                    arrayList2 = arrayList7;
                                    i5++;
                                    arrayList7 = arrayList2;
                                    arrayList6 = arrayList;
                                    fl6Var4 = fl6Var;
                                } else {
                                    arrayList = arrayList6;
                                    fl6Var = fl6Var4;
                                    arrayList2 = arrayList7;
                                    if (z2) {
                                        if (!pt7Var.getMessagesController().n2(keyAt)) {
                                            boolean v22 = pt7Var.getMessagesController().v2(keyAt);
                                            int i10 = pt7Var.J;
                                            if (v22) {
                                                pt7Var.J = i10 + (i > 0 ? 1 : 0);
                                            } else {
                                                pt7Var.J = i10 + i;
                                            }
                                        }
                                        fl6Var5.k(keyAt, Integer.valueOf(i));
                                    }
                                    i5++;
                                    arrayList7 = arrayList2;
                                    arrayList6 = arrayList;
                                    fl6Var4 = fl6Var;
                                }
                            } else {
                                j = 0;
                            }
                            z2 = true;
                            if (pt7Var.L) {
                                i = num.intValue();
                                z2 = true;
                            }
                            if (i == 0) {
                            }
                            if (i < 0) {
                            }
                            if (!z2) {
                            }
                            v2 = pt7Var.getMessagesController().v2(keyAt);
                            int i82 = pt7Var.J;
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
                    if (pt7Var.L) {
                    }
                    if (i == 0) {
                    }
                    if (i < 0) {
                    }
                    if (!z2) {
                    }
                    v2 = pt7Var.getMessagesController().v2(keyAt);
                    int i822 = pt7Var.J;
                    if (v2) {
                    }
                    if (i == 0) {
                    }
                }
                ArrayList arrayList8 = arrayList6;
                if (!arrayList5.isEmpty()) {
                    gl.d3(new et7(pt7Var, arrayList5, (byte) 3));
                }
                if (i4 != pt7Var.J) {
                    if (pt7Var.L) {
                        pt7Var.Q(pt7Var.M > pt7Var.getConnectionsManager().getCurrentTime());
                    } else {
                        arrayList8.clear();
                        pt7Var.Z(pt7Var.L);
                    }
                    gl.d3(new it7(pt7Var, fl6Var5.m(), (byte) 2));
                }
                pt7Var.L = false;
                if (pt7Var.S) {
                    pt7Var.S(pt7Var.t());
                    break;
                }
                break;
            default:
                pt7 pt7Var2 = this.b;
                ArrayList arrayList9 = pt7Var2.b;
                fl6 fl6Var6 = pt7Var2.c;
                ArrayList arrayList10 = pt7Var2.a;
                fl6 fl6Var7 = pt7Var2.f;
                int i11 = pt7Var2.J;
                pt7Var2.getAccountInstance().d();
                Integer num4 = 0;
                int i12 = 0;
                while (i12 < longSparseIntArray.size()) {
                    long keyAt2 = longSparseIntArray.keyAt(i12);
                    long j5 = -keyAt2;
                    long j6 = longSparseIntArray.get(keyAt2);
                    Integer num5 = (Integer) fl6Var7.f(j5);
                    Integer num6 = num5 == null ? num4 : num5;
                    Integer num7 = num4;
                    Integer num8 = num6;
                    int i13 = 0;
                    while (i13 < arrayList10.size()) {
                        z77 z77Var2 = (z77) arrayList10.get(i13);
                        int i14 = i13;
                        if (z77.B0(z77Var2.k) == j5) {
                            i2 = i12;
                            j2 = j6;
                            if (z77Var2.e1() <= j2) {
                                SparseArray sparseArray2 = (SparseArray) fl6Var6.f(j5);
                                if (sparseArray2 != null) {
                                    sparseArray2.remove(z77Var2.e1());
                                    if (sparseArray2.size() == 0) {
                                        fl6Var6.l(j5);
                                    }
                                }
                                arrayList9.remove(z77Var2);
                                arrayList10.remove(z77Var2);
                                i3 = i14 - 1;
                                if (pt7.y(z77Var2)) {
                                    pt7Var2.K--;
                                }
                                arrayList5.add(z77Var2);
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
                        pt7Var2.e.l(j5);
                        num2 = num7;
                    } else {
                        num2 = num8;
                    }
                    if (!num2.equals(num6)) {
                        if (!pt7Var2.getMessagesController().n2(j5)) {
                            boolean v23 = pt7Var2.getMessagesController().v2(j5);
                            int i16 = pt7Var2.J;
                            if (v23) {
                                int i17 = i16 - (num6.intValue() > 0 ? 1 : 0);
                                pt7Var2.J = i17;
                                pt7Var2.J = i17 + (num2.intValue() > 0 ? 1 : 0);
                            } else {
                                int intValue = i16 - num6.intValue();
                                pt7Var2.J = intValue;
                                pt7Var2.J = num2.intValue() + intValue;
                            }
                        }
                        fl6Var7.k(j5, num2);
                    }
                    if (num2.intValue() == 0) {
                        fl6Var7.l(j5);
                        pt7Var2.r.l(j5);
                    }
                    i12 = i15 + 1;
                    num4 = num7;
                }
                if (arrayList5.isEmpty()) {
                    gl.d3(new et7(pt7Var2, arrayList5, (byte) 4));
                }
                if (i11 != pt7Var2.J) {
                    if (pt7Var2.L) {
                        pt7Var2.Q(pt7Var2.M > pt7Var2.getConnectionsManager().getCurrentTime());
                    } else {
                        arrayList9.clear();
                        pt7Var2.Z(pt7Var2.L);
                    }
                    gl.d3(new it7(pt7Var2, fl6Var7.m(), (byte) 3));
                }
                pt7Var2.L = false;
                if (pt7Var2.S) {
                    pt7Var2.S(pt7Var2.t());
                    break;
                }
                break;
        }
    }
}
