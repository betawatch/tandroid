// default package

import android.util.SparseArray;
import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class iv7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qv7 b;
    public final /* synthetic */ LongSparseIntArray c;
    public final /* synthetic */ ArrayList d;

    public /* synthetic */ iv7(qv7 qv7Var, LongSparseIntArray longSparseIntArray, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = qv7Var;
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
        lm6 lm6Var;
        ArrayList arrayList2;
        ArrayList arrayList3;
        lm6 lm6Var2;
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
                qv7 qv7Var = this.b;
                lm6 lm6Var3 = qv7Var.c;
                ArrayList arrayList6 = qv7Var.b;
                lm6 lm6Var4 = qv7Var.r;
                ArrayList arrayList7 = qv7Var.a;
                lm6 lm6Var5 = qv7Var.f;
                int i4 = qv7Var.J;
                qv7Var.getAccountInstance().d();
                int i5 = 0;
                while (i5 < longSparseIntArray.size()) {
                    long keyAt = longSparseIntArray.keyAt(i5);
                    Integer num3 = (Integer) lm6Var5.f(keyAt);
                    int i6 = longSparseIntArray.get(keyAt);
                    if (uh3.y(keyAt)) {
                        TLRPC.Chat M0 = qv7Var.getMessagesController().M0(Long.valueOf(-keyAt));
                        int i7 = (M0 == null || M0.min || ne2.r0(M0) || ne2.Y(M0)) ? 0 : i6;
                        if (M0 != null) {
                            z = M0.forum;
                            i = i7;
                            if (z) {
                                int o = qv7Var.o(keyAt, 0L);
                                if (o == -1) {
                                    j = 0;
                                    z2 = qv7Var.x(keyAt, null, false, false);
                                } else {
                                    j = 0;
                                    if (o == 2) {
                                        z2 = false;
                                    }
                                }
                                if (qv7Var.L && !z2 && (num = (Integer) lm6Var4.f(keyAt)) != null && num.intValue() != 0) {
                                    i = num.intValue();
                                    z2 = true;
                                }
                                if (i == 0) {
                                    qv7Var.e.l(keyAt);
                                }
                                if (i < 0) {
                                    if (num3 != null) {
                                        i = num3.intValue() + i;
                                    }
                                    arrayList = arrayList6;
                                    lm6Var = lm6Var4;
                                    arrayList2 = arrayList7;
                                    i5++;
                                    arrayList7 = arrayList2;
                                    arrayList6 = arrayList;
                                    lm6Var4 = lm6Var;
                                }
                                if ((!z2 || i == 0) && num3 != null) {
                                    v2 = qv7Var.getMessagesController().v2(keyAt);
                                    int i8 = qv7Var.J;
                                    if (v2) {
                                        qv7Var.J = i8 - (num3.intValue() > 0 ? 1 : 0);
                                    } else {
                                        qv7Var.J = i8 - num3.intValue();
                                    }
                                }
                                if (i == 0) {
                                    lm6Var5.l(keyAt);
                                    lm6Var4.l(keyAt);
                                    int i9 = 0;
                                    while (i9 < arrayList7.size()) {
                                        e97 e97Var = (e97) arrayList7.get(i9);
                                        TLRPC.Message message = e97Var.k;
                                        if (message.from_scheduled || e97.B0(message) != keyAt || e97Var.J) {
                                            arrayList3 = arrayList6;
                                            lm6Var2 = lm6Var4;
                                            arrayList4 = arrayList7;
                                        } else {
                                            if (qv7.y(e97Var)) {
                                                qv7Var.K--;
                                            }
                                            arrayList7.remove(i9);
                                            i9--;
                                            arrayList6.remove(e97Var);
                                            arrayList3 = arrayList6;
                                            lm6Var2 = lm6Var4;
                                            long j3 = e97Var.k.peer_id.channel_id;
                                            long j4 = j3 != j ? -j3 : j;
                                            SparseArray sparseArray = (SparseArray) lm6Var3.f(j4);
                                            arrayList4 = arrayList7;
                                            if (sparseArray != null) {
                                                sparseArray.remove(e97Var.f1());
                                                if (sparseArray.size() == 0) {
                                                    lm6Var3.l(j4);
                                                }
                                            }
                                            arrayList5.add(e97Var);
                                        }
                                        i9++;
                                        arrayList7 = arrayList4;
                                        arrayList6 = arrayList3;
                                        lm6Var4 = lm6Var2;
                                    }
                                    arrayList = arrayList6;
                                    lm6Var = lm6Var4;
                                    arrayList2 = arrayList7;
                                    i5++;
                                    arrayList7 = arrayList2;
                                    arrayList6 = arrayList;
                                    lm6Var4 = lm6Var;
                                } else {
                                    arrayList = arrayList6;
                                    lm6Var = lm6Var4;
                                    arrayList2 = arrayList7;
                                    if (z2) {
                                        if (!qv7Var.getMessagesController().n2(keyAt)) {
                                            boolean v22 = qv7Var.getMessagesController().v2(keyAt);
                                            int i10 = qv7Var.J;
                                            if (v22) {
                                                qv7Var.J = i10 + (i > 0 ? 1 : 0);
                                            } else {
                                                qv7Var.J = i10 + i;
                                            }
                                        }
                                        lm6Var5.k(keyAt, Integer.valueOf(i));
                                    }
                                    i5++;
                                    arrayList7 = arrayList2;
                                    arrayList6 = arrayList;
                                    lm6Var4 = lm6Var;
                                }
                            } else {
                                j = 0;
                            }
                            z2 = true;
                            if (qv7Var.L) {
                                i = num.intValue();
                                z2 = true;
                            }
                            if (i == 0) {
                            }
                            if (i < 0) {
                            }
                            if (!z2) {
                            }
                            v2 = qv7Var.getMessagesController().v2(keyAt);
                            int i82 = qv7Var.J;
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
                    if (qv7Var.L) {
                    }
                    if (i == 0) {
                    }
                    if (i < 0) {
                    }
                    if (!z2) {
                    }
                    v2 = qv7Var.getMessagesController().v2(keyAt);
                    int i822 = qv7Var.J;
                    if (v2) {
                    }
                    if (i == 0) {
                    }
                }
                ArrayList arrayList8 = arrayList6;
                if (!arrayList5.isEmpty()) {
                    pl.e3(new fv7(qv7Var, arrayList5, (byte) 3));
                }
                if (i4 != qv7Var.J) {
                    if (qv7Var.L) {
                        qv7Var.Q(qv7Var.M > qv7Var.getConnectionsManager().getCurrentTime());
                    } else {
                        arrayList8.clear();
                        qv7Var.Z(qv7Var.L);
                    }
                    pl.e3(new jv7(qv7Var, lm6Var5.m(), (byte) 2));
                }
                qv7Var.L = false;
                if (qv7Var.S) {
                    qv7Var.S(qv7Var.t());
                    break;
                }
                break;
            default:
                qv7 qv7Var2 = this.b;
                ArrayList arrayList9 = qv7Var2.b;
                lm6 lm6Var6 = qv7Var2.c;
                ArrayList arrayList10 = qv7Var2.a;
                lm6 lm6Var7 = qv7Var2.f;
                int i11 = qv7Var2.J;
                qv7Var2.getAccountInstance().d();
                Integer num4 = 0;
                int i12 = 0;
                while (i12 < longSparseIntArray.size()) {
                    long keyAt2 = longSparseIntArray.keyAt(i12);
                    long j5 = -keyAt2;
                    long j6 = longSparseIntArray.get(keyAt2);
                    Integer num5 = (Integer) lm6Var7.f(j5);
                    Integer num6 = num5 == null ? num4 : num5;
                    Integer num7 = num4;
                    Integer num8 = num6;
                    int i13 = 0;
                    while (i13 < arrayList10.size()) {
                        e97 e97Var2 = (e97) arrayList10.get(i13);
                        int i14 = i13;
                        if (e97.B0(e97Var2.k) == j5) {
                            i2 = i12;
                            j2 = j6;
                            if (e97Var2.f1() <= j2) {
                                SparseArray sparseArray2 = (SparseArray) lm6Var6.f(j5);
                                if (sparseArray2 != null) {
                                    sparseArray2.remove(e97Var2.f1());
                                    if (sparseArray2.size() == 0) {
                                        lm6Var6.l(j5);
                                    }
                                }
                                arrayList9.remove(e97Var2);
                                arrayList10.remove(e97Var2);
                                i3 = i14 - 1;
                                if (qv7.y(e97Var2)) {
                                    qv7Var2.K--;
                                }
                                arrayList5.add(e97Var2);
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
                        qv7Var2.e.l(j5);
                        num2 = num7;
                    } else {
                        num2 = num8;
                    }
                    if (!num2.equals(num6)) {
                        if (!qv7Var2.getMessagesController().n2(j5)) {
                            boolean v23 = qv7Var2.getMessagesController().v2(j5);
                            int i16 = qv7Var2.J;
                            if (v23) {
                                int i17 = i16 - (num6.intValue() > 0 ? 1 : 0);
                                qv7Var2.J = i17;
                                qv7Var2.J = i17 + (num2.intValue() > 0 ? 1 : 0);
                            } else {
                                int intValue = i16 - num6.intValue();
                                qv7Var2.J = intValue;
                                qv7Var2.J = num2.intValue() + intValue;
                            }
                        }
                        lm6Var7.k(j5, num2);
                    }
                    if (num2.intValue() == 0) {
                        lm6Var7.l(j5);
                        qv7Var2.r.l(j5);
                    }
                    i12 = i15 + 1;
                    num4 = num7;
                }
                if (arrayList5.isEmpty()) {
                    pl.e3(new fv7(qv7Var2, arrayList5, (byte) 4));
                }
                if (i11 != qv7Var2.J) {
                    if (qv7Var2.L) {
                        qv7Var2.Q(qv7Var2.M > qv7Var2.getConnectionsManager().getCurrentTime());
                    } else {
                        arrayList9.clear();
                        qv7Var2.Z(qv7Var2.L);
                    }
                    pl.e3(new jv7(qv7Var2, lm6Var7.m(), (byte) 3));
                }
                qv7Var2.L = false;
                if (qv7Var2.S) {
                    qv7Var2.S(qv7Var2.t());
                    break;
                }
                break;
        }
    }
}
