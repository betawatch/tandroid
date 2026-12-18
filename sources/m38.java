// default package

import android.util.SparseArray;
import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class m38 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t38 b;
    public final /* synthetic */ LongSparseIntArray c;
    public final /* synthetic */ ArrayList d;

    public /* synthetic */ m38(t38 t38Var, LongSparseIntArray longSparseIntArray, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = t38Var;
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
        cu6 cu6Var;
        ArrayList arrayList2;
        ArrayList arrayList3;
        cu6 cu6Var2;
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
                t38 t38Var = this.b;
                cu6 cu6Var3 = t38Var.c;
                ArrayList arrayList6 = t38Var.b;
                cu6 cu6Var4 = t38Var.r;
                ArrayList arrayList7 = t38Var.a;
                cu6 cu6Var5 = t38Var.f;
                int i4 = t38Var.M;
                t38Var.getAccountInstance().d();
                int i5 = 0;
                while (i5 < longSparseIntArray.size()) {
                    long keyAt = longSparseIntArray.keyAt(i5);
                    Integer num3 = (Integer) cu6Var5.f(keyAt);
                    int i6 = longSparseIntArray.get(keyAt);
                    if (gl3.y(keyAt)) {
                        TLRPC.Chat M0 = t38Var.getMessagesController().M0(Long.valueOf(-keyAt));
                        int i7 = (M0 == null || M0.min || dg2.r0(M0) || dg2.Y(M0)) ? 0 : i6;
                        if (M0 != null) {
                            z = M0.forum;
                            i = i7;
                            if (z) {
                                int o = t38Var.o(keyAt, 0L);
                                if (o == -1) {
                                    j = 0;
                                    z2 = t38Var.x(keyAt, null, false, false);
                                } else {
                                    j = 0;
                                    if (o == 2) {
                                        z2 = false;
                                    }
                                }
                                if (t38Var.O && !z2 && (num = (Integer) cu6Var4.f(keyAt)) != null && num.intValue() != 0) {
                                    i = num.intValue();
                                    z2 = true;
                                }
                                if (i == 0) {
                                    t38Var.e.l(keyAt);
                                }
                                if (i < 0) {
                                    if (num3 != null) {
                                        i = num3.intValue() + i;
                                    }
                                    arrayList = arrayList6;
                                    cu6Var = cu6Var4;
                                    arrayList2 = arrayList7;
                                    i5++;
                                    arrayList7 = arrayList2;
                                    arrayList6 = arrayList;
                                    cu6Var4 = cu6Var;
                                }
                                if ((!z2 || i == 0) && num3 != null) {
                                    v2 = t38Var.getMessagesController().v2(keyAt);
                                    int i8 = t38Var.M;
                                    if (v2) {
                                        t38Var.M = i8 - (num3.intValue() > 0 ? 1 : 0);
                                    } else {
                                        t38Var.M = i8 - num3.intValue();
                                    }
                                }
                                if (i == 0) {
                                    cu6Var5.l(keyAt);
                                    cu6Var4.l(keyAt);
                                    int i9 = 0;
                                    while (i9 < arrayList7.size()) {
                                        ug7 ug7Var = (ug7) arrayList7.get(i9);
                                        TLRPC.Message message = ug7Var.k;
                                        if (message.from_scheduled || ug7.B0(message) != keyAt || ug7Var.J) {
                                            arrayList3 = arrayList6;
                                            cu6Var2 = cu6Var4;
                                            arrayList4 = arrayList7;
                                        } else {
                                            if (t38.y(ug7Var)) {
                                                t38Var.N--;
                                            }
                                            arrayList7.remove(i9);
                                            i9--;
                                            arrayList6.remove(ug7Var);
                                            arrayList3 = arrayList6;
                                            cu6Var2 = cu6Var4;
                                            long j3 = ug7Var.k.peer_id.channel_id;
                                            long j4 = j3 != j ? -j3 : j;
                                            SparseArray sparseArray = (SparseArray) cu6Var3.f(j4);
                                            arrayList4 = arrayList7;
                                            if (sparseArray != null) {
                                                sparseArray.remove(ug7Var.f1());
                                                if (sparseArray.size() == 0) {
                                                    cu6Var3.l(j4);
                                                }
                                            }
                                            arrayList5.add(ug7Var);
                                        }
                                        i9++;
                                        arrayList7 = arrayList4;
                                        arrayList6 = arrayList3;
                                        cu6Var4 = cu6Var2;
                                    }
                                    arrayList = arrayList6;
                                    cu6Var = cu6Var4;
                                    arrayList2 = arrayList7;
                                    i5++;
                                    arrayList7 = arrayList2;
                                    arrayList6 = arrayList;
                                    cu6Var4 = cu6Var;
                                } else {
                                    arrayList = arrayList6;
                                    cu6Var = cu6Var4;
                                    arrayList2 = arrayList7;
                                    if (z2) {
                                        if (!t38Var.getMessagesController().n2(keyAt)) {
                                            boolean v22 = t38Var.getMessagesController().v2(keyAt);
                                            int i10 = t38Var.M;
                                            if (v22) {
                                                t38Var.M = i10 + (i > 0 ? 1 : 0);
                                            } else {
                                                t38Var.M = i10 + i;
                                            }
                                        }
                                        cu6Var5.k(keyAt, Integer.valueOf(i));
                                    }
                                    i5++;
                                    arrayList7 = arrayList2;
                                    arrayList6 = arrayList;
                                    cu6Var4 = cu6Var;
                                }
                            } else {
                                j = 0;
                            }
                            z2 = true;
                            if (t38Var.O) {
                                i = num.intValue();
                                z2 = true;
                            }
                            if (i == 0) {
                            }
                            if (i < 0) {
                            }
                            if (!z2) {
                            }
                            v2 = t38Var.getMessagesController().v2(keyAt);
                            int i82 = t38Var.M;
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
                    if (t38Var.O) {
                    }
                    if (i == 0) {
                    }
                    if (i < 0) {
                    }
                    if (!z2) {
                    }
                    v2 = t38Var.getMessagesController().v2(keyAt);
                    int i822 = t38Var.M;
                    if (v2) {
                    }
                    if (i == 0) {
                    }
                }
                ArrayList arrayList8 = arrayList6;
                if (!arrayList5.isEmpty()) {
                    cm.f3(new j38(t38Var, arrayList5, (byte) 3));
                }
                if (i4 != t38Var.M) {
                    if (t38Var.O) {
                        t38Var.Q(t38Var.P > t38Var.getConnectionsManager().getCurrentTime());
                    } else {
                        arrayList8.clear();
                        t38Var.Z(t38Var.O);
                    }
                    cm.f3(new n38(t38Var, cu6Var5.m(), (byte) 2));
                }
                t38Var.O = false;
                if (t38Var.V) {
                    t38Var.S(t38Var.t());
                    break;
                }
                break;
            default:
                t38 t38Var2 = this.b;
                ArrayList arrayList9 = t38Var2.b;
                cu6 cu6Var6 = t38Var2.c;
                ArrayList arrayList10 = t38Var2.a;
                cu6 cu6Var7 = t38Var2.f;
                int i11 = t38Var2.M;
                t38Var2.getAccountInstance().d();
                Integer num4 = 0;
                int i12 = 0;
                while (i12 < longSparseIntArray.size()) {
                    long keyAt2 = longSparseIntArray.keyAt(i12);
                    long j5 = -keyAt2;
                    long j6 = longSparseIntArray.get(keyAt2);
                    Integer num5 = (Integer) cu6Var7.f(j5);
                    Integer num6 = num5 == null ? num4 : num5;
                    Integer num7 = num4;
                    Integer num8 = num6;
                    int i13 = 0;
                    while (i13 < arrayList10.size()) {
                        ug7 ug7Var2 = (ug7) arrayList10.get(i13);
                        int i14 = i13;
                        if (ug7.B0(ug7Var2.k) == j5) {
                            i2 = i12;
                            j2 = j6;
                            if (ug7Var2.f1() <= j2) {
                                SparseArray sparseArray2 = (SparseArray) cu6Var6.f(j5);
                                if (sparseArray2 != null) {
                                    sparseArray2.remove(ug7Var2.f1());
                                    if (sparseArray2.size() == 0) {
                                        cu6Var6.l(j5);
                                    }
                                }
                                arrayList9.remove(ug7Var2);
                                arrayList10.remove(ug7Var2);
                                i3 = i14 - 1;
                                if (t38.y(ug7Var2)) {
                                    t38Var2.N--;
                                }
                                arrayList5.add(ug7Var2);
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
                        t38Var2.e.l(j5);
                        num2 = num7;
                    } else {
                        num2 = num8;
                    }
                    if (!num2.equals(num6)) {
                        if (!t38Var2.getMessagesController().n2(j5)) {
                            boolean v23 = t38Var2.getMessagesController().v2(j5);
                            int i16 = t38Var2.M;
                            if (v23) {
                                int i17 = i16 - (num6.intValue() > 0 ? 1 : 0);
                                t38Var2.M = i17;
                                t38Var2.M = i17 + (num2.intValue() > 0 ? 1 : 0);
                            } else {
                                int intValue = i16 - num6.intValue();
                                t38Var2.M = intValue;
                                t38Var2.M = num2.intValue() + intValue;
                            }
                        }
                        cu6Var7.k(j5, num2);
                    }
                    if (num2.intValue() == 0) {
                        cu6Var7.l(j5);
                        t38Var2.r.l(j5);
                    }
                    i12 = i15 + 1;
                    num4 = num7;
                }
                if (arrayList5.isEmpty()) {
                    cm.f3(new j38(t38Var2, arrayList5, (byte) 4));
                }
                if (i11 != t38Var2.M) {
                    if (t38Var2.O) {
                        t38Var2.Q(t38Var2.P > t38Var2.getConnectionsManager().getCurrentTime());
                    } else {
                        arrayList9.clear();
                        t38Var2.Z(t38Var2.O);
                    }
                    cm.f3(new n38(t38Var2, cu6Var7.m(), (byte) 3));
                }
                t38Var2.O = false;
                if (t38Var2.V) {
                    t38Var2.S(t38Var2.t());
                    break;
                }
                break;
        }
    }
}
