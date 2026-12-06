// default package

import android.util.SparseArray;
import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class pv7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xv7 b;
    public final /* synthetic */ LongSparseIntArray c;
    public final /* synthetic */ ArrayList d;

    public /* synthetic */ pv7(xv7 xv7Var, LongSparseIntArray longSparseIntArray, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = xv7Var;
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
        qm6 qm6Var;
        ArrayList arrayList2;
        ArrayList arrayList3;
        qm6 qm6Var2;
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
                xv7 xv7Var = this.b;
                qm6 qm6Var3 = xv7Var.c;
                ArrayList arrayList6 = xv7Var.b;
                qm6 qm6Var4 = xv7Var.r;
                ArrayList arrayList7 = xv7Var.a;
                qm6 qm6Var5 = xv7Var.f;
                int i4 = xv7Var.J;
                xv7Var.getAccountInstance().d();
                int i5 = 0;
                while (i5 < longSparseIntArray.size()) {
                    long keyAt = longSparseIntArray.keyAt(i5);
                    Integer num3 = (Integer) qm6Var5.f(keyAt);
                    int i6 = longSparseIntArray.get(keyAt);
                    if (ai3.y(keyAt)) {
                        TLRPC.Chat M0 = xv7Var.getMessagesController().M0(Long.valueOf(-keyAt));
                        int i7 = (M0 == null || M0.min || se2.r0(M0) || se2.Y(M0)) ? 0 : i6;
                        if (M0 != null) {
                            z = M0.forum;
                            i = i7;
                            if (z) {
                                int o = xv7Var.o(keyAt, 0L);
                                if (o == -1) {
                                    j = 0;
                                    z2 = xv7Var.x(keyAt, null, false, false);
                                } else {
                                    j = 0;
                                    if (o == 2) {
                                        z2 = false;
                                    }
                                }
                                if (xv7Var.L && !z2 && (num = (Integer) qm6Var4.f(keyAt)) != null && num.intValue() != 0) {
                                    i = num.intValue();
                                    z2 = true;
                                }
                                if (i == 0) {
                                    xv7Var.e.l(keyAt);
                                }
                                if (i < 0) {
                                    if (num3 != null) {
                                        i = num3.intValue() + i;
                                    }
                                    arrayList = arrayList6;
                                    qm6Var = qm6Var4;
                                    arrayList2 = arrayList7;
                                    i5++;
                                    arrayList7 = arrayList2;
                                    arrayList6 = arrayList;
                                    qm6Var4 = qm6Var;
                                }
                                if ((!z2 || i == 0) && num3 != null) {
                                    v2 = xv7Var.getMessagesController().v2(keyAt);
                                    int i8 = xv7Var.J;
                                    if (v2) {
                                        xv7Var.J = i8 - (num3.intValue() > 0 ? 1 : 0);
                                    } else {
                                        xv7Var.J = i8 - num3.intValue();
                                    }
                                }
                                if (i == 0) {
                                    qm6Var5.l(keyAt);
                                    qm6Var4.l(keyAt);
                                    int i9 = 0;
                                    while (i9 < arrayList7.size()) {
                                        k97 k97Var = (k97) arrayList7.get(i9);
                                        TLRPC.Message message = k97Var.k;
                                        if (message.from_scheduled || k97.B0(message) != keyAt || k97Var.J) {
                                            arrayList3 = arrayList6;
                                            qm6Var2 = qm6Var4;
                                            arrayList4 = arrayList7;
                                        } else {
                                            if (xv7.y(k97Var)) {
                                                xv7Var.K--;
                                            }
                                            arrayList7.remove(i9);
                                            i9--;
                                            arrayList6.remove(k97Var);
                                            arrayList3 = arrayList6;
                                            qm6Var2 = qm6Var4;
                                            long j3 = k97Var.k.peer_id.channel_id;
                                            long j4 = j3 != j ? -j3 : j;
                                            SparseArray sparseArray = (SparseArray) qm6Var3.f(j4);
                                            arrayList4 = arrayList7;
                                            if (sparseArray != null) {
                                                sparseArray.remove(k97Var.f1());
                                                if (sparseArray.size() == 0) {
                                                    qm6Var3.l(j4);
                                                }
                                            }
                                            arrayList5.add(k97Var);
                                        }
                                        i9++;
                                        arrayList7 = arrayList4;
                                        arrayList6 = arrayList3;
                                        qm6Var4 = qm6Var2;
                                    }
                                    arrayList = arrayList6;
                                    qm6Var = qm6Var4;
                                    arrayList2 = arrayList7;
                                    i5++;
                                    arrayList7 = arrayList2;
                                    arrayList6 = arrayList;
                                    qm6Var4 = qm6Var;
                                } else {
                                    arrayList = arrayList6;
                                    qm6Var = qm6Var4;
                                    arrayList2 = arrayList7;
                                    if (z2) {
                                        if (!xv7Var.getMessagesController().n2(keyAt)) {
                                            boolean v22 = xv7Var.getMessagesController().v2(keyAt);
                                            int i10 = xv7Var.J;
                                            if (v22) {
                                                xv7Var.J = i10 + (i > 0 ? 1 : 0);
                                            } else {
                                                xv7Var.J = i10 + i;
                                            }
                                        }
                                        qm6Var5.k(keyAt, Integer.valueOf(i));
                                    }
                                    i5++;
                                    arrayList7 = arrayList2;
                                    arrayList6 = arrayList;
                                    qm6Var4 = qm6Var;
                                }
                            } else {
                                j = 0;
                            }
                            z2 = true;
                            if (xv7Var.L) {
                                i = num.intValue();
                                z2 = true;
                            }
                            if (i == 0) {
                            }
                            if (i < 0) {
                            }
                            if (!z2) {
                            }
                            v2 = xv7Var.getMessagesController().v2(keyAt);
                            int i82 = xv7Var.J;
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
                    if (xv7Var.L) {
                    }
                    if (i == 0) {
                    }
                    if (i < 0) {
                    }
                    if (!z2) {
                    }
                    v2 = xv7Var.getMessagesController().v2(keyAt);
                    int i822 = xv7Var.J;
                    if (v2) {
                    }
                    if (i == 0) {
                    }
                }
                ArrayList arrayList8 = arrayList6;
                if (!arrayList5.isEmpty()) {
                    ul.e3(new mv7(xv7Var, arrayList5, (byte) 3));
                }
                if (i4 != xv7Var.J) {
                    if (xv7Var.L) {
                        xv7Var.Q(xv7Var.M > xv7Var.getConnectionsManager().getCurrentTime());
                    } else {
                        arrayList8.clear();
                        xv7Var.Z(xv7Var.L);
                    }
                    ul.e3(new qv7(xv7Var, qm6Var5.m(), (byte) 2));
                }
                xv7Var.L = false;
                if (xv7Var.S) {
                    xv7Var.S(xv7Var.t());
                    break;
                }
                break;
            default:
                xv7 xv7Var2 = this.b;
                ArrayList arrayList9 = xv7Var2.b;
                qm6 qm6Var6 = xv7Var2.c;
                ArrayList arrayList10 = xv7Var2.a;
                qm6 qm6Var7 = xv7Var2.f;
                int i11 = xv7Var2.J;
                xv7Var2.getAccountInstance().d();
                Integer num4 = 0;
                int i12 = 0;
                while (i12 < longSparseIntArray.size()) {
                    long keyAt2 = longSparseIntArray.keyAt(i12);
                    long j5 = -keyAt2;
                    long j6 = longSparseIntArray.get(keyAt2);
                    Integer num5 = (Integer) qm6Var7.f(j5);
                    Integer num6 = num5 == null ? num4 : num5;
                    Integer num7 = num4;
                    Integer num8 = num6;
                    int i13 = 0;
                    while (i13 < arrayList10.size()) {
                        k97 k97Var2 = (k97) arrayList10.get(i13);
                        int i14 = i13;
                        if (k97.B0(k97Var2.k) == j5) {
                            i2 = i12;
                            j2 = j6;
                            if (k97Var2.f1() <= j2) {
                                SparseArray sparseArray2 = (SparseArray) qm6Var6.f(j5);
                                if (sparseArray2 != null) {
                                    sparseArray2.remove(k97Var2.f1());
                                    if (sparseArray2.size() == 0) {
                                        qm6Var6.l(j5);
                                    }
                                }
                                arrayList9.remove(k97Var2);
                                arrayList10.remove(k97Var2);
                                i3 = i14 - 1;
                                if (xv7.y(k97Var2)) {
                                    xv7Var2.K--;
                                }
                                arrayList5.add(k97Var2);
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
                        xv7Var2.e.l(j5);
                        num2 = num7;
                    } else {
                        num2 = num8;
                    }
                    if (!num2.equals(num6)) {
                        if (!xv7Var2.getMessagesController().n2(j5)) {
                            boolean v23 = xv7Var2.getMessagesController().v2(j5);
                            int i16 = xv7Var2.J;
                            if (v23) {
                                int i17 = i16 - (num6.intValue() > 0 ? 1 : 0);
                                xv7Var2.J = i17;
                                xv7Var2.J = i17 + (num2.intValue() > 0 ? 1 : 0);
                            } else {
                                int intValue = i16 - num6.intValue();
                                xv7Var2.J = intValue;
                                xv7Var2.J = num2.intValue() + intValue;
                            }
                        }
                        qm6Var7.k(j5, num2);
                    }
                    if (num2.intValue() == 0) {
                        qm6Var7.l(j5);
                        xv7Var2.r.l(j5);
                    }
                    i12 = i15 + 1;
                    num4 = num7;
                }
                if (arrayList5.isEmpty()) {
                    ul.e3(new mv7(xv7Var2, arrayList5, (byte) 4));
                }
                if (i11 != xv7Var2.J) {
                    if (xv7Var2.L) {
                        xv7Var2.Q(xv7Var2.M > xv7Var2.getConnectionsManager().getCurrentTime());
                    } else {
                        arrayList9.clear();
                        xv7Var2.Z(xv7Var2.L);
                    }
                    ul.e3(new qv7(xv7Var2, qm6Var7.m(), (byte) 3));
                }
                xv7Var2.L = false;
                if (xv7Var2.S) {
                    xv7Var2.S(xv7Var2.t());
                    break;
                }
                break;
        }
    }
}
