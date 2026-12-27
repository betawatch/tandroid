// default package

import android.util.SparseArray;
import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class h48 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o48 b;
    public final /* synthetic */ LongSparseIntArray c;
    public final /* synthetic */ ArrayList d;

    public /* synthetic */ h48(o48 o48Var, LongSparseIntArray longSparseIntArray, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = o48Var;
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
        dv6 dv6Var;
        ArrayList arrayList2;
        ArrayList arrayList3;
        dv6 dv6Var2;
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
                o48 o48Var = this.b;
                dv6 dv6Var3 = o48Var.c;
                ArrayList arrayList6 = o48Var.b;
                dv6 dv6Var4 = o48Var.r;
                ArrayList arrayList7 = o48Var.a;
                dv6 dv6Var5 = o48Var.f;
                int i4 = o48Var.M;
                o48Var.getAccountInstance().d();
                int i5 = 0;
                while (i5 < longSparseIntArray.size()) {
                    long keyAt = longSparseIntArray.keyAt(i5);
                    Integer num3 = (Integer) dv6Var5.f(keyAt);
                    int i6 = longSparseIntArray.get(keyAt);
                    if (cm3.y(keyAt)) {
                        TLRPC.Chat O0 = o48Var.getMessagesController().O0(Long.valueOf(-keyAt));
                        int i7 = (O0 == null || O0.min || xg2.r0(O0) || xg2.Y(O0)) ? 0 : i6;
                        if (O0 != null) {
                            z = O0.forum;
                            i = i7;
                            if (z) {
                                int o = o48Var.o(keyAt, 0L);
                                if (o == -1) {
                                    j = 0;
                                    z2 = o48Var.x(keyAt, null, false, false);
                                } else {
                                    j = 0;
                                    if (o == 2) {
                                        z2 = false;
                                    }
                                }
                                if (o48Var.O && !z2 && (num = (Integer) dv6Var4.f(keyAt)) != null && num.intValue() != 0) {
                                    i = num.intValue();
                                    z2 = true;
                                }
                                if (i == 0) {
                                    o48Var.e.l(keyAt);
                                }
                                if (i < 0) {
                                    if (num3 != null) {
                                        i = num3.intValue() + i;
                                    }
                                    arrayList = arrayList6;
                                    dv6Var = dv6Var4;
                                    arrayList2 = arrayList7;
                                    i5++;
                                    arrayList7 = arrayList2;
                                    arrayList6 = arrayList;
                                    dv6Var4 = dv6Var;
                                }
                                if ((!z2 || i == 0) && num3 != null) {
                                    z22 = o48Var.getMessagesController().z2(keyAt);
                                    int i8 = o48Var.M;
                                    if (z22) {
                                        o48Var.M = i8 - (num3.intValue() > 0 ? 1 : 0);
                                    } else {
                                        o48Var.M = i8 - num3.intValue();
                                    }
                                }
                                if (i == 0) {
                                    dv6Var5.l(keyAt);
                                    dv6Var4.l(keyAt);
                                    int i9 = 0;
                                    while (i9 < arrayList7.size()) {
                                        hh7 hh7Var = (hh7) arrayList7.get(i9);
                                        TLRPC.Message message = hh7Var.k;
                                        if (message.from_scheduled || hh7.E0(message) != keyAt || hh7Var.J) {
                                            arrayList3 = arrayList6;
                                            dv6Var2 = dv6Var4;
                                            arrayList4 = arrayList7;
                                        } else {
                                            if (o48.y(hh7Var)) {
                                                o48Var.N--;
                                            }
                                            arrayList7.remove(i9);
                                            i9--;
                                            arrayList6.remove(hh7Var);
                                            arrayList3 = arrayList6;
                                            dv6Var2 = dv6Var4;
                                            long j3 = hh7Var.k.peer_id.channel_id;
                                            long j4 = j3 != j ? -j3 : j;
                                            SparseArray sparseArray = (SparseArray) dv6Var3.f(j4);
                                            arrayList4 = arrayList7;
                                            if (sparseArray != null) {
                                                sparseArray.remove(hh7Var.i1());
                                                if (sparseArray.size() == 0) {
                                                    dv6Var3.l(j4);
                                                }
                                            }
                                            arrayList5.add(hh7Var);
                                        }
                                        i9++;
                                        arrayList7 = arrayList4;
                                        arrayList6 = arrayList3;
                                        dv6Var4 = dv6Var2;
                                    }
                                    arrayList = arrayList6;
                                    dv6Var = dv6Var4;
                                    arrayList2 = arrayList7;
                                    i5++;
                                    arrayList7 = arrayList2;
                                    arrayList6 = arrayList;
                                    dv6Var4 = dv6Var;
                                } else {
                                    arrayList = arrayList6;
                                    dv6Var = dv6Var4;
                                    arrayList2 = arrayList7;
                                    if (z2) {
                                        if (!o48Var.getMessagesController().r2(keyAt)) {
                                            boolean z23 = o48Var.getMessagesController().z2(keyAt);
                                            int i10 = o48Var.M;
                                            if (z23) {
                                                o48Var.M = i10 + (i > 0 ? 1 : 0);
                                            } else {
                                                o48Var.M = i10 + i;
                                            }
                                        }
                                        dv6Var5.k(keyAt, Integer.valueOf(i));
                                    }
                                    i5++;
                                    arrayList7 = arrayList2;
                                    arrayList6 = arrayList;
                                    dv6Var4 = dv6Var;
                                }
                            } else {
                                j = 0;
                            }
                            z2 = true;
                            if (o48Var.O) {
                                i = num.intValue();
                                z2 = true;
                            }
                            if (i == 0) {
                            }
                            if (i < 0) {
                            }
                            if (!z2) {
                            }
                            z22 = o48Var.getMessagesController().z2(keyAt);
                            int i82 = o48Var.M;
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
                    if (o48Var.O) {
                    }
                    if (i == 0) {
                    }
                    if (i < 0) {
                    }
                    if (!z2) {
                    }
                    z22 = o48Var.getMessagesController().z2(keyAt);
                    int i822 = o48Var.M;
                    if (z22) {
                    }
                    if (i == 0) {
                    }
                }
                ArrayList arrayList8 = arrayList6;
                if (!arrayList5.isEmpty()) {
                    an.h3(new e48(o48Var, arrayList5, (byte) 3));
                }
                if (i4 != o48Var.M) {
                    if (o48Var.O) {
                        o48Var.Q(o48Var.P > o48Var.getConnectionsManager().getCurrentTime());
                    } else {
                        arrayList8.clear();
                        o48Var.Z(o48Var.O);
                    }
                    an.h3(new i48(o48Var, dv6Var5.m(), (byte) 2));
                }
                o48Var.O = false;
                if (o48Var.V) {
                    o48Var.S(o48Var.t());
                    break;
                }
                break;
            default:
                o48 o48Var2 = this.b;
                ArrayList arrayList9 = o48Var2.b;
                dv6 dv6Var6 = o48Var2.c;
                ArrayList arrayList10 = o48Var2.a;
                dv6 dv6Var7 = o48Var2.f;
                int i11 = o48Var2.M;
                o48Var2.getAccountInstance().d();
                Integer num4 = 0;
                int i12 = 0;
                while (i12 < longSparseIntArray.size()) {
                    long keyAt2 = longSparseIntArray.keyAt(i12);
                    long j5 = -keyAt2;
                    long j6 = longSparseIntArray.get(keyAt2);
                    Integer num5 = (Integer) dv6Var7.f(j5);
                    Integer num6 = num5 == null ? num4 : num5;
                    Integer num7 = num4;
                    Integer num8 = num6;
                    int i13 = 0;
                    while (i13 < arrayList10.size()) {
                        hh7 hh7Var2 = (hh7) arrayList10.get(i13);
                        int i14 = i13;
                        if (hh7.E0(hh7Var2.k) == j5) {
                            i2 = i12;
                            j2 = j6;
                            if (hh7Var2.i1() <= j2) {
                                SparseArray sparseArray2 = (SparseArray) dv6Var6.f(j5);
                                if (sparseArray2 != null) {
                                    sparseArray2.remove(hh7Var2.i1());
                                    if (sparseArray2.size() == 0) {
                                        dv6Var6.l(j5);
                                    }
                                }
                                arrayList9.remove(hh7Var2);
                                arrayList10.remove(hh7Var2);
                                i3 = i14 - 1;
                                if (o48.y(hh7Var2)) {
                                    o48Var2.N--;
                                }
                                arrayList5.add(hh7Var2);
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
                        o48Var2.e.l(j5);
                        num2 = num7;
                    } else {
                        num2 = num8;
                    }
                    if (!num2.equals(num6)) {
                        if (!o48Var2.getMessagesController().r2(j5)) {
                            boolean z24 = o48Var2.getMessagesController().z2(j5);
                            int i16 = o48Var2.M;
                            if (z24) {
                                int i17 = i16 - (num6.intValue() > 0 ? 1 : 0);
                                o48Var2.M = i17;
                                o48Var2.M = i17 + (num2.intValue() > 0 ? 1 : 0);
                            } else {
                                int intValue = i16 - num6.intValue();
                                o48Var2.M = intValue;
                                o48Var2.M = num2.intValue() + intValue;
                            }
                        }
                        dv6Var7.k(j5, num2);
                    }
                    if (num2.intValue() == 0) {
                        dv6Var7.l(j5);
                        o48Var2.r.l(j5);
                    }
                    i12 = i15 + 1;
                    num4 = num7;
                }
                if (arrayList5.isEmpty()) {
                    an.h3(new e48(o48Var2, arrayList5, (byte) 4));
                }
                if (i11 != o48Var2.M) {
                    if (o48Var2.O) {
                        o48Var2.Q(o48Var2.P > o48Var2.getConnectionsManager().getCurrentTime());
                    } else {
                        arrayList9.clear();
                        o48Var2.Z(o48Var2.O);
                    }
                    an.h3(new i48(o48Var2, dv6Var7.m(), (byte) 3));
                }
                o48Var2.O = false;
                if (o48Var2.V) {
                    o48Var2.S(o48Var2.t());
                    break;
                }
                break;
        }
    }
}
