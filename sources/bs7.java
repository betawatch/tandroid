// default package

import android.util.SparseArray;
import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class bs7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ is7 b;
    public final /* synthetic */ LongSparseIntArray c;
    public final /* synthetic */ ArrayList d;

    public /* synthetic */ bs7(is7 is7Var, LongSparseIntArray longSparseIntArray, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = is7Var;
        this.c = longSparseIntArray;
        this.d = arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x020e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0237 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0206  */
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
        xj6 xj6Var;
        ArrayList arrayList2;
        LongSparseIntArray longSparseIntArray;
        ArrayList arrayList3;
        ArrayList arrayList4;
        LongSparseIntArray longSparseIntArray2;
        Integer num;
        Integer num2;
        long j2;
        boolean z3;
        int i2;
        byte b = this.a;
        ArrayList arrayList5 = this.d;
        LongSparseIntArray longSparseIntArray3 = this.c;
        switch (b) {
            case 0:
                is7 is7Var = this.b;
                xj6 xj6Var2 = is7Var.c;
                ArrayList arrayList6 = is7Var.b;
                xj6 xj6Var3 = is7Var.r;
                ArrayList arrayList7 = is7Var.a;
                xj6 xj6Var4 = is7Var.f;
                int i3 = is7Var.M;
                is7Var.getAccountInstance().d();
                int i4 = 0;
                boolean z4 = false;
                while (i4 < longSparseIntArray3.size()) {
                    long keyAt = longSparseIntArray3.keyAt(i4);
                    Integer num3 = (Integer) xj6Var4.f(keyAt);
                    int i5 = longSparseIntArray3.get(keyAt);
                    if (pth.y(keyAt)) {
                        jlb O0 = is7Var.getMessagesController().O0(Long.valueOf(-keyAt));
                        int i6 = (O0 == null || O0.min || lc2.r0(O0) || lc2.Y(O0)) ? 0 : i5;
                        if (O0 != null) {
                            z = O0.forum;
                            i = i6;
                            if (z) {
                                int p = is7Var.p(keyAt, 0L);
                                if (p == -1) {
                                    j = 0;
                                    z2 = is7Var.A(keyAt, null, false, false);
                                } else {
                                    j = 0;
                                    if (p == 2) {
                                        z2 = false;
                                    }
                                }
                                if (is7Var.O && !z2 && (num = (Integer) xj6Var3.f(keyAt)) != null && num.intValue() != 0) {
                                    i = num.intValue();
                                    z2 = true;
                                }
                                if (i == 0) {
                                    is7Var.e.l(keyAt);
                                }
                                if (i < 0) {
                                    if (num3 != null) {
                                        i = num3.intValue() + i;
                                    }
                                    arrayList = arrayList6;
                                    xj6Var = xj6Var3;
                                    arrayList2 = arrayList7;
                                    longSparseIntArray = longSparseIntArray3;
                                    i4++;
                                    arrayList7 = arrayList2;
                                    arrayList6 = arrayList;
                                    xj6Var3 = xj6Var;
                                    longSparseIntArray3 = longSparseIntArray;
                                }
                                if ((!z2 || i == 0) && num3 != null) {
                                    z22 = is7Var.getMessagesController().z2(keyAt);
                                    int i7 = is7Var.M;
                                    if (z22) {
                                        is7Var.M = i7 - (num3.intValue() > 0 ? 1 : 0);
                                    } else {
                                        is7Var.M = i7 - num3.intValue();
                                    }
                                }
                                if (i == 0) {
                                    xj6Var4.l(keyAt);
                                    xj6Var3.l(keyAt);
                                    int i8 = 0;
                                    while (i8 < arrayList7.size()) {
                                        n57 n57Var = (n57) arrayList7.get(i8);
                                        a9c a9cVar = n57Var.k;
                                        xj6 xj6Var5 = xj6Var3;
                                        if (a9cVar.from_scheduled || n57.E0(a9cVar) != keyAt || n57Var.J) {
                                            arrayList3 = arrayList6;
                                            arrayList4 = arrayList7;
                                            longSparseIntArray2 = longSparseIntArray3;
                                        } else {
                                            if (is7.B(n57Var)) {
                                                is7Var.N--;
                                            }
                                            arrayList7.remove(i8);
                                            i8--;
                                            arrayList6.remove(n57Var);
                                            arrayList3 = arrayList6;
                                            long j3 = n57Var.k.peer_id.channel_id;
                                            long j4 = j3 != j ? -j3 : j;
                                            arrayList4 = arrayList7;
                                            SparseArray sparseArray = (SparseArray) xj6Var2.f(j4);
                                            longSparseIntArray2 = longSparseIntArray3;
                                            if (sparseArray != null) {
                                                sparseArray.remove(n57Var.j1());
                                                if (sparseArray.size() == 0) {
                                                    xj6Var2.l(j4);
                                                }
                                            }
                                            arrayList5.add(n57Var);
                                        }
                                        i8++;
                                        arrayList7 = arrayList4;
                                        arrayList6 = arrayList3;
                                        xj6Var3 = xj6Var5;
                                        longSparseIntArray3 = longSparseIntArray2;
                                    }
                                    arrayList = arrayList6;
                                    xj6Var = xj6Var3;
                                    arrayList2 = arrayList7;
                                    longSparseIntArray = longSparseIntArray3;
                                    i4++;
                                    arrayList7 = arrayList2;
                                    arrayList6 = arrayList;
                                    xj6Var3 = xj6Var;
                                    longSparseIntArray3 = longSparseIntArray;
                                } else {
                                    arrayList = arrayList6;
                                    xj6Var = xj6Var3;
                                    arrayList2 = arrayList7;
                                    longSparseIntArray = longSparseIntArray3;
                                    if (z2) {
                                        if (!is7Var.getMessagesController().r2(keyAt)) {
                                            boolean z23 = is7Var.getMessagesController().z2(keyAt);
                                            int i9 = is7Var.M;
                                            if (z23) {
                                                is7Var.M = i9 + (i > 0 ? 1 : 0);
                                                z4 |= is7Var.w(keyAt);
                                            } else {
                                                is7Var.M = i9 + i;
                                            }
                                        }
                                        xj6Var4.k(keyAt, Integer.valueOf(i));
                                    }
                                    i4++;
                                    arrayList7 = arrayList2;
                                    arrayList6 = arrayList;
                                    xj6Var3 = xj6Var;
                                    longSparseIntArray3 = longSparseIntArray;
                                }
                            } else {
                                j = 0;
                            }
                            z2 = true;
                            if (is7Var.O) {
                                i = num.intValue();
                                z2 = true;
                            }
                            if (i == 0) {
                            }
                            if (i < 0) {
                            }
                            if (!z2) {
                            }
                            z22 = is7Var.getMessagesController().z2(keyAt);
                            int i72 = is7Var.M;
                            if (z22) {
                            }
                            if (i == 0) {
                            }
                        } else {
                            i = i6;
                        }
                    } else {
                        i = i5;
                    }
                    z = false;
                    if (z) {
                    }
                    z2 = true;
                    if (is7Var.O) {
                    }
                    if (i == 0) {
                    }
                    if (i < 0) {
                    }
                    if (!z2) {
                    }
                    z22 = is7Var.getMessagesController().z2(keyAt);
                    int i722 = is7Var.M;
                    if (z22) {
                    }
                    if (i == 0) {
                    }
                }
                ArrayList arrayList8 = arrayList6;
                if (!arrayList5.isEmpty()) {
                    pm.h3(new yr7(is7Var, arrayList5, (byte) 3));
                }
                if (i3 != is7Var.M || z4) {
                    if (is7Var.O) {
                        is7Var.V(is7Var.P > is7Var.getConnectionsManager().getCurrentTime());
                    } else {
                        arrayList8.clear();
                        is7Var.e0(is7Var.O);
                    }
                    pm.h3(new cs7(is7Var, xj6Var4.m(), (byte) 2));
                }
                is7Var.O = false;
                if (is7Var.V) {
                    is7Var.X(is7Var.v());
                    break;
                }
                break;
            default:
                is7 is7Var2 = this.b;
                ArrayList arrayList9 = is7Var2.b;
                xj6 xj6Var6 = is7Var2.c;
                ArrayList arrayList10 = is7Var2.a;
                xj6 xj6Var7 = is7Var2.f;
                int i10 = is7Var2.M;
                Integer num4 = 0;
                is7Var2.getAccountInstance().d();
                int i11 = 0;
                boolean z5 = false;
                while (i11 < longSparseIntArray3.size()) {
                    long keyAt2 = longSparseIntArray3.keyAt(i11);
                    long j5 = -keyAt2;
                    long j6 = longSparseIntArray3.get(keyAt2);
                    Integer num5 = (Integer) xj6Var7.f(j5);
                    Integer num6 = num5 == null ? num4 : num5;
                    Integer num7 = num6;
                    Integer num8 = num4;
                    int i12 = i11;
                    int i13 = 0;
                    while (i13 < arrayList10.size()) {
                        n57 n57Var2 = (n57) arrayList10.get(i13);
                        int i14 = i13;
                        if (n57.E0(n57Var2.k) == j5) {
                            j2 = j6;
                            z3 = z5;
                            if (n57Var2.j1() <= j2) {
                                SparseArray sparseArray2 = (SparseArray) xj6Var6.f(j5);
                                if (sparseArray2 != null) {
                                    sparseArray2.remove(n57Var2.j1());
                                    if (sparseArray2.size() == 0) {
                                        xj6Var6.l(j5);
                                    }
                                }
                                arrayList9.remove(n57Var2);
                                arrayList10.remove(n57Var2);
                                z5 = z3 | is7Var2.getMessagesController().z2(j5);
                                i2 = i14 - 1;
                                if (is7.B(n57Var2)) {
                                    is7Var2.N--;
                                }
                                arrayList5.add(n57Var2);
                                num7 = Integer.valueOf(num7.intValue() - 1);
                                i13 = i2 + 1;
                                j6 = j2;
                            }
                        } else {
                            j2 = j6;
                            z3 = z5;
                        }
                        z5 = z3;
                        i2 = i14;
                        i13 = i2 + 1;
                        j6 = j2;
                    }
                    boolean z6 = z5;
                    if (num7.intValue() <= 0) {
                        is7Var2.e.l(j5);
                        num2 = num8;
                    } else {
                        num2 = num7;
                    }
                    if (!num2.equals(num6)) {
                        if (!is7Var2.getMessagesController().r2(j5)) {
                            boolean z24 = is7Var2.getMessagesController().z2(j5);
                            int i15 = is7Var2.M;
                            if (z24) {
                                int i16 = i15 - (num6.intValue() > 0 ? 1 : 0);
                                is7Var2.M = i16;
                                is7Var2.M = i16 + (num2.intValue() > 0 ? 1 : 0);
                            } else {
                                int intValue = i15 - num6.intValue();
                                is7Var2.M = intValue;
                                is7Var2.M = num2.intValue() + intValue;
                            }
                        }
                        xj6Var7.k(j5, num2);
                    }
                    if (num2.intValue() == 0) {
                        xj6Var7.l(j5);
                        is7Var2.r.l(j5);
                    }
                    i11 = i12 + 1;
                    num4 = num8;
                    z5 = z6;
                }
                if (arrayList5.isEmpty()) {
                    pm.h3(new yr7(is7Var2, arrayList5, (byte) 4));
                }
                if (i10 != is7Var2.M || z5) {
                    if (is7Var2.O) {
                        is7Var2.V(is7Var2.P > is7Var2.getConnectionsManager().getCurrentTime());
                    } else {
                        arrayList9.clear();
                        is7Var2.e0(is7Var2.O);
                    }
                    pm.h3(new cs7(is7Var2, xj6Var7.m(), (byte) 3));
                }
                is7Var2.O = false;
                if (is7Var2.V) {
                    is7Var2.X(is7Var2.v());
                    break;
                }
                break;
        }
    }
}
