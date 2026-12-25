// default package

import android.util.SparseArray;
import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class m48 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t48 b;
    public final /* synthetic */ LongSparseIntArray c;
    public final /* synthetic */ ArrayList d;

    public /* synthetic */ m48(t48 t48Var, LongSparseIntArray longSparseIntArray, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = t48Var;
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
        jv6 jv6Var;
        ArrayList arrayList2;
        ArrayList arrayList3;
        jv6 jv6Var2;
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
                t48 t48Var = this.b;
                jv6 jv6Var3 = t48Var.c;
                ArrayList arrayList6 = t48Var.b;
                jv6 jv6Var4 = t48Var.r;
                ArrayList arrayList7 = t48Var.a;
                jv6 jv6Var5 = t48Var.f;
                int i4 = t48Var.M;
                t48Var.getAccountInstance().d();
                int i5 = 0;
                while (i5 < longSparseIntArray.size()) {
                    long keyAt = longSparseIntArray.keyAt(i5);
                    Integer num3 = (Integer) jv6Var5.f(keyAt);
                    int i6 = longSparseIntArray.get(keyAt);
                    if (im3.y(keyAt)) {
                        TLRPC.Chat O0 = t48Var.getMessagesController().O0(Long.valueOf(-keyAt));
                        int i7 = (O0 == null || O0.min || fh2.r0(O0) || fh2.Y(O0)) ? 0 : i6;
                        if (O0 != null) {
                            z = O0.forum;
                            i = i7;
                            if (z) {
                                int o = t48Var.o(keyAt, 0L);
                                if (o == -1) {
                                    j = 0;
                                    z2 = t48Var.x(keyAt, null, false, false);
                                } else {
                                    j = 0;
                                    if (o == 2) {
                                        z2 = false;
                                    }
                                }
                                if (t48Var.O && !z2 && (num = (Integer) jv6Var4.f(keyAt)) != null && num.intValue() != 0) {
                                    i = num.intValue();
                                    z2 = true;
                                }
                                if (i == 0) {
                                    t48Var.e.l(keyAt);
                                }
                                if (i < 0) {
                                    if (num3 != null) {
                                        i = num3.intValue() + i;
                                    }
                                    arrayList = arrayList6;
                                    jv6Var = jv6Var4;
                                    arrayList2 = arrayList7;
                                    i5++;
                                    arrayList7 = arrayList2;
                                    arrayList6 = arrayList;
                                    jv6Var4 = jv6Var;
                                }
                                if ((!z2 || i == 0) && num3 != null) {
                                    z22 = t48Var.getMessagesController().z2(keyAt);
                                    int i8 = t48Var.M;
                                    if (z22) {
                                        t48Var.M = i8 - (num3.intValue() > 0 ? 1 : 0);
                                    } else {
                                        t48Var.M = i8 - num3.intValue();
                                    }
                                }
                                if (i == 0) {
                                    jv6Var5.l(keyAt);
                                    jv6Var4.l(keyAt);
                                    int i9 = 0;
                                    while (i9 < arrayList7.size()) {
                                        qh7 qh7Var = (qh7) arrayList7.get(i9);
                                        TLRPC.Message message = qh7Var.k;
                                        if (message.from_scheduled || qh7.E0(message) != keyAt || qh7Var.J) {
                                            arrayList3 = arrayList6;
                                            jv6Var2 = jv6Var4;
                                            arrayList4 = arrayList7;
                                        } else {
                                            if (t48.y(qh7Var)) {
                                                t48Var.N--;
                                            }
                                            arrayList7.remove(i9);
                                            i9--;
                                            arrayList6.remove(qh7Var);
                                            arrayList3 = arrayList6;
                                            jv6Var2 = jv6Var4;
                                            long j3 = qh7Var.k.peer_id.channel_id;
                                            long j4 = j3 != j ? -j3 : j;
                                            SparseArray sparseArray = (SparseArray) jv6Var3.f(j4);
                                            arrayList4 = arrayList7;
                                            if (sparseArray != null) {
                                                sparseArray.remove(qh7Var.i1());
                                                if (sparseArray.size() == 0) {
                                                    jv6Var3.l(j4);
                                                }
                                            }
                                            arrayList5.add(qh7Var);
                                        }
                                        i9++;
                                        arrayList7 = arrayList4;
                                        arrayList6 = arrayList3;
                                        jv6Var4 = jv6Var2;
                                    }
                                    arrayList = arrayList6;
                                    jv6Var = jv6Var4;
                                    arrayList2 = arrayList7;
                                    i5++;
                                    arrayList7 = arrayList2;
                                    arrayList6 = arrayList;
                                    jv6Var4 = jv6Var;
                                } else {
                                    arrayList = arrayList6;
                                    jv6Var = jv6Var4;
                                    arrayList2 = arrayList7;
                                    if (z2) {
                                        if (!t48Var.getMessagesController().r2(keyAt)) {
                                            boolean z23 = t48Var.getMessagesController().z2(keyAt);
                                            int i10 = t48Var.M;
                                            if (z23) {
                                                t48Var.M = i10 + (i > 0 ? 1 : 0);
                                            } else {
                                                t48Var.M = i10 + i;
                                            }
                                        }
                                        jv6Var5.k(keyAt, Integer.valueOf(i));
                                    }
                                    i5++;
                                    arrayList7 = arrayList2;
                                    arrayList6 = arrayList;
                                    jv6Var4 = jv6Var;
                                }
                            } else {
                                j = 0;
                            }
                            z2 = true;
                            if (t48Var.O) {
                                i = num.intValue();
                                z2 = true;
                            }
                            if (i == 0) {
                            }
                            if (i < 0) {
                            }
                            if (!z2) {
                            }
                            z22 = t48Var.getMessagesController().z2(keyAt);
                            int i82 = t48Var.M;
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
                    if (t48Var.O) {
                    }
                    if (i == 0) {
                    }
                    if (i < 0) {
                    }
                    if (!z2) {
                    }
                    z22 = t48Var.getMessagesController().z2(keyAt);
                    int i822 = t48Var.M;
                    if (z22) {
                    }
                    if (i == 0) {
                    }
                }
                ArrayList arrayList8 = arrayList6;
                if (!arrayList5.isEmpty()) {
                    cn.g3(new j48(t48Var, arrayList5, (byte) 3));
                }
                if (i4 != t48Var.M) {
                    if (t48Var.O) {
                        t48Var.Q(t48Var.P > t48Var.getConnectionsManager().getCurrentTime());
                    } else {
                        arrayList8.clear();
                        t48Var.Z(t48Var.O);
                    }
                    cn.g3(new n48(t48Var, jv6Var5.m(), (byte) 2));
                }
                t48Var.O = false;
                if (t48Var.V) {
                    t48Var.S(t48Var.t());
                    break;
                }
                break;
            default:
                t48 t48Var2 = this.b;
                ArrayList arrayList9 = t48Var2.b;
                jv6 jv6Var6 = t48Var2.c;
                ArrayList arrayList10 = t48Var2.a;
                jv6 jv6Var7 = t48Var2.f;
                int i11 = t48Var2.M;
                t48Var2.getAccountInstance().d();
                Integer num4 = 0;
                int i12 = 0;
                while (i12 < longSparseIntArray.size()) {
                    long keyAt2 = longSparseIntArray.keyAt(i12);
                    long j5 = -keyAt2;
                    long j6 = longSparseIntArray.get(keyAt2);
                    Integer num5 = (Integer) jv6Var7.f(j5);
                    Integer num6 = num5 == null ? num4 : num5;
                    Integer num7 = num4;
                    Integer num8 = num6;
                    int i13 = 0;
                    while (i13 < arrayList10.size()) {
                        qh7 qh7Var2 = (qh7) arrayList10.get(i13);
                        int i14 = i13;
                        if (qh7.E0(qh7Var2.k) == j5) {
                            i2 = i12;
                            j2 = j6;
                            if (qh7Var2.i1() <= j2) {
                                SparseArray sparseArray2 = (SparseArray) jv6Var6.f(j5);
                                if (sparseArray2 != null) {
                                    sparseArray2.remove(qh7Var2.i1());
                                    if (sparseArray2.size() == 0) {
                                        jv6Var6.l(j5);
                                    }
                                }
                                arrayList9.remove(qh7Var2);
                                arrayList10.remove(qh7Var2);
                                i3 = i14 - 1;
                                if (t48.y(qh7Var2)) {
                                    t48Var2.N--;
                                }
                                arrayList5.add(qh7Var2);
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
                        t48Var2.e.l(j5);
                        num2 = num7;
                    } else {
                        num2 = num8;
                    }
                    if (!num2.equals(num6)) {
                        if (!t48Var2.getMessagesController().r2(j5)) {
                            boolean z24 = t48Var2.getMessagesController().z2(j5);
                            int i16 = t48Var2.M;
                            if (z24) {
                                int i17 = i16 - (num6.intValue() > 0 ? 1 : 0);
                                t48Var2.M = i17;
                                t48Var2.M = i17 + (num2.intValue() > 0 ? 1 : 0);
                            } else {
                                int intValue = i16 - num6.intValue();
                                t48Var2.M = intValue;
                                t48Var2.M = num2.intValue() + intValue;
                            }
                        }
                        jv6Var7.k(j5, num2);
                    }
                    if (num2.intValue() == 0) {
                        jv6Var7.l(j5);
                        t48Var2.r.l(j5);
                    }
                    i12 = i15 + 1;
                    num4 = num7;
                }
                if (arrayList5.isEmpty()) {
                    cn.g3(new j48(t48Var2, arrayList5, (byte) 4));
                }
                if (i11 != t48Var2.M) {
                    if (t48Var2.O) {
                        t48Var2.Q(t48Var2.P > t48Var2.getConnectionsManager().getCurrentTime());
                    } else {
                        arrayList9.clear();
                        t48Var2.Z(t48Var2.O);
                    }
                    cn.g3(new n48(t48Var2, jv6Var7.m(), (byte) 3));
                }
                t48Var2.O = false;
                if (t48Var2.V) {
                    t48Var2.S(t48Var2.t());
                    break;
                }
                break;
        }
    }
}
