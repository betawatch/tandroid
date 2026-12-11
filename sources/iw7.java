// default package

import android.util.SparseArray;
import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class iw7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pw7 b;
    public final /* synthetic */ LongSparseIntArray c;
    public final /* synthetic */ ArrayList d;

    public /* synthetic */ iw7(pw7 pw7Var, LongSparseIntArray longSparseIntArray, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = pw7Var;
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
        vn6 vn6Var;
        ArrayList arrayList2;
        ArrayList arrayList3;
        vn6 vn6Var2;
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
                pw7 pw7Var = this.b;
                vn6 vn6Var3 = pw7Var.c;
                ArrayList arrayList6 = pw7Var.b;
                vn6 vn6Var4 = pw7Var.r;
                ArrayList arrayList7 = pw7Var.a;
                vn6 vn6Var5 = pw7Var.f;
                int i4 = pw7Var.J;
                pw7Var.getAccountInstance().d();
                int i5 = 0;
                while (i5 < longSparseIntArray.size()) {
                    long keyAt = longSparseIntArray.keyAt(i5);
                    Integer num3 = (Integer) vn6Var5.f(keyAt);
                    int i6 = longSparseIntArray.get(keyAt);
                    if (fi3.y(keyAt)) {
                        TLRPC.Chat M0 = pw7Var.getMessagesController().M0(Long.valueOf(-keyAt));
                        int i7 = (M0 == null || M0.min || ve2.r0(M0) || ve2.Y(M0)) ? 0 : i6;
                        if (M0 != null) {
                            z = M0.forum;
                            i = i7;
                            if (z) {
                                int o = pw7Var.o(keyAt, 0L);
                                if (o == -1) {
                                    j = 0;
                                    z2 = pw7Var.x(keyAt, null, false, false);
                                } else {
                                    j = 0;
                                    if (o == 2) {
                                        z2 = false;
                                    }
                                }
                                if (pw7Var.L && !z2 && (num = (Integer) vn6Var4.f(keyAt)) != null && num.intValue() != 0) {
                                    i = num.intValue();
                                    z2 = true;
                                }
                                if (i == 0) {
                                    pw7Var.e.l(keyAt);
                                }
                                if (i < 0) {
                                    if (num3 != null) {
                                        i = num3.intValue() + i;
                                    }
                                    arrayList = arrayList6;
                                    vn6Var = vn6Var4;
                                    arrayList2 = arrayList7;
                                    i5++;
                                    arrayList7 = arrayList2;
                                    arrayList6 = arrayList;
                                    vn6Var4 = vn6Var;
                                }
                                if ((!z2 || i == 0) && num3 != null) {
                                    v2 = pw7Var.getMessagesController().v2(keyAt);
                                    int i8 = pw7Var.J;
                                    if (v2) {
                                        pw7Var.J = i8 - (num3.intValue() > 0 ? 1 : 0);
                                    } else {
                                        pw7Var.J = i8 - num3.intValue();
                                    }
                                }
                                if (i == 0) {
                                    vn6Var5.l(keyAt);
                                    vn6Var4.l(keyAt);
                                    int i9 = 0;
                                    while (i9 < arrayList7.size()) {
                                        ca7 ca7Var = (ca7) arrayList7.get(i9);
                                        TLRPC.Message message = ca7Var.k;
                                        if (message.from_scheduled || ca7.B0(message) != keyAt || ca7Var.J) {
                                            arrayList3 = arrayList6;
                                            vn6Var2 = vn6Var4;
                                            arrayList4 = arrayList7;
                                        } else {
                                            if (pw7.y(ca7Var)) {
                                                pw7Var.K--;
                                            }
                                            arrayList7.remove(i9);
                                            i9--;
                                            arrayList6.remove(ca7Var);
                                            arrayList3 = arrayList6;
                                            vn6Var2 = vn6Var4;
                                            long j3 = ca7Var.k.peer_id.channel_id;
                                            long j4 = j3 != j ? -j3 : j;
                                            SparseArray sparseArray = (SparseArray) vn6Var3.f(j4);
                                            arrayList4 = arrayList7;
                                            if (sparseArray != null) {
                                                sparseArray.remove(ca7Var.f1());
                                                if (sparseArray.size() == 0) {
                                                    vn6Var3.l(j4);
                                                }
                                            }
                                            arrayList5.add(ca7Var);
                                        }
                                        i9++;
                                        arrayList7 = arrayList4;
                                        arrayList6 = arrayList3;
                                        vn6Var4 = vn6Var2;
                                    }
                                    arrayList = arrayList6;
                                    vn6Var = vn6Var4;
                                    arrayList2 = arrayList7;
                                    i5++;
                                    arrayList7 = arrayList2;
                                    arrayList6 = arrayList;
                                    vn6Var4 = vn6Var;
                                } else {
                                    arrayList = arrayList6;
                                    vn6Var = vn6Var4;
                                    arrayList2 = arrayList7;
                                    if (z2) {
                                        if (!pw7Var.getMessagesController().n2(keyAt)) {
                                            boolean v22 = pw7Var.getMessagesController().v2(keyAt);
                                            int i10 = pw7Var.J;
                                            if (v22) {
                                                pw7Var.J = i10 + (i > 0 ? 1 : 0);
                                            } else {
                                                pw7Var.J = i10 + i;
                                            }
                                        }
                                        vn6Var5.k(keyAt, Integer.valueOf(i));
                                    }
                                    i5++;
                                    arrayList7 = arrayList2;
                                    arrayList6 = arrayList;
                                    vn6Var4 = vn6Var;
                                }
                            } else {
                                j = 0;
                            }
                            z2 = true;
                            if (pw7Var.L) {
                                i = num.intValue();
                                z2 = true;
                            }
                            if (i == 0) {
                            }
                            if (i < 0) {
                            }
                            if (!z2) {
                            }
                            v2 = pw7Var.getMessagesController().v2(keyAt);
                            int i82 = pw7Var.J;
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
                    if (pw7Var.L) {
                    }
                    if (i == 0) {
                    }
                    if (i < 0) {
                    }
                    if (!z2) {
                    }
                    v2 = pw7Var.getMessagesController().v2(keyAt);
                    int i822 = pw7Var.J;
                    if (v2) {
                    }
                    if (i == 0) {
                    }
                }
                ArrayList arrayList8 = arrayList6;
                if (!arrayList5.isEmpty()) {
                    am.f3(new fw7(pw7Var, arrayList5, (byte) 3));
                }
                if (i4 != pw7Var.J) {
                    if (pw7Var.L) {
                        pw7Var.Q(pw7Var.M > pw7Var.getConnectionsManager().getCurrentTime());
                    } else {
                        arrayList8.clear();
                        pw7Var.Z(pw7Var.L);
                    }
                    am.f3(new jw7(pw7Var, vn6Var5.m(), (byte) 2));
                }
                pw7Var.L = false;
                if (pw7Var.S) {
                    pw7Var.S(pw7Var.t());
                    break;
                }
                break;
            default:
                pw7 pw7Var2 = this.b;
                ArrayList arrayList9 = pw7Var2.b;
                vn6 vn6Var6 = pw7Var2.c;
                ArrayList arrayList10 = pw7Var2.a;
                vn6 vn6Var7 = pw7Var2.f;
                int i11 = pw7Var2.J;
                pw7Var2.getAccountInstance().d();
                Integer num4 = 0;
                int i12 = 0;
                while (i12 < longSparseIntArray.size()) {
                    long keyAt2 = longSparseIntArray.keyAt(i12);
                    long j5 = -keyAt2;
                    long j6 = longSparseIntArray.get(keyAt2);
                    Integer num5 = (Integer) vn6Var7.f(j5);
                    Integer num6 = num5 == null ? num4 : num5;
                    Integer num7 = num4;
                    Integer num8 = num6;
                    int i13 = 0;
                    while (i13 < arrayList10.size()) {
                        ca7 ca7Var2 = (ca7) arrayList10.get(i13);
                        int i14 = i13;
                        if (ca7.B0(ca7Var2.k) == j5) {
                            i2 = i12;
                            j2 = j6;
                            if (ca7Var2.f1() <= j2) {
                                SparseArray sparseArray2 = (SparseArray) vn6Var6.f(j5);
                                if (sparseArray2 != null) {
                                    sparseArray2.remove(ca7Var2.f1());
                                    if (sparseArray2.size() == 0) {
                                        vn6Var6.l(j5);
                                    }
                                }
                                arrayList9.remove(ca7Var2);
                                arrayList10.remove(ca7Var2);
                                i3 = i14 - 1;
                                if (pw7.y(ca7Var2)) {
                                    pw7Var2.K--;
                                }
                                arrayList5.add(ca7Var2);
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
                        pw7Var2.e.l(j5);
                        num2 = num7;
                    } else {
                        num2 = num8;
                    }
                    if (!num2.equals(num6)) {
                        if (!pw7Var2.getMessagesController().n2(j5)) {
                            boolean v23 = pw7Var2.getMessagesController().v2(j5);
                            int i16 = pw7Var2.J;
                            if (v23) {
                                int i17 = i16 - (num6.intValue() > 0 ? 1 : 0);
                                pw7Var2.J = i17;
                                pw7Var2.J = i17 + (num2.intValue() > 0 ? 1 : 0);
                            } else {
                                int intValue = i16 - num6.intValue();
                                pw7Var2.J = intValue;
                                pw7Var2.J = num2.intValue() + intValue;
                            }
                        }
                        vn6Var7.k(j5, num2);
                    }
                    if (num2.intValue() == 0) {
                        vn6Var7.l(j5);
                        pw7Var2.r.l(j5);
                    }
                    i12 = i15 + 1;
                    num4 = num7;
                }
                if (arrayList5.isEmpty()) {
                    am.f3(new fw7(pw7Var2, arrayList5, (byte) 4));
                }
                if (i11 != pw7Var2.J) {
                    if (pw7Var2.L) {
                        pw7Var2.Q(pw7Var2.M > pw7Var2.getConnectionsManager().getCurrentTime());
                    } else {
                        arrayList9.clear();
                        pw7Var2.Z(pw7Var2.L);
                    }
                    am.f3(new jw7(pw7Var2, vn6Var7.m(), (byte) 3));
                }
                pw7Var2.L = false;
                if (pw7Var2.S) {
                    pw7Var2.S(pw7Var2.t());
                    break;
                }
                break;
        }
    }
}
