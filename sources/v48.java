// default package

import android.util.SparseArray;
import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class v48 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c58 b;
    public final /* synthetic */ LongSparseIntArray c;
    public final /* synthetic */ ArrayList d;

    public /* synthetic */ v48(c58 c58Var, LongSparseIntArray longSparseIntArray, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = c58Var;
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
        fv6 fv6Var;
        ArrayList arrayList2;
        ArrayList arrayList3;
        fv6 fv6Var2;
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
                c58 c58Var = this.b;
                fv6 fv6Var3 = c58Var.c;
                ArrayList arrayList6 = c58Var.b;
                fv6 fv6Var4 = c58Var.r;
                ArrayList arrayList7 = c58Var.a;
                fv6 fv6Var5 = c58Var.f;
                int i4 = c58Var.M;
                c58Var.getAccountInstance().d();
                int i5 = 0;
                while (i5 < longSparseIntArray.size()) {
                    long keyAt = longSparseIntArray.keyAt(i5);
                    Integer num3 = (Integer) fv6Var5.f(keyAt);
                    int i6 = longSparseIntArray.get(keyAt);
                    if (dm3.y(keyAt)) {
                        TLRPC.Chat O0 = c58Var.getMessagesController().O0(Long.valueOf(-keyAt));
                        int i7 = (O0 == null || O0.min || yg2.r0(O0) || yg2.Y(O0)) ? 0 : i6;
                        if (O0 != null) {
                            z = O0.forum;
                            i = i7;
                            if (z) {
                                int o = c58Var.o(keyAt, 0L);
                                if (o == -1) {
                                    j = 0;
                                    z2 = c58Var.x(keyAt, null, false, false);
                                } else {
                                    j = 0;
                                    if (o == 2) {
                                        z2 = false;
                                    }
                                }
                                if (c58Var.O && !z2 && (num = (Integer) fv6Var4.f(keyAt)) != null && num.intValue() != 0) {
                                    i = num.intValue();
                                    z2 = true;
                                }
                                if (i == 0) {
                                    c58Var.e.l(keyAt);
                                }
                                if (i < 0) {
                                    if (num3 != null) {
                                        i = num3.intValue() + i;
                                    }
                                    arrayList = arrayList6;
                                    fv6Var = fv6Var4;
                                    arrayList2 = arrayList7;
                                    i5++;
                                    arrayList7 = arrayList2;
                                    arrayList6 = arrayList;
                                    fv6Var4 = fv6Var;
                                }
                                if ((!z2 || i == 0) && num3 != null) {
                                    z22 = c58Var.getMessagesController().z2(keyAt);
                                    int i8 = c58Var.M;
                                    if (z22) {
                                        c58Var.M = i8 - (num3.intValue() > 0 ? 1 : 0);
                                    } else {
                                        c58Var.M = i8 - num3.intValue();
                                    }
                                }
                                if (i == 0) {
                                    fv6Var5.l(keyAt);
                                    fv6Var4.l(keyAt);
                                    int i9 = 0;
                                    while (i9 < arrayList7.size()) {
                                        vh7 vh7Var = (vh7) arrayList7.get(i9);
                                        TLRPC.Message message = vh7Var.k;
                                        if (message.from_scheduled || vh7.E0(message) != keyAt || vh7Var.J) {
                                            arrayList3 = arrayList6;
                                            fv6Var2 = fv6Var4;
                                            arrayList4 = arrayList7;
                                        } else {
                                            if (c58.y(vh7Var)) {
                                                c58Var.N--;
                                            }
                                            arrayList7.remove(i9);
                                            i9--;
                                            arrayList6.remove(vh7Var);
                                            arrayList3 = arrayList6;
                                            fv6Var2 = fv6Var4;
                                            long j3 = vh7Var.k.peer_id.channel_id;
                                            long j4 = j3 != j ? -j3 : j;
                                            SparseArray sparseArray = (SparseArray) fv6Var3.f(j4);
                                            arrayList4 = arrayList7;
                                            if (sparseArray != null) {
                                                sparseArray.remove(vh7Var.i1());
                                                if (sparseArray.size() == 0) {
                                                    fv6Var3.l(j4);
                                                }
                                            }
                                            arrayList5.add(vh7Var);
                                        }
                                        i9++;
                                        arrayList7 = arrayList4;
                                        arrayList6 = arrayList3;
                                        fv6Var4 = fv6Var2;
                                    }
                                    arrayList = arrayList6;
                                    fv6Var = fv6Var4;
                                    arrayList2 = arrayList7;
                                    i5++;
                                    arrayList7 = arrayList2;
                                    arrayList6 = arrayList;
                                    fv6Var4 = fv6Var;
                                } else {
                                    arrayList = arrayList6;
                                    fv6Var = fv6Var4;
                                    arrayList2 = arrayList7;
                                    if (z2) {
                                        if (!c58Var.getMessagesController().r2(keyAt)) {
                                            boolean z23 = c58Var.getMessagesController().z2(keyAt);
                                            int i10 = c58Var.M;
                                            if (z23) {
                                                c58Var.M = i10 + (i > 0 ? 1 : 0);
                                            } else {
                                                c58Var.M = i10 + i;
                                            }
                                        }
                                        fv6Var5.k(keyAt, Integer.valueOf(i));
                                    }
                                    i5++;
                                    arrayList7 = arrayList2;
                                    arrayList6 = arrayList;
                                    fv6Var4 = fv6Var;
                                }
                            } else {
                                j = 0;
                            }
                            z2 = true;
                            if (c58Var.O) {
                                i = num.intValue();
                                z2 = true;
                            }
                            if (i == 0) {
                            }
                            if (i < 0) {
                            }
                            if (!z2) {
                            }
                            z22 = c58Var.getMessagesController().z2(keyAt);
                            int i82 = c58Var.M;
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
                    if (c58Var.O) {
                    }
                    if (i == 0) {
                    }
                    if (i < 0) {
                    }
                    if (!z2) {
                    }
                    z22 = c58Var.getMessagesController().z2(keyAt);
                    int i822 = c58Var.M;
                    if (z22) {
                    }
                    if (i == 0) {
                    }
                }
                ArrayList arrayList8 = arrayList6;
                if (!arrayList5.isEmpty()) {
                    an.h3(new s48(c58Var, arrayList5, (byte) 3));
                }
                if (i4 != c58Var.M) {
                    if (c58Var.O) {
                        c58Var.Q(c58Var.P > c58Var.getConnectionsManager().getCurrentTime());
                    } else {
                        arrayList8.clear();
                        c58Var.Z(c58Var.O);
                    }
                    an.h3(new w48(c58Var, fv6Var5.m(), (byte) 2));
                }
                c58Var.O = false;
                if (c58Var.V) {
                    c58Var.S(c58Var.t());
                    break;
                }
                break;
            default:
                c58 c58Var2 = this.b;
                ArrayList arrayList9 = c58Var2.b;
                fv6 fv6Var6 = c58Var2.c;
                ArrayList arrayList10 = c58Var2.a;
                fv6 fv6Var7 = c58Var2.f;
                int i11 = c58Var2.M;
                c58Var2.getAccountInstance().d();
                Integer num4 = 0;
                int i12 = 0;
                while (i12 < longSparseIntArray.size()) {
                    long keyAt2 = longSparseIntArray.keyAt(i12);
                    long j5 = -keyAt2;
                    long j6 = longSparseIntArray.get(keyAt2);
                    Integer num5 = (Integer) fv6Var7.f(j5);
                    Integer num6 = num5 == null ? num4 : num5;
                    Integer num7 = num4;
                    Integer num8 = num6;
                    int i13 = 0;
                    while (i13 < arrayList10.size()) {
                        vh7 vh7Var2 = (vh7) arrayList10.get(i13);
                        int i14 = i13;
                        if (vh7.E0(vh7Var2.k) == j5) {
                            i2 = i12;
                            j2 = j6;
                            if (vh7Var2.i1() <= j2) {
                                SparseArray sparseArray2 = (SparseArray) fv6Var6.f(j5);
                                if (sparseArray2 != null) {
                                    sparseArray2.remove(vh7Var2.i1());
                                    if (sparseArray2.size() == 0) {
                                        fv6Var6.l(j5);
                                    }
                                }
                                arrayList9.remove(vh7Var2);
                                arrayList10.remove(vh7Var2);
                                i3 = i14 - 1;
                                if (c58.y(vh7Var2)) {
                                    c58Var2.N--;
                                }
                                arrayList5.add(vh7Var2);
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
                        c58Var2.e.l(j5);
                        num2 = num7;
                    } else {
                        num2 = num8;
                    }
                    if (!num2.equals(num6)) {
                        if (!c58Var2.getMessagesController().r2(j5)) {
                            boolean z24 = c58Var2.getMessagesController().z2(j5);
                            int i16 = c58Var2.M;
                            if (z24) {
                                int i17 = i16 - (num6.intValue() > 0 ? 1 : 0);
                                c58Var2.M = i17;
                                c58Var2.M = i17 + (num2.intValue() > 0 ? 1 : 0);
                            } else {
                                int intValue = i16 - num6.intValue();
                                c58Var2.M = intValue;
                                c58Var2.M = num2.intValue() + intValue;
                            }
                        }
                        fv6Var7.k(j5, num2);
                    }
                    if (num2.intValue() == 0) {
                        fv6Var7.l(j5);
                        c58Var2.r.l(j5);
                    }
                    i12 = i15 + 1;
                    num4 = num7;
                }
                if (arrayList5.isEmpty()) {
                    an.h3(new s48(c58Var2, arrayList5, (byte) 4));
                }
                if (i11 != c58Var2.M) {
                    if (c58Var2.O) {
                        c58Var2.Q(c58Var2.P > c58Var2.getConnectionsManager().getCurrentTime());
                    } else {
                        arrayList9.clear();
                        c58Var2.Z(c58Var2.O);
                    }
                    an.h3(new w48(c58Var2, fv6Var7.m(), (byte) 3));
                }
                c58Var2.O = false;
                if (c58Var2.V) {
                    c58Var2.S(c58Var2.t());
                    break;
                }
                break;
        }
    }
}
