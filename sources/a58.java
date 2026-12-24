// default package

import android.util.SparseArray;
import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class a58 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h58 b;
    public final /* synthetic */ LongSparseIntArray c;
    public final /* synthetic */ ArrayList d;

    public /* synthetic */ a58(h58 h58Var, LongSparseIntArray longSparseIntArray, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = h58Var;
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
        boolean y2;
        ArrayList arrayList;
        mv6 mv6Var;
        ArrayList arrayList2;
        ArrayList arrayList3;
        mv6 mv6Var2;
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
                h58 h58Var = this.b;
                mv6 mv6Var3 = h58Var.c;
                ArrayList arrayList6 = h58Var.b;
                mv6 mv6Var4 = h58Var.r;
                ArrayList arrayList7 = h58Var.a;
                mv6 mv6Var5 = h58Var.f;
                int i4 = h58Var.M;
                h58Var.getAccountInstance().d();
                int i5 = 0;
                while (i5 < longSparseIntArray.size()) {
                    long keyAt = longSparseIntArray.keyAt(i5);
                    Integer num3 = (Integer) mv6Var5.f(keyAt);
                    int i6 = longSparseIntArray.get(keyAt);
                    if (km3.y(keyAt)) {
                        TLRPC.Chat N0 = h58Var.getMessagesController().N0(Long.valueOf(-keyAt));
                        int i7 = (N0 == null || N0.min || hh2.r0(N0) || hh2.Y(N0)) ? 0 : i6;
                        if (N0 != null) {
                            z = N0.forum;
                            i = i7;
                            if (z) {
                                int o = h58Var.o(keyAt, 0L);
                                if (o == -1) {
                                    j = 0;
                                    z2 = h58Var.x(keyAt, null, false, false);
                                } else {
                                    j = 0;
                                    if (o == 2) {
                                        z2 = false;
                                    }
                                }
                                if (h58Var.O && !z2 && (num = (Integer) mv6Var4.f(keyAt)) != null && num.intValue() != 0) {
                                    i = num.intValue();
                                    z2 = true;
                                }
                                if (i == 0) {
                                    h58Var.e.l(keyAt);
                                }
                                if (i < 0) {
                                    if (num3 != null) {
                                        i = num3.intValue() + i;
                                    }
                                    arrayList = arrayList6;
                                    mv6Var = mv6Var4;
                                    arrayList2 = arrayList7;
                                    i5++;
                                    arrayList7 = arrayList2;
                                    arrayList6 = arrayList;
                                    mv6Var4 = mv6Var;
                                }
                                if ((!z2 || i == 0) && num3 != null) {
                                    y2 = h58Var.getMessagesController().y2(keyAt);
                                    int i8 = h58Var.M;
                                    if (y2) {
                                        h58Var.M = i8 - (num3.intValue() > 0 ? 1 : 0);
                                    } else {
                                        h58Var.M = i8 - num3.intValue();
                                    }
                                }
                                if (i == 0) {
                                    mv6Var5.l(keyAt);
                                    mv6Var4.l(keyAt);
                                    int i9 = 0;
                                    while (i9 < arrayList7.size()) {
                                        fi7 fi7Var = (fi7) arrayList7.get(i9);
                                        TLRPC.Message message = fi7Var.k;
                                        if (message.from_scheduled || fi7.E0(message) != keyAt || fi7Var.J) {
                                            arrayList3 = arrayList6;
                                            mv6Var2 = mv6Var4;
                                            arrayList4 = arrayList7;
                                        } else {
                                            if (h58.y(fi7Var)) {
                                                h58Var.N--;
                                            }
                                            arrayList7.remove(i9);
                                            i9--;
                                            arrayList6.remove(fi7Var);
                                            arrayList3 = arrayList6;
                                            mv6Var2 = mv6Var4;
                                            long j3 = fi7Var.k.peer_id.channel_id;
                                            long j4 = j3 != j ? -j3 : j;
                                            SparseArray sparseArray = (SparseArray) mv6Var3.f(j4);
                                            arrayList4 = arrayList7;
                                            if (sparseArray != null) {
                                                sparseArray.remove(fi7Var.i1());
                                                if (sparseArray.size() == 0) {
                                                    mv6Var3.l(j4);
                                                }
                                            }
                                            arrayList5.add(fi7Var);
                                        }
                                        i9++;
                                        arrayList7 = arrayList4;
                                        arrayList6 = arrayList3;
                                        mv6Var4 = mv6Var2;
                                    }
                                    arrayList = arrayList6;
                                    mv6Var = mv6Var4;
                                    arrayList2 = arrayList7;
                                    i5++;
                                    arrayList7 = arrayList2;
                                    arrayList6 = arrayList;
                                    mv6Var4 = mv6Var;
                                } else {
                                    arrayList = arrayList6;
                                    mv6Var = mv6Var4;
                                    arrayList2 = arrayList7;
                                    if (z2) {
                                        if (!h58Var.getMessagesController().q2(keyAt)) {
                                            boolean y22 = h58Var.getMessagesController().y2(keyAt);
                                            int i10 = h58Var.M;
                                            if (y22) {
                                                h58Var.M = i10 + (i > 0 ? 1 : 0);
                                            } else {
                                                h58Var.M = i10 + i;
                                            }
                                        }
                                        mv6Var5.k(keyAt, Integer.valueOf(i));
                                    }
                                    i5++;
                                    arrayList7 = arrayList2;
                                    arrayList6 = arrayList;
                                    mv6Var4 = mv6Var;
                                }
                            } else {
                                j = 0;
                            }
                            z2 = true;
                            if (h58Var.O) {
                                i = num.intValue();
                                z2 = true;
                            }
                            if (i == 0) {
                            }
                            if (i < 0) {
                            }
                            if (!z2) {
                            }
                            y2 = h58Var.getMessagesController().y2(keyAt);
                            int i82 = h58Var.M;
                            if (y2) {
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
                    if (h58Var.O) {
                    }
                    if (i == 0) {
                    }
                    if (i < 0) {
                    }
                    if (!z2) {
                    }
                    y2 = h58Var.getMessagesController().y2(keyAt);
                    int i822 = h58Var.M;
                    if (y2) {
                    }
                    if (i == 0) {
                    }
                }
                ArrayList arrayList8 = arrayList6;
                if (!arrayList5.isEmpty()) {
                    cn.g3(new x48(h58Var, arrayList5, (byte) 3));
                }
                if (i4 != h58Var.M) {
                    if (h58Var.O) {
                        h58Var.Q(h58Var.P > h58Var.getConnectionsManager().getCurrentTime());
                    } else {
                        arrayList8.clear();
                        h58Var.Z(h58Var.O);
                    }
                    cn.g3(new b58(h58Var, mv6Var5.m(), (byte) 2));
                }
                h58Var.O = false;
                if (h58Var.V) {
                    h58Var.S(h58Var.t());
                    break;
                }
                break;
            default:
                h58 h58Var2 = this.b;
                ArrayList arrayList9 = h58Var2.b;
                mv6 mv6Var6 = h58Var2.c;
                ArrayList arrayList10 = h58Var2.a;
                mv6 mv6Var7 = h58Var2.f;
                int i11 = h58Var2.M;
                h58Var2.getAccountInstance().d();
                Integer num4 = 0;
                int i12 = 0;
                while (i12 < longSparseIntArray.size()) {
                    long keyAt2 = longSparseIntArray.keyAt(i12);
                    long j5 = -keyAt2;
                    long j6 = longSparseIntArray.get(keyAt2);
                    Integer num5 = (Integer) mv6Var7.f(j5);
                    Integer num6 = num5 == null ? num4 : num5;
                    Integer num7 = num4;
                    Integer num8 = num6;
                    int i13 = 0;
                    while (i13 < arrayList10.size()) {
                        fi7 fi7Var2 = (fi7) arrayList10.get(i13);
                        int i14 = i13;
                        if (fi7.E0(fi7Var2.k) == j5) {
                            i2 = i12;
                            j2 = j6;
                            if (fi7Var2.i1() <= j2) {
                                SparseArray sparseArray2 = (SparseArray) mv6Var6.f(j5);
                                if (sparseArray2 != null) {
                                    sparseArray2.remove(fi7Var2.i1());
                                    if (sparseArray2.size() == 0) {
                                        mv6Var6.l(j5);
                                    }
                                }
                                arrayList9.remove(fi7Var2);
                                arrayList10.remove(fi7Var2);
                                i3 = i14 - 1;
                                if (h58.y(fi7Var2)) {
                                    h58Var2.N--;
                                }
                                arrayList5.add(fi7Var2);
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
                        h58Var2.e.l(j5);
                        num2 = num7;
                    } else {
                        num2 = num8;
                    }
                    if (!num2.equals(num6)) {
                        if (!h58Var2.getMessagesController().q2(j5)) {
                            boolean y23 = h58Var2.getMessagesController().y2(j5);
                            int i16 = h58Var2.M;
                            if (y23) {
                                int i17 = i16 - (num6.intValue() > 0 ? 1 : 0);
                                h58Var2.M = i17;
                                h58Var2.M = i17 + (num2.intValue() > 0 ? 1 : 0);
                            } else {
                                int intValue = i16 - num6.intValue();
                                h58Var2.M = intValue;
                                h58Var2.M = num2.intValue() + intValue;
                            }
                        }
                        mv6Var7.k(j5, num2);
                    }
                    if (num2.intValue() == 0) {
                        mv6Var7.l(j5);
                        h58Var2.r.l(j5);
                    }
                    i12 = i15 + 1;
                    num4 = num7;
                }
                if (arrayList5.isEmpty()) {
                    cn.g3(new x48(h58Var2, arrayList5, (byte) 4));
                }
                if (i11 != h58Var2.M) {
                    if (h58Var2.O) {
                        h58Var2.Q(h58Var2.P > h58Var2.getConnectionsManager().getCurrentTime());
                    } else {
                        arrayList9.clear();
                        h58Var2.Z(h58Var2.O);
                    }
                    cn.g3(new b58(h58Var2, mv6Var7.m(), (byte) 3));
                }
                h58Var2.O = false;
                if (h58Var2.V) {
                    h58Var2.S(h58Var2.t());
                    break;
                }
                break;
        }
    }
}
