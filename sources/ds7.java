// default package

import android.util.SparseArray;
import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ds7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ls7 b;
    public final /* synthetic */ LongSparseIntArray c;
    public final /* synthetic */ ArrayList d;

    public /* synthetic */ ds7(ls7 ls7Var, LongSparseIntArray longSparseIntArray, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = ls7Var;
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
        ik6 ik6Var;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ik6 ik6Var2;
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
                ls7 ls7Var = this.b;
                ik6 ik6Var3 = ls7Var.c;
                ArrayList arrayList6 = ls7Var.b;
                ik6 ik6Var4 = ls7Var.r;
                ArrayList arrayList7 = ls7Var.a;
                ik6 ik6Var5 = ls7Var.f;
                int i4 = ls7Var.J;
                ls7Var.getAccountInstance().d();
                int i5 = 0;
                while (i5 < longSparseIntArray.size()) {
                    long keyAt = longSparseIntArray.keyAt(i5);
                    Integer num3 = (Integer) ik6Var5.f(keyAt);
                    int i6 = longSparseIntArray.get(keyAt);
                    if (ig3.y(keyAt)) {
                        TLRPC.Chat M0 = ls7Var.getMessagesController().M0(Long.valueOf(-keyAt));
                        int i7 = (M0 == null || M0.min || gd2.r0(M0) || gd2.Y(M0)) ? 0 : i6;
                        if (M0 != null) {
                            z = M0.forum;
                            i = i7;
                            if (z) {
                                int o = ls7Var.o(keyAt, 0L);
                                if (o == -1) {
                                    j = 0;
                                    z2 = ls7Var.x(keyAt, null, false, false);
                                } else {
                                    j = 0;
                                    if (o == 2) {
                                        z2 = false;
                                    }
                                }
                                if (ls7Var.L && !z2 && (num = (Integer) ik6Var4.f(keyAt)) != null && num.intValue() != 0) {
                                    i = num.intValue();
                                    z2 = true;
                                }
                                if (i == 0) {
                                    ls7Var.e.l(keyAt);
                                }
                                if (i < 0) {
                                    if (num3 != null) {
                                        i = num3.intValue() + i;
                                    }
                                    arrayList = arrayList6;
                                    ik6Var = ik6Var4;
                                    arrayList2 = arrayList7;
                                    i5++;
                                    arrayList7 = arrayList2;
                                    arrayList6 = arrayList;
                                    ik6Var4 = ik6Var;
                                }
                                if ((!z2 || i == 0) && num3 != null) {
                                    v2 = ls7Var.getMessagesController().v2(keyAt);
                                    int i8 = ls7Var.J;
                                    if (v2) {
                                        ls7Var.J = i8 - (num3.intValue() > 0 ? 1 : 0);
                                    } else {
                                        ls7Var.J = i8 - num3.intValue();
                                    }
                                }
                                if (i == 0) {
                                    ik6Var5.l(keyAt);
                                    ik6Var4.l(keyAt);
                                    int i9 = 0;
                                    while (i9 < arrayList7.size()) {
                                        a77 a77Var = (a77) arrayList7.get(i9);
                                        TLRPC.Message message = a77Var.k;
                                        if (message.from_scheduled || a77.B0(message) != keyAt || a77Var.J) {
                                            arrayList3 = arrayList6;
                                            ik6Var2 = ik6Var4;
                                            arrayList4 = arrayList7;
                                        } else {
                                            if (ls7.y(a77Var)) {
                                                ls7Var.K--;
                                            }
                                            arrayList7.remove(i9);
                                            i9--;
                                            arrayList6.remove(a77Var);
                                            arrayList3 = arrayList6;
                                            ik6Var2 = ik6Var4;
                                            long j3 = a77Var.k.peer_id.channel_id;
                                            long j4 = j3 != j ? -j3 : j;
                                            SparseArray sparseArray = (SparseArray) ik6Var3.f(j4);
                                            arrayList4 = arrayList7;
                                            if (sparseArray != null) {
                                                sparseArray.remove(a77Var.e1());
                                                if (sparseArray.size() == 0) {
                                                    ik6Var3.l(j4);
                                                }
                                            }
                                            arrayList5.add(a77Var);
                                        }
                                        i9++;
                                        arrayList7 = arrayList4;
                                        arrayList6 = arrayList3;
                                        ik6Var4 = ik6Var2;
                                    }
                                    arrayList = arrayList6;
                                    ik6Var = ik6Var4;
                                    arrayList2 = arrayList7;
                                    i5++;
                                    arrayList7 = arrayList2;
                                    arrayList6 = arrayList;
                                    ik6Var4 = ik6Var;
                                } else {
                                    arrayList = arrayList6;
                                    ik6Var = ik6Var4;
                                    arrayList2 = arrayList7;
                                    if (z2) {
                                        if (!ls7Var.getMessagesController().n2(keyAt)) {
                                            boolean v22 = ls7Var.getMessagesController().v2(keyAt);
                                            int i10 = ls7Var.J;
                                            if (v22) {
                                                ls7Var.J = i10 + (i > 0 ? 1 : 0);
                                            } else {
                                                ls7Var.J = i10 + i;
                                            }
                                        }
                                        ik6Var5.k(keyAt, Integer.valueOf(i));
                                    }
                                    i5++;
                                    arrayList7 = arrayList2;
                                    arrayList6 = arrayList;
                                    ik6Var4 = ik6Var;
                                }
                            } else {
                                j = 0;
                            }
                            z2 = true;
                            if (ls7Var.L) {
                                i = num.intValue();
                                z2 = true;
                            }
                            if (i == 0) {
                            }
                            if (i < 0) {
                            }
                            if (!z2) {
                            }
                            v2 = ls7Var.getMessagesController().v2(keyAt);
                            int i82 = ls7Var.J;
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
                    if (ls7Var.L) {
                    }
                    if (i == 0) {
                    }
                    if (i < 0) {
                    }
                    if (!z2) {
                    }
                    v2 = ls7Var.getMessagesController().v2(keyAt);
                    int i822 = ls7Var.J;
                    if (v2) {
                    }
                    if (i == 0) {
                    }
                }
                ArrayList arrayList8 = arrayList6;
                if (!arrayList5.isEmpty()) {
                    hl.d3(new as7(ls7Var, arrayList5, (byte) 3));
                }
                if (i4 != ls7Var.J) {
                    if (ls7Var.L) {
                        ls7Var.Q(ls7Var.M > ls7Var.getConnectionsManager().getCurrentTime());
                    } else {
                        arrayList8.clear();
                        ls7Var.Z(ls7Var.L);
                    }
                    hl.d3(new es7(ls7Var, ik6Var5.m(), (byte) 2));
                }
                ls7Var.L = false;
                if (ls7Var.S) {
                    ls7Var.S(ls7Var.t());
                    break;
                }
                break;
            default:
                ls7 ls7Var2 = this.b;
                ArrayList arrayList9 = ls7Var2.b;
                ik6 ik6Var6 = ls7Var2.c;
                ArrayList arrayList10 = ls7Var2.a;
                ik6 ik6Var7 = ls7Var2.f;
                int i11 = ls7Var2.J;
                ls7Var2.getAccountInstance().d();
                Integer num4 = 0;
                int i12 = 0;
                while (i12 < longSparseIntArray.size()) {
                    long keyAt2 = longSparseIntArray.keyAt(i12);
                    long j5 = -keyAt2;
                    long j6 = longSparseIntArray.get(keyAt2);
                    Integer num5 = (Integer) ik6Var7.f(j5);
                    Integer num6 = num5 == null ? num4 : num5;
                    Integer num7 = num4;
                    Integer num8 = num6;
                    int i13 = 0;
                    while (i13 < arrayList10.size()) {
                        a77 a77Var2 = (a77) arrayList10.get(i13);
                        int i14 = i13;
                        if (a77.B0(a77Var2.k) == j5) {
                            i2 = i12;
                            j2 = j6;
                            if (a77Var2.e1() <= j2) {
                                SparseArray sparseArray2 = (SparseArray) ik6Var6.f(j5);
                                if (sparseArray2 != null) {
                                    sparseArray2.remove(a77Var2.e1());
                                    if (sparseArray2.size() == 0) {
                                        ik6Var6.l(j5);
                                    }
                                }
                                arrayList9.remove(a77Var2);
                                arrayList10.remove(a77Var2);
                                i3 = i14 - 1;
                                if (ls7.y(a77Var2)) {
                                    ls7Var2.K--;
                                }
                                arrayList5.add(a77Var2);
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
                        ls7Var2.e.l(j5);
                        num2 = num7;
                    } else {
                        num2 = num8;
                    }
                    if (!num2.equals(num6)) {
                        if (!ls7Var2.getMessagesController().n2(j5)) {
                            boolean v23 = ls7Var2.getMessagesController().v2(j5);
                            int i16 = ls7Var2.J;
                            if (v23) {
                                int i17 = i16 - (num6.intValue() > 0 ? 1 : 0);
                                ls7Var2.J = i17;
                                ls7Var2.J = i17 + (num2.intValue() > 0 ? 1 : 0);
                            } else {
                                int intValue = i16 - num6.intValue();
                                ls7Var2.J = intValue;
                                ls7Var2.J = num2.intValue() + intValue;
                            }
                        }
                        ik6Var7.k(j5, num2);
                    }
                    if (num2.intValue() == 0) {
                        ik6Var7.l(j5);
                        ls7Var2.r.l(j5);
                    }
                    i12 = i15 + 1;
                    num4 = num7;
                }
                if (arrayList5.isEmpty()) {
                    hl.d3(new as7(ls7Var2, arrayList5, (byte) 4));
                }
                if (i11 != ls7Var2.J) {
                    if (ls7Var2.L) {
                        ls7Var2.Q(ls7Var2.M > ls7Var2.getConnectionsManager().getCurrentTime());
                    } else {
                        arrayList9.clear();
                        ls7Var2.Z(ls7Var2.L);
                    }
                    hl.d3(new es7(ls7Var2, ik6Var7.m(), (byte) 3));
                }
                ls7Var2.L = false;
                if (ls7Var2.S) {
                    ls7Var2.S(ls7Var2.t());
                    break;
                }
                break;
        }
    }
}
